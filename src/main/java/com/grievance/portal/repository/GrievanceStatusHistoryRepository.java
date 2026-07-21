package com.grievance.portal.repository;

import com.grievance.portal.entity.GrievanceStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrievanceStatusHistoryRepository extends JpaRepository<GrievanceStatusHistory, Long> {
}