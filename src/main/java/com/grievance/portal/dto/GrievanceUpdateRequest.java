package com.grievance.portal.dto;

public class GrievanceUpdateRequest {
    private String status; // PENDING, IN_PROGRESS, RESOLVED, REJECTED
    private Long changedBy;
    private String changedByRole; // USER, OFFICER, ADMIN
    private String remarks;
    private Long assignedOfficerId;

    // Getters and Setters
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Long getChangedBy() { return changedBy; }
    public void setChangedBy(Long changedBy) { this.changedBy = changedBy; }
    public String getChangedByRole() { return changedByRole; }
    public void setChangedByRole(String changedByRole) { this.changedByRole = changedByRole; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    public Long getAssignedOfficerId() { return assignedOfficerId; }
    public void setAssignedOfficerId(Long assignedOfficerId) { this.assignedOfficerId = assignedOfficerId; }
}