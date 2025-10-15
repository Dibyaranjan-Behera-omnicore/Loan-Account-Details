package com.omni.Loan_Account_Details.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoanAccountInfoDTOTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        LoanAccountInfoDTO dto = new LoanAccountInfoDTO();

        dto.setRelationshipUserName("JohnDoe");
        dto.setAcctNumber("ACC123456");
        dto.setAcctType("LOAN");
        dto.setAcctSubType("HOME");
        dto.setTenor("60 months");
        dto.setClassCode("CL01");
        dto.setClassDesc("Home Loan");
        dto.setLoanAmount("500000");
        dto.setInstallmentAmount("10000");
        dto.setInstallmentNo("60");
        dto.setInstallmentsPaid("10");
        dto.setInstallmentsRemain("50");
        dto.setLoanStartDate("2024-01-10");
        dto.setDisbursementAccount("DISB123456");
        dto.setDelinquentAmount("2000");

        assertEquals("JohnDoe", dto.getRelationshipUserName());
        assertEquals("ACC123456", dto.getAcctNumber());
        assertEquals("LOAN", dto.getAcctType());
        assertEquals("HOME", dto.getAcctSubType());
        assertEquals("60 months", dto.getTenor());
        assertEquals("CL01", dto.getClassCode());
        assertEquals("Home Loan", dto.getClassDesc());
        assertEquals("500000", dto.getLoanAmount());
        assertEquals("10000", dto.getInstallmentAmount());
        assertEquals("60", dto.getInstallmentNo());
        assertEquals("10", dto.getInstallmentsPaid());
        assertEquals("50", dto.getInstallmentsRemain());
        assertEquals("2024-01-10", dto.getLoanStartDate());
        assertEquals("DISB123456", dto.getDisbursementAccount());
        assertEquals("2000", dto.getDelinquentAmount());
    }

    @Test
    void testAllArgsConstructor() {
        LoanAccountInfoDTO dto = new LoanAccountInfoDTO(
                "JaneDoe",
                "ACC987654",
                "DEP",
                "SAV",
                "12 months",
                "CL02",
                "Savings Account",
                "100000",
                "5000",
                "12",
                "6",
                "6",
                "2023-06-15",
                "DISB987654",
                "0"
        );

        assertEquals("JaneDoe", dto.getRelationshipUserName());
        assertEquals("Savings Account", dto.getClassDesc());
        assertEquals("0", dto.getDelinquentAmount());
    }

    @Test
    void testBuilder() {
        LoanAccountInfoDTO dto = LoanAccountInfoDTO.builder()
                .relationshipUserName("Alice")
                .acctNumber("ACC333")
                .acctType("CARD")
                .acctSubType("CREDIT")
                .tenor("24 months")
                .classCode("CL03")
                .classDesc("Credit Card")
                .loanAmount("20000")
                .installmentAmount("1000")
                .installmentNo("24")
                .installmentsPaid("5")
                .installmentsRemain("19")
                .loanStartDate("2023-01-01")
                .disbursementAccount("DISB333")
                .delinquentAmount("500")
                .build();

        assertEquals("Alice", dto.getRelationshipUserName());
        assertEquals("Credit Card", dto.getClassDesc());
        assertEquals("500", dto.getDelinquentAmount());
    }

    @Test
    void testEqualsAndHashCode() {
        LoanAccountInfoDTO dto1 = LoanAccountInfoDTO.builder()
                .acctNumber("ACC1")
                .relationshipUserName("John")
                .build();

        LoanAccountInfoDTO dto2 = LoanAccountInfoDTO.builder()
                .acctNumber("ACC1")
                .relationshipUserName("John")
                .build();

        LoanAccountInfoDTO dto3 = LoanAccountInfoDTO.builder()
                .acctNumber("ACC2")
                .relationshipUserName("Jane")
                .build();

        assertEquals(dto1, dto2);
        assertNotEquals(dto1, dto3);
        assertEquals(dto1.hashCode(), dto2.hashCode());
        assertNotEquals(dto1.hashCode(), dto3.hashCode());
    }

    @Test
    void testToString() {
        LoanAccountInfoDTO dto = LoanAccountInfoDTO.builder()
                .acctNumber("ACC10")
                .relationshipUserName("Bob")
                .build();

        String result = dto.toString();
        assertTrue(result.contains("ACC10"));
        assertTrue(result.contains("Bob"));
    }
}
