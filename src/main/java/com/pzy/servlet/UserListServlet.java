package com.pzy.servlet;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.pzy.dao.UserDao;
import com.pzy.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 用户列表接口：首页用 Ajax 请求它，拿到全部用户（不含密码）
 * 地址：GET /userList （需要登录，由 LoginFilter 拦截）
 */
@WebServlet("/userList")
public class UserListServlet extends HttpServlet {

    private UserDao userDao = new UserDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<User> list = userDao.findAll();

        JSONArray array = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            User user = list.get(i);
            JSONObject item = new JSONObject();
            item.put("id", user.getId());
            item.put("username", user.getUsername());
            item.put("email", user.getEmail());
            item.put("createTime", user.getCreateTime());
            array.add(item);
        }

        JSONObject result = new JSONObject();
        result.put("code", 1);
        result.put("msg", "查询成功");
        result.put("count", list.size());
        result.put("data", array);

        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(result.toJSONString());
    }
}
