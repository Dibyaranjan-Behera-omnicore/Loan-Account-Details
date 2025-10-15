package com.omni.Loan_Account_Details.repository;

import com.omni.Loan_Account_Details.entity.AccountDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<AccountDetail, Long> {
    Optional<AccountDetail> findByAcctNumber(String acctNumber);
}
