package com.qsp.container;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.qsp.service.UserAuthenticationService;

@WebServlet("/login")
public class LogInServlet extends HttpServlet {

    private UserAuthenticationService authService =
            new UserAuthenticationService();

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        String responseMessage;

        try {
            responseMessage = authService.logInService(req, resp);
        } catch (Exception e) {
            responseMessage = "Login failed due to server error";
            e.printStackTrace();
        }

        req.setAttribute("message", responseMessage);

        RequestDispatcher rd = req.getRequestDispatcher("commonresponse.jsp");


        rd.forward(req, resp);
    }
}