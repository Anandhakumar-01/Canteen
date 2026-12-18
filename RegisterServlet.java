
package Canteen;

import java.io.*;
import java.util.Date;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("customerName");
        String reg = request.getParameter("regNo");
        String email = request.getParameter("email");
        String item = request.getParameter("item");
        String quantity = request.getParameter("quantity");
        String payment = request.getParameter("payment");
        String[] addons = request.getParameterValues("addons");
        String instructions = request.getParameter("instructions");

        if (name == null || name.trim().isEmpty())
            name = "Not specified";

        if (reg == null || reg.trim().isEmpty())
            reg = "Not specified";

        if (email == null || email.trim().isEmpty())
            email = "Not specified";

        if (item == null || item.trim().isEmpty())
            item = "Not specified";

        if (quantity == null || quantity.trim().isEmpty())
            quantity = "Not specified";

        if (payment == null || payment.trim().isEmpty())
            payment = "Not specified";

        String addonList = "Not specified";

        if (addons != null && addons.length > 0) {
            addonList = String.join(", ", addons);
        }

        if (instructions == null || instructions.trim().isEmpty())
            instructions = "Not specified";

        out.println("<html><body>");

        out.println("<h2>Canteen Order Details</h2>");

        out.println("<table border='1' cellpadding='10'>");

        out.println("<tr><td>Customer Name</td><td>" + name + "</td></tr>");
        out.println("<tr><td>Register Number</td><td>" + reg + "</td></tr>");
        out.println("<tr><td>Email</td><td>" + email + "</td></tr>");
        out.println("<tr><td>Food Item</td><td>" + item + "</td></tr>");
        out.println("<tr><td>Quantity</td><td>" + quantity + "</td></tr>");
        out.println("<tr><td>Payment Mode</td><td>" + payment + "</td></tr>");
        out.println("<tr><td>Add-ons</td><td>" + addonList + "</td></tr>");
        out.println("<tr><td>Instructions</td><td>" + instructions + "</td></tr>");

        out.println("</table>");

        out.println("<p>Request Method: POST</p>");

        out.println("<hr>");
        
        out.println("</body></html>");
    }
}
