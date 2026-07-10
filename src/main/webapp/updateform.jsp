<%@page import="com.qsp.service.UserAuthenticationService"%>
<%@page import="java.sql.ResultSet"%>
<%@ page import="javax.servlet.RequestDispatcher" %>
<%@page import="com.qsp.repository.StudentRepository"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
StudentRepository studentrepo = new StudentRepository();
UserAuthenticationService authService = new UserAuthenticationService();

if (!authService.validateCookies(request)) {
    request.setAttribute("message", "Before activity first do log in");
    RequestDispatcher rd = request.getRequestDispatcher("commonresponse.jsp");
    rd.forward(request, response);
    return;
}

String sid = request.getParameter("id");
Integer id = Integer.parseInt(sid);

ResultSet rs = studentrepo.getStudentById(sid);

if (rs == null || !rs.isBeforeFirst()) {
    request.setAttribute("message", "😑 Oops... Data not present with id " + id);
    RequestDispatcher rd = request.getRequestDispatcher("commonresponse.jsp");
    rd.forward(request, response);
    return;
}

rs.next();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Student</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

body{
    min-height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background:linear-gradient(-45deg,#667eea,#764ba2,#6a11cb,#2575fc);
    background-size:400% 400%;
    animation:gradientBG 12s ease infinite;
}

@keyframes gradientBG{
    0%{
        background-position:0% 50%;
    }
    50%{
        background-position:100% 50%;
    }
    100%{
        background-position:0% 50%;
    }
}

.container{
    width:420px;
    padding:35px;
    border-radius:20px;
    background:rgba(255,255,255,0.15);
    backdrop-filter:blur(15px);
    -webkit-backdrop-filter:blur(15px);
    border:1px solid rgba(255,255,255,0.2);
    box-shadow:0 8px 32px rgba(0,0,0,0.3);
    animation:slideUp 1s ease;
}

@keyframes slideUp{
    from{
        opacity:0;
        transform:translateY(50px);
    }
    to{
        opacity:1;
        transform:translateY(0);
    }
}

h1{
    text-align:center;
    color:white;
    margin-bottom:25px;
    letter-spacing:1px;
}

.form-group{
    margin-bottom:18px;
}

label{
    display:block;
    color:white;
    margin-bottom:8px;
    font-weight:bold;
}

input[type="text"]{
    width:100%;
    padding:12px;
    border:none;
    outline:none;
    border-radius:10px;
    font-size:15px;
    transition:0.4s;
}

input[type="text"]:focus{
    transform:scale(1.03);
    box-shadow:0 0 15px rgba(255,255,255,0.8);
}

.btn{
    width:100%;
    padding:12px;
    border:none;
    border-radius:10px;
    background:#00c853;
    color:white;
    font-size:18px;
    font-weight:bold;
    cursor:pointer;
    transition:0.4s;
}

.btn:hover{
    background:#00e676;
    transform:translateY(-3px);
    box-shadow:0 8px 20px rgba(0,0,0,0.3);
}

.btn:active{
    transform:scale(0.98);
}

.student-id{
    text-align:center;
    color:#fff;
    margin-bottom:20px;
    font-size:14px;
    opacity:0.9;
}

</style>

</head>

<body>

<div class="container">

    <h1>Update Student</h1>

    <div class="student-id">
        Student ID : <%= rs.getInt(1) %>
    </div>

    <form action="updatestudent">

        <input type="hidden" name="id" value="<%= rs.getInt(1) %>">

        <div class="form-group">
            <label>Student Name</label>
            <input type="text" name="name"
                value="<%= rs.getString(2) %>" required>
        </div>

        <div class="form-group">
            <label>Student Age</label>
            <input type="text" name="age"
                value="<%= rs.getInt(3) %>" required>
        </div>

        <div class="form-group">
            <label>Student Salary</label>
            <input type="text" name="salary"
                value="<%= rs.getInt(4) %>" required>
        </div>

        <input type="submit" value="Update Student" class="btn">

    </form>

</div>

</body>
</html>