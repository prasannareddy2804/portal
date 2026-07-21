package com.grievance.portal.controller;

import com.grievance.portal.service.LocationService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/location")
//@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"}) // Seamless connection to React port
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @GetMapping("/districts")
    public List<String> getDistricts(@RequestParam String state) {
        return locationService.getDistrictsByState(state);
    }

    @GetMapping("/villages")
    public List<String> getVillages(@RequestParam String state, @RequestParam String district) {
        return locationService.getVillagesByDistrict(state, district);
    }
}