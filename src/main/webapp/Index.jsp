<%@ page import="java.util.*,com.ari.edu.model.Alien" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Alien Records</title>
  <style>
        table { 
            border-collapse: collapse; 
            width: 70%; 
            margin: 20px auto; 
        }
        th, td {
            border: 1px solid black;
            padding: 8px; 
            text-align: center; 
        }
        th {
            background: orange; 
        }
        a.button {
            padding: 6px 12px; 
            text-decoration: none; 
            color: white; 
            border-radius: 5px;
        }
        a.upbtn { background: green; }
        a.delete { background: red; }
        a.add { background: blue; }
  </style>
</head>
<body>
	
	<h1 style ="text-align:center;">Alien Records</h1>
	
	<table>
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Tech</th>
			<th>Action</th>
		</tr>
		
		<% 
			List<Alien> aliens = (List<Alien>) request.getAttribute("listAliens");
			if (aliens != null) {
				for (Alien a : aliens) {
		%>	
		<tr>
			<td><%= a.getAid() %></td>
			<td><%= a.getAname() %></td>
			<td><%= a.getTech() %></td>
			<td>
				<a class="button upbtn" href="ServletCRUD?action=edit&aid=<%=a.getAid()%>">Update</a>
				<a class="button delete" href="ServletCRUD?action=delete&aid=<%=a.getAid()%>">Delete</a>
			</td>
		</tr>	
		<%
				}
			}
		%>
	</table>
	
	<div style="text-align:center; margin-top:20px;">
		<a class="button add" href="NewFrom.jsp">Add</a>
	</div>
	
</body>
</html>
