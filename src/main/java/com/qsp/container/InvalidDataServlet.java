package com.qsp.container;

import java.io.PrintWriter;
import java	.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/invalid")
public class InvalidDataServlet  extends HttpServlet{

@Override
public void service(HttpServletRequest req,HttpServletResponse resp) throws ServletException, IOException{
	System.out.println("Invalid data came");
	PrintWriter pw=resp.getWriter();
	pw.println("<H1>invalid date came from fronted</H1>");
}
}
