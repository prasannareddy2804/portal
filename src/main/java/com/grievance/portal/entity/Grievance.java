package com.grievance.portal.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "grievances")
public class Grievance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "grievance_id")
    private Long grievanceId;

    @Column(name = "grievance_ref_no", nullable = false, unique = true, length = 30)
    private String grievanceRefNo;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "department_id", nullable = false)
    private Integer departmentId;

    @Column(name = "district_id", nullable = false)
    private Integer districtId;

    @Column(name = "subject", nullable = false, length = 255)
    private String subject;

    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private GrievanceStatus status = GrievanceStatus.PENDING;

    @Column(name = "assigned_officer_id")
    private Long assignedOfficerId;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false)
    private GrievancePriority priority = GrievancePriority.MEDIUM;

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;

    @Column(name = "is_deleted")
    private Boolean isDeleted = false;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "grievance", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GrievanceDocument> documents = new ArrayList<>();

    // Default Constructor
    public Grievance() {
    }

    // Parameterized Constructor
    public Grievance(Long grievanceId, String grievanceRefNo, Long userId, Integer departmentId, 
                     Integer districtId, String subject, String description, GrievanceStatus status, 
                     Long assignedOfficerId, GrievancePriority priority, LocalDateTime resolvedAt, 
                     Boolean isDeleted, LocalDateTime createdAt, LocalDateTime updatedAt, 
                     List<GrievanceDocument> documents) {
        this.grievanceId = grievanceId;
        this.grievanceRefNo = grievanceRefNo;
        this.userId = userId;
        this.departmentId = departmentId;
        this.districtId = districtId;
        this.subject = subject;
        this.description = description;
        this.status = status;
        this.assignedOfficerId = assignedOfficerId;
        this.priority = priority;
        this.resolvedAt = resolvedAt;
        this.isDeleted = isDeleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.documents = documents != null ? documents : new ArrayList<>();
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // Helper method to sync bidirectional relationship
    public void addDocument(GrievanceDocument doc) {
        documents.add(doc);
        doc.setGrievance(this);
    }

    // Getters and Setters
    public Long getGrievanceId() {
        return grievanceId;
    }

    public void setGrievanceId(Long grievanceId) {
        this.grievanceId = grievanceId;
    }

    public String getGrievanceRefNo() {
        return grievanceRefNo;
    }

    public void setGrievanceRefNo(String grievanceRefNo) {
        this.grievanceRefNo = grievanceRefNo;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }

    public Integer getDistrictId() {
        return districtId;
    }

    public void setDistrictId(Integer districtId) {
        this.districtId = districtId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public GrievanceStatus getStatus() {
        return status;
    }

    public void setStatus(GrievanceStatus status) {
        this.status = status;
    }

    public Long getAssignedOfficerId() {
        return assignedOfficerId;
    }

    public void setAssignedOfficerId(Long assignedOfficerId) {
        this.assignedOfficerId = assignedOfficerId;
    }

    public GrievancePriority getPriority() {
        return priority;
    }

    public void setPriority(GrievancePriority priority) {
        this.priority = priority;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }

    public Boolean getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<GrievanceDocument> getDocuments() {
        return documents;
    }

    public void setDocuments(List<GrievanceDocument> documents) {
        this.documents = documents;
    }
}