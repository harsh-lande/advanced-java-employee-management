package com.emp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.emp.bean.EmpBean;

public class ViewEmpDao {

    public ArrayList<EmpBean> retriveData() {

        ArrayList<EmpBean> al = new ArrayList<>();

        try {
            Connection con = DBConnect.getCon();

            PreparedStatement pstmt =
                con.prepareStatement("SELECT * FROM employee");

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                EmpBean eb = new EmpBean();

                eb.setEmpid(rs.getString(1));
                eb.setEmpFName(rs.getString(2));
                eb.setEmpLName(rs.getString(3));
                eb.setEmpSal(rs.getInt(4));
                eb.setEmpAddr(rs.getString(5));

                al.add(eb);
            }

            rs.close();
            pstmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return al;
    }
}