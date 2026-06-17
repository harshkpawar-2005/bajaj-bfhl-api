package com.bajaj.bfhl.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * Inbound request DTO for the BFHL endpoint.
 *
 * <p>Carries a list of mixed-type string values (numbers, alphabets,
 * special characters) that the service will classify and analyse.</p>
 */
public class BfhlRequest {

    @NotNull(message = "data field must not be null")
    private List<String> data;

    public BfhlRequest() {}

    public BfhlRequest(List<String> data) {
        this.data = data;
    }

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}
