
package Canteen;

import java.io.*;
import java.util.Date;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response) throws IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();

            out.println("<html><body>");

            out.println("<h2>Invalid username or password</h2>");

            out.println("<a href='login.html'>Try Again</a>");

            out.println("<hr>");
           

            out.println("</body></html>");
        }
    }
}
