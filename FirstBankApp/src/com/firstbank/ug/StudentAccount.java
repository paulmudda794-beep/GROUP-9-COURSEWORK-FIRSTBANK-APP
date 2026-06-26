package com.firstbank.ug;

import java.time.LocalDate;

public class StudentAccount extends Account {

  public StudentAccount(String firstName, String lastName, String primaryNin,
      String email, String phoneNumber, LocalDate dob,
      String branch, int accountYear, double openingDeposit) {
    super(firstName, lastName, primaryNin, email, phoneNumber, dob, branch, accountYear, openingDeposit);
  }

  @Override
  public double minimumDeposit() {
    return 10000.0; // Specification rule: 10,000 UGX
  }

  @Override
  public String getAccountTypeName() {
    return "Student";
  }
}