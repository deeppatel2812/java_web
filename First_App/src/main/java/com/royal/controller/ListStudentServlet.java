package com.royal.controller;

import java.io.IOException;
import java.util.ArrayList;

import com.royal.dao.StudentDao;
import com.royal.bean.StudentBeanJdbc;
import com.royal.bean.UserBean;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ListStudentServlet extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("ListStudentServlet  is call");
		
		HttpSession session=request.getSession();
		if(session!=null)
		{
			UserBean userBean = (UserBean)session.getAttribute("userBean");
			if(userBean!=null) 
			{
				StudentDao dao=new StudentDao();
				ArrayList<StudentBeanJdbc> list=dao.getAllStudentRecords();
						
				request.setAttribute("list", list);
						
				System.out.println("ListStudentServlet records count: " + list.size());
						
				request.getRequestDispatcher("studlist.jsp").forward(request, response);
						
			}
			else
			{
				request.setAttribute("loginAccess", "<font color='red'> Please Enter login first.</font");
				request.getRequestDispatcher("login.jsp").forward(request, response);
			}
		}
		else
		{
			request.setAttribute("loginAccess", "<font color='red'> Please Enter login first.</font");
			request.getRequestDispatcher("login.jsp").forward(request, response);
		}
	}

}
