<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
import="java.util.List, model.StudentDetails"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>career bridge student performance tracking</h1>
	Display the info in the table format
	
	<% List<StudentDetails> students = (List<StudentDetails>)request.getAttribute("studentdata"); %>
	
	<table>
		<th>sid</th>
		<th>name</th>
		<th>qualification</th>
		<th>percentage</th>
		<th>score</th>
		<th>year</th>
		
	<% for(StudentDetails sd : students){ %>	
		<tr>
			<td><%= sd.getSid() %> </td>
			<td><%= sd.getSname() %>  </td>
			<td><%= sd.getQualification() %>  </td>
			<td><%= sd.getaPercentage()  %> </td>
			<td><%= sd.getCourse()  %> </td>
			<td><%= sd.getYear() %> </td>
		</tr>
		
	<% } %>	
	</table>
</body>
</html>