<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>忘记密码 - 用户管理系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
</head>
<body class="auth-page">

<div class="auth-card">
    <h1>忘记密码</h1>
    <p class="sub">输入注册时的用户名和邮箱，即可重置密码</p>

    <div id="tip" class="tip"></div>

    <form id="forgotForm">
        <label for="username">用户名</label>
        <input type="text" id="username" name="username" placeholder="请输入注册时的用户名" autocomplete="off">

        <label for="email">注册邮箱</label>
        <input type="text" id="email" name="email" placeholder="请输入注册时填写的邮箱" autocomplete="off">

        <label for="newPassword">新密码</label>
        <input type="password" id="newPassword" name="newPassword" placeholder="6-16 位新密码" autocomplete="new-password">

        <label for="repassword">确认新密码</label>
        <input type="password" id="repassword" name="repassword" placeholder="请再输入一次新密码" autocomplete="new-password">

        <button type="button" id="forgotBtn" class="btn">重置密码</button>
    </form>

    <div class="links">
        <a href="${pageContext.request.contextPath}/login.jsp">想起来了？去登录</a>
        <a href="${pageContext.request.contextPath}/register.jsp">没有账号？去注册</a>
    </div>

    <p class="demo-hint">演示账号：admin / admin@example.com</p>
</div>

<script src="${pageContext.request.contextPath}/static/js/jquery-3.7.1.min.js"></script>
<script>
    var ctx = "${pageContext.request.contextPath}";

    function showTip(msg, isOk) {
        var $tip = $("#tip");
        $tip.text(msg);
        $tip.removeClass("ok err").addClass(isOk ? "ok" : "err").show();
    }

    $(function () {
        $("#forgotBtn").click(function () {
            var username = $("#username").val().trim();
            var email = $("#email").val().trim();
            var newPassword = $("#newPassword").val();
            var repassword = $("#repassword").val();

            if (username === "" || email === "" || newPassword === "" || repassword === "") {
                showTip("请填写完整的信息");
                return;
            }
            if (newPassword !== repassword) {
                showTip("两次输入的新密码不一致");
                return;
            }

            $.post(ctx + "/forgot",
                { username: username, email: email, newPassword: newPassword, repassword: repassword },
                function (res) {
                    if (res.code === 1) {
                        showTip("密码重置成功，2 秒后跳转到登录页…", true);
                        setTimeout(function () {
                            location.href = ctx + "/login.jsp";
                        }, 2000);
                    } else {
                        showTip(res.msg);
                    }
                });
        });

        // 回车提交
        $("#forgotForm input").keydown(function (e) {
            if (e.key === "Enter") {
                $("#forgotBtn").click();
            }
        });
    });
</script>
</body>
</html>
