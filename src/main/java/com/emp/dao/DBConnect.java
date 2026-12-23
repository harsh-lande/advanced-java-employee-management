package com.emp.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
	
	private static Connection con=null;
	
	private DBConnect() {
		
	}
	
	static {
		
		try {
			
			Class.forName(DBInfo.driver);
			con = DriverManager.getConnection(DBInfo.url, DBInfo.dbname, DBInfo.dbpassword);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static Connection getCon() {
		
		return con;
	}
	
}
