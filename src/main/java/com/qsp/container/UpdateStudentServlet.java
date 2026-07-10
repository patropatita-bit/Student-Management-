package com.qsp.container;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.qsp.repository.StudentRepository;

@WebServlet("/updatestudent")
public class UpdateStudentServlet extends HttpServlet {
private StudentRepository studentrepo=new StudentRepository();
	@Override
	public void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String sid=req.getParameter("id");
		String sage=req.getParameter("age");
		String ssalary=req.getParameter("salary");
		
Integer id=Integer.parseInt(req.getParameter("id"));
String name=req.getParameter("name");
Integer age=Integer.parseInt(req.getParameter("age"));
Integer salary=Integer.parseInt(req.getParameter("salary"));
//System.out.println(name +" "+age+" "+salary+" "+id);
	try {
		studentrepo.doStudentUpdate(id,name,age,salary);
		RequestDispatcher rd=req.getRequestDispatcher("showallstudent.jsp");
		rd.forward(req, resp);
		return;
	}catch(Exception e) {
		e.printStackTrace();
		req.setAttribute("message", "student not updated due to internal issue");
		RequestDispatcher rd=req.getRequestDispatcher("commonresponse.jsp");
		rd.forward(req, resp);
		return;
		
	}
	}
}
