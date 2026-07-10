<%@page import="java.sql.ResultSet"%>
<%@page import="com.qsp.repository.StudentRepository"%>
<%@page import="com.qsp.util.ValidateDataUtil"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%!
    ValidateDataUtil validate = ValidateDataUtil.getValidateObject();
    StudentRepository studentRepo = new StudentRepository();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

body{
    min-height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background:linear-gradient(135deg,#4facfe,#00f2fe);
}

.container{
    width:80%;
    max-width:900px;
    background:white;
    padding:30px;
    border-radius:20px;
    box-shadow:0px 0px 20px rgba(0,0,0,0.3);
    text-align:center;
    animation:fadeIn 1s ease;
}

h1{
    color:#333;
    margin-bottom:20px;
}

table{
    width:100%;
    border-collapse:collapse;
    margin-top:20px;
}

th{
    background:#007bff;
    color:white;
    padding:15px;
}

td{
    padding:12px;
    border:1px solid #ddd;
}

tr:nth-child(even){
    background:#f5f5f5;
}

tr:hover{
    background:#d9f1ff;
    transition:0.3s;
}

.error{
    color:red;
    font-size:24px;
    font-weight:bold;
}

.success{
    color:green;
    font-size:24px;
    font-weight:bold;
}

.btn{
    display:inline-block;
    margin-top:20px;
    text-decoration:none;
    background:#28a745;
    color:white;
    padding:12px 20px;
    border-radius:10px;
    font-weight:bold;
}

.btn:hover{
    background:#218838;
}

@keyframes fadeIn{
    from{
        opacity:0;
        transform:translateY(-20px);
    }
    to{
        opacity:1;
        transform:translateY(0);
    }
}

</style>

</head>
<body>

<div class="container">

<h1>🎓 STUDENT DETAILS</h1>

<%
String id = request.getParameter("id");

if(id == null || !validate.validateId(id))
{
%>

<h2 class="error">❌ INVALID STUDENT ID</h2>

<%
}
else
{
    ResultSet rs = studentRepo.getStudentById(id);

    if(rs == null)
    {
%>

<h2 class="error">❌ INTERNAL SERVER ERROR</h2>

<%
    }
    else if(rs.next())
    {
%>

<table>

<tr>
    <th>Student ID</th>
    <th>Student Name</th>
    <th>Student Age</th>
    <th>Student Salary</th>
</tr>

<tr>
    <td><%= rs.getInt("id") %></td>
    <td><%= rs.getString("name") %></td>
    <td><%= rs.getInt("age") %></td>
    <td><%= rs.getDouble("salary") %></td>
</tr>

</table>

<h3 class="success">✅ Student Found Successfully</h3>

<%
    }
    else
    {
%>

<h2 class="error">❌ STUDENT NOT FOUND</h2>

<%
    }
}
%>

<a href="studenthome.html" class="btn">🏠 Back To Home</a>

</div>

</body>
</html>