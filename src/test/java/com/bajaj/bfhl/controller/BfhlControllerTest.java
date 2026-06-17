package com.bajaj.bfhl.controller;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import com.bajaj.bfhl.dto.SummaryDto;
import com.bajaj.bfhl.service.DataProcessingService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BfhlController.class)
class BfhlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DataProcessingService dataProcessingService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("POST /bfhl - should return 200 with valid input")
    void testProcessDataSuccess() throws Exception {
        BfhlResponse mockResponse = new BfhlResponse();
        mockResponse.setIsSuccess(true);
        mockResponse.setRequestId("req-123");
        mockResponse.setOddNumbers(List.of("5"));
        mockResponse.setEvenNumbers(List.of("10"));
        mockResponse.setAlphabets(List.of("A"));
        mockResponse.setSpecialCharacters(List.of("$"));
        mockResponse.setSum(15.0);
        mockResponse.setAlphabetCount(1);
        mockResponse.setNumberCount(2);
        mockResponse.setSpecialCharacterCount(1);
        mockResponse.setContainsDuplicates(false);
        mockResponse.setUniqueElementCount(4);
        mockResponse.setSortedNumbers(List.of("5", "10"));
        mockResponse.setVowelCount(1);
        mockResponse.setAlphabetFrequency(Map.of("A", 1));
        mockResponse.setProcessingTimeMs(5);
        SummaryDto summary = new SummaryDto();
        summary.setTotalElementsReceived(4);
        summary.setValidElementsProcessed(4);
        summary.setInvalidElementsIgnored(0);
        mockResponse.setSummary(summary);

        when(dataProcessingService.processData(any(BfhlRequest.class), anyString()))
                .thenReturn(mockResponse);

        BfhlRequest request = new BfhlRequest(Arrays.asList("10", "A", "$", "5"));

        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Request-Id", "req-123")
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true))
                .andExpect(jsonPath("$.request_id").value("req-123"));
    }

    @Test
    @DisplayName("POST /bfhl - should return 400 when data is null")
    void testValidationError() throws Exception {
        String invalidJson = "{}"; // data field is missing

        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.is_success").value(false));
    }

    @Test
    @DisplayName("POST /bfhl - should generate request ID when header is missing")
    void testMissingRequestIdHeader() throws Exception {
        BfhlResponse mockResponse = new BfhlResponse();
        mockResponse.setIsSuccess(true);
        mockResponse.setRequestId("generated-id");
        mockResponse.setOddNumbers(List.of());
        mockResponse.setEvenNumbers(List.of());
        mockResponse.setAlphabets(List.of());
        mockResponse.setSpecialCharacters(List.of());
        mockResponse.setSortedNumbers(List.of());
        mockResponse.setAlphabetFrequency(Map.of());
        SummaryDto summary = new SummaryDto();
        mockResponse.setSummary(summary);

        when(dataProcessingService.processData(any(BfhlRequest.class), anyString()))
                .thenReturn(mockResponse);

        BfhlRequest request = new BfhlRequest(List.of("A"));

        mockMvc.perform(post("/bfhl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.is_success").value(true));
    }
}
