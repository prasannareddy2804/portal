package com.grievance.portal.service;

import com.grievance.portal.entity.Department;
import com.grievance.portal.entity.District;
import com.grievance.portal.repository.DepartmentRepository;
import com.grievance.portal.repository.DistrictRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MasterService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private DistrictRepository districtRepository;

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public List<District> getAllDistricts() {
        return districtRepository.findAll();
    }
    
 // Add a new department
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    // Add a new district
    public District saveDistrict(District district) {
        return districtRepository.save(district);
    }
}