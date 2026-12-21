package com.pzy.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * 数据库工具类：负责获取连接、关闭资源
 */
public class DBUtil {

    // 连接本机 MySQL 的 javaweb_db 库（账号 javaweb 只对该库有权限，见 db/init.sql）
    private static final String URL = "jdbc:mysql://localhost:3306/javaweb_db"
            + "?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai"
            + "&useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "javaweb";
    private static final String PASSWORD = "javaweb123";

    // 类加载时注册一次 MySQL 驱动
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /** 获取数据库连接 */
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /** 关闭资源（按 ResultSet -> Statement -> Connection 的顺序） */
    public static void close(Connection conn, Statement ps, ResultSet rs) {
        if (rs != null) {
            try { rs.close(); } catch (Exception e) { e.printStackTrace(); }
        }
        if (ps != null) {
            try { ps.close(); } catch (Exception e) { e.printStackTrace(); }
        }
        if (conn != null) {
            try { conn.close(); } catch (Exception e) { e.printStackTrace(); }
        }
    }
}
