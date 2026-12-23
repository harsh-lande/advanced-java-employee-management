package com.emp.dao;

public interface DBInfo {
	
	 String driver = "oracle.jdbc.OracleDriver";
     String url = "jdbc:oracle:thin:@localhost:1521:FREE";
     String dbname = "YOUR_DB_USERNAME";
     String dbpassword = "YOUR_DB_PASSWORD";
}
