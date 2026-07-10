package com.qsp.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class StudentRepository {

	String driver = "com.mysql.cj.jdbc.Driver";
	String url = "jdbc:mysql://localhost:3306/m7srvlet";
	String user = "root";
	String password = "iam7332ALN";

	public boolean addStudent(int id, String name, int age, int salary) throws Exception {
		Class.forName(driver);
		Connection con = DriverManager.getConnection(url, user, password);
		try {
			String template = "insert into student values(?,?,?,?)";
			PreparedStatement ps = con.prepareStatement(template);
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setInt(3, age);
			ps.setInt(4, salary);
			ps.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;

		} finally {
			con.close();
		}

	}

	public ResultSet getStudentById(String id) {
		int sid = Integer.parseInt(id);
		try {
			Class.forName(driver);
			Connection con = DriverManager.getConnection(url, user, password);
			String template = "select * from student where id=?";
			PreparedStatement ps = con.prepareStatement(template);

			ps.setInt(1, sid);
			ResultSet rs = ps.executeQuery();
			// con.close();
			return rs;

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}

	public ResultSet getAllStudent() throws SQLException ,ClassNotFoundException {
		Class.forName(driver);
		String sql = "select * from student";
		Connection con = DriverManager.getConnection(url, user, password);
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery(sql);
	return rs;

	}
	
	public String doStudentUpdate(Integer id,String name,Integer age,Integer salary) throws SQLException,ClassNotFoundException  {
		
		Class.forName(driver);
		String sql = "update student set name=?, age=?, salary=? where id=?";		
		Connection con = DriverManager.getConnection(url, user, password);
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setString(1, name);
		ps.setInt(2,age);
		ps.setInt(3,salary);
		ps.setInt(4, id);

		 ps.executeUpdate();
		 con.close();

	return  "Student updated with id "+id;
		    }
		
		       public String deleteStudent(Integer id) throws ClassNotFoundException, SQLException {
		    	   
		    	   Class.forName(driver);
		    	   Connection con=DriverManager.getConnection(url, user, password);
		    	  String sql="delete from student where id=? ";
		    	  PreparedStatement ps=con.prepareStatement(sql);
		    	  ps.setInt(1, id);
		    	  ps.executeUpdate();
		    	  con.close();
		    	  return "student deleted  with id" + id;
		       }            
	}

