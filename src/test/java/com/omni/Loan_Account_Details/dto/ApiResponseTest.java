package com.omni.Loan_Account_Details.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApiResponseTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        ApiResponse<String> response = new ApiResponse<>();
        ApiResponse.Status status = new ApiResponse.Status();

        status.setCode("200");
        status.setDescription("Success");

        response.setStatus(status);
        response.setData("Test Data");

        assertEquals("200", response.getStatus().getCode());
        assertEquals("Success", response.getStatus().getDescription());
        assertEquals("Test Data", response.getData());
    }

    @Test
    void testAllArgsConstructor() {
        ApiResponse.Status status = new ApiResponse.Status("404", "Not Found");
        ApiResponse<String> response = new ApiResponse<>(status, "Error Data");

        assertEquals("404", response.getStatus().getCode());
        assertEquals("Not Found", response.getStatus().getDescription());
        assertEquals("Error Data", response.getData());
    }

    @Test
    void testBuilder() {
        ApiResponse.Status status = ApiResponse.Status.builder()
                .code("500")
                .description("Server Error")
                .build();

        ApiResponse<String> response = ApiResponse.<String>builder()
                .status(status)
                .data("Internal Error")
                .build();

        assertEquals("500", response.getStatus().getCode());
        assertEquals("Server Error", response.getStatus().getDescription());
        assertEquals("Internal Error", response.getData());
    }

    @Test
    void testEqualsAndHashCodeForApiResponse() {
        ApiResponse.Status status1 = new ApiResponse.Status("200", "OK");
        ApiResponse.Status status2 = new ApiResponse.Status("200", "OK");
        ApiResponse.Status status3 = new ApiResponse.Status("400", "Bad Request");

        ApiResponse<String> res1 = new ApiResponse<>(status1, "Data1");
        ApiResponse<String> res2 = new ApiResponse<>(status2, "Data1");
        ApiResponse<String> res3 = new ApiResponse<>(status3, "Data2");

        assertEquals(res1, res2);
        assertNotEquals(res1, res3);
        assertEquals(res1.hashCode(), res2.hashCode());
        assertNotEquals(res1.hashCode(), res3.hashCode());
    }

    @Test
    void testEqualsAndHashCodeForStatus() {
        ApiResponse.Status s1 = new ApiResponse.Status("100", "Continue");
        ApiResponse.Status s2 = new ApiResponse.Status("100", "Continue");
        ApiResponse.Status s3 = new ApiResponse.Status("300", "Redirect");

        assertEquals(s1, s2);
        assertNotEquals(s1, s3);
        assertEquals(s1.hashCode(), s2.hashCode());
        assertNotEquals(s1.hashCode(), s3.hashCode());
    }

    @Test
    void testToString() {
        ApiResponse.Status status = new ApiResponse.Status("201", "Created");
        ApiResponse<String> response = new ApiResponse<>(status, "Data Created");

        String result = response.toString();
        assertTrue(result.contains("201"));
        assertTrue(result.contains("Data Created"));

        String statusStr = status.toString();
        assertTrue(statusStr.contains("201"));
        assertTrue(statusStr.contains("Created"));
    }
}
