package com.omni.Loan_Account_Details.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ResourceNotFoundExceptionTest {

    @Test
    void testConstructorAndMessage() {
        String errorMessage = "Resource not found with ID 101";
        ResourceNotFoundException exception = new ResourceNotFoundException(errorMessage);

        assertEquals(errorMessage, exception.getMessage());
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void testThrowsException() {
        String message = "Entity missing";
        ResourceNotFoundException thrown = assertThrows(
                ResourceNotFoundException.class,
                () -> { throw new ResourceNotFoundException(message); }
        );

        assertEquals("Entity missing", thrown.getMessage());
    }
}
