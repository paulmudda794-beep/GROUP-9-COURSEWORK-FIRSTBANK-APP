package com.firstbank.ug;

import java.time.LocalDate;

public class SavingsAccount extends Account {

  public SavingsAccount(String firstName, String lastName, String primaryNin,
      String email, String phoneNumber, LocalDate dob,
      String branch, int accountYear, double openingDeposit) {
    super(firstName, lastName, primaryNin, email, phoneNumber, dob, branch, accountYear, openingDeposit);
  }

  @Override
  public double minimumDeposit() {
    return 50000.0; // Specification rule: 50,000 UGX
  }

  @Override
  public String getAccountTypeName() {
    return "Savings";
  }
}