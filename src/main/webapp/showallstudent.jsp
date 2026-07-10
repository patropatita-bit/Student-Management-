<%@page import="com.qsp.service.UserAuthenticationService"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="com.qsp.repository.StudentRepository"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Students</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: 'Poppins', sans-serif;
}

body {
	min-height: 100vh;
	display: flex;
	flex-direction: column;
	align-items: center;
	padding: 30px;
	background: linear-gradient(-45deg, #667eea, #764ba2, #6a11cb, #2575fc);
	background-size: 400% 400%;
	animation: bgMove 10s ease infinite;
}

@
keyframes bgMove { 0%{
	background-position: 0% 50%;
}

50


%
{
background-position


:


100
%


50
%;


}
100


%
{
background-position


:


0
%


50
%;


}
}
h1 {
	color: white;
	margin-bottom: 25px;
	font-size: 40px;
	text-shadow: 0 0 15px white;
	animation: floatTitle 3s ease-in-out infinite;
}

@
keyframes floatTitle { 0%,100%{
	transform: translateY(0);
}

50


%
{
transform


:


translateY
(


-10px


)
;


}
}
table {
	width: 90%;
	max-width: 1000px;
	border-collapse: collapse;
	background: rgba(255, 255, 255, 0.15);
	backdrop-filter: blur(15px);
	border-radius: 20px;
	overflow: hidden;
	box-shadow: 0 8px 32px rgba(0, 0, 0, 0.3);
}

thead {
	background: rgba(255, 255, 255, 0.25);
}

th {
	color: white;
	padding: 18px;
	font-size: 18px;
}

td {
	padding: 15px;
	text-align: center;
	color: white;
	border-bottom: 1px solid rgba(255, 255, 255, 0.2);
}

tbody tr {
	transition: .3s;
}

tbody tr:hover {
	background: rgba(255, 255, 255, 0.2);
	transform: scale(1.01);
}

.update-btn {
	text-decoration: none;
	color: white;
	background: #00c853;
	padding: 8px 15px;
	border-radius: 8px;
}

.update-btn:hover {
	box-shadow: 0 0 15px #00e676;
}

.delete-btn {
	text-decoration: none;
	color: white;
	background: #ff1744;
	padding: 8px 15px;
	border-radius: 8px;
}

.delete-btn:hover {
	box-shadow: 0 0 15px #ff4569;
}

.error {
	color: white;
	background: red;
	padding: 15px;
	border-radius: 10px;
	margin-top: 20px;
}
</style>

</head>
<body>

	<h1>🎓 Student Management System</h1>

	<%!StudentRepository studentRepo = new StudentRepository();
       UserAuthenticationService authService=new UserAuthenticationService();
	%>

	<%
	if (!authService.validateSession(request)) {
		request.setAttribute("message", " 😑Oops... u are not log in , Log in first ");
		RequestDispatcher rd = request.getRequestDispatcher("commonresponse.jsp");
		rd.forward(request, response);
		return;
	}
	String msg = null;

	try {

		ResultSet rs = studentRepo.getAllStudent();

		if (rs == null) {
			msg = "INTERNAL SERVER ERROR";
	%>

	<div class="error"><%=msg%></div>

	<%
	} else {
	%>

	<table>

		<thead>
			<tr>
				<th>ID</th>
				<th>NAME</th>
				<th>AGE</th>
				<th>SALARY</th>
				<th>UPDATE</th>
				<th>DELETE</th>
			</tr>
		</thead>

		<tbody>

			<%
			while (rs.next()) {
			%>

			<tr>
				<td><%=rs.getInt(1)%></td>
				<td><%=rs.getString(2)%></td>
				<td><%=rs.getInt(3)%></td>
				<td><%=rs.getDouble(4)%></td>

				<td><a href="updateform.jsp?id=<%=rs.getInt(1)%>" class="update-btn"> Update</a></td>
				

				<td><a href="delete?id=<%=rs.getInt(1)%>" class="delete-btn">	Delete </a></td>
				
			</tr>

			<%
			}

			rs.close();
			%>

		</tbody>

	</table>

	<%
	}

	} catch (Exception e) {
	%>

	<div class="error">
		<%=e.getMessage()%>
	</div>

	<%
	}
	%>

</body>
</html>