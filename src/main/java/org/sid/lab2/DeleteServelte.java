package org.sid.lab2;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name="deleteServlete",value = "/deleteServlet")
public class DeleteServelte extends HttpServlet {
    @Override
    public void init() {
    }

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, SecurityException {
        HttpSession session = req.getSession(false);
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        List<Task> tasks = null;
        try {

            if (session != null) {
                tasks = (List<Task>) session.getAttribute("tasks");
            }
            Task taskToRemove=null;
            if (tasks != null ) {
                String taskName = req.getParameter("taskName");

               for(Task t:tasks){
                   if(t.getName().equals(taskName)){
                       taskToRemove=t;
                       break;
                   }
               }
               if(taskToRemove!=null){
               tasks.remove(taskToRemove);}
                session.setAttribute("tasks", tasks);
                res.sendRedirect("DisplayTODO");
            }
        } catch (Exception e) {
            out.println("Exception = " + e);
        }
    }
}