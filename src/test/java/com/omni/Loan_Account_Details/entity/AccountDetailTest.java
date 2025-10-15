package com.omni.Loan_Account_Details.entity;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AccountDetailTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        AccountDetail account = new AccountDetail();

        account.setId(1L);
        account.setReferenceNum("REF123456789");
        account.setAcctNumber("ACC987654321");
        account.setAcctType("LOAN");
        account.setAcctSubType("HOME");
        account.setTenor("60 months");
        account.setRelationshipUserName("JohnDoe");
        account.setClassCode("CL01");
        account.setClassDesc("Premium Loan");
        account.setLoanAmount(BigDecimal.valueOf(500000));
        account.setInstallmentAmount(BigDecimal.valueOf(10000));
        account.setInstallmentNo(60);
        account.setInstallmentsPaid(10);
        account.setInstallmentsRemain(50);
        account.setLoanStartDate(LocalDate.of(2024, 1, 10));
        account.setDisbursementAccount("DISB123456");
        account.setDelinquentAmount(BigDecimal.valueOf(2000));
        account.setRequestTime("20241010120000000");

        // Verify getters
        assertEquals(1L, account.getId());
        assertEquals("REF123456789", account.getReferenceNum());
        assertEquals("ACC987654321", account.getAcctNumber());
        assertEquals("LOAN", account.getAcctType());
        assertEquals("HOME", account.getAcctSubType());
        assertEquals("60 months", account.getTenor());
        assertEquals("JohnDoe", account.getRelationshipUserName());
        assertEquals("CL01", account.getClassCode());
        assertEquals("Premium Loan", account.getClassDesc());
        assertEquals(BigDecimal.valueOf(500000), account.getLoanAmount());
        assertEquals(BigDecimal.valueOf(10000), account.getInstallmentAmount());
        assertEquals(60, account.getInstallmentNo());
        assertEquals(10, account.getInstallmentsPaid());
        assertEquals(50, account.getInstallmentsRemain());
        assertEquals(LocalDate.of(2024, 1, 10), account.getLoanStartDate());
        assertEquals("DISB123456", account.getDisbursementAccount());
        assertEquals(BigDecimal.valueOf(2000), account.getDelinquentAmount());
        assertEquals("20241010120000000", account.getRequestTime());
    }

    @Test
    void testAllArgsConstructor() {
        AccountDetail account = new AccountDetail(
                2L,
                "REF222222",
                "ACC222222",
                "DEP",
                "SAV",
                "12 months",
                "JaneDoe",
                "CL02",
                "Savings Account",
                BigDecimal.valueOf(100000),
                BigDecimal.valueOf(5000),
                12,
                6,
                6,
                LocalDate.of(2023, 6, 15),
                "DISB222222",
                BigDecimal.valueOf(0),
                "20241015120000000"
        );

        assertEquals("REF222222", account.getReferenceNum());
        assertEquals("JaneDoe", account.getRelationshipUserName());
        assertEquals("20241015120000000", account.getRequestTime());
    }

    @Test
    void testBuilder() {
        AccountDetail account = AccountDetail.builder()
                .id(3L)
                .referenceNum("REF333333")
                .acctNumber("ACC333333")
                .acctType("CARD")
                .acctSubType("CREDIT")
                .tenor("24 months")
                .relationshipUserName("Alice")
                .classCode("CL03")
                .classDesc("Credit Card Account")
                .loanAmount(BigDecimal.valueOf(20000))
                .installmentAmount(BigDecimal.valueOf(1000))
                .installmentNo(24)
                .installmentsPaid(5)
                .installmentsRemain(19)
                .loanStartDate(LocalDate.of(2023, 1, 1))
                .disbursementAccount("DISB333333")
                .delinquentAmount(BigDecimal.valueOf(500))
                .requestTime("20241015121000000")
                .build();

        assertEquals("REF333333", account.getReferenceNum());
        assertEquals("Alice", account.getRelationshipUserName());
        assertEquals("Credit Card Account", account.getClassDesc());
    }

    @Test
    void testEqualsAndHashCode() {
        AccountDetail acc1 = AccountDetail.builder()
                .id(1L)
                .referenceNum("REF1")
                .acctNumber("ACC1")
                .requestTime("20241010120000000")
                .build();

        AccountDetail acc2 = AccountDetail.builder()
                .id(1L)
                .referenceNum("REF1")
                .acctNumber("ACC1")
                .requestTime("20241010120000000")
                .build();

        AccountDetail acc3 = AccountDetail.builder()
                .id(2L)
                .referenceNum("REF2")
                .acctNumber("ACC2")
                .requestTime("20241010120000000")
                .build();

        assertEquals(acc1, acc2);
        assertNotEquals(acc1, acc3);
        assertEquals(acc1.hashCode(), acc2.hashCode());
        assertNotEquals(acc1.hashCode(), acc3.hashCode());
    }

    @Test
    void testToString() {
        AccountDetail account = AccountDetail.builder()
                .id(10L)
                .referenceNum("REF10")
                .acctNumber("ACC10")
                .acctType("LOAN")
                .requestTime("20241010120000000")
                .build();

        String result = account.toString();
        assertTrue(result.contains("REF10"));
        assertTrue(result.contains("ACC10"));
    }
}
