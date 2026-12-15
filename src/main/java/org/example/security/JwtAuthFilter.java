package org.example.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.service.UserDetailsServiceImpl;
import org.example.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
      final String authHeader = request.getHeader("Authorization");
      String userName = null;
      String token = null;

      if(authHeader != null && authHeader.startsWith("Bearer "))
      {
          token = authHeader.substring(7); //returns a string from 8th position. eg: we have token
          // "Bearer etfrghfhgjghv", then first 7 letters "Bearer " will be ignored
          try{
              userName = jwtUtil.extractUsername(token);
          }
          catch(Exception e)
          {
              System.out.println("Error extracting username from JWT token");
          }
      }
      else{
          System.out.println("JWT token doesnt begin with bearer string");
      }
      if (userName!= null && SecurityContextHolder.getContext().getAuthentication() == null)
      {
          var userDetails = userDetailsService.loadUserByUsername(userName);
          if(jwtUtil.validateToken(token, userDetails.getUsername()))
          {
              var authenticationToken = new UsernamePasswordAuthenticationToken(
                      userDetails, null, userDetails.getAuthorities());
              authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
              SecurityContextHolder.getContext().setAuthentication(authenticationToken);
          }
      }
       filterChain.doFilter(request,response);
    }
}
