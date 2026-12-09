
<!DOCTYPE html>
<html>
<head>
    <title>Add Employee</title>
</head>
<body>

    <h2>Add Employee Details</h2>

    <form action="EmployeeServlet" method="post">

        <input type="hidden" name="action" value="add">

        Name:
        <input type="text" name="name" required>
        <br><br>

        Email:
        <input type="email" name="email" required>
        <br><br>

        Department:
        <input type="text" name="department">
        <br><br>

        Salary:
        <input type="number" name="salary" step="0.01" required>
        <br><br>

        <button type="submit">Save Employee</button>

    </form>

    <br>

    <a href="EmployeeServlet?action=list">View Employees</a>

</body>
</html>
