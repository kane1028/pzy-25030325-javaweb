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
 * 忘记密码接口：用户名 + 注册邮箱匹配后，把密码重置为新密码
 * 地址：POST /forgot
 */
@WebServlet("/forgot")
public class ForgotServlet extends HttpServlet {

    private UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String newPassword = request.getParameter("newPassword");
        String repassword = request.getParameter("repassword");

        // 1. 非空校验
        if (isBlank(username) || isBlank(email) || isBlank(newPassword) || isBlank(repassword)) {
            JsonUtil.write(response, JsonUtil.fail("请填写完整的信息"));
            return;
        }
        username = username.trim();
        email = email.trim();

        // 2. 格式校验
        if (newPassword.length() < 6 || newPassword.length() > 16) {
            JsonUtil.write(response, JsonUtil.fail("新密码长度需为 6-16 位"));
            return;
        }
        if (!newPassword.equals(repassword)) {
            JsonUtil.write(response, JsonUtil.fail("两次输入的新密码不一致"));
            return;
        }

        // 3. 用用户名 + 邮箱核对身份
        User user = userDao.findByUsernameAndEmail(username, email);
        if (user == null) {
            // 不区分“用户不存在”和“邮箱不对”，统一提示
            JsonUtil.write(response, JsonUtil.fail("用户名与注册邮箱不匹配"));
            return;
        }

        // 4. 更新密码（加密后存库）
        if (userDao.updatePassword(username, MD5Util.md5(newPassword))) {
            JsonUtil.write(response, JsonUtil.ok("密码重置成功，请用新密码登录"));
        } else {
            JsonUtil.write(response, JsonUtil.fail("密码重置失败，请稍后再试"));
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        JsonUtil.write(response, JsonUtil.fail("请通过忘记密码页面提交表单"));
    }

    private boolean isBlank(String text) {
        return text == null || text.trim().isEmpty();
    }
}
