package com.grievance.portal.repository;

import com.grievance.portal.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    // Standard JPA methods like findAll() are inherited automatically
}