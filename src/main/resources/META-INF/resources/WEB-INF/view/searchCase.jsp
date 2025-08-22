<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<link href="/webjars/bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet" > 
<meta charset="ISO-8859-1">
<title>Search Cases</title>
</head>
<body>
<div class="container">
<h2>Enter Case Number to Search Case Details</h2>
<form  method="post">
<table class="table">
	<thead>
		<tr><td>Case Number </td><td><input type="number", name="caseno"></td></tr>	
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