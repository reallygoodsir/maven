package users.servlets;

import users.model.User;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class PaymentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User user = new User(1);
        resp.setContentType("text/html");
        resp.getWriter().println("<h1>User payment id: " + user.getId() + "</h1>");
    }
}
