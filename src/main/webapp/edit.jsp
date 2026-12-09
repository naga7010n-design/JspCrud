
<%@ page import="com.quiz.model.Employee" %>

<%
    Employee emp = (Employee) request.getAttribute("employee");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Employee</title>
</head>
<body>

    <h2>Update Employee Details</h2>

    <form action="EmployeeServlet" method="post">

        <input type="hidden" name="action" value="update">

        <input type="hidden" name="id" value="<%= emp.getId() %>">

        Name:
        <input type="text" name="name"
               value="<%= emp.getName() %>" required>
        <br><br>

        Email:
        <input type="email" name="email"
               value="<%= emp.getEmail() %>" required>
        <br><br>

        Department:
        <input type="text" name="department"
               value="<%= emp.getDepartment() %>">
        <br><br>

        Salary:
        <input type="number" name="salary" step="0.01"
               value="<%= emp.getSalary() %>" required>
        <br><br>

        <button type="submit">Update Employee</button>

    </form>

</body>
</html>
