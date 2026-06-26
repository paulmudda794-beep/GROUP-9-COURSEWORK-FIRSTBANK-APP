package com.firstbank.ug;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseManager {
  private static final String DB_URL = "jdbc:ucanaccess://C:/FirstBankDB/FirstBankUganda.accdb";

  static {
    try {
      Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
    } catch (ClassNotFoundException e) {
      System.err.println("Failed to load UCanAccess Driver. Ensure JARs are in lib folder!");
      e.printStackTrace();
    }
  }

  public static Connection getConnection() throws SQLException {
    return DriverManager.getConnection(DB_URL);
  }

  public static synchronized String generateAccountNumber(String branch, int year) {
    String branchCode = switch (branch.toLowerCase()) {
      case "kampala" -> "KLA";
      case "gulu" -> "GUL";
      case "mbarara" -> "MBR";
      case "jinja" -> "JNJ";
      case "mbale" -> "MBL";
      default -> "GEN";
    };

    String query = "SELECT COUNT(*) FROM Accounts WHERE branch = ? AND account_year = ?";
    int currentCount = 0;

    try (Connection conn = getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query)) {

      pstmt.setString(1, branch);
      pstmt.setInt(2, year);

      try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
          currentCount = rs.getInt(1);
        }
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }

    int nextSequence = currentCount + 1;
    return String.format("%s-%d-%06d", branchCode, year, nextSequence);
  }

  public static boolean saveAccount(Account account) {
    String sql = "INSERT INTO Accounts (account_number, first_name, last_name, primary_nin, " +
        "second_nin, email, phone_number, dob, branch, account_year, account_type, opening_deposit) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setString(1, account.getAccountNumber());
      pstmt.setString(2, account.getFirstName());
      pstmt.setString(3, account.getLastName());
      pstmt.setString(4, account.getPrimaryNin());

      if (account instanceof JointAccount) {
        pstmt.setString(5, ((JointAccount) account).getSecondNin());
      } else {
        pstmt.setNull(5, java.sql.Types.VARCHAR);
      }

      pstmt.setString(6, account.getEmail());
      pstmt.setString(7, account.getPhoneNumber());
      pstmt.setDate(8, java.sql.Date.valueOf(account.getDob()));
      pstmt.setString(9, account.getBranch());
      pstmt.setInt(10, account.getAccountYear());
      pstmt.setString(11, account.getAccountTypeName());
      pstmt.setDouble(12, account.getOpeningDeposit());

      int rowsAffected = pstmt.executeUpdate();
      return rowsAffected > 0;

    } catch (SQLException e) {
      e.printStackTrace();
      return false;
    }
  }
}