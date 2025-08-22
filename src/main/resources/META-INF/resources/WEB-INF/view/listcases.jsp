
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
   <%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<link href="/webjars/bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet" > 
<meta charset="ISO-8859-1">
<title>All Cases</title>
</head>
<body>
<div class="container">
<center>
<h2>Welcome ${name}</h2>
</br>
<h2>Your Cases list</h2> 
</center>
<hr>
<table class="table">
	<thead>
		<tr>
			<th>Case Number</th>
			<th>Party Name</th>
			<th>Registration Date</th>
			<th>Previous Date</th>
			<th>Next Date</th>
			<th>Court Name</th>
			<th>Court Type</th>
			<th>Particular</th>
			<th>Particular Type</th>
			<th>Year</th>
			<th>Stage</th>
			<th>Stage Type</th>
			<th></th>
			<th></th>
		</tr>
	</thead>
	<tbody>
		<c:forEach items="${allcases}" var="cases">
		<tr>
			<td>${cases.caseno}</td>
			<td>${cases.nameofParty}</td>
			<td>${cases.regDate}</td>
			<td>${cases.prevDate}</td>
			<td>${cases.nextDate}</td>
			<td>${cases.nameofCourt}</td>
			<td>${cases.typeofCourt}</td>
			<td>${cases.particular}</td>
			<td>${cases.particularType}</td>
			<td>${cases.year}</td>
			<td>${cases.stage}</td>
			<td>${cases.stageType}</td>
			<td><a href="delete-case?id=${cases.caseno}" class="btn btn-warning">Delete</a></td>
			<td><a href="update-case?id=${cases.caseno}" class="btn btn-success">Update</a></td>
		</tr>
		</c:forEach>
	</tbody>
</table>
<a href="add-case" class="btn btn-success">Add New Case</a>
<a href="search-case" class="btn btn-success">Search Case</a>
</div>
<script src="/webjars/bootstrap/5.1.3/js/bootstrap.min.js"></script>
<script src="/webjars/jquery/3.6.0/jquery.min.js"></script>

</body>
</html>