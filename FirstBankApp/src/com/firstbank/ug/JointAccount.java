package com.firstbank.ug;

import java.time.LocalDate;

public class JointAccount extends Account {
    // Unique data attribute specific to Joint accounts
    private String secondNin;

    public JointAccount(String firstName, String lastName, String primaryNin, String secondNin,
                        String email, String phoneNumber, LocalDate dob, 
                        String branch, int accountYear, double openingDeposit) {
        super(firstName, lastName, primaryNin, email, phoneNumber, dob, branch, accountYear, openingDeposit);
        this.secondNin = secondNin;
    }

    // Accessor for the mandatory second NIN
    public String getSecondNin() {
        return secondNin;
    }

    @Override
    public double minimumDeposit() {
        return 100000.0; // Specification rule: 100,000 UGX
    }

    @Override
    public String getAccountTypeName() {
        return "Joint";
    }
}