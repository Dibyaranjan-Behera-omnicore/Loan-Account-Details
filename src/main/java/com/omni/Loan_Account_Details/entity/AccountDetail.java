package com.omni.Loan_Account_Details.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "account_detail")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reference_num", nullable = false, length = 24)
    private String referenceNum;

    @Column(name = "account_number", nullable = false, unique = true, length = 35)
    private String acctNumber;

    @Column(name = "acct_type", length = 10)
    private String acctType;

    @Column(name = "acct_sub_type", length = 10)
    private String acctSubType;

    @Column(name = "tenor", length = 50)
    private String tenor;

    @Column(name = "relationship_user_name", length = 50)
    private String relationshipUserName;

    @Column(name = "class_code", length = 10)
    private String classCode;

    @Column(name = "class_desc", length = 100)
    private String classDesc;

    @Column(name = "loan_amount")
    private BigDecimal loanAmount;

    @Column(name = "installment_amount")
    private BigDecimal installmentAmount;

    @Column(name = "installment_no")
    private Integer installmentNo;

    @Column(name = "installments_paid")
    private Integer installmentsPaid;

    @Column(name = "installments_remain")
    private Integer installmentsRemain;

    @Column(name = "loan_start_date")
    private LocalDate loanStartDate;

    @Column(name = "disbursement_account", length = 35)
    private String disbursementAccount;

    @Column(name = "delinquent_amount")
    private BigDecimal delinquentAmount;

    // ✅ Must always be present, exactly 17 characters
    @Column(name = "request_time", nullable = false, length = 17)
    private String requestTime;
}
