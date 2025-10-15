package com.omni.Loan_Account_Details.controller;

import com.omni.Loan_Account_Details.dto.AccountDetailReplyDTO;
import com.omni.Loan_Account_Details.dto.ApiResponse;
import com.omni.Loan_Account_Details.dto.LoanAccountInfoDTO;
import com.omni.Loan_Account_Details.service.AccountService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AccountService accountService;

    @Test
    void testGetAccountDetails_Success() throws Exception {
        // Prepare fake DTOs
        LoanAccountInfoDTO infoDTO = LoanAccountInfoDTO.builder()
                .acctNumber("ACC123")
                .loanAmount("100000.000000")
                .build();

        AccountDetailReplyDTO replyDTO = AccountDetailReplyDTO.builder()
                .referenceNum("REF123")
                .acctNumber("ACC123")
                .requestTime("20241010120000000")
                .lnAcctInfo(infoDTO)
                .build();

        ApiResponse<AccountDetailReplyDTO> apiResponse = ApiResponse.<AccountDetailReplyDTO>builder()
                .status(ApiResponse.Status.builder()
                        .code("000000")
                        .description("SUCCESS")
                        .build())
                .data(replyDTO)
                .build();

        // Mock the service layer
        Mockito.when(accountService.buildAccountResponse(anyString()))
                .thenReturn(apiResponse);

        // Perform GET request and verify results
        mockMvc.perform(get("/api/accounts/ACC123")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status.code").value("000000"))
                .andExpect(jsonPath("$.status.description").value("SUCCESS"))
                .andExpect(jsonPath("$.data.acctNumber").value("ACC123"))
                .andExpect(jsonPath("$.data.referenceNum").value("REF123"))
                .andExpect(jsonPath("$.data.lnAcctInfo.loanAmount").value("100000.000000"));

        Mockito.verify(accountService, Mockito.times(1))
                .buildAccountResponse("ACC123");
    }
}
