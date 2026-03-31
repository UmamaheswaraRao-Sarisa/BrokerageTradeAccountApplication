package com.broker.broker_auth_service.Security;

import com.broker.broker_auth_service.Utility.JwtUtility;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;
import jakarta.servlet.Filter;

@Component
public class JwtFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        String path = req.getRequestURI();

        if(path.contains("/auth/login")||path.contains("/auth/register")){
            chain.doFilter(request, response);
            return;
        }

        String authHeader = req.getHeader("Authorization");

        if(authHeader == null || authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);

        try {
                    String username = JwtUtility.extractUsername(token);
                    System.out.println("Authenticated user: " + username);
        } catch(Exception e) {
                    throw new RuntimeException("Invalid token");
        }
        chain.doFilter(request, response);
    }

}
