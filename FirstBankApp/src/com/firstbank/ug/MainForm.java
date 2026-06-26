package com.firstbank.ug;

import java.awt.*;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import javax.swing.*;

public class MainForm extends JFrame {

    private JTextField txtFirstName, txtLastName, txtPrimaryNin, txtSecondNin;
    private JTextField txtEmail, txtConfirmEmail, txtPhoneNumber, txtOpeningDeposit;
    private JPasswordField txtPin, txtConfirmPin;
    private JComboBox<Integer> cmbDay, cmbYear;
    private JComboBox<String> cmbMonth;
    private JComboBox<String> cmbAccountType, cmbBranch;
    private JTextArea txtAccountSummary;

    public MainForm() {
        setTitle("First Bank Uganda - New Bank Account Application");
        setSize(750, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Container Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header Title
        JLabel lblTitle = new JLabel("FIRST BANK UGANDA - ACCOUNT OPENING FORM");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(lblTitle);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Form Fields Grid Layout
        JPanel formGrid = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Initialize Form Inputs
        txtFirstName = new JTextField(20);
        txtLastName = new JTextField(20);
        txtPrimaryNin = new JTextField(20);
        txtSecondNin = new JTextField(20);
        txtEmail = new JTextField(20);
        txtConfirmEmail = new JTextField(20);
        txtPhoneNumber = new JTextField(20);
        txtPin = new JPasswordField(20);
        txtConfirmPin = new JPasswordField(20);
        txtOpeningDeposit = new JTextField(20);

        // Dropdowns for Clean Date Selector in Swing
        Integer[] days = new Integer[31];
        for (int i = 0; i < 31; i++) days[i] = i + 1;
        cmbDay = new JComboBox<>(days);

        String[] months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        cmbMonth = new JComboBox<>(months);

        Integer[] years = new Integer[100];
        int currentYear = LocalDate.now().getYear();
        for (int i = 0; i < 100; i++) years[i] = currentYear - 18 - i; // Defaults to adult ages
        cmbYear = new JComboBox<>(years);

        JPanel dobPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
        dobPanel.add(cmbDay);
        dobPanel.add(cmbMonth);
        dobPanel.add(cmbYear);

        cmbAccountType = new JComboBox<>(new String[]{"Savings", "Current", "Fixed Deposit", "Student", "Joint"});
        cmbBranch = new JComboBox<>(new String[]{"Kampala", "Gulu", "Mbarara", "Jinja", "Mbale"});

        // Map form elements into the Grid Bag rows
        int r = 0;
        addGridRow(formGrid, gbc, "First Name:", txtFirstName, r++);
        addGridRow(formGrid, gbc, "Last Name:", txtLastName, r++);
        addGridRow(formGrid, gbc, "Primary National ID (NIN):", txtPrimaryNin, r++);
        addGridRow(formGrid, gbc, "Second NIN (Joint Only):", txtSecondNin, r++);
        addGridRow(formGrid, gbc, "Email Address:", txtEmail, r++);
        addGridRow(formGrid, gbc, "Confirm Email:", txtConfirmEmail, r++);
        addGridRow(formGrid, gbc, "Phone Number:", txtPhoneNumber, r++);
        addGridRow(formGrid, gbc, "Account PIN (4-6 Digits):", txtPin, r++);
        addGridRow(formGrid, gbc, "Confirm PIN:", txtConfirmPin, r++);
        addGridRow(formGrid, gbc, "Date of Birth:", dobPanel, r++);
        addGridRow(formGrid, gbc, "Account Type Selection:", cmbAccountType, r++);
        addGridRow(formGrid, gbc, "Processing Branch Location:", cmbBranch, r++);
        addGridRow(formGrid, gbc, "Opening Deposit Value (UGX):", txtOpeningDeposit, r++);

        mainPanel.add(formGrid);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Action Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        JButton btnSubmit = new JButton("Submit Application");
        JButton btnReset = new JButton("Clear Form Fields");
        btnSubmit.setBackground(new Color(76, 175, 80));
        btnSubmit.setForeground(Color.WHITE);
        btnReset.setBackground(new Color(244, 67, 54));
        btnReset.setForeground(Color.WHITE);
        btnPanel.add(btnSubmit);
        btnPanel.add(btnReset);
        mainPanel.add(btnPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Summary Display Area
        JPanel summaryBox = new JPanel(new BorderLayout());
        JLabel lblSummary = new JLabel("Account Summary Details:");
        lblSummary.setFont(new Font("Arial", Font.BOLD, 13));
        summaryBox.add(lblSummary, BorderLayout.NORTH);

        txtAccountSummary = new JTextArea(5, 40);
        txtAccountSummary.setEditable(false);
        txtAccountSummary.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollSummary = new JScrollPane(txtAccountSummary);
        summaryBox.add(scrollSummary, BorderLayout.CENTER);
        mainPanel.add(summaryBox);

        // Frame Scroll Wrapper
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        add(scrollPane);

        // Click Action Wiring
        btnSubmit.addActionListener(e -> processSubmission());
        btnReset.addActionListener(e -> clearFormFields());
    }

    private void addGridRow(JPanel panel, GridBagConstraints gbc, String labelText, Component comp, int row) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0.3;
        panel.add(new JLabel(labelText), gbc);
        gbc.gridx = 1; gbc.gridy = row; gbc.weightx = 0.7;
        panel.add(comp, gbc);
    }

    private void processSubmission() {
        ArrayList<String> errorsList = new ArrayList<>();

        String firstName = txtFirstName.getText().trim();
        String lastName = txtLastName.getText().trim();
        String primaryNin = txtPrimaryNin.getText().trim().toUpperCase();
        String secondNin = txtSecondNin.getText().trim().toUpperCase();
        String email = txtEmail.getText().trim();
        String confirmEmail = txtConfirmEmail.getText().trim();
        String phoneNumber = txtPhoneNumber.getText().trim();
        String pin = new String(txtPin.getPassword()).trim();
        String confirmPin = new String(txtConfirmPin.getPassword()).trim();
        String depositStr = txtOpeningDeposit.getText().trim();

        String selectedAccType = (String) cmbAccountType.getSelectedItem();
        String selectedBranch = (String) cmbBranch.getSelectedItem();

        // Execution of Strict Validation Checks
        if (!firstName.matches("^[A-Za-z]{2,30}$")) errorsList.add("First Name must be letters only (2-30 chars).");
        if (!lastName.matches("^[A-Za-z]{2,30}$")) errorsList.add("Last Name must be letters only (2-30 chars).");
        if (!primaryNin.matches("^[A-Z0-9]{14}$")) errorsList.add("Primary NIN must be exactly 14 characters.");
        if ("Joint".equals(selectedAccType) && !secondNin.matches("^[A-Z0-9]{14}$")) {
            errorsList.add("Joint accounts require a valid secondary 14-character NIN.");
        }
        if (!email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            errorsList.add("Invalid Email framework structure.");
        } else if (!email.equalsIgnoreCase(confirmEmail)) {
            errorsList.add("Email fields do not match.");
        }
        if (!phoneNumber.matches("^\\+256\\d{9}$")) errorsList.add("Phone number format must be: +256XXXXXXXXX");
        if (!pin.matches("^\\d{4,6}$")) {
            errorsList.add("Security PIN must be numeric (4-6 digits).");
        } else if (pin.matches("^(\\d)\\1+$")) {
            errorsList.add("Weak security PIN detected (No repeating uniform sequences).");
        } else if (!pin.equals(confirmPin)) {
            errorsList.add("PIN fields do not match.");
        }

        // Handle Birth Date Extraction
        int bDay = (int) cmbDay.getSelectedItem();
        int bMonth = cmbMonth.getSelectedIndex() + 1;
        int bYear = (int) cmbYear.getSelectedItem();
        LocalDate birthDate = LocalDate.of(bYear, bMonth, bDay);
        LocalDate submissionDate = LocalDate.now();
        int ageYears = Period.between(birthDate, submissionDate).getYears();

        if (ageYears < 18 || ageYears > 75) {
            errorsList.add("Applicant age bounds breached. Must be 18 to 75.");
        } else if ("Student".equals(selectedAccType) && ageYears > 25) {
            errorsList.add("Student accounts restrict applicant age to a maximum of 25.");
        }

        double depositAmount = 0;
        try {
            depositAmount = Double.parseDouble(depositStr);
        } catch (NumberFormatException nfe) {
            errorsList.add("Opening Deposit value must be a valid number.");
        }

        Account candidateAccount = null;
        int targetYear = submissionDate.getYear();

        if (errorsList.isEmpty()) {
            candidateAccount = switch (selectedAccType) {
                case "Savings" -> new SavingsAccount(firstName, lastName, primaryNin, email, phoneNumber, birthDate, selectedBranch, targetYear, depositAmount);
                case "Current" -> new CurrentAccount(firstName, lastName, primaryNin, email, phoneNumber, birthDate, selectedBranch, targetYear, depositAmount);
                case "Fixed Deposit" -> new FixedDepositAccount(firstName, lastName, primaryNin, email, phoneNumber, birthDate, selectedBranch, targetYear, depositAmount);
                case "Student" -> new StudentAccount(firstName, lastName, primaryNin, email, phoneNumber, birthDate, selectedBranch, targetYear, depositAmount);
                case "Joint" -> new JointAccount(firstName, lastName, primaryNin, secondNin, email, phoneNumber, birthDate, selectedBranch, targetYear, depositAmount);
                default -> null;
            };

            if (candidateAccount != null && depositAmount < candidateAccount.minimumDeposit()) {
                errorsList.add("Minimum opening deposit required for " + selectedAccType + " is " + String.format("%,.0f", candidateAccount.minimumDeposit()) + " UGX.");
            }
        }

        // Show Errors if Any exist
        if (!errorsList.isEmpty()) {
            StringBuilder sb = new StringBuilder("Please resolve the following errors:\n\n");
            for (String err : errorsList) sb.append("- ").append(err).append("\n");
            JOptionPane.showMessageDialog(this, sb.toString(), "Input Validation Failure", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Database Write Section
        String generatedAccNo = DatabaseManager.generateAccountNumber(selectedBranch, targetYear);
        candidateAccount.setAccountNumber(generatedAccNo);

        boolean writeSuccess = DatabaseManager.saveAccount(candidateAccount);

        if (writeSuccess) {
            String formattedSummary = String.format(
                "ACCOUNT NO: %s \nNAME: %s %s \nTIER: %s TYPE \nBRANCH: %s HEADQUARTERS \nOPENING DEPOSIT: %,.0f UGX \nCONTACT: %s | %s",
                candidateAccount.getAccountNumber(),
                candidateAccount.getFirstName(), candidateAccount.getLastName(),
                candidateAccount.getAccountTypeName().toUpperCase(),
                candidateAccount.getBranch().toUpperCase(),
                candidateAccount.getOpeningDeposit(),
                candidateAccount.getPhoneNumber(),
                candidateAccount.getEmail()
            );
            txtAccountSummary.setText(formattedSummary);
            JOptionPane.showMessageDialog(this, "Application record saved to database successfully!", "Transaction Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Database write pipeline failed. Check file setup.", "System Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFormFields() {
        txtFirstName.setText(""); txtLastName.setText("");
        txtPrimaryNin.setText(""); txtSecondNin.setText("");
        txtEmail.setText(""); txtConfirmEmail.setText("");
        txtPhoneNumber.setText(""); txtPin.setText("");
        txtConfirmPin.setText(""); txtOpeningDeposit.setText("");
        cmbDay.setSelectedIndex(0); cmbMonth.setSelectedIndex(0); cmbYear.setSelectedIndex(0);
        cmbAccountType.setSelectedIndex(0); cmbBranch.setSelectedIndex(0);
        txtAccountSummary.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainForm().setVisible(true));
    }
}