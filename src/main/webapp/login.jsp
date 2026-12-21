<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>登录 - 用户管理系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
</head>
<body class="auth-page">

<div class="auth-card">
    <h1>用户管理系统</h1>
    <p class="sub">欢迎回来，请先登录</p>

    <div id="tip" class="tip"></div>

    <form id="loginForm">
        <label for="username">用户名</label>
        <input type="text" id="username" name="username" placeholder="请输入用户名" autocomplete="username">

        <label for="password">密码</label>
        <input type="password" id="password" name="password" placeholder="请输入密码" autocomplete="current-password">

        <label for="code">验证码</label>
        <div class="captcha-row">
            <input type="text" id="code" name="code" placeholder="请输入右侧验证码" maxlength="4" autocomplete="off">
            <img id="captchaImg" src="${pageContext.request.contextPath}/captcha" alt="验证码" title="点击刷新验证码">
        </div>

        <button type="button" id="loginBtn" class="btn">登 录</button>
    </form>

    <div class="links">
        <a href="${pageContext.request.contextPath}/register.jsp">没有账号？去注册</a>
        <a href="${pageContext.request.contextPath}/forgot.jsp">忘记密码？</a>
    </div>

    <p class="demo-hint">演示账号：admin &nbsp;/&nbsp; 123456</p>
</div>

<script src="${pageContext.request.contextPath}/static/js/jquery-3.7.1.min.js"></script>
<script>
    var ctx = "${pageContext.request.contextPath}";

    // 显示提示信息（text 只当文字显示，不会被当成 HTML）
    function showTip(msg, isOk) {
        var $tip = $("#tip");
        $tip.text(msg);
        $tip.removeClass("ok err").addClass(isOk ? "ok" : "err").show();
    }

    $(function () {
        // 点击验证码图片刷新
        $("#captchaImg").click(function () {
            this.src = ctx + "/captcha?t=" + new Date().getTime();
        });

        // 点击登录按钮：Ajax 提交给 LoginServlet
        $("#loginBtn").click(function () {
            var username = $("#username").val().trim();
            var password = $("#password").val();
            var code = $("#code").val().trim();

            if (username === "" || password === "" || code === "") {
                showTip("请填写用户名、密码和验证码");
                return;
            }

            $.post(ctx + "/login", { username: username, password: password, code: code }, function (res) {
                if (res.code === 1) {
                    showTip("登录成功，正在进入首页…", true);
                    location.href = ctx + "/index.jsp";
                } else {
                    showTip(res.msg);
                    $("#code").val("");
                    $("#captchaImg").click(); // 验证码用一次就刷新
                }
            });
        });

        // 在输入框里按回车也能登录
        $("#loginForm input").keydown(function (e) {
            if (e.key === "Enter") {
                $("#loginBtn").click();
            }
        });
    });
</script>
</body>
</html>
