package com.test.sast.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;

/**
 * XSS漏洞示例
 */
public class XssController {

    /**
     * 漏洞：反射型XSS，用户输入直接输出到HTML
     */
    public void reflectXss(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        // XSS: 未对用户输入进行转义直接输出
        out.println("<html><body>");
        out.println("<h1>Hello, " + name + "!</h1>");
        out.println("</body></html>");
    }

    /**
     * 漏洞：通过innerHTML输出用户输入（存储型XSS场景）
     */
    public void storeAndDisplay(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String comment = request.getParameter("comment");

        // 模拟从数据库取出后直接拼接到JSON/HTML响应中
        PrintWriter out = response.getWriter();
        out.println("{\"html\": \"<div class='comment'>" + comment + "</div>\"}");
    }

    /**
     * 漏洞：URL重定向（Open Redirect）
     */
    public void redirect(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String redirectUrl = request.getParameter("url");

        // 未校验目标URL，可被利用进行钓鱼攻击
        response.sendRedirect(redirectUrl);
    }

    /**
     * 漏洞：通过JavaScript document.write输出
     */
    public void jsXss(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String input = request.getParameter("q");

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<script>");
        // 用户输入直接嵌入JavaScript
        out.println("document.write('<p>Search result for: " + input + "</p>');");
        out.println("</script>");
        out.println("</body></html>");
    }
}
