package com.firstbank.ug;

import java.time.LocalDate;

public class FixedDepositAccount extends Account {

  public FixedDepositAccount(String firstName, String lastName, String primaryNin,
      String email, String phoneNumber, LocalDate dob,
      String branch, int accountYear, double openingDeposit) {
    super(firstName, lastName, primaryNin, email, phoneNumber, dob, branch, accountYear, openingDeposit);
  }

  @Override
  public double minimumDeposit() {
    return 1000000.0; // Specification rule: 1,000,000 UGX
  }

  @Override
  public String getAccountTypeName() {
    return "Fixed Deposit";
  }
}