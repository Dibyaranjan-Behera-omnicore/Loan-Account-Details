package com.omni.Loan_Account_Details.service;

import com.omni.Loan_Account_Details.dto.AccountDetailReplyDTO;
import com.omni.Loan_Account_Details.dto.ApiResponse;

public interface AccountService {
    ApiResponse<AccountDetailReplyDTO> buildAccountResponse(String accountNumber);
}
