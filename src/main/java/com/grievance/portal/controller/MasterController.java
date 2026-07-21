package com.grievance.portal.controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.grievance.portal.entity.Department;
import com.grievance.portal.entity.District;
import com.grievance.portal.service.MasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/master")
public class MasterController {

    @Autowired
    private MasterService masterService;

    // GET /api/master/departments
    @GetMapping("/departments")
    public ResponseEntity<List<Department>> getDepartments() {
        List<Department> departments = masterService.getAllDepartments();
        return ResponseEntity.ok(departments);
    }

    // GET /api/master/districts
    @GetMapping("/districts")
    public ResponseEntity<List<District>> getDistricts() {
        List<District> districts = masterService.getAllDistricts();
        return ResponseEntity.ok(districts);
    }
    
// // POST /api/master/departments
//    @PostMapping("/departments")
//    public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
//        Department savedDepartment = masterService.saveDepartment(department);
//        return ResponseEntity.status(201).body(savedDepartment); // 201 Created
//    }

//    // POST /api/master/districts
//    @PostMapping("/districts")
//    public ResponseEntity<District> addDistrict(@RequestBody District district) {
//        District savedDistrict = masterService.saveDistrict(district);
//        return ResponseEntity.status(201).body(savedDistrict); // 201 Created
//    }
}