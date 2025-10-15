package com.omni.Loan_Account_Details.exception;

import com.omni.Loan_Account_Details.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Handle No Data Found (Custom Exception)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleResourceNotFound(ResourceNotFoundException ex) {
        ApiResponse<?> response = ApiResponse.builder()
                .status(ApiResponse.Status.builder()
                        .code("000404")
                        .description("No Data Found")
                        .build())
                .data(null)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // Handle Any Other Error (Generic)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleGeneralException(Exception ex) {
        ApiResponse<?> response = ApiResponse.builder()
                .status(ApiResponse.Status.builder()
                        .code("000500")
                        .description("Internal server error")
                        .build())
                .data(null)
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
