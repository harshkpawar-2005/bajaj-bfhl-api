package com.bajaj.bfhl.service.impl;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import com.bajaj.bfhl.dto.SummaryDto;
import com.bajaj.bfhl.service.DataProcessingService;
import com.bajaj.bfhl.util.DataClassifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class DataProcessingServiceImpl implements DataProcessingService {

    private static final Logger log = LoggerFactory.getLogger(DataProcessingServiceImpl.class);

    // Pre-compiled patterns for O(n) processing
    private static final Pattern LETTER_PATTERN = Pattern.compile("[a-zA-Z]+");
    private static final Pattern NUMBER_PATTERN = Pattern.compile("-?\\d+\\.?\\d*");
    private static final Set<Character> VOWELS = Set.of('A', 'E', 'I', 'O', 'U');

    @Override
    public BfhlResponse processData(BfhlRequest request, String requestId) {
        long startTime = System.currentTimeMillis();
        log.info("Processing started for requestId: {}", requestId);

        List<String> rawData = request.getData();
        int totalElements = rawData.size();

        // Step 1: Filter invalid elements (null, empty, whitespace-only)
        List<String> validElements = new ArrayList<>();
        int invalidCount = 0;
        for (String item : rawData) {
            if (item == null || item.trim().isEmpty()) {
                invalidCount++;
            } else {
                validElements.add(item.trim());
            }
        }

        // Step 2: Detect and remove duplicates using HashSet - O(n)
        Set<String> seen = new HashSet<>();
        boolean containsDuplicates = false;
        List<String> uniqueElements = new ArrayList<>();
        for (String item : validElements) {
            if (!seen.add(item)) {
                containsDuplicates = true;
            } else {
                uniqueElements.add(item);
            }
        }

        // Step 3: Initialize result collections
        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        List<Double> allNumbers = new ArrayList<>();
        Map<String, Integer> alphabetFrequency = new TreeMap<>();
        double sum = 0;
        int vowelCount = 0;
        String longestAlpha = null;
        String shortestAlpha = null;

        // Step 4: Single-pass classification - O(n)
        for (String element : uniqueElements) {
            if (DataClassifier.isNumber(element)) {
                // Pure number
                double value = Double.parseDouble(element);
                sum += value;
                allNumbers.add(value);
                classifyOddEven(value, element, oddNumbers, evenNumbers);

            } else if (DataClassifier.isAlphabetic(element)) {
                // Pure alphabetic
                String upper = element.toUpperCase();
                alphabets.add(upper);
                for (char c : upper.toCharArray()) {
                    String key = String.valueOf(c);
                    alphabetFrequency.merge(key, 1, Integer::sum);
                    if (VOWELS.contains(c)) vowelCount++;
                }
                // Track longest/shortest
                longestAlpha = (longestAlpha == null || upper.length() > longestAlpha.length()) ? upper : longestAlpha;
                shortestAlpha = (shortestAlpha == null || upper.length() < shortestAlpha.length()) ? upper : shortestAlpha;

            } else if (DataClassifier.isSpecialCharacter(element)) {
                // Special characters only
                specialCharacters.add(element);

            } else {
                // Alphanumeric - extract letters and numbers
                // Extract letter groups
                Matcher letterMatcher = LETTER_PATTERN.matcher(element);
                while (letterMatcher.find()) {
                    String letters = letterMatcher.group().toUpperCase();
                    alphabets.add(letters);
                    for (char c : letters.toCharArray()) {
                        String key = String.valueOf(c);
                        alphabetFrequency.merge(key, 1, Integer::sum);
                        if (VOWELS.contains(c)) vowelCount++;
                    }
                    longestAlpha = (longestAlpha == null || letters.length() > longestAlpha.length()) ? letters : longestAlpha;
                    shortestAlpha = (shortestAlpha == null || letters.length() < shortestAlpha.length()) ? letters : shortestAlpha;
                }

                // Extract number groups
                Matcher numberMatcher = NUMBER_PATTERN.matcher(element);
                while (numberMatcher.find()) {
                    String numStr = numberMatcher.group();
                    double value = Double.parseDouble(numStr);
                    sum += value;
                    allNumbers.add(value);
                    classifyOddEven(value, numStr, oddNumbers, evenNumbers);
                }
            }
        }

        // Step 5: Sort numbers ascending
        Collections.sort(allNumbers);
        List<String> sortedNumbers = new ArrayList<>();
        for (Double num : allNumbers) {
            sortedNumbers.add(formatNumber(num));
        }

        // Step 6: Find largest and smallest
        String largestNumber = allNumbers.isEmpty() ? null : formatNumber(Collections.max(allNumbers));
        String smallestNumber = allNumbers.isEmpty() ? null : formatNumber(Collections.min(allNumbers));

        // Step 7: Build response
        BfhlResponse response = new BfhlResponse();
        response.setIsSuccess(true);
        response.setRequestId(requestId);
        response.setOddNumbers(oddNumbers);
        response.setEvenNumbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecialCharacters(specialCharacters);
        response.setSum(sum);
        response.setLargestNumber(largestNumber);
        response.setSmallestNumber(smallestNumber);
        response.setAlphabetCount(alphabets.size());
        response.setNumberCount(allNumbers.size());
        response.setSpecialCharacterCount(specialCharacters.size());
        response.setContainsDuplicates(containsDuplicates);
        response.setUniqueElementCount(uniqueElements.size());
        response.setSortedNumbers(sortedNumbers);
        response.setVowelCount(vowelCount);
        response.setAlphabetFrequency(alphabetFrequency);
        response.setLongestAlphabeticValue(longestAlpha);
        response.setShortestAlphabeticValue(shortestAlpha);

        // Summary
        SummaryDto summary = new SummaryDto();
        summary.setTotalElementsReceived(totalElements);
        summary.setValidElementsProcessed(uniqueElements.size());
        summary.setInvalidElementsIgnored(invalidCount);
        response.setSummary(summary);

        long processingTime = System.currentTimeMillis() - startTime;
        response.setProcessingTimeMs(processingTime);

        log.info("Processing completed for requestId: {} in {}ms", requestId, processingTime);
        return response;
    }

    /**
     * Classifies an integer value as odd or even.
     * Only whole numbers participate - decimals are skipped.
     */
    private void classifyOddEven(double value, String original, List<String> odd, List<String> even) {
        if (value == Math.floor(value) && !Double.isInfinite(value)) {
            long intVal = (long) value;
            if (intVal % 2 == 0) {
                even.add(String.valueOf(intVal));
            } else {
                odd.add(String.valueOf(intVal));
            }
        }
    }

    /**
     * Formats a number: removes trailing .0 for whole numbers.
     */
    private String formatNumber(double value) {
        if (value == Math.floor(value) && !Double.isInfinite(value)) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
