package com.omni.Loan_Account_Details.service;

import com.omni.Loan_Account_Details.dto.*;
import com.omni.Loan_Account_Details.entity.AccountDetail;
import com.omni.Loan_Account_Details.exception.ResourceNotFoundException;
import com.omni.Loan_Account_Details.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    public ApiResponse<AccountDetailReplyDTO> buildAccountResponse(String accountNumber) {

        // ✅ Find account or throw exception
        AccountDetail detail = accountRepository.findByAcctNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + accountNumber));

        // ✅ Ensure requestTime is always in correct 17-character format
        String formattedRequestTime;
        if (detail.getRequestTime() != null && detail.getRequestTime().matches("\\d{17}")) {
            formattedRequestTime = detail.getRequestTime();
        } else {
            formattedRequestTime = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
        }

        // ✅ Build LoanAccountInfoDTO
        LoanAccountInfoDTO acctInfo = LoanAccountInfoDTO.builder()
                .relationshipUserName(detail.getRelationshipUserName())
                .acctNumber(detail.getAcctNumber())
                .acctType(detail.getAcctType())
                .acctSubType(detail.getAcctSubType())
                .tenor(detail.getTenor())
                .classCode(detail.getClassCode())
                .classDesc(detail.getClassDesc())
                .loanAmount(detail.getLoanAmount() != null
                        ? detail.getLoanAmount().setScale(6, RoundingMode.HALF_UP).toPlainString()
                        : "0.000000")
                .installmentAmount(detail.getInstallmentAmount() != null
                        ? detail.getInstallmentAmount().setScale(6, RoundingMode.HALF_UP).toPlainString()
                        : "0.000000")
                .installmentNo(detail.getInstallmentNo() != null
                        ? String.valueOf(detail.getInstallmentNo())
                        : "0")
                .installmentsPaid(detail.getInstallmentsPaid() != null
                        ? String.valueOf(detail.getInstallmentsPaid())
                        : "0")
                .installmentsRemain(detail.getInstallmentsRemain() != null
                        ? String.valueOf(detail.getInstallmentsRemain())
                        : "0")
                .loanStartDate(detail.getLoanStartDate() != null
                        ? detail.getLoanStartDate().toString()
                        : null)
                .disbursementAccount(detail.getDisbursementAccount())
                .delinquentAmount(detail.getDelinquentAmount() != null
                        ? detail.getDelinquentAmount().setScale(6, RoundingMode.HALF_UP).toPlainString()
                        : "0.000000")
                .build();

        // ✅ Build AccountDetailReplyDTO (final output)
        AccountDetailReplyDTO reply = AccountDetailReplyDTO.builder()
                .referenceNum(detail.getReferenceNum())
                .acctNumber(detail.getAcctNumber())
                .requestTime(formattedRequestTime)
                .lnAcctInfo(acctInfo)
                .build();

        // ✅ Wrap in standardized API response
        return ApiResponse.<AccountDetailReplyDTO>builder()
                .status(ApiResponse.Status.builder()
                        .code("000000")
                        .description("SUCCESS")
                        .build())
                .data(reply)
                .build();
    }
}
