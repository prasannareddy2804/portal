package com.grievance.portal.service;

import com.grievance.portal.dto.GrievanceCreateRequest;
import com.grievance.portal.dto.GrievanceUpdateRequest;
import com.grievance.portal.entity.Grievance;
import org.springframework.web.multipart.MultipartFile;

public interface GrievanceService {

    // Updated to accept optional files array
    Grievance createComplaint(GrievanceCreateRequest request, MultipartFile[] files);

    Grievance updateComplaint(Long id, GrievanceUpdateRequest request);

    void deleteComplaint(Long id, Long requestedById, String requestedByRole);
}