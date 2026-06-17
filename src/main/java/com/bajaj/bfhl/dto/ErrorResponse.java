package com.bajaj.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

/**
 * Standard error envelope returned by the API when a request fails.
 *
 * <p>{@code is_success} is always {@code false} for error responses.
 * The {@code timestamp} is formatted as ISO-8601 (e.g.
 * {@code 2026-06-17T10:42:00Z}).</p>
 */
public class ErrorResponse {

    @JsonProperty("is_success")
    private boolean isSuccess = false;

    @JsonProperty("error")
    private String error;

    @JsonProperty("request_id")
    private String requestId;

    @JsonProperty("timestamp")
    private String timestamp;

    // ══════════════════════════ Constructors ══════════════════════════

    public ErrorResponse() {
        this.timestamp = Instant.now().toString(); // ISO 8601
    }

    public ErrorResponse(String error, String requestId) {
        this.error     = error;
        this.requestId = requestId;
        this.timestamp = Instant.now().toString();
    }

    public ErrorResponse(boolean isSuccess, String error, String requestId, String timestamp) {
        this.isSuccess = isSuccess;
        this.error     = error;
        this.requestId = requestId;
        this.timestamp = timestamp;
    }

    // ══════════════════════════ Getters & Setters ══════════════════════════

    public boolean isSuccess() {
        return isSuccess;
    }

    public void setSuccess(boolean success) {
        isSuccess = success;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}
