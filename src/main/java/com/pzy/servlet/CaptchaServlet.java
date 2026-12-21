package com.pzy.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

/**
 * 验证码接口：生成 4 位随机字符的图片，答案存到 session
 * 地址：GET /captcha
 */
@WebServlet("/captcha")
public class CaptchaServlet extends HttpServlet {

    // 去掉了容易看混的 0 O 1 I
    private static final String CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Random random = new Random();

        // 1. 生成 4 位验证码并存入 session
        String code = "";
        for (int i = 0; i < 4; i++) {
            code = code + CHARS.charAt(random.nextInt(CHARS.length()));
        }
        request.getSession().setAttribute("captcha", code);

        // 2. 画一张 100 x 38 的图片
        int width = 100;
        int height = 38;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        // 背景
        g.setColor(new Color(246, 244, 239));
        g.fillRect(0, 0, width, height);

        // 干扰线
        for (int i = 0; i < 6; i++) {
            g.setColor(new Color(150 + random.nextInt(80), 150 + random.nextInt(80), 150 + random.nextInt(80)));
            g.drawLine(random.nextInt(width), random.nextInt(height),
                    random.nextInt(width), random.nextInt(height));
        }

        // 4 个字符
        g.setFont(new Font("Arial", Font.BOLD, 26));
        for (int i = 0; i < code.length(); i++) {
            g.setColor(new Color(random.nextInt(110), random.nextInt(110), random.nextInt(110)));
            g.drawString(String.valueOf(code.charAt(i)), 12 + i * 22, 28);
        }
        g.dispose();

        // 3. 以图片形式输出，并禁止浏览器缓存
        response.setContentType("image/jpeg");
        response.setHeader("Pragma", "no-cache");
        response.setHeader("Cache-Control", "no-cache");
        response.setDateHeader("Expires", 0);
        ImageIO.write(image, "jpg", response.getOutputStream());
    }
}
