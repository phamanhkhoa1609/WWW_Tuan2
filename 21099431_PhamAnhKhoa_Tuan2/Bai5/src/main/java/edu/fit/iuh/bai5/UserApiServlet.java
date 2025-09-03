package edu.fit.iuh.bai5;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/api/users/*")
public class UserApiServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private List<User> users = new ArrayList<>();
    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public void init() throws ServletException {
        // dữ liệu mẫu
        users.add(new User(1, "Nguyen", "An", LocalDate.of(2000, 1, 10)));
        users.add(new User(2, "Tran", "Binh", LocalDate.of(1999, 5, 20)));
        users.add(new User(3, "Le", "Cuong", LocalDate.of(2001, 3, 15)));
    }

    // GET /api/users  hoặc  GET /api/users/{id}
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");

        String pathInfo = req.getPathInfo(); // null hoặc /{id}
        if (pathInfo == null || pathInfo.equals("/")) {
            // trả về danh sách
            mapper.writeValue(resp.getWriter(), users);
        } else {
            try {
                int id = Integer.parseInt(pathInfo.substring(1));
                User user = users.stream()
                        .filter(u -> u.getId() == id)
                        .findFirst()
                        .orElse(null);
                if (user != null) {
                    mapper.writeValue(resp.getWriter(), user);
                } else {
                    resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    resp.getWriter().write("{\"error\":\"User not found\"}");
                }
            } catch (NumberFormatException e) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write("{\"error\":\"Invalid ID\"}");
            }
        }
    }

    // POST /api/users
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User newUser = mapper.readValue(req.getReader(), User.class);
        newUser.setId(users.size() + 1); // fake auto id
        users.add(newUser);

        resp.setContentType("application/json;charset=UTF-8");
        resp.setStatus(HttpServletResponse.SC_CREATED);
        mapper.writeValue(resp.getWriter(), newUser);
    }

    // PUT /api/users/{id}
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            int id = Integer.parseInt(pathInfo.substring(1));
            User updateUser = mapper.readValue(req.getReader(), User.class);

            User existing = users.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
            if (existing != null) {
                existing.setFirstName(updateUser.getFirstName());
                existing.setLastName(updateUser.getLastName());
                existing.setDob(updateUser.getDob());

                resp.setContentType("application/json;charset=UTF-8");
                mapper.writeValue(resp.getWriter(), existing);
            } else {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    // DELETE /api/users/{id}
    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            int id = Integer.parseInt(pathInfo.substring(1));
            User existing = users.stream().filter(u -> u.getId() == id).findFirst().orElse(null);

            if (existing != null) {
                users.remove(existing);
                resp.setStatus(HttpServletResponse.SC_NO_CONTENT); // 204
            } else {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
