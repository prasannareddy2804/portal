package com.grievance.portal.controller;

import com.grievance.portal.entity.Grievance;
import com.grievance.portal.entity.GrievanceDocument;
import com.grievance.portal.repository.GrievanceDocumentRepository;
import com.grievance.portal.repository.GrievanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/grievance-documents")
public class GrievanceDocumentController {

    private final String UPLOAD_DIR = "uploads/";

    @Autowired
    private GrievanceDocumentRepository documentRepository;

    @Autowired
    private GrievanceRepository grievanceRepository;

    // 1. UPLOAD DOCUMENT API
    @PostMapping("/upload")
    public ResponseEntity<?> uploadDocument(
            @RequestParam("file") MultipartFile file,
            @RequestParam("grievanceId") Long grievanceId) {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Uploaded file is empty.");
        }

        Grievance grievance = grievanceRepository.findById(grievanceId)
                .orElseThrow(() -> new RuntimeException("Grievance not found with ID: " + grievanceId));

        try {
            // Ensure uploads folder exists on disk
            File dir = new File(UPLOAD_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // Create unique file name to avoid overwriting files
            String originalFileName = file.getOriginalFilename();
            String uniqueFileName = UUID.randomUUID().toString() + "_" + originalFileName;
            Path relativePath = Paths.get(UPLOAD_DIR + uniqueFileName);

            // Save file to server disk
            Files.copy(file.getInputStream(), relativePath);

            // Create and populate GrievanceDocument entity
            GrievanceDocument doc = new GrievanceDocument();
            doc.setFileName(originalFileName);
            doc.setFilePath(relativePath.toString().replace("\\", "/"));
            doc.setFileType(file.getContentType()); // Stores mime type e.g., image/png, video/mp4, application/pdf
            doc.setFileSizeKb((int) (file.getSize() / 1024));

            // Set bidirectional relationship using helper method
            grievance.addDocument(doc);

            // Save document to DB
            GrievanceDocument savedDoc = documentRepository.save(doc);

            return ResponseEntity.ok(savedDoc);

        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Error saving file: " + e.getMessage());
        }
    }

    // 2. VIEW / DISPLAY FILE BY DOCUMENT ID (Image, Video, PDF)
    @GetMapping("/view/{documentId}")
    public ResponseEntity<Resource> viewDocument(@PathVariable Long documentId) {
        GrievanceDocument doc = documentRepository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found with ID: " + documentId));

        try {
            Path filePath = Paths.get(doc.getFilePath());
            Resource resource = new UrlResource(filePath.toUri());

            if (!resource.exists()) {
                return ResponseEntity.notFound().build();
            }

            // Detect MIME type dynamically
            MediaType mediaType;
            try {
                mediaType = MediaType.parseMediaType(doc.getFileType());
            } catch (Exception e) {
                mediaType = MediaType.APPLICATION_OCTET_STREAM;
            }

            return ResponseEntity.ok()
                    .contentType(mediaType)
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + doc.getFileName() + "\"")
                    .body(resource);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // 3. GET ALL DOCUMENTS FOR A SPECIFIC GRIEVANCE
    @GetMapping("/grievance/{grievanceId}")
    public ResponseEntity<List<GrievanceDocument>> getDocumentsByGrievance(@PathVariable Long grievanceId) {
        return ResponseEntity.ok(documentRepository.findByGrievanceGrievanceId(grievanceId));
    }
}