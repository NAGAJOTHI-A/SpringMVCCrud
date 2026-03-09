<%@page import="sppringwebmvc.dto.Student"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  <%-- ${data}  --%>
  <table border="">
   <tr>
    <th>id</th>
    <th>Name</th>
    <th>Email</th>
    <th>Password</th>
    <th>Delete</th>
   </tr>
  
   <% List<Student> list=(List<Student>)request.getAttribute("data");
   if(list!=null)
    for(Student s:list){
    %> 
    <tr>
    <td><%= s.getId()%></td>
    <td><%= s.getName() %> </td>
    <td><%= s.getEmail() %></td>
     <td><%=s.getPassword() %></td>
     <td><a href="did?id=<%=s.getId()%>"> delete</a></td>
     <td><a href="update.jsp?id=<%=s.getId()%>&&name=<%=s.getName()%>&&email=<%=s.getEmail()%>&&password=<%=s.getPassword()%>"> edit</a> </td>
    </tr>
    <% }%>
  </table>
  
  
</body>
</html>