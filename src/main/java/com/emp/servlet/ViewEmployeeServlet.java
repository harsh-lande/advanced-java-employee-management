package com.emp.servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.bean.EmpBean;
import com.emp.dao.ViewEmpDao;

@WebServlet("/view")
public class ViewEmployeeServlet  extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException{
		
		ArrayList<EmpBean> bean = new ViewEmpDao().retriveData();
		req.setAttribute("al", bean);
		req.getRequestDispatcher("viewEmp.jsp").forward(req, res);
		
	}
}
