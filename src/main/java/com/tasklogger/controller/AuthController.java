package com.tasklogger.controller;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tasklogger.util.JwtUtil;
import com.tasklogger.util.SecurityUtil;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/auth/login")
    public String loginPage() {
        if (SecurityUtil.isAuthenticated()) {
            return "redirect:/task";
        }
        return "html/login";
    }

    @PostMapping("/auth/login")
    public String login(@RequestParam Map<String, Object> form, HttpServletResponse response, Model model) throws IOException {
        String username = form.get("username").toString();
        String password = form.get("password").toString();

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );

            if (authentication.isAuthenticated()) {
                String token = jwtUtil.generateToken(username);
                Cookie jwtCookie = new Cookie("jwt", token);
                jwtCookie.setHttpOnly(true);
                jwtCookie.setSecure(true);
                jwtCookie.setPath("/");
                jwtCookie.setMaxAge(24 * 60 * 60);
                jwtCookie.setAttribute("SameSite", "Strict");
                response.addCookie(jwtCookie);
                return "redirect:/task";
            }

        } catch (AuthenticationException e) {
            e.printStackTrace();
            return "redirect:/auth/login?error=true";
        }

        return "redirect:/auth/login?error=true";
    }
}
