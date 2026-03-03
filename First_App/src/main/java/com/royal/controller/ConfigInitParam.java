package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ConfigInitParam  extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		ServletConfig config=getServletConfig();
		
//		String urlName=config.getInitParameter("urlName");
//		String driverClass=config.getInitParameter("driverClass");
//		String userName=config.getInitParameter("userName");
//		String password=config.getInitParameter("password");
			
//		out.print("<b>url Name</b>:"+urlName+"<br>");
//		out.print("<b>DriverClass</b>:"+driverClass+"<br>");
//		out.print("<b>UserName</b>:"+userName+"<br>");
//		out.print("<b>password</b>:"+password+"<br>");
		
		PrintWriter out=response.getWriter();
		out.print("<b>ConfigInitParam</b>");
		out.print("<b>FourthServletConfig : </b> : " + config);
		
		Enumeration<String> paramNames=config.getInitParameterNames();
		
		
		while (paramNames.hasMoreElements()) {
            String paramName = paramNames.nextElement();
            String paramValue = config.getInitParameter(paramName);
            out.print("<b>" + paramName + "</b>: " + paramValue + "<br>");
        }

		
		
		
		
		
		
	
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		doPost(req, resp);
	}
}
