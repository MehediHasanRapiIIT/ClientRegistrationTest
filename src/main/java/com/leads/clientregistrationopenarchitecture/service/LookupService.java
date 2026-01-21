package com.leads.clientregistrationopenarchitecture.service;

import com.leads.clientregistrationopenarchitecture.dto.response.LookupResponse;
import com.leads.clientregistrationopenarchitecture.repository.LookupRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LookupService {

    private final LookupRepository lookupRepository;

    public LookupService(LookupRepository lookupRepository) {
        this.lookupRepository = lookupRepository;
    }


    public List<LookupResponse> getCountries() {
        return lookupRepository.getCountries();
    }


    public List<LookupResponse> getDivisions(Long countryId) {
        if (countryId == null || countryId <= 0) {
            throw new IllegalArgumentException("Country ID must be a positive number");
        }
        return lookupRepository.getDivisions(countryId);
    }


    public List<LookupResponse> getDistricts(Long divisionId) {
        if (divisionId == null || divisionId <= 0) {
            throw new IllegalArgumentException("Division ID must be a positive number");
        }
        return lookupRepository.getDistricts(divisionId);
    }

    public List<LookupResponse> getThanas(Long districtId) {
        if (districtId == null || districtId <= 0) {
            throw new IllegalArgumentException("District ID must be a positive number");
        }
        return lookupRepository.getThanas(districtId);
    }


    public List<LookupResponse> getAddressTypes() {
        return lookupRepository.getAddressTypes();
    }
}