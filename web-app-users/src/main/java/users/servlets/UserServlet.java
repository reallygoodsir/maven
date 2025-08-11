package users.servlets;

import users.model.User;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class UserServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User user = new User(2);
        resp.setContentType("text/html");
        resp.getWriter().println("<h1>User id: " + user.getId() + "</h1>");
    }
}
