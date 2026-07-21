package com.grievance.portal.repository;

import com.grievance.portal.entity.GrievanceDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GrievanceDocumentRepository extends JpaRepository<GrievanceDocument, Long> {
    List<GrievanceDocument> findByGrievanceGrievanceId(Long grievanceId);
}