package com.univest.task_tracker.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {//tells spring that run this once for each request

    private final JwtService jwtService;//weneed these two 
    private final CustomUserDetailsService userDetailsService;

    public JwtAuthenticationFilter(
            JwtService jwtService,//these will be stored in constructor and later wil be used
            CustomUserDetailsService userDetailsService) {

        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override//this is amin method when a reqquest comes in first we will get request then reponse then later filter chains
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");//get header

        // No token
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);//tells if there is no token then just let request comes threough filter chain as auth/login and auth /register are public
            return;
        }

        String token = authHeader.substring(7);// as bearrer is 7 words

        String username = jwtService.extractUsername(token);

        if (username != null &&
                SecurityContextHolder.getContext().getAuthentication() == null) {//we need to make sure username is not null and like there is no same username already evrified in securitycontext

            UserDetails userDetails =
                    userDetailsService.loadUserByUsername(username);//checks data from database

            if (jwtService.isTokenValid(token, userDetails)) {//it comapres both

                UsernamePasswordAuthenticationToken authentication =//if they are same it creates an authentication object
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );
//this adds request type details in authentication object
                authentication.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request)
                );

                SecurityContextHolder.getContext()
                        .setAuthentication(authentication);//add authentication object in context
            }
        }

        filterChain.doFilter(request, response);//our filter is complete let our request comes to next filter controller
    }
}