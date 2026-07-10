package com.qsp.container;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.qsp.repository.StudentRepository;
@WebServlet("/delete")
public class DeleteStudentServlet extends HttpServlet {
	private StudentRepository studentrepo=new StudentRepository();
	@Override
	public void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String sid=req.getParameter("id");
		Integer id=Integer.parseInt(sid);
		try {
			studentrepo.deleteStudent(id);
			RequestDispatcher rd=req.getRequestDispatcher("showallstudent.jsp");
			rd.forward(req, resp);
			return;
		}catch(Exception e) {
			
			e.printStackTrace();
			req.setAttribute("message", "student  not deleted due to internal issue");
			RequestDispatcher rd=req.getRequestDispatcher("commonresponse.jsp");
			rd.forward(req, resp);
			return;
		}
	}
}
