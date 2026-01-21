package com.leads.clientregistrationopenarchitecture.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Lookup data response for dropdowns")
public class LookupResponse {
    @Schema(description = "Unique identifier of the lookup item", example = "1")
    private Long id;
    @Schema(description = "Name of the lookup item", example = "Bangladesh")
    private String name;

    public LookupResponse() {}

    public LookupResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
