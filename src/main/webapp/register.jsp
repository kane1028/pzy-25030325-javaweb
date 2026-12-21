<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>注册 - 用户管理系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
</head>
<body class="auth-page">

<div class="auth-card">
    <h1>用户注册</h1>
    <p class="sub">填写下面的信息创建账号</p>

    <div id="tip" class="tip"></div>

    <form id="registerForm">
        <label for="username">用户名</label>
        <input type="text" id="username" name="username" placeholder="3-16 位字母、数字或下划线" autocomplete="off">

        <label for="password">密码</label>
        <input type="password" id="password" name="password" placeholder="6-16 位密码" autocomplete="new-password">

        <label for="repassword">再次输入密码</label>
        <input type="password" id="repassword" name="repassword" placeholder="请再输入一次密码" autocomplete="new-password">

        <label for="email">邮箱</label>
        <input type="text" id="email" name="email" placeholder="用于找回密码，如 abc@example.com" autocomplete="off">

        <button type="button" id="registerBtn" class="btn">注 册</button>
    </form>

    <div class="links">
        <a href="${pageContext.request.contextPath}/login.jsp">已有账号？去登录</a>
    </div>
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
        $("#registerBtn").click(function () {
            var username = $("#username").val().trim();
            var password = $("#password").val();
            var repassword = $("#repassword").val();
            var email = $("#email").val().trim();

            // 前端先做一次简单校验（后端还会再校验一遍）
            if (username === "" || password === "" || repassword === "" || email === "") {
                showTip("请填写完整的注册信息");
                return;
            }
            if (password !== repassword) {
                showTip("两次输入的密码不一致");
                return;
            }

            $.post(ctx + "/register",
                { username: username, password: password, repassword: repassword, email: email },
                function (res) {
                    if (res.code === 1) {
                        showTip("注册成功，2 秒后跳转到登录页…", true);
                        setTimeout(function () {
                            location.href = ctx + "/login.jsp";
                        }, 2000);
                    } else {
                        showTip(res.msg);
                    }
                });
        });

        // 回车提交
        $("#registerForm input").keydown(function (e) {
            if (e.key === "Enter") {
                $("#registerBtn").click();
            }
        });
    });
</script>
</body>
</html>
