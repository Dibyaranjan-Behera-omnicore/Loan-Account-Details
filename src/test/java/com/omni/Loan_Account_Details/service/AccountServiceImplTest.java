package com.omni.Loan_Account_Details.service;

import com.omni.Loan_Account_Details.dto.*;
import com.omni.Loan_Account_Details.entity.AccountDetail;
import com.omni.Loan_Account_Details.exception.ResourceNotFoundException;
import com.omni.Loan_Account_Details.repository.AccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AccountServiceImplTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountServiceImpl accountService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testBuildAccountResponse_SuccessWithValidRequestTime() {
        AccountDetail detail = AccountDetail.builder()
                .id(1L)
                .referenceNum("REF123")
                .acctNumber("ACC001")
                .acctType("LOAN")
                .acctSubType("HOME")
                .tenor("60 months")
                .relationshipUserName("JohnDoe")
                .classCode("CL01")
                .classDesc("Home Loan")
                .loanAmount(BigDecimal.valueOf(500000))
                .installmentAmount(BigDecimal.valueOf(10000))
                .installmentNo(60)
                .installmentsPaid(10)
                .installmentsRemain(50)
                .loanStartDate(LocalDate.of(2024, 1, 10))
                .disbursementAccount("DISB123")
                .delinquentAmount(BigDecimal.valueOf(2000))
                .requestTime("20241010120000000") // ✅ valid 17-char requestTime
                .build();

        when(accountRepository.findByAcctNumber("ACC001"))
                .thenReturn(Optional.of(detail));

        ApiResponse<AccountDetailReplyDTO> response = accountService.buildAccountResponse("ACC001");

        assertNotNull(response);
        assertEquals("000000", response.getStatus().getCode());
        assertEquals("SUCCESS", response.getStatus().getDescription());
        assertNotNull(response.getData());
        assertEquals("REF123", response.getData().getReferenceNum());
        assertEquals("ACC001", response.getData().getAcctNumber());
        assertEquals("20241010120000000", response.getData().getRequestTime());

        LoanAccountInfoDTO info = response.getData().getLnAcctInfo();
        assertEquals("JohnDoe", info.getRelationshipUserName());
        assertEquals("500000.000000", info.getLoanAmount());
        assertEquals("10000.000000", info.getInstallmentAmount());
        assertEquals("60", info.getInstallmentNo());
        assertEquals("10", info.getInstallmentsPaid());
        assertEquals("50", info.getInstallmentsRemain());
        assertEquals("DISB123", info.getDisbursementAccount());
        assertEquals("2000.000000", info.getDelinquentAmount());

        verify(accountRepository, times(1)).findByAcctNumber("ACC001");
    }

    @Test
    void testBuildAccountResponse_GeneratesNewRequestTimeWhenInvalid() {
        AccountDetail detail = AccountDetail.builder()
                .id(2L)
                .referenceNum("REF999")
                .acctNumber("ACC002")
                .acctType("LOAN")
                .acctSubType("AUTO")
                .loanAmount(BigDecimal.valueOf(12345.678))
                .installmentAmount(BigDecimal.valueOf(987.65))
                .loanStartDate(LocalDate.of(2023, 5, 20))
                .requestTime("INVALID") // ❌ invalid requestTime
                .build();

        when(accountRepository.findByAcctNumber("ACC002"))
                .thenReturn(Optional.of(detail));

        ApiResponse<AccountDetailReplyDTO> response = accountService.buildAccountResponse("ACC002");

        assertNotNull(response);
        assertEquals("000000", response.getStatus().getCode());
        assertEquals("SUCCESS", response.getStatus().getDescription());

        String reqTime = response.getData().getRequestTime();
        assertNotNull(reqTime);
        assertEquals(17, reqTime.length()); // ✅ generated correctly

        LoanAccountInfoDTO info = response.getData().getLnAcctInfo();
        assertEquals("12345.678000", info.getLoanAmount());
        assertEquals("987.650000", info.getInstallmentAmount());
    }

    @Test
    void testBuildAccountResponse_NullFieldsHandledGracefully() {
        AccountDetail detail = AccountDetail.builder()
                .id(3L)
                .referenceNum("REFNULL")
                .acctNumber("ACC003")
                .requestTime(null)
                .build();

        when(accountRepository.findByAcctNumber("ACC003"))
                .thenReturn(Optional.of(detail));

        ApiResponse<AccountDetailReplyDTO> response = accountService.buildAccountResponse("ACC003");

        assertNotNull(response);
        assertEquals("000000", response.getStatus().getCode());
        assertNotNull(response.getData().getRequestTime());
        assertEquals(17, response.getData().getRequestTime().length());

        LoanAccountInfoDTO info = response.getData().getLnAcctInfo();
        assertEquals("0.000000", info.getLoanAmount());
        assertEquals("0", info.getInstallmentNo());
    }

    @Test
    void testBuildAccountResponse_ThrowsResourceNotFoundException() {
        when(accountRepository.findByAcctNumber("MISSING"))
                .thenReturn(Optional.empty());

        ResourceNotFoundException ex = assertThrows(
                ResourceNotFoundException.class,
                () -> accountService.buildAccountResponse("MISSING")
        );

        assertEquals("Account not found: MISSING", ex.getMessage());
        verify(accountRepository, times(1)).findByAcctNumber("MISSING");
    }
}
