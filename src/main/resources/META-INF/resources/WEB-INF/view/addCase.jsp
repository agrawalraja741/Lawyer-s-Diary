<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<link href="/webjars/bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet" > 
<meta charset="ISO-8859-1">
<title>Add Cases</title>
</head>
<body>
<div class="container">
<h2>Enter Case Details</h2>
<form  method="post">
<table class="table">
	<thead>
		<tr><td>Case Number </td><td><input type="number", name="caseno"></td></tr>	
		<tr><td>Party Name </td><td><input type="text", name="nameofParty"></td></tr>	
		<tr><td>Registration Date </td><td><input type="date", name="regDate"></td></tr>	
		<tr><td>Previous Date </td><td><input type="date", name="prevDate"></td></tr>	
		<tr><td>Next Date </td><td><input type="date", name="nextDate"></td></tr>	
		<tr><td>Court Name </td><td><input type="text", name="nameofCourt"></td></tr>	
		<tr><td>Court Type </td><td><input type="text", name="typeofCourt"></td></tr>	
		<tr><td>Particular </td><td><input type="text", name="particular"></td></tr>	
		<tr><td>Particular Type </td><td><input type="text", name="particularType"></td></tr>	
		<tr><td>Year </td><td><input type="text", name="year"></td></tr>	
		<tr><td>Stage </td><td><input type="text", name="stage"></td></tr>	
		<tr><td>Stage Type </td><td><input type="text", name="stageType"></td></tr>	
		  <input type="hidden" name="${_csrf.parameterName}"
    value="${_csrf.token}"/>
	</thead>
</table>
<input type="submit" class="btn btn-success"/>
</form>
</div>
<script src="/webjars/bootstrap/5.1.3/js/bootstrap.min.js"></script>
<script src="/webjars/jquery/3.6.0/jquery.min.js"></script>

</body>
</html>