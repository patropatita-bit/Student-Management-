package com.qsp.container;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.qsp.repository.StudentRepository;
import com.qsp.service.UserAuthenticationService;
import com.qsp.util.ValidateDataUtil;

@WebServlet("/registerstudent")
public class StudentRegisterServlet extends HttpServlet {

	private ValidateDataUtil validateUtil = ValidateDataUtil.getValidateObject();

	private StudentRepository studentRepo = new StudentRepository();
	private UserAuthenticationService authService = new UserAuthenticationService();

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		if (!authService.validateCookies(req)) {
			req.setAttribute("message", " 😑Oops... u are not log in , Log in first ");
			RequestDispatcher rd = req.getRequestDispatcher("commonresponse.jsp");
			rd.forward(req, resp);
			return;
		}
		System.out.println("Servlet Reached");

		String id = req.getParameter("empid");
		String name = req.getParameter("empname");
		String age = req.getParameter("empage");
		String salary = req.getParameter("empSalary");
		String temp = req.getParameter("raw");

		System.out.println(id + " " + name + " " + age + " " + salary + " " + temp);

		// int empid = Integer.parseInt(id);
		// int empage = Integer.parseInt(age);
		// int empsalary = Integer.parseInt(salary);

		if (!validateUtil.ValidateName(name) || !validateUtil.ValidateAge(age)) {
			RequestDispatcher rd = req.getRequestDispatcher("/invalid");
			rd.forward(req, resp);
			return;
		}
		try {

			boolean res = studentRepo.addStudent(Integer.parseInt(id), name, Integer.parseInt(age),
					Integer.parseInt(salary));

			if (!res) {
				req.setAttribute("message", "STUDENT NOT SAVED DUE TO INTERNAL ISSUE ");
				RequestDispatcher rd = req.getRequestDispatcher("commonresponse.jsp");
				rd.forward(req, resp);
				return;
			}

		} catch (Exception e) {
			e.printStackTrace();
			req.setAttribute("message", "STUDENT NOT SAVED DUE TO INTERNAL ISSUE ");
			RequestDispatcher rd = req.getRequestDispatcher("commonresponse.jsp");
			rd.forward(req, resp);
			return;
		}

		// ---------------- RESPONSE ----------------//

		req.setAttribute("message", "STUDENT info. SAVED");
		RequestDispatcher rd = req.getRequestDispatcher("commonresponse.jsp");
		rd.forward(req, resp);
		return;
	}
}