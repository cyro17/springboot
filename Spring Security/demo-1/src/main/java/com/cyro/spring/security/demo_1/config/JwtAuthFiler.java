package com.cyro.spring.security.demo_1.config;

import com.cyro.spring.security.demo_1.models.User;
import com.cyro.spring.security.demo_1.repository.UserRepo;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthFiler extends OncePerRequestFilter {
  private final JwtUtil  jwtUtil;
  private final UserRepo userRepo;

  @Override
  protected boolean shouldNotFilter(HttpServletRequest request) {
    return request.getServletPath().startsWith("/auth/");
  }


  @Override
  protected void doFilterInternal(HttpServletRequest request,
                                  HttpServletResponse response,
                                  FilterChain filterChain) throws ServletException, IOException {

    try {
      // 1. get the token header
      final String header = request.getHeader("Authorization");

      if (header == null && !header.startsWith("Bearer ")) {
        filterChain.doFilter(request, response);
      }
      // 2. extract token from token header
      String token = header.substring(7);
      // 3. get username from token
      String username = jwtUtil.gerUsernameFromToken(token);

      // 4. now check and generate a UserPassword authentication token and set it into security context
      //    holder.

      if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
        User user = userRepo.findByUsername(username);
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
            user, null, user.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authentication);
      }
      filterChain.doFilter(request, response);

    } catch (Exception e) {
      throw new RuntimeException(e);
    }


  }

}
