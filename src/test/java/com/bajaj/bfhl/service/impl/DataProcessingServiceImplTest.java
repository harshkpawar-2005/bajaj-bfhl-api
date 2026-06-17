package com.bajaj.bfhl.service.impl;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DataProcessingServiceImplTest {

    private DataProcessingServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new DataProcessingServiceImpl();
    }

    @Test
    @DisplayName("Should process normal mixed input correctly")
    void testNormalInput() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("10", "A", "$", "5"));
        BfhlResponse response = service.processData(request, "test-001");

        assertTrue(response.isIsSuccess());
        assertEquals("test-001", response.getRequestId());
        assertEquals(List.of("5"), response.getOddNumbers());
        assertEquals(List.of("10"), response.getEvenNumbers());
        assertEquals(List.of("A"), response.getAlphabets());
        assertEquals(List.of("$"), response.getSpecialCharacters());
        assertEquals(15.0, response.getSum());
        assertEquals("10", response.getLargestNumber());
        assertEquals("5", response.getSmallestNumber());
    }

    @Test
    @DisplayName("Should detect and handle duplicates")
    void testDuplicates() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("A", "A", "B", "10", "10"));
        BfhlResponse response = service.processData(request, "test-002");

        assertTrue(response.isContainsDuplicates());
        assertEquals(3, response.getUniqueElementCount()); // A, B, 10
    }

    @Test
    @DisplayName("Should ignore null and empty values")
    void testNullAndEmptyValues() {
        BfhlRequest request = new BfhlRequest(Arrays.asList(null, "", "   ", "A", "10"));
        BfhlResponse response = service.processData(request, "test-003");

        assertTrue(response.isIsSuccess());
        assertEquals(3, response.getSummary().getInvalidElementsIgnored());
        assertEquals(2, response.getSummary().getValidElementsProcessed());
    }

    @Test
    @DisplayName("Should extract parts from alphanumeric values")
    void testAlphanumericValues() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("A1B2", "Test123"));
        BfhlResponse response = service.processData(request, "test-004");

        assertTrue(response.isIsSuccess());
        // A1B2 -> alphabets: A, B; numbers: 1, 2
        // Test123 -> alphabets: TEST; numbers: 123
        assertTrue(response.getAlphabets().containsAll(List.of("A", "B", "TEST")));
        // Numbers: 1, 2, 123 -> odd: 1, 123; even: 2
        assertTrue(response.getOddNumbers().contains("1"));
        assertTrue(response.getOddNumbers().contains("123"));
        assertTrue(response.getEvenNumbers().contains("2"));
        assertEquals(126.0, response.getSum()); // 1+2+123
    }

    @Test
    @DisplayName("Should handle negative numbers correctly")
    void testNegativeNumbers() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("-10", "-3", "5"));
        BfhlResponse response = service.processData(request, "test-005");

        assertTrue(response.getEvenNumbers().contains("-10"));
        assertTrue(response.getOddNumbers().contains("-3"));
        assertTrue(response.getOddNumbers().contains("5"));
        assertEquals(-8.0, response.getSum());
        assertEquals("5", response.getLargestNumber());
        assertEquals("-10", response.getSmallestNumber());
    }

    @Test
    @DisplayName("Should handle decimal numbers correctly")
    void testDecimalNumbers() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("25.5", "-100.75", "10"));
        BfhlResponse response = service.processData(request, "test-006");

        // Decimals should NOT be classified as odd/even
        assertEquals(List.of("10"), response.getEvenNumbers());
        assertTrue(response.getOddNumbers().isEmpty());
        // Sum should include all numbers
        assertEquals(-65.25, response.getSum(), 0.001);
        // All numbers should appear in sorted list
        assertEquals(3, response.getSortedNumbers().size());
    }

    @Test
    @DisplayName("Should count vowels correctly")
    void testVowelCount() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("APPLE", "EGG", "xyz"));
        BfhlResponse response = service.processData(request, "test-007");

        // APPLE: A, E = 2 vowels; EGG: E = 1 vowel; XYZ: 0 vowels
        assertEquals(3, response.getVowelCount());
    }

    @Test
    @DisplayName("Should compute alphabet frequency correctly")
    void testAlphabetFrequency() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("AAB", "A1B2"));
        BfhlResponse response = service.processData(request, "test-008");

        // AAB: A=2, B=1; A1B2: A=1, B=1
        // Total: A=3, B=2
        assertEquals(3, response.getAlphabetFrequency().get("A"));
        assertEquals(2, response.getAlphabetFrequency().get("B"));
    }

    @Test
    @DisplayName("Should handle empty data list")
    void testEmptyDataList() {
        BfhlRequest request = new BfhlRequest(List.of());
        BfhlResponse response = service.processData(request, "test-009");

        assertTrue(response.isIsSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertNull(response.getLargestNumber());
        assertNull(response.getSmallestNumber());
        assertEquals(0, response.getSum());
    }

    @Test
    @DisplayName("Should track longest and shortest alphabetic values")
    void testLongestShortestAlphabetic() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("A", "Hello", "XY"));
        BfhlResponse response = service.processData(request, "test-010");

        assertEquals("HELLO", response.getLongestAlphabeticValue());
        assertEquals("A", response.getShortestAlphabeticValue());
    }
}
