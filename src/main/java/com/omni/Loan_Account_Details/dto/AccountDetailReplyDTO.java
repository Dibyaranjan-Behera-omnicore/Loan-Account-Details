package com.omni.Loan_Account_Details.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountDetailReplyDTO {

    private String referenceNum;
    private String acctNumber;
    private String requestTime; // YYYYMMDDHHMMSSsss
    private LoanAccountInfoDTO lnAcctInfo; // match .lnAcctInfo(acctInfo)
}
