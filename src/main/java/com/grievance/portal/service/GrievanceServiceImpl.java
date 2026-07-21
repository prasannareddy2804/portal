package com.grievance.portal.service;

import com.grievance.portal.dto.GrievanceCreateRequest;
import com.grievance.portal.dto.GrievanceUpdateRequest;
import com.grievance.portal.entity.*;
import com.grievance.portal.repository.GrievanceDocumentRepository;
import com.grievance.portal.repository.GrievanceRepository;
import com.grievance.portal.repository.GrievanceStatusHistoryRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class GrievanceServiceImpl implements GrievanceService {

    private final GrievanceRepository grievanceRepository;
    private final GrievanceStatusHistoryRepository historyRepository;
    private final GrievanceDocumentRepository documentRepository;

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    public GrievanceServiceImpl(GrievanceRepository grievanceRepository, 
                                GrievanceStatusHistoryRepository historyRepository,
                                GrievanceDocumentRepository documentRepository) {
        this.grievanceRepository = grievanceRepository;
        this.historyRepository = historyRepository;
        this.documentRepository = documentRepository;
    }

    @Override
    @Transactional
    public Grievance createComplaint(GrievanceCreateRequest request, MultipartFile[] files) {
        Grievance grievance = new Grievance();
        grievance.setUserId(request.getUserId());
        grievance.setDepartmentId(request.getDepartmentId());
        grievance.setDistrictId(request.getDistrictId());
        grievance.setSubject(request.getSubject());
        grievance.setDescription(request.getDescription());
        grievance.setStatus(GrievanceStatus.PENDING);
        
        // Priority Handling
        if (request.getPriority() != null) {
            grievance.setPriority(GrievancePriority.valueOf(request.getPriority().toString().toUpperCase()));
        } else {
            grievance.setPriority(GrievancePriority.MEDIUM);
        }
        
        // Auto-generating unique reference tracking format: GRV-YYYY-XXXXXX
        String currentYear = String.valueOf(LocalDate.now().getYear());
        long count = grievanceRepository.countByGrievanceRefNoStartingWith("GRV-" + currentYear);
        String formattedRef = String.format("GRV-%s-%06d", currentYear, count + 1);
        grievance.setGrievanceRefNo(formattedRef);

        // Optional File Upload Handling
        if (files != null && files.length > 0) {
            for (MultipartFile file : files) {
                if (!file.isEmpty()) {
                    GrievanceDocument document = storeFile(file);
                    grievance.addDocument(document);
                }
            }
        }

        return grievanceRepository.save(grievance);
    }

    private GrievanceDocument storeFile(MultipartFile file) {
        try {
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String originalFilename = file.getOriginalFilename();
            String uniqueFileName = UUID.randomUUID().toString() + "_" + originalFilename;
            Path filePath = uploadPath.resolve(uniqueFileName);

            Files.copy(file.getInputStream(), filePath);

            GrievanceDocument document = new GrievanceDocument();
            document.setFileName(originalFilename);
            document.setFilePath(filePath.toString());
            document.setFileType(file.getContentType());
            document.setFileSizeKb((int) (file.getSize() / 1024));

            return document;

        } catch (IOException e) {
            throw new RuntimeException("Could not store file: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public Grievance updateComplaint(Long id, GrievanceUpdateRequest request) {
        Grievance grievance = grievanceRepository.findByGrievanceIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RuntimeException("Grievance not found with ID: " + id));

        GrievanceStatus oldStatus = grievance.getStatus();
        GrievanceStatus newStatus = GrievanceStatus.valueOf(request.getStatus().toUpperCase());

        grievance.setStatus(newStatus);
        if (request.getAssignedOfficerId() != null) {
            grievance.setAssignedOfficerId(request.getAssignedOfficerId());
        }
        
        if (newStatus == GrievanceStatus.RESOLVED || newStatus == GrievanceStatus.REJECTED) {
            grievance.setResolvedAt(LocalDateTime.now());
        }

        Grievance updatedGrievance = grievanceRepository.save(grievance);

        // Track changes into Audit Log
        GrievanceStatusHistory history = new GrievanceStatusHistory();
        history.setGrievance(updatedGrievance);
        history.setFromStatus(oldStatus);
        history.setToStatus(newStatus);
        history.setChangedBy(request.getChangedBy());
        history.setChangedByRole(Role.valueOf(request.getChangedByRole().toUpperCase()));
        history.setRemarks(request.getRemarks());
        
        historyRepository.save(history);

        return updatedGrievance;
    }

    @Override
    @Transactional
    public void deleteComplaint(Long id, Long requestedById, String requestedByRole) {
        Grievance grievance = grievanceRepository.findByGrievanceIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RuntimeException("Grievance not found with ID: " + id));

        Role role = Role.valueOf(requestedByRole.toUpperCase());

        switch (role) {
            case ADMIN:
                break;

            case USER:
                if (!grievance.getUserId().equals(requestedById)) {
                    throw new IllegalArgumentException("Unauthorized: You can only delete your own complaints.");
                }
                if (grievance.getStatus() != GrievanceStatus.PENDING) {
                    throw new IllegalStateException("Users can only delete complaints that are in PENDING status.");
                }
                break;

            case OFFICER:
                throw new IllegalArgumentException("Access Denied: Departments/Officers are not allowed to delete complaints.");

            default:
                throw new IllegalArgumentException("Unknown role provided.");
        }

        grievance.setIsDeleted(true);
        grievanceRepository.save(grievance);
    }
}