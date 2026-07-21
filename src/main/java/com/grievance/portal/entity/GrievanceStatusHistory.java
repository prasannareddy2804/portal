package com.grievance.portal.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "grievance_status_history")
public class GrievanceStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "history_id")
    private Long historyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "grievance_id", nullable = false)
    private Grievance grievance;

    @Enumerated(EnumType.STRING)
    @Column(name = "from_status")
    private GrievanceStatus fromStatus; // Changed from Status to GrievanceStatus

    @Enumerated(EnumType.STRING)
    @Column(name = "to_status")
    private GrievanceStatus toStatus;   // Changed from Status to GrievanceStatus

    @Column(name = "changed_by")
    private Long changedBy;

    @Enumerated(EnumType.STRING)
    @Column(name = "changed_by_role")
    private Role changedByRole;

    @Column(name = "remarks", length = 500)
    private String remarks;

    @Column(name = "changed_at")
    private LocalDateTime changedAt;

    public GrievanceStatusHistory() {
    }

    @PrePersist
    protected void onPersist() {
        this.changedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getHistoryId() {
        return historyId;
    }

    public void setHistoryId(Long historyId) {
        this.historyId = historyId;
    }

    public Grievance getGrievance() {
        return grievance;
    }

    public void setGrievance(Grievance grievance) {
        this.grievance = grievance;
    }

    public GrievanceStatus getFromStatus() {
        return fromStatus;
    }

    public void setFromStatus(GrievanceStatus fromStatus) {
        this.fromStatus = fromStatus;
    }

    public GrievanceStatus getToStatus() {
        return toStatus;
    }

    public void setToStatus(GrievanceStatus toStatus) {
        this.toStatus = toStatus;
    }

    public Long getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(Long changedBy) {
        this.changedBy = changedBy;
    }

    public Role getChangedByRole() {
        return changedByRole;
    }

    public void setChangedByRole(Role changedByRole) {
        this.changedByRole = changedByRole;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(LocalDateTime changedAt) {
        this.changedAt = changedAt;
    }
}