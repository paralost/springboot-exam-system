# Spring Boot 在线刷题系统 (H2零配置版)

## 项目简介
本项目是基于 Spring Boot 3.x + H2 内存数据库开发的在线刷题系统，完整移植了原PHP版本的所有功能。

**零配置特性**: 无需安装任何数据库，直接启动即可使用！

## 技术栈
- **后端框架**: Spring Boot 3.2.0
- **ORM框架**: Spring Data JPA
- **默认数据库**: H2 内存数据库（零配置）
- **可选数据库**: MySQL 8.0+
- **前端**: 纯HTML + JavaScript（复用原PHP版本前端）
- **构建工具**: Maven
- **JDK版本**: Java 17+

## 功能特性

### 用户功能
- ✅ 用户注册/登录/登出（基于Session管理）
- ✅ 4种刷题模式：
  - 随机刷题
  - 分章节刷题
  - 错题刷题
  - 收藏刷题
- ✅ 提交答案自动判分
- ✅ 答题实时统计
- ✅ 错题本功能
- ✅ 题目收藏功能
- ✅ 答题历史记录

### 管理员功能
- ✅ 题目管理（增删改查）
- ✅ 章节管理
- ✅ 用户管理
- ✅ 题目CSV批量导入

## 环境要求
- JDK 17 或更高版本
- Maven 3.6+

**注意**: 无需安装MySQL或其他数据库！

## 快速开始（H2零配置版）

### 1. 直接启动项目
无需任何数据库配置，直接运行即可！

```bash
# 编译并运行项目
mvn spring-boot:run

# 或先打包再运行
mvn clean package
java -jar target/springboot-exam-system-1.0.0.jar
```

### 2. 访问系统
启动成功后访问：
- **系统首页**: http://localhost:8080
- **H2数据库控制台**: http://localhost:8080/h2-console

### 默认账号（自动初始化）
- **管理员**: admin / admin123
- **测试用户**: student / 123456

### H2控制台登录信息
- JDBC URL: `jdbc:h2:mem:exam_system`
- 用户名: `sa`
- 密码: （留空）

## 切换到MySQL数据库（可选）

如需切换到MySQL数据库，编辑 `src/main/resources/application.properties`：

1. 注释掉H2配置部分
2. 取消MySQL配置部分的注释
3. 修改为你的MySQL连接信息

```properties
# 注释掉H2配置
# spring.datasource.url=jdbc:h2:mem:exam_system...

# 启用MySQL配置
spring.datasource.url=jdbc:mysql://localhost:3306/exam_system?...
spring.datasource.username=root
spring.datasource.password=你的密码
```

然后执行 `sql/init.sql` 脚本初始化MySQL数据库。

## 项目结构

```
springboot-exam-system/
├── src/
│   └── main/
│       ├── java/com/exam/
│       │   ├── ExamSystemApplication.java    # 启动类
│       │   ├── config/                       # 配置类
│       │   │   ├── WebConfig.java           # CORS配置
│       │   │   └── Result.java              # 统一返回结果
│       │   ├── controller/                   # 控制层（支持GET+POST）
│       │   │   ├── UserController.java
│       │   │   ├── QuestionController.java
│       │   │   ├── ExamController.java
│       │   │   └── AdminController.java
│       │   ├── entity/                       # 实体类（无Lombok）
│       │   │   ├── User.java
│       │   │   ├── Question.java
│       │   │   ├── Chapter.java
│       │   │   ├── AnswerRecord.java
│       │   │   └── Favorite.java
│       │   ├── repository/                   # 数据访问层
│       │   └── service/                      # 业务逻辑层
│       └── resources/
│           ├── application.properties        # 配置文件（H2默认）
│           ├── schema.sql                    # H2建表脚本
│           ├── data.sql                      # H2初始化数据
│           └── static/                       # 前端静态页面
├── sql/
│   └── init.sql                              # MySQL数据库初始化脚本
├── pom.xml                                   # Maven依赖配置
└── README.md                                 # 说明文档
```

## API接口说明

所有接口同时支持GET和POST请求，与原PHP版本保持一致：

| 接口 | 方法 | 说明 |
|------|------|------|
| /login.php | GET/POST | 用户登录 |
| /register.php | GET/POST | 用户注册 |
| /logout.php | GET | 用户登出 |
| /checkLogin.php | GET | 检查登录状态 |
| /getQuestionList.php | GET | 获取题目列表 |
| /getQuestionDetail.php | GET | 获取题目详情 |
| /getChapters.php | GET | 获取章节列表 |
| /submitAnswer.php | GET/POST | 提交答案 |
| /getStats.php | GET | 获取答题统计 |
| /getRecords.php | GET | 获取答题记录 |
| /favorite.php | GET/POST | 收藏/取消收藏 |
| /admin_question.php | GET/POST | 题目管理 |
| /admin_chapter.php | GET/POST | 章节管理 |
| /admin_user.php | GET/POST | 用户管理 |
| /csv_import.php | POST | CSV批量导入 |

## 特殊说明

1. **零配置启动**: 使用H2内存数据库，启动自动建表、自动插入初始化数据
2. **无Lombok依赖**: 所有Entity类手写getter/setter/toString
3. **密码明文存储**: 用户密码和数据库配置密码均采用明文存储
4. **HTTP方法兼容**: 所有核心接口同时支持GET和POST请求
5. **Session管理**: 基于HttpSession实现用户状态管理
6. **前端复用**: 完全复用原PHP版本的HTML前端页面

## 版本信息

- 版本: v2.0.0 (H2零配置版)
- 更新日期: 2026-06-15
- 更新内容:
  - 添加H2内存数据库支持，实现零配置启动
  - 所有接口同时支持GET和POST请求
  - 完全移除Lombok依赖
  - 项目启动自动初始化数据库
