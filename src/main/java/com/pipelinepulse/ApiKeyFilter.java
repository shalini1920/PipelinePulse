
package com.pipelinepulse;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Component
public class ApiKeyFilter extends OncePerRequestFilter {

    @Value("${app.api.key:}")
    private String apiKey;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getServletPath();

        boolean protectedEndpoint =
                "POST".equalsIgnoreCase(request.getMethod()) &&
                (
                    "/api/jenkins/build".equals(path) ||
                    "/api/builds".equals(path) ||
                    "/api/deployments".equals(path)
                );

        if (protectedEndpoint) {

            String suppliedKey = request.getHeader("X-API-KEY");

            if (apiKey == null || apiKey.isBlank() ||
                    suppliedKey == null ||
                    !MessageDigest.isEqual(
                        apiKey.getBytes(StandardCharsets.UTF_8),
                        suppliedKey.getBytes(StandardCharsets.UTF_8)
                    )) {

                response.sendError(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Invalid or missing API key"
                );
                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}
