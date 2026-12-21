package com.pzy.dao;

import com.pzy.entity.User;
import com.pzy.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * 用户数据访问类：专门负责对 t_user 表做增、删、改、查
 * 全部使用 PreparedStatement（? 占位符），防止 SQL 注入
 */
public class UserDao {

    /** 根据用户名查询用户（登录、注册查重用） */
    public User findByUsername(String username) {
        String sql = "select id, username, password, email, create_time from t_user where username = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            rs = ps.executeQuery();
            if (rs.next()) {
                return toUser(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return null;
    }

    /** 新增一个用户（注册） */
    public boolean addUser(User user) {
        String sql = "insert into t_user (username, password, email) values (?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getEmail());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, ps, null);
        }
    }

    /** 根据用户名 + 邮箱查询用户（忘记密码时验证身份） */
    public User findByUsernameAndEmail(String username, String email) {
        String sql = "select id, username, password, email, create_time from t_user where username = ? and email = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, email);
            rs = ps.executeQuery();
            if (rs.next()) {
                return toUser(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return null;
    }

    /** 修改密码（忘记密码重置） */
    public boolean updatePassword(String username, String newPassword) {
        String sql = "update t_user set password = ? where username = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, newPassword);
            ps.setString(2, username);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUtil.close(conn, ps, null);
        }
    }

    /** 查询全部用户（首页用户列表，不查密码字段） */
    public List<User> findAll() {
        List<User> list = new ArrayList<User>();
        String sql = "select id, username, email, date_format(create_time, '%Y-%m-%d %H:%i') as create_time "
                + "from t_user order by id";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(toUserSimple(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return list;
    }

    /** 把结果集的一行转成 User 对象（包含密码，登录、查重时用） */
    private User toUser(ResultSet rs) throws Exception {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setEmail(rs.getString("email"));
        user.setCreateTime(rs.getString("create_time"));
        return user;
    }

    /** 不读取密码列的转换（首页用户列表用，SQL 里没有查 password） */
    private User toUserSimple(ResultSet rs) throws Exception {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setEmail(rs.getString("email"));
        user.setCreateTime(rs.getString("create_time"));
        return user;
    }
}
