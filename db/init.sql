-- ============================================
-- 用户管理系统 数据库初始化脚本
-- 用法：mysql -uroot -p < init.sql
-- 说明：创建数据库 javaweb_db、专用账号 javaweb、用户表 t_user 及演示数据
-- ============================================

CREATE DATABASE IF NOT EXISTS javaweb_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

-- 专用数据库账号（只对 javaweb_db 库有权限，避免项目里直接用 root）
CREATE USER IF NOT EXISTS 'javaweb'@'localhost' IDENTIFIED BY 'javaweb123';
GRANT ALL PRIVILEGES ON javaweb_db.* TO 'javaweb'@'localhost';
FLUSH PRIVILEGES;

USE javaweb_db;

CREATE TABLE IF NOT EXISTS t_user (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '编号',
    username VARCHAR(30) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(64) NOT NULL COMMENT '密码（MD5加密）',
    email VARCHAR(60) NOT NULL COMMENT '注册邮箱',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间'
) COMMENT '用户表';

-- 演示账号：admin / 123456（密码存的是 MD5 值）
INSERT IGNORE INTO t_user (username, password, email)
VALUES ('admin', MD5('123456'), 'admin@example.com');
