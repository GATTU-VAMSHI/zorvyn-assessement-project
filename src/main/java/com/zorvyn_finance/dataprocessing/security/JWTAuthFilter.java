package com.zorvyn_finance.dataprocessing.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
@AllArgsConstructor
public class JWTAuthFilter extends OncePerRequestFilter {
    private CustomUserDetailsService customUserDetailsService;
    private JWTokenProvider jwTokenProvider;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token=getToken(request);

        if(token!=null && jwTokenProvider.validateToken(token)){
            String email= jwTokenProvider.getEmailFromToken(token);
            UserDetails userDetails=customUserDetailsService.loadUserByUsername(email);
            UsernamePasswordAuthenticationToken authentication=
                    new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        filterChain.doFilter(request,response);
    }

    private String getToken(HttpServletRequest request){
        String token=request.getHeader("Authorization");
        if(token !=null && !token.isBlank() && token.startsWith("Bearer ")){
            return token.substring(7,token.length());
        }
        return null;
    }


}
