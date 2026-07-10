package com.qsp.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepository {

	
	String driver = "com.mysql.cj.jdbc.Driver";
	String url = "jdbc:mysql://localhost:3306/m7srvlet";
	String user = "root";
	String password = "iam7332ALN";
	
 public ResultSet getUserByUserName(String username,String password) throws ClassNotFoundException,SQLException {
	 
	 Class.forName(driver);
	 Connection con=DriverManager.getConnection( url,user,this.password);
	 String template="select * from user where username=? AND password=?";
	 PreparedStatement ps=con.prepareStatement(template);
	 ps.setString(1, username);ps.setString(2, password);
	 ResultSet rs=ps.executeQuery();
	 return rs;
 }
}
