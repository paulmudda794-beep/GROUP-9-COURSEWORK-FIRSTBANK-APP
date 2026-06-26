package com.firstbank.ug;

import java.time.LocalDate;

public abstract class Account {
  // Encapsulated instance fields shared by all account types
  private String accountNumber;
  private String firstName;
  private String lastName;
  private String primaryNin;
  private String email;
  private String phoneNumber;
  private LocalDate dob;
  private String branch;
  private int accountYear;
  private double openingDeposit;

  // Constructor to initialize common data fields
  public Account(String firstName, String lastName, String primaryNin,
      String email, String phoneNumber, LocalDate dob,
      String branch, int accountYear, double openingDeposit) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.primaryNin = primaryNin;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.dob = dob;
    this.branch = branch;
    this.accountYear = accountYear;
    this.openingDeposit = openingDeposit;
  }

  // Abstract methods that must be overridden by concrete subclasses
  public abstract double minimumDeposit();

  public abstract String getAccountTypeName();

  // Standard Getters and Setters
  public String getAccountNumber() {
    return accountNumber;
  }

  public void setAccountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
  }

  public String getFirstName() {
    return firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public String getPrimaryNin() {
    return primaryNin;
  }

  public String getEmail() {
    return email;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public LocalDate getDob() {
    return dob;
  }

  public String getBranch() {
    return branch;
  }

  public int getAccountYear() {
    return accountYear;
  }

  public double getOpeningDeposit() {
    return openingDeposit;
  }
}