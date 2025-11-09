package org.sid.lab2;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "addTodoServlet", value = "/AddTodo")
public class ServletAddTodo extends HttpServlet {

    public void init() {

    }
//shieldScan
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        List<Task> tasks = (List<Task>) session.getAttribute("tasks");
        if (tasks == null) {
            tasks = new ArrayList<>();
        }
        String taskName=request.getParameter("taskName");
        Task newTask=new Task(taskName);
        tasks.add(newTask);
        session.setAttribute("tasks",tasks);
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html>");
        out.println("<head><title>Task Added</title></head>");
        out.println("<body>");
        out.println("<p>Task Added with success</p>");
        out.println("<a href=\"DisplayTODO\" >Display list</a><br/><br/>");
        out.println("<a href=\"./add.html\" >return to add </a>");
        out.println("</body>");


    }

    public void destroy() {
    }
}