package iuh.fit.se.bai1;

import jakarta.servlet.*;
import java.io.IOException;
import java.time.LocalDateTime;

public class LoggingFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {
        System.out.println("[LoggingFilter] Request received at " + LocalDateTime.now());
        chain.doFilter(request, response);
    }
}
