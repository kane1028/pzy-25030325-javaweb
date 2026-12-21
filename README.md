# 用户管理系统（JavaWeb 实训项目）

《JavaWeb应用开发》课程实训项目 —— 基于 **JSP + jQuery(Ajax) + Servlet + JDBC + MySQL** 的用户管理系统

- 姓名：蒲正艺
- 学号：25030325
- 班级：软件技术2502

## 功能清单

| 模块 | 说明 |
| --- | --- |
| 用户注册 | 用户名、密码、再次输入密码、邮箱；后端校验格式、两次密码一致、用户名查重，密码 MD5 加密后存入 MySQL |
| 用户登录 | 用户名、密码、验证码；校验通过后把登录状态写入 session，前端跳转首页 |
| 验证码 | `CaptchaServlet` 用 Java2D 生成 4 位图片验证码，答案存 session，校验一次后立即失效，点击图片可刷新 |
| 忘记密码 | 用户名 + 注册邮箱匹配后重置密码（新密码同样 MD5 加密） |
| 首页 | 欢迎当前登录用户，Ajax 请求 `/userList` 渲染用户列表（不显示密码），可退出登录 |
| 编码过滤器 | `EncodingFilter` 拦截所有请求，统一 UTF-8，防止中文乱码 |
| 登录拦截过滤器 | `LoginFilter` 拦截 `index.jsp`、`/userList`、`/logout`，未登录访问页面会跳回登录页，访问接口返回 JSON 提示 |

所有后端接口统一返回 JSON：成功 `{"code":1,"msg":"..."}`，失败 `{"code":0,"msg":"..."}`。

## 技术栈

- JDK 21、Tomcat 9（`javax.servlet` 4.0）、Maven（war 包）
- JSP、jQuery 3.7.1（本地文件，不用 CDN）、Ajax
- Servlet、Filter、JDBC（`PreparedStatement` 防 SQL 注入）、fastjson
- MySQL 8.0（库名 `javaweb_db`，表 `t_user`）

## 目录结构

```
pzy-25030325-javaweb
├── db/init.sql                       建库、建账号、建表、演示数据脚本
├── docs/screenshots/                 运行截图
├── pom.xml
└── src/main
    ├── java/com/pzy
    │   ├── entity/User.java          用户实体
    │   ├── dao/UserDao.java          用户表增删改查（JDBC）
    │   ├── util/DBUtil.java          数据库连接与关闭
    │   ├── util/MD5Util.java         密码 MD5 加密
    │   ├── util/JsonUtil.java        统一 JSON 响应
    │   ├── servlet/RegisterServlet.java   注册接口
    │   ├── servlet/LoginServlet.java      登录接口
    │   ├── servlet/ForgotServlet.java     忘记密码接口
    │   ├── servlet/CaptchaServlet.java    验证码图片
    │   ├── servlet/UserListServlet.java   用户列表接口
    │   ├── servlet/LogoutServlet.java     退出登录
    │   ├── filter/EncodingFilter.java     编码过滤器
    │   └── filter/LoginFilter.java        登录拦截过滤器
    └── webapp
        ├── login.jsp / register.jsp / forgot.jsp / index.jsp
        ├── static/css/style.css
        ├── static/js/jquery-3.7.1.min.js
        └── WEB-INF/web.xml
```

## 数据库设计

```sql
CREATE DATABASE javaweb_db DEFAULT CHARACTER SET utf8mb4;

CREATE TABLE t_user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(30) NOT NULL UNIQUE,
    password VARCHAR(64) NOT NULL,      -- 存 MD5 后的密码
    email VARCHAR(60) NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

初始化：`mysql -uroot -p < db/init.sql`

脚本会创建数据库 `javaweb_db`、专用账号 `javaweb / javaweb123`（只对 `javaweb_db` 有权限）、表 `t_user` 以及演示账号 `admin / 123456`。

## 接口一览

| 地址 | 方法 | 参数 | 说明 |
| --- | --- | --- | --- |
| `/register` | POST | username, password, repassword, email | 注册 |
| `/login` | POST | username, password, code | 登录（code 为验证码） |
| `/captcha` | GET | - | 返回验证码图片 |
| `/forgot` | POST | username, email, newPassword, repassword | 重置密码 |
| `/userList` | GET | 需登录 | 返回用户列表 JSON |
| `/logout` | GET | 需登录 | 退出登录 |

## 运行方式

1. 执行 `db/init.sql` 初始化数据库；
2. 用 IDEA 打开本目录（自动识别为 Maven 项目，JDK 选 21），配置 Tomcat 9 运行，或执行 `mvn clean package` 后把 `target/javaweb.war` 复制到 Tomcat 的 `webapps/` 目录；
3. 浏览器访问 `http://localhost:8080/javaweb/`；
4. 测试账号：`admin / 123456`、`puzhengyi / abc123`（邮箱 `pzy@example.com`），也可以自己注册。

## 运行截图

登录页（含验证码）

![登录页](docs/screenshots/01-login.png)

注册页

![注册页](docs/screenshots/02-register.png)

注册成功提示（Ajax，不刷新页面）

![注册成功](docs/screenshots/04-register-success.png)

注册失败提示（用户名已存在）

![注册失败](docs/screenshots/05-register-error.png)

忘记密码页

![忘记密码](docs/screenshots/03-forgot.png)

登录后的首页（用户列表由 Ajax 加载）

![首页](docs/screenshots/06-index.png)
