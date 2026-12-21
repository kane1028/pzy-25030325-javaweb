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
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 登录接口：校验验证码 + 用户名密码，成功后把登录状态存进 session
 * 地址：POST /login
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String code = request.getParameter("code");

        // 1. 非空校验
        if (isBlank(username) || isBlank(password) || isBlank(code)) {
            JsonUtil.write(response, JsonUtil.fail("请填写用户名、密码和验证码"));
            return;
        }
        username = username.trim();

        // 2. 验证码校验（不区分大小写，且用一次就失效）
        HttpSession session = request.getSession();
        String sessionCode = (String) session.getAttribute("captcha");
        session.removeAttribute("captcha");
        if (sessionCode == null || !sessionCode.equalsIgnoreCase(code.trim())) {
            JsonUtil.write(response, JsonUtil.fail("验证码错误"));
            return;
        }

        // 3. 查询数据库校验用户名和密码
        User user = userDao.findByUsername(username);
        if (user == null || !user.getPassword().equals(MD5Util.md5(password))) {
            JsonUtil.write(response, JsonUtil.fail("用户名或密码错误"));
            return;
        }

        // 4. 登录成功，把用户名存进 session
        session.setAttribute("loginUser", user.getUsername());
        JsonUtil.write(response, JsonUtil.ok("登录成功"));
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        JsonUtil.write(response, JsonUtil.fail("请通过登录页面提交表单"));
    }

    private boolean isBlank(String text) {
        return text == null || text.trim().isEmpty();
    }
}
