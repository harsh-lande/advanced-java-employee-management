<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<center>
	<fieldset style="width: 400px; border: 2px solid black;">
	<h1>
		<%
		
	    String data = (String) request.getAttribute("msg");
	    out.println(data + "<br><br>");

		%>
		
		<!--  <a href="emp.html">Add Employee Data</a><br><br>
		<a herf="view.html">View Employee Data</a><br><br>-->
	</h1>
	</fieldset>
	
	<jsp:include page="index.html"></jsp:include>
</body>
</html>