package com.exam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExamSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExamSystemApplication.class, args);
        System.out.println("========================================");
        System.out.println("  在线刷题系统启动成功!");
        System.out.println("  访问地址: http://localhost:8080");
        System.out.println("  管理员账号: admin / admin123");
        System.out.println("  测试账号: student / 123456");
        System.out.println("========================================");
    }
}
