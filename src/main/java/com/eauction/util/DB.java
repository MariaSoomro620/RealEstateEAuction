package com.eauction.util;
import java.sql.*;
public final class DB {
 private static final String URL="jdbc:mysql://localhost:3306/real_estate_auction?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
 private static final String USER="root";
private static final String PASSWORD = System.getenv("DB_PASSWORD"); private DB(){}
 public static Connection getConnection() throws SQLException {
  try { Class.forName("com.mysql.cj.jdbc.Driver"); }
  catch(ClassNotFoundException e){ throw new SQLException("MySQL JDBC driver not found.",e); }
  return DriverManager.getConnection(URL,USER,PASSWORD);
 }
}
