package org.example.datecj.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.datecj.entity.User;
import org.example.datecj.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class AuthenticationService {
    @Autowired
    private UserMapper userMapper;
    public String login(String username, String password, HttpServletResponse resp) {
        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            return "用户名和密码不能为空";
        }

        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, username);
        User user = userMapper.selectOne(queryWrapper);

        if (user == null) {
            return "用户不存在";
        }

        if (password.equals(user.getPassword())) {
            Cookie cookie = new Cookie("loginTicket", "一串神秘代码");
            cookie.setMaxAge(3600); // 1小时有效
            cookie.setPath("/");
            resp.addCookie(cookie);
            return "登录成功 + 索引码";
        }

        return "用户名或密码错误";
    }

    public String logout(HttpServletResponse resp){
        Cookie cookie =new Cookie("loginTicket","");
        cookie.setMaxAge(0);
        cookie.setPath("/");
        resp.addCookie(cookie);
        return "已退出";
    }

    public String checkLogin(HttpServletRequest req){
        Cookie[] cookies = req.getCookies();
        if (cookies !=null){
            for (Cookie c: cookies){
                if ("loginTicket".equals(c.getName())){
                    if ("一串神秘代码".equals(c.getValue())){
                        return "yes";
                    }
                }
            }
        }
        return "no";
    }


}
