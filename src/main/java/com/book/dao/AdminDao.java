package com.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.book.domain.Admin;
import com.book.util.DBUtil;

/**
 * 管理员数据访问对象（DAO）
 * <p>
 * 该类负责对管理员（admin）表进行数据库操作，
 * 包括管理员登录验证、信息查询以及密码修改等功能。
 * </p>
 *
 * @author book
 */
public class AdminDao {

    /**
     * 管理员登录验证
     * <p>
     * 根据管理员ID和密码查询数据库，验证管理员身份是否合法。
     * </p>
     *
     * @param adminId  管理员ID（如：20170001）
     * @param password 管理员密码
     * @return 验证通过返回 Admin 对象，失败返回 null
     */
    public Admin login(long adminId, String password) {
        // 获取数据库连接
        Connection conn = DBUtil.getConnection();
        // 定义查询SQL，根据管理员ID和密码进行匹配
        String sql = "SELECT * FROM admin WHERE admin_id = ? AND password = ?";
        Admin admin = null;
        try {
            // 创建预编译语句，防止SQL注入
            PreparedStatement pstmt = conn.prepareStatement(sql);
            // 设置第一个参数：管理员ID
            pstmt.setLong(1, adminId);
            // 设置第二个参数：密码
            pstmt.setString(2, password);
            // 执行查询，获取结果集
            ResultSet rs = pstmt.executeQuery();
            // 如果结果集中有数据，说明登录验证通过
            if (rs.next()) {
                admin = new Admin();
                admin.setAdminId(rs.getLong("admin_id"));
                admin.setPassword(rs.getString("password"));
                admin.setUsername(rs.getString("username"));
            }
        } catch (SQLException e) {
            // 捕获SQL异常并打印错误信息
            e.printStackTrace();
        }
        return admin;
    }

    /**
     * 根据管理员ID查询管理员信息
     *
     * @param adminId 管理员ID
     * @return 查询到返回 Admin 对象，未找到返回 null
     */
    public Admin getAdminById(long adminId) {
        // 获取数据库连接
        Connection conn = DBUtil.getConnection();
        // 定义根据ID查询管理员的SQL语句
        String sql = "SELECT * FROM admin WHERE admin_id = ?";
        Admin admin = null;
        try {
            // 创建预编译语句
            PreparedStatement pstmt = conn.prepareStatement(sql);
            // 设置查询参数：管理员ID
            pstmt.setLong(1, adminId);
            // 执行查询
            ResultSet rs = pstmt.executeQuery();
            // 解析结果集，封装为Admin对象
            if (rs.next()) {
                admin = new Admin();
                admin.setAdminId(rs.getLong("admin_id"));
                admin.setPassword(rs.getString("password"));
                admin.setUsername(rs.getString("username"));
            }
        } catch (SQLException e) {
            // 捕获并打印SQL异常
            e.printStackTrace();
        }
        return admin;
    }

    /**
     * 修改管理员密码
     * <p>
     * 根据管理员ID更新对应的密码字段。
     * 调用前应先验证旧密码是否正确。
     * </p>
     *
     * @param adminId     管理员ID
     * @param newPassword 新密码
     * @return 修改成功返回 true，失败返回 false
     */
    public boolean changePassword(long adminId, String newPassword) {
        // 获取数据库连接
        Connection conn = DBUtil.getConnection();
        // 定义更新密码的SQL语句
        String sql = "UPDATE admin SET password = ? WHERE admin_id = ?";
        try {
            // 创建预编译语句
            PreparedStatement pstmt = conn.prepareStatement(sql);
            // 设置第一个参数：新密码
            pstmt.setString(1, newPassword);
            // 设置第二个参数：管理员ID
            pstmt.setLong(2, adminId);
            // 执行更新操作，返回受影响的行数
            int rows = pstmt.executeUpdate();
            // 如果受影响行数大于0，说明密码修改成功
            return rows > 0;
        } catch (SQLException e) {
            // 捕获并打印SQL异常
            e.printStackTrace();
        }
        // 发生异常时返回修改失败
        return false;
    }
}
