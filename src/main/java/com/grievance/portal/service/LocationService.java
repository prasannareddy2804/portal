package com.grievance.portal.service;

import com.grievance.portal.dto.DataGovResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LocationService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${gov.api.url}")
    private String baseUrl;

    @Value("${gov.api.key}")
    private String apiKey;

    private HttpEntity<String> getHttpEntityWithHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        return new HttpEntity<>(headers);
    }

    public List<String> getDistrictsByState(String stateName) {
        // Fixed Builder method usage
        String url = UriComponentsBuilder.fromUriString(baseUrl)
                .queryParam("api-key", apiKey)
                .queryParam("format", "json")
                .queryParam("limit", "1000")
                .queryParam("filters[stateNameEnglish]", stateName)
                .build()
                .toUriString();

        ResponseEntity<DataGovResponse> response = restTemplate.exchange(
                url, HttpMethod.GET, getHttpEntityWithHeaders(), DataGovResponse.class);

        if (response.getBody() != null && response.getBody().getRecords() != null) {
            return response.getBody().getRecords().stream()
                    .map(record -> record.getDistrictNameEnglish())
                    .filter(name -> name != null && !name.trim().isEmpty())
                    .distinct()
                    .sorted()
                    .collect(Collectors.toList());
        }
        return List.of();
    }

    public List<String> getVillagesByDistrict(String stateName, String districtName) {
        // Fixed Builder method usage
        String url = UriComponentsBuilder.fromUriString(baseUrl)
                .queryParam("api-key", apiKey)
                .queryParam("format", "json")
                .queryParam("limit", "1000")
                .queryParam("filters[stateNameEnglish]", stateName)
                .queryParam("filters[districtNameEnglish]", districtName)
                .build()
                .toUriString();

        ResponseEntity<DataGovResponse> response = restTemplate.exchange(
                url, HttpMethod.GET, getHttpEntityWithHeaders(), DataGovResponse.class);

        if (response.getBody() != null && response.getBody().getRecords() != null) {
            return response.getBody().getRecords().stream()
                    .map(record -> record.getVillageNameEnglish())
                    .filter(name -> name != null && !name.trim().isEmpty())
                    .distinct()
                    .sorted()
                    .collect(Collectors.toList());
        }
        return List.of();
    }
}