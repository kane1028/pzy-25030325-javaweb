<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>首页 - 用户管理系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
</head>
<body class="main-page">

<header class="topbar">
    <div class="brand">用户管理系统</div>
    <div class="user-box">
        <span>你好，<strong>${sessionScope.loginUser}</strong></span>
        <a class="logout" href="${pageContext.request.contextPath}/logout">退出登录</a>
    </div>
</header>

<main class="container">
    <section class="panel">
        <div class="panel-head">
            <h2>用户列表</h2>
            <span class="count" id="count">共 0 位用户</span>
        </div>
        <table class="user-table">
            <thead>
            <tr>
                <th>编号</th>
                <th>用户名</th>
                <th>邮箱</th>
                <th>注册时间</th>
            </tr>
            </thead>
            <tbody id="userBody">
            <tr><td colspan="4" class="empty">正在加载…</td></tr>
            </tbody>
        </table>
    </section>

    <section class="panel note">
        <h2>系统说明</h2>
        <p>本系统是《JavaWeb应用开发》实训项目，前端使用 JSP + jQuery + Ajax，后端使用 Servlet + JDBC，数据保存在本机 MySQL 的 <code>javaweb_db</code> 库中。</p>
        <p>已实现功能：用户注册、用户登录（含验证码）、忘记密码、用户列表、退出登录；带编码过滤器和登录拦截过滤器。</p>
    </section>
</main>

<script src="${pageContext.request.contextPath}/static/js/jquery-3.7.1.min.js"></script>
<script>
    var ctx = "${pageContext.request.contextPath}";

    $(function () {
        // 页面加载后用 Ajax 请求 /userList，把用户渲染到表格里
        $.get(ctx + "/userList", function (res) {
            if (res.code !== 1) {
                location.href = ctx + "/login.jsp";
                return;
            }

            var $body = $("#userBody");
            $body.empty();
            $("#count").text("共 " + res.count + " 位用户");

            if (res.data.length === 0) {
                $body.append('<tr><td colspan="4" class="empty">暂无用户</td></tr>');
                return;
            }

            // 用 text() 写入，避免把数据当成 HTML 执行
            for (var i = 0; i < res.data.length; i++) {
                var u = res.data[i];
                var $tr = $("<tr></tr>");
                $tr.append($("<td></td>").text(u.id));
                $tr.append($("<td></td>").text(u.username));
                $tr.append($("<td></td>").text(u.email));
                $tr.append($("<td></td>").text(u.createTime));
                $body.append($tr);
            }
        });
    });
</script>
</body>
</html>
