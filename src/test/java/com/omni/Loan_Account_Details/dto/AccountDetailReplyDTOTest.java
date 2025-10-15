package com.omni.Loan_Account_Details.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AccountDetailReplyDTOTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        AccountDetailReplyDTO dto = new AccountDetailReplyDTO();
        LoanAccountInfoDTO loanInfo = new LoanAccountInfoDTO();

        dto.setReferenceNum("REF001");
        dto.setAcctNumber("ACC001");
        dto.setRequestTime("20241010120000000");
        dto.setLnAcctInfo(loanInfo);

        assertEquals("REF001", dto.getReferenceNum());
        assertEquals("ACC001", dto.getAcctNumber());
        assertEquals("20241010120000000", dto.getRequestTime());
        assertEquals(loanInfo, dto.getLnAcctInfo());
    }

    @Test
    void testAllArgsConstructor() {
        LoanAccountInfoDTO loanInfo = new LoanAccountInfoDTO();
        AccountDetailReplyDTO dto = new AccountDetailReplyDTO(
                "REF002",
                "ACC002",
                "20241011120000000",
                loanInfo
        );

        assertEquals("REF002", dto.getReferenceNum());
        assertEquals("ACC002", dto.getAcctNumber());
        assertEquals("20241011120000000", dto.getRequestTime());
        assertEquals(loanInfo, dto.getLnAcctInfo());
    }

    @Test
    void testBuilder() {
        LoanAccountInfoDTO loanInfo = new LoanAccountInfoDTO();
        AccountDetailReplyDTO dto = AccountDetailReplyDTO.builder()
                .referenceNum("REF003")
                .acctNumber("ACC003")
                .requestTime("20241012120000000")
                .lnAcctInfo(loanInfo)
                .build();

        assertEquals("REF003", dto.getReferenceNum());
        assertEquals("ACC003", dto.getAcctNumber());
        assertEquals("20241012120000000", dto.getRequestTime());
        assertEquals(loanInfo, dto.getLnAcctInfo());
    }

    @Test
    void testEqualsAndHashCode() {
        LoanAccountInfoDTO info1 = new LoanAccountInfoDTO();
        LoanAccountInfoDTO info2 = new LoanAccountInfoDTO();

        AccountDetailReplyDTO dto1 = AccountDetailReplyDTO.builder()
                .referenceNum("REF004")
                .acctNumber("ACC004")
                .requestTime("20241013120000000")
                .lnAcctInfo(info1)
                .build();

        AccountDetailReplyDTO dto2 = AccountDetailReplyDTO.builder()
                .referenceNum("REF004")
                .acctNumber("ACC004")
                .requestTime("20241013120000000")
                .lnAcctInfo(info1)
                .build();

        AccountDetailReplyDTO dto3 = AccountDetailReplyDTO.builder()
                .referenceNum("REF005")
                .acctNumber("ACC005")
                .requestTime("20241013120000000")
                .lnAcctInfo(info2)
                .build();

        assertEquals(dto1, dto2);
        assertNotEquals(dto1, dto3);
        assertEquals(dto1.hashCode(), dto2.hashCode());
        assertNotEquals(dto1.hashCode(), dto3.hashCode());
    }

    @Test
    void testToString() {
        AccountDetailReplyDTO dto = AccountDetailReplyDTO.builder()
                .referenceNum("REF006")
                .acctNumber("ACC006")
                .requestTime("20241014120000000")
                .build();

        String result = dto.toString();
        assertTrue(result.contains("REF006"));
        assertTrue(result.contains("ACC006"));
    }
}
