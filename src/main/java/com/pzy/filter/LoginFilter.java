package com.pzy.filter;

import com.pzy.util.JsonUtil;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 登录拦截过滤器：没登录就不让访问首页、用户列表、退出登录
 * 页面请求（index.jsp / logout）→ 重定向回登录页
 * 接口请求（userList）→ 返回 JSON 提示未登录
 */
@WebFilter(urlPatterns = {"/index.jsp", "/userList", "/logout"})
public class LoginFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // 页面禁止浏览器缓存：退出登录后按“后退”不会看到缓存的旧页面
        resp.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
        resp.setHeader("Pragma", "no-cache");

        // 取 session 里的登录用户（不新建 session）
        HttpSession session = req.getSession(false);
        Object loginUser = null;
        if (session != null) {
            loginUser = session.getAttribute("loginUser");
        }

        // 没登录：拦下来
        if (loginUser == null) {
            String uri = req.getRequestURI();
            if (uri.endsWith("/userList")) {
                JsonUtil.write(resp, JsonUtil.fail("未登录或登录已过期，请重新登录"));
            } else {
                resp.sendRedirect(req.getContextPath() + "/login.jsp");
            }
            return;
        }

        // 已登录：放行
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}
