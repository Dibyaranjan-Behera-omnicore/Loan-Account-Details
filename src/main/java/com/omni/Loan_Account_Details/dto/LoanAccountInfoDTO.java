package com.omni.Loan_Account_Details.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanAccountInfoDTO {

    private String relationshipUserName;
    private String acctNumber;
    private String acctType;
    private String acctSubType;
    private String tenor;
    private String classCode;
    private String classDesc;
    private String loanAmount;
    private String installmentAmount;
    private String installmentNo;
    private String installmentsPaid;
    private String installmentsRemain;
    private String loanStartDate;
    private String disbursementAccount;
    private String delinquentAmount;
}
