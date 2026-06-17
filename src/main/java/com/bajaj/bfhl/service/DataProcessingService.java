package com.bajaj.bfhl.service;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;

public interface DataProcessingService {
    BfhlResponse processData(BfhlRequest request, String requestId);
}
