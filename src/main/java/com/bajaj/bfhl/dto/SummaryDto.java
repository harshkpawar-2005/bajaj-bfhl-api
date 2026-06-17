package com.bajaj.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Lightweight summary embedded inside {@link BfhlResponse}.
 *
 * <p>Captures high-level processing metrics: how many elements were
 * received, how many were successfully processed, and how many were
 * silently ignored (e.g. empty strings or whitespace-only values).</p>
 */
public class SummaryDto {

    @JsonProperty("total_elements_received")
    private int totalElementsReceived;

    @JsonProperty("valid_elements_processed")
    private int validElementsProcessed;

    @JsonProperty("invalid_elements_ignored")
    private int invalidElementsIgnored;

    // ══════════════════════════ Constructors ══════════════════════════

    public SummaryDto() {}

    public SummaryDto(int totalElementsReceived,
                      int validElementsProcessed,
                      int invalidElementsIgnored) {
        this.totalElementsReceived  = totalElementsReceived;
        this.validElementsProcessed = validElementsProcessed;
        this.invalidElementsIgnored = invalidElementsIgnored;
    }

    // ══════════════════════════ Getters & Setters ══════════════════════════

    public int getTotalElementsReceived() {
        return totalElementsReceived;
    }

    public void setTotalElementsReceived(int totalElementsReceived) {
        this.totalElementsReceived = totalElementsReceived;
    }

    public int getValidElementsProcessed() {
        return validElementsProcessed;
    }

    public void setValidElementsProcessed(int validElementsProcessed) {
        this.validElementsProcessed = validElementsProcessed;
    }

    public int getInvalidElementsIgnored() {
        return invalidElementsIgnored;
    }

    public void setInvalidElementsIgnored(int invalidElementsIgnored) {
        this.invalidElementsIgnored = invalidElementsIgnored;
    }
}
