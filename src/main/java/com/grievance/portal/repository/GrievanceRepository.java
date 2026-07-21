package com.grievance.portal.repository;

import com.grievance.portal.entity.Grievance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GrievanceRepository extends JpaRepository<Grievance, Long> {
    Optional<Grievance> findByGrievanceIdAndIsDeletedFalse(Long id);
    Optional<Grievance> findByGrievanceRefNo(String grievanceRefNo);
    long countByGrievanceRefNoStartingWith(String prefix);
 // Checks if a generated reference number already exists to avoid duplicates
    boolean existsByGrievanceRefNo(String grievanceRefNo);
}