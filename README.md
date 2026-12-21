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
