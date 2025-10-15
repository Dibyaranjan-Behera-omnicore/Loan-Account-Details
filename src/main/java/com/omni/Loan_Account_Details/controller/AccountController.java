package com.omni.Loan_Account_Details.controller;

import com.omni.Loan_Account_Details.dto.AccountDetailReplyDTO;
import com.omni.Loan_Account_Details.dto.ApiResponse;
import com.omni.Loan_Account_Details.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping("/{accountNumber}")
    public ApiResponse<AccountDetailReplyDTO> getAccountDetails(@PathVariable String accountNumber) {
        return accountService.buildAccountResponse(accountNumber);
    }
}
