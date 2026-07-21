package com.grievance.portal.controller;

import com.grievance.portal.dto.GrievanceCreateRequest;
import com.grievance.portal.dto.GrievanceUpdateRequest;
import com.grievance.portal.entity.Grievance;
import com.grievance.portal.service.GrievanceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/complaints")
public class GrievanceController {

    private final GrievanceService grievanceService;

    public GrievanceController(GrievanceService grievanceService) {
        this.grievanceService = grievanceService;
    }

    // 1. CREATE COMPLAINT (Supports optional uploaded attachments)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Grievance> createComplaint(
            @RequestPart("data") GrievanceCreateRequest request,
            @RequestPart(value = "files", required = false) MultipartFile[] files) {

        Grievance standardGrievance = grievanceService.createComplaint(request, files);
        return new ResponseEntity<>(standardGrievance, HttpStatus.CREATED);
    }

    // 2. UPDATE COMPLAINT STATUS / ASSIGN OFFICER
    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateComplaint(
            @PathVariable("id") Long id,
            @RequestBody GrievanceUpdateRequest request) {
        Grievance modifiedGrievance = grievanceService.updateComplaint(id, request);
        return ResponseEntity.ok(modifiedGrievance);
    }
    
    // 3. SOFT DELETE COMPLAINT
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteComplaint(
            @PathVariable("id") Long id,
            @RequestParam("requestedById") Long requestedById,
            @RequestParam("requestedByRole") String requestedByRole) {
        try {
            grievanceService.deleteComplaint(id, requestedById, requestedByRole);
            return ResponseEntity.ok("Complaint deleted successfully.");
        } catch (IllegalArgumentException e) {
            // Return 403 Forbidden for unauthorized users or departments trying to delete
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
        } catch (IllegalStateException e) {
            // Return 400 Bad Request if the status isn't PENDING when a User deletes
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (RuntimeException e) {
            // Return 404 Not Found if complaint ID is missing/invalid
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}