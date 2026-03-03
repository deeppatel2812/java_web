package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Context extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		ServletContext 	context=getServletContext();
		
		Enumeration<String> paraList=context.getInitParameterNames();
		PrintWriter out=response.getWriter();
		
		while(paraList.hasMoreElements())
		{
			String paramNames=(String) paraList.nextElement();
			String paramValues=context.getInitParameter(paramNames);
			out.print("<b>"+paramNames+"</b>----"+paramValues+"<br>");
					
			
		}
	}

}
