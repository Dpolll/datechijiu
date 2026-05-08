package org.example.datecj.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.datecj.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {
    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/123")
    public String hi(@RequestBody Map<String, String> data, HttpServletResponse resp) {
        String username = data.get("username");
        String password = data.get("password");
        return authenticationService.login(username, password, resp);
    }

    @GetMapping("/logout")
    public String logout(HttpServletResponse resp) {
        return authenticationService.logout(resp);
    }

    @GetMapping("/checkLogin")
    public String checkLogin(HttpServletRequest req) {
        return authenticationService.checkLogin(req);
    }
}
