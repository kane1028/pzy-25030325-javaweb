package com.pzy.servlet;

import com.pzy.dao.UserDao;
import com.pzy.entity.User;
import com.pzy.util.JsonUtil;
import com.pzy.util.MD5Util;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 注册接口：接收前端表单，校验后把用户存入数据库，返回 JSON
 * 地址：POST /register
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String repassword = request.getParameter("repassword");
        String email = request.getParameter("email");

        // 1. 非空校验
        if (isBlank(username) || isBlank(password) || isBlank(repassword) || isBlank(email)) {
            JsonUtil.write(response, JsonUtil.fail("请填写完整的注册信息"));
            return;
        }
        username = username.trim();
        email = email.trim();

        // 2. 格式校验
        if (!username.matches("[A-Za-z0-9_]{3,16}")) {
            JsonUtil.write(response, JsonUtil.fail("用户名需为 3-16 位字母、数字或下划线"));
            return;
        }
        if (password.length() < 6 || password.length() > 16) {
            JsonUtil.write(response, JsonUtil.fail("密码长度需为 6-16 位"));
            return;
        }
        if (!password.equals(repassword)) {
            JsonUtil.write(response, JsonUtil.fail("两次输入的密码不一致"));
            return;
        }
        if (!email.matches("^[A-Za-z0-9._-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+$")) {
            JsonUtil.write(response, JsonUtil.fail("邮箱格式不正确"));
            return;
        }

        // 3. 用户名查重
        if (userDao.findByUsername(username) != null) {
            JsonUtil.write(response, JsonUtil.fail("用户名已存在，请换一个"));
            return;
        }

        // 4. 密码加密后存入数据库
        User user = new User();
        user.setUsername(username);
        user.setPassword(MD5Util.md5(password));
        user.setEmail(email);

        if (userDao.addUser(user)) {
            JsonUtil.write(response, JsonUtil.ok("注册成功"));
        } else {
            JsonUtil.write(response, JsonUtil.fail("注册失败，请稍后再试"));
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        JsonUtil.write(response, JsonUtil.fail("请通过注册页面提交表单"));
    }

    private boolean isBlank(String text) {
        return text == null || text.trim().isEmpty();
    }
}
