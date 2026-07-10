package com.qsp.container;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.qsp.service.UserAuthenticationService;
@WebServlet("/logout")
public class LogOutServlet extends HttpServlet {
private UserAuthenticationService authService=new UserAuthenticationService();
	@Override
	public void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		if(! authService.validateCookies(req)) {
			req.setAttribute("message", "1st do log in before log out");
			RequestDispatcher rd=req.getRequestDispatcher("commonresponse.jsp");
			rd.forward(req, resp);
			return;
		}
		authService.LogOutService(req, resp);
		req.setAttribute("message", " LOG OUT complete");
		RequestDispatcher rd=req.getRequestDispatcher("commonresponse.jsp");
		rd.forward(req, resp);
		return;
	}
}
