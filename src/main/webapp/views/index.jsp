<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
  <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Student Enquiry Form</h2>
<p><font color='green'>${msg }</font></p>
<form:form action="save" modelAttribute="student" method="POST">
<table>

<tr>
<td>Name:</td>
<td><form:input path="name"/></td>
</tr>

<tr>
<td>Email:</td>
<td><form:input path="email"/></td>
</tr>

<tr>
<td>Gender:</td>
<td>
<form:radiobutton path="gender" value="M"/>Male
<form:radiobutton path="gender" value="F"/>Female
</td>
</tr>

<tr>
<td>Course:</td>
<td>
	<form:select path="course">
	<form:option value="">-Select-</form:option>
	 <%-- <form:option value="java">Java</form:option>
	<form:option value="python">Python</form:option>
	<form:option value="devops">Devops</form:option> --%> 
	<form:options items="${courses}"/>
	</form:select>
</td>
</tr>

<tr>
<td>Timings:</td>
<td>
	 <%-- <<form:checkbox path="timings" value="mrng"/>Morning
	<form:checkbox path="timings" value="noon"/>Afternoon
	<form:checkbox path="timings" value="evening"/>Evening> --%> 
	<form:checkboxes items="${ prefTimings}" path="timings"/>
</td>
</tr>

<tr>
<td></td>
<td><input type="submit" value="save"/></td>
</tr>

</table>
</form:form>


</body>
</html>