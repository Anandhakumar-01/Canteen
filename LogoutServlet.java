
package Canteen;

import java.io.*;
import java.util.Date;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) throws IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        out.println("<h2>You have logged out successfully</h2>");

        out.println("<a href='login.html'>Login Again</a>");

        out.println("<hr>");
        

        out.println("</body></html>");
    }
}
