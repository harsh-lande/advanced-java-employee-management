package com.emp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.emp.bean.EmpBean;

public class AddEmpDao {
	
	public int  insertDatat(EmpBean eb) {
		int rowCount = 0;
		try {
			Connection con = DBConnect.getCon();
			PreparedStatement pstmt = con.prepareStatement("insert into employee values(?,?,?,?,?)");
			pstmt.setString(1, eb.getEmpid());
			pstmt.setString(2, eb.getEmpFName());
			pstmt.setString(3, eb.getEmpLName());
			pstmt.setInt(4, eb.getEmpSal());
			pstmt.setString(5, eb.getEmpAddr());
			 rowCount = pstmt.executeUpdate();
			//if(rowCount)
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return rowCount;
	}
}
