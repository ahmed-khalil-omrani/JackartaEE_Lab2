package org.sid.lab2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name ="displayServlet", value ="/DisplayTODO")
public class ServletDisplay extends HttpServlet {

    public void init() {

    }
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        HttpSession session = req.getSession(false);
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            List<Task> tasks = null;
            if (session != null) {
                tasks = (List<Task>) session.getAttribute("tasks");
            }

            out.println("<html>");
            out.println("<head><title>Task List</title></head>");
            out.println("<body>");

            if (tasks != null ) {
                out.println("<p>We have " + tasks.size() + " task</p>");
                out.println("<ul>");
                for (Task t : tasks) {
                    out.println("<li>");
                    out.println("<form action=\"deleteServlet\" method=\"get\">" );
                    out.println( t.getName());
                    out.println("<input type=\"hidden\" name=\"taskName\" value=\""+t.getName()+"\">" );
                     out.println("<input type=\"submit\" value=\"Delete\"/>");
                    out.println("</form>");
                    out.println("</li>");

                }
                out.println("</ul>");
            } else {
                out.println("<p>No tasks found.</p>");
            }
            out.println("<a href=\"./add.html\" >return to add </a>");
            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {
            out.println("Exception = " + e);
        }
    }

}
