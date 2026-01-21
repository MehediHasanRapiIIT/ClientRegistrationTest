package com.leads.clientregistrationopenarchitecture.controller;

import com.leads.clientregistrationopenarchitecture.dto.response.LookupResponse;
import com.leads.clientregistrationopenarchitecture.service.LookupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lookup")
@CrossOrigin(origins = "*") // Allow all origins for development
@Tag(name = "Lookup", description = "APIs for retrieving dropdown/lookup data")
public class LookupController {

    private final LookupService lookupService;

    public LookupController(LookupService lookupService) {
        this.lookupService = lookupService;
    }

    @Operation(
            summary = "Get all countries",
            description = "Retrieves a list of all countries for dropdown selection"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved countries",
                    content = @Content(schema = @Schema(implementation = LookupResponse.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/countries")
    public ResponseEntity<List<LookupResponse>> getCountries() {
        List<LookupResponse> countries = lookupService.getCountries();
        return ResponseEntity.ok(countries);
    }


    @Operation(
            summary = "Get divisions by country",
            description = "Retrieves divisions for a specific country (cascading dropdown)"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved divisions"),
            @ApiResponse(responseCode = "400", description = "Invalid country ID"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/divisions/{countryId}")
    public ResponseEntity<List<LookupResponse>> getDivisions(@PathVariable Long countryId) {
        List<LookupResponse> divisions = lookupService.getDivisions(countryId);
        return ResponseEntity.ok(divisions);
    }


    @Operation(
            summary = "Get districts by division",
            description = "Retrieves districts for a specific division (cascading dropdown)"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved districts"),
            @ApiResponse(responseCode = "400", description = "Invalid division ID"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/districts/{divisionId}")
    public ResponseEntity<List<LookupResponse>> getDistricts(@PathVariable Long divisionId) {
        List<LookupResponse> districts = lookupService.getDistricts(divisionId);
        return ResponseEntity.ok(districts);
    }


    @Operation(
            summary = "Get thanas by district",
            description = "Retrieves thanas for a specific district (cascading dropdown)"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved thanas"),
            @ApiResponse(responseCode = "400", description = "Invalid district ID"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/thanas/{districtId}")
    public ResponseEntity<List<LookupResponse>> getThanas(@PathVariable Long districtId) {
        List<LookupResponse> thanas = lookupService.getThanas(districtId);
        return ResponseEntity.ok(thanas);
    }


    @Operation(
            summary = "Get address types",
            description = "Retrieves a list of address types for dropdown selection"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved address types"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/address-types")
    public ResponseEntity<List<LookupResponse>> getAddressTypes() {
        List<LookupResponse> addressTypes = lookupService.getAddressTypes();
        return ResponseEntity.ok(addressTypes);
    }
}