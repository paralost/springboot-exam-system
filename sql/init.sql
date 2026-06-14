-- ========================================
-- Spring Boot 在线刷题系统 - 数据库初始化脚本
-- ========================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS exam_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE exam_system;

-- ========================================
-- 用户表
-- ========================================
DROP TABLE IF EXISTS users;
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL COMMENT '明文存储',
    role ENUM('Admin', 'User') NOT NULL DEFAULT 'User',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 插入默认用户
INSERT INTO users (username, password, role) VALUES
('admin', 'admin123', 'Admin'),
('student', '123456', 'User');

-- ========================================
-- 题目表
-- ========================================
DROP TABLE IF EXISTS questions;
CREATE TABLE questions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title TEXT NOT NULL,
    type ENUM('single', 'multiple') NOT NULL DEFAULT 'single',
    option_a VARCHAR(255) NOT NULL,
    option_b VARCHAR(255) NOT NULL,
    option_c VARCHAR(255) NOT NULL,
    option_d VARCHAR(255) NOT NULL,
    answer VARCHAR(10) NOT NULL,
    tag VARCHAR(100) DEFAULT '',
    chapter VARCHAR(100) DEFAULT '',
    error_count INT DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 插入示例题目
INSERT INTO questions (title, type, option_a, option_b, option_c, option_d, answer, tag, chapter) VALUES
('软件测试的目的是什么？', 'single', '发现程序中的错误', '证明程序正确', '评估软件性能', '验证软件兼容性', 'A', '基础', '软件测试基础'),
('以下哪些属于黑盒测试方法？', 'multiple', '等价类划分', '边界值分析', '语句覆盖', '判定覆盖', 'AB', '方法', '测试用例设计'),
('单元测试通常由谁来执行？', 'single', '测试工程师', '开发工程师', '产品经理', '运维工程师', 'B', '基础', '软件测试基础'),
('HTTP状态码200表示什么？', 'single', '重定向', '请求成功', '服务器错误', '未找到资源', 'B', 'HTTP', '网络协议'),
('MySQL中用于查询数据的关键字是？', 'single', 'INSERT', 'UPDATE', 'SELECT', 'DELETE', 'C', 'SQL', '数据库基础'),
('以下哪些是Java的基本数据类型？', 'multiple', 'int', 'String', 'boolean', 'Integer', 'AC', 'Java', 'Java基础'),
('Spring Boot的核心特点是什么？', 'single', '需要手动配置XML', '自动配置', '不支持嵌入式服务器', '不能独立运行', 'B', 'Spring', 'Spring Boot'),
('Git中用于提交代码的命令是？', 'single', 'git pull', 'git push', 'git commit', 'git clone', 'C', 'Git', '版本控制'),
('Linux中查看当前目录的命令是？', 'single', 'cd', 'ls', 'pwd', 'mkdir', 'B', 'Linux', 'Linux基础'),
('RESTful API中GET方法用于什么操作？', 'single', '创建资源', '删除资源', '获取资源', '更新资源', 'C', 'API', '接口测试');

-- ========================================
-- 章节表
-- ========================================
DROP TABLE IF EXISTS chapters;
CREATE TABLE chapters (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    sort_order INT DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO chapters (name, sort_order) VALUES
('软件测试基础', 1),
('测试用例设计', 2),
('网络协议', 3),
('数据库基础', 4),
('Java基础', 5),
('Spring Boot', 6),
('版本控制', 7),
('Linux基础', 8),
('接口测试', 9);

-- ========================================
-- 答题记录表
-- ========================================
DROP TABLE IF EXISTS answer_records;
CREATE TABLE answer_records (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    question_id INT NOT NULL,
    user_answer VARCHAR(10) NOT NULL,
    is_correct TINYINT(1) NOT NULL DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ========================================
-- 收藏表
-- ========================================
DROP TABLE IF EXISTS favorites;
CREATE TABLE favorites (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    question_id INT NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_user_question (user_id, question_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ========================================
-- 完成提示
-- ========================================
SELECT '数据库初始化完成！' AS message;
SELECT '默认管理员账号: admin / admin123' AS admin_account;
SELECT '默认测试账号: student / 123456' AS test_account;
