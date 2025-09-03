package iuh.fit.se.bai1;

import jakarta.servlet.*;
import java.io.IOException;
import java.io.PrintWriter;

public class ResponseFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        // Gọi tiếp servlet
        chain.doFilter(request, response);

        // Sau khi servlet xử lý xong, chèn thêm nội dung
        PrintWriter out = response.getWriter();
        out.println("<br><i>[ResponseFilter] -- Nội dung thêm từ Filter</i>");
    }
}
