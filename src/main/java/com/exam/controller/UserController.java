package com.exam.controller;

import com.exam.config.Result;
import com.exam.entity.User;
import com.exam.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
public class UserController {
    private final UserService userService;
    
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    @RequestMapping(value = "/login.php", method = {RequestMethod.GET, RequestMethod.POST})
    public Result<?> login(@RequestParam String username, 
                          @RequestParam String password, 
                          HttpSession session) {
        try {
            User user = userService.login(username, password, session);
            Map<String, Object> data = new HashMap<>();
            data.put("role", user.getRole().name().toLowerCase());
            data.put("username", user.getUsername());
            data.put("nickname", user.getUsername());
            return Result.success("登录成功", data);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    @RequestMapping(value = "/register.php", method = {RequestMethod.GET, RequestMethod.POST})
    public Result<?> register(@RequestParam String username, 
                             @RequestParam String password) {
        try {
            userService.register(username, password);
            return Result.success("注册成功，请登录");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    @GetMapping("/logout.php")
    public Result<?> logout(HttpSession session) {
        userService.logout(session);
        return Result.success("退出成功");
    }
    
    @GetMapping("/checkLogin.php")
    public Result<?> checkLogin(HttpSession session) {
        if (userService.isLoggedIn(session)) {
            Map<String, Object> data = new HashMap<>();
            data.put("username", session.getAttribute("username"));
            // ✅ 修复：统一转小写 admin/user，解决大小写不匹配问题
            Object roleObj = session.getAttribute("role");
            String role = roleObj != null ? roleObj.toString().toLowerCase() : "user";
            data.put("role", role);
            return Result.success("已登录", data);
        }
        return Result.error(401, "未登录");
    }
}