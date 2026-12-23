package com.emp.servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.bean.EmpBean;
import com.emp.dao.AddEmpDao;

@WebServlet("/aes")
public class AddEmpServlet extends HttpServlet{
	
	@Override
	protected  void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException, IOException {
		
		EmpBean bean = new EmpBean();
		
		bean.setEmpid(req.getParameter("eid"));
		bean.setEmpFName(req.getParameter("efname"));
		bean.setEmpLName(req.getParameter("elname"));
		bean.setEmpSal(Integer.parseInt(req.getParameter("esal")));
		bean.setEmpAddr(req.getParameter("eaddr"));
		
		int rowCount = new AddEmpDao().insertDatat(bean);
		
		if(rowCount==0) {
			throw new RuntimeException("Data Not Inserted!!");
		}else {
			req.setAttribute("msg", "Employee Record Inserted!!");
			req.getRequestDispatcher("AddEmp.jsp").forward(req, res);
		}
		
		
	}
}
