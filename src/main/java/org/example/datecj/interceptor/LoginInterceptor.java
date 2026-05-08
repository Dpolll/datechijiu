package org.example.datecj.interceptor;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("loginTicket".equals(c.getName())) { // 有凭证
                    return "一串神秘代码".equals(c.getValue()); // 且凭证有效
                }
            }
        }

        response.sendRedirect("/login.html");
        return false;
    }
}
