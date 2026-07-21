package com.grievance.portal.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DataGovResponse {
    
    private List<VillageRecord> records;

    public List<VillageRecord> getRecords() { 
        return records; 
    }
    
    public void setRecords(List<VillageRecord> records) { 
        this.records = records; 
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class VillageRecord {
        private String stateNameEnglish;
        private String districtNameEnglish;
        private String villageNameEnglish;

        public String getStateNameEnglish() { 
            return stateNameEnglish; 
        }
        public void setStateNameEnglish(String stateNameEnglish) { 
            this.stateNameEnglish = stateNameEnglish; 
        }
        
        public String getDistrictNameEnglish() { 
            return districtNameEnglish; 
        }
        public void setDistrictNameEnglish(String districtNameEnglish) { 
            this.districtNameEnglish = districtNameEnglish; 
        }
        
        public String getVillageNameEnglish() { 
            return villageNameEnglish; 
        }
        public void setVillageNameEnglish(String villageNameEnglish) { 
            this.villageNameEnglish = villageNameEnglish; 
        }
    }
}