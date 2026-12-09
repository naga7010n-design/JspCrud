package com.quiz.dao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {

    Dao dao = new Dao();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {

            case "list":

                List<Employee> employees = dao.getAllEmployees();

                request.setAttribute("employees", employees);

                request.getRequestDispatcher("view.jsp")
                        .forward(request, response);

                break;

            case "edit":

                int editId = Integer.parseInt(
                        request.getParameter("id"));

                Employee editEmp = null;

                for (Employee emp : dao.getAllEmployees()) {
                    if (emp.getId() == editId) {
                        editEmp = emp;
                        break;
                    }
                }

                request.setAttribute("employee", editEmp);

                request.getRequestDispatcher("edit.jsp")
                        .forward(request, response);

                break;

            case "delete":

                int deleteId = Integer.parseInt(
                        request.getParameter("id"));

                dao.deleteEmployee(deleteId);

                response.sendRedirect("EmployeeServlet?action=list");

                break;
        }
    }
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        if ("add".equals(action)) {

            Employee emp = new Employee(
                    request.getParameter("name"),
                    request.getParameter("email"),
                    request.getParameter("department"),
                    Double.parseDouble(request.getParameter("salary"))
            );

            dao.addEmployee(emp);

            response.sendRedirect("EmployeeServlet?action=list");

        } else if ("update".equals(action)) {

            Employee emp = new Employee(
                    request.getParameter("name"),
                    request.getParameter("email"),
                    request.getParameter("department"),
                    Double.parseDouble(request.getParameter("salary"))
            );

            emp.setId(Integer.parseInt(request.getParameter("id")));

            dao.updateEmployee(emp);

            response.sendRedirect("EmployeeServlet?action=list");
        }
    }
}
