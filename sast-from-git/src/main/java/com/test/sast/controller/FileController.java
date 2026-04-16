package com.test.sast.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;

/**
 * 路径遍历漏洞示例
 */
public class FileController {

    // 硬编码的敏感路径
    private static final String UPLOAD_DIR = "/data/app/uploads/";
    private static final String SECRET_KEY = "sk-a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6";

    /**
     * 漏洞：路径遍历读取任意文件
     */
    public void downloadFile(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filename = request.getParameter("file");

        // 路径遍历：用户可传入../../etc/passwd等绕过限制
        File file = new File(UPLOAD_DIR + filename);
        if (file.exists()) {
            FileInputStream fis = new FileInputStream(file);
            OutputStream os = response.getOutputStream();
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
            fis.close();
            os.close();
        }
    }

    /**
     * 漏洞：路径遍历写入文件
     */
    public void uploadFile(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filename = request.getParameter("filename");
        String content = request.getParameter("content");

        // 路径遍历：用户可控制文件名写入任意位置
        File file = new File(UPLOAD_DIR + filename);
        FileWriter writer = new FileWriter(file);
        writer.write(content);
        writer.close();

        response.getWriter().write("File saved: " + file.getAbsolutePath());
    }

    /**
     * 漏洞：使用FileOutputStream写入用户指定路径
     */
    public void writeFile(HttpServletRequest request) throws IOException {
        String path = request.getParameter("path");
        String data = request.getParameter("data");

        // 直接使用用户提供的路径创建文件
        FileOutputStream fos = new FileOutputStream(path);
        fos.write(data.getBytes());
        fos.close();
    }
}
