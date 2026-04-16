package com.test.sast.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.sql.*;

/**
 * SQL注入漏洞示例
 */
public class SqlInjectController {

    // 硬编码数据库凭据
    private static final String DB_URL = "jdbc:mysql://192.168.1.100:3306/appdb";
    private static final String DB_USER = "admin";
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    /**
     * 漏洞：直接拼接用户输入到SQL语句（SQL注入）
     */
    public void queryUser(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String userId = request.getParameter("id");

        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        Statement stmt = conn.createStatement();

        // SQL注入：用户输入直接拼接到SQL
        String sql = "SELECT * FROM users WHERE id = '" + userId + "'";
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            response.getWriter().println(rs.getString("username"));
        }
        rs.close();
        stmt.close();
        conn.close();
    }

    /**
     * 漏洞：LIKE查询中的SQL注入
     */
    public void searchUser(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String keyword = request.getParameter("keyword");

        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        Statement stmt = conn.createStatement();

        String sql = "SELECT * FROM users WHERE username LIKE '%" + keyword + "%'";
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            response.getWriter().println(rs.getString("username"));
        }
        rs.close();
        stmt.close();
        conn.close();
    }

    /**
     * 漏洞：ORDER BY注入（无法使用预编译）
     */
    public void listUsers(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String sortColumn = request.getParameter("sort");
        String sortOrder = request.getParameter("order");

        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        Statement stmt = conn.createStatement();

        String sql = "SELECT * FROM users ORDER BY " + sortColumn + " " + sortOrder;
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            response.getWriter().println(rs.getString("username"));
        }
        rs.close();
        stmt.close();
        conn.close();
    }
}
