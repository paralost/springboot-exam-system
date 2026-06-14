package com.exam.service;

import com.exam.entity.User;
import com.exam.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    
    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public User login(String username, String password, HttpSession session) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("用户名或密码错误");
        }
        
        User user = userOpt.get();
        // 明文密码验证
        if (!password.equals(user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }
        
        session.setAttribute("user_id", user.getId());
        session.setAttribute("username", user.getUsername());
        session.setAttribute("role", user.getRole().name().toLowerCase());
        session.setAttribute("nickname", user.getUsername());
        
        return user;
    }
    
    public User register(String username, String password) {
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("用户名已存在");
        }
        
        User user = new User();
        user.setUsername(username);
        user.setPassword(password); // 明文存储
        user.setRole(User.Role.User);
        
        return userRepository.save(user);
    }
    
    public void logout(HttpSession session) {
        session.invalidate();
    }
    
    public boolean isLoggedIn(HttpSession session) {
        return session.getAttribute("user_id") != null;
    }
    
    public boolean isAdmin(HttpSession session) {
        String role = (String) session.getAttribute("role");
        return "admin".equals(role);
    }
    
    public Integer getCurrentUserId(HttpSession session) {
        return (Integer) session.getAttribute("user_id");
    }
    
    public List<User> findAll() {
        return userRepository.findAll();
    }
    
    public User findById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }
    
    public User save(User user) {
        return userRepository.save(user);
    }
    
    public void deleteById(Integer id) {
        userRepository.deleteById(id);
    }
}
