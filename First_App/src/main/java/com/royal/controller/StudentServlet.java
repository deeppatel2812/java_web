package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class StudentServlet  extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		PrintWriter out=response.getWriter();
		Enumeration<String> e=request.getParameterNames();
		
		while(e.hasMoreElements())
		{
			String paramName=e.nextElement();
			String paramValue=request.getParameter(paramName);
			
			if(paramValue!=null)
			{
				RequestDispatcher rd = request.getRequestDispatcher("/FirstServlet");
				rd.forward(request, response);
			}
			else
			{
				out.print("data not found");
			}
			
		}
		
		
	}

}
