package com.omni.Loan_Account_Details.exception;

import com.omni.Loan_Account_Details.dto.ApiResponse;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void testHandleResourceNotFound() {
        // Arrange
        ResourceNotFoundException ex = new ResourceNotFoundException("Data not found");

        // Act
        ResponseEntity<ApiResponse<?>> response = handler.handleResourceNotFound(ex);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getStatus());
        assertEquals("000404", response.getBody().getStatus().getCode());
        assertEquals("No Data Found", response.getBody().getStatus().getDescription());
        assertNull(response.getBody().getData());
    }

    @Test
    void testHandleGeneralException() {
        // Arrange
        Exception ex = new Exception("Something went wrong");

        // Act
        ResponseEntity<ApiResponse<?>> response = handler.handleGeneralException(ex);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getStatus());
        assertEquals("000500", response.getBody().getStatus().getCode());
        assertEquals("Internal server error", response.getBody().getStatus().getDescription());
        assertNull(response.getBody().getData());
    }
}
