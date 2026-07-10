package com.qsp.service;

import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.qsp.repository.UserRepository;

public class UserAuthenticationService {

    private final UserRepository userRepo = new UserRepository();

    public String logInService(HttpServletRequest req,
                               HttpServletResponse res)
            throws ClassNotFoundException, SQLException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        ResultSet rs = userRepo.getUserByUserName(username, password);

        if (rs != null && rs.isBeforeFirst()) {
        	rs.next();
        	Cookie cookie1=new Cookie("user",rs.getString(1));
        	Cookie cookie2=new Cookie("role",rs.getString(3));
        	Cookie cookie3=new Cookie("status","loggedin");
        	cookie1.setMaxAge(300);cookie2.setMaxAge(300);cookie3.setMaxAge(300);
         res.addCookie(cookie1);
         res.addCookie(cookie2);
         res.addCookie(cookie3);
         HttpSession session=req.getSession();
         session.setAttribute("status", "loggedin"); 
            return "Login Success";
        } else {
        	
            return "Login Failed";
        }
    }
    
    public boolean validateCookies(HttpServletRequest req) {
    	 Cookie[] cookies=req.getCookies();
    	 if(cookies == null || cookies.length==0) {
    		 return false;
    	 }
    	 for(Cookie cookie:cookies) {
    		 if(cookie.getName().equalsIgnoreCase("status")
    				 && cookie.getValue().equalsIgnoreCase("loggedin")) {
    			 return true;
    		 }
    	 }
    	 return false;
    }
    public boolean validateSession(HttpServletRequest req) {
        HttpSession session=req.getSession();
        if(session ==null)return false;
        Object loginStatus=session.getAttribute("status");
        if(loginStatus==null)return false;
        String status=(String)loginStatus;
        return status.equalsIgnoreCase("loggedin");

    }
    public void LogOutService(HttpServletRequest req,HttpServletResponse res) {
    	Cookie cookies[]=req.getCookies();
    	if(cookies !=null && cookies.length>0) {
    		for(Cookie cookie:cookies) {
    			cookie.setMaxAge(0);
    			res.addCookie(cookie);
    		}
    	}
    	HttpSession session=req.getSession();
    	if(session != null) {
    		session.invalidate();
    	}
    }
}