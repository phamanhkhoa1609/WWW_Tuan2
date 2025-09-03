package edu.fit.iuh.bai4;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Danh sách user giả lập
        List<User> users = new ArrayList<>();
        users.add(new User(1, "Nguyen Van A", "a@example.com"));
        users.add(new User(2, "Tran Thi B", "b@example.com"));
        users.add(new User(3, "Le Van C", "c@example.com"));

        // Dùng Jackson để chuyển Object -> JSON
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(users);

        // Set response
        resp.setContentType("application/json;charset=UTF-8");
        resp.getWriter().write(json);
    }
}
