package com.test.sast.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.ObjectInputStream;
import java.io.ByteArrayInputStream;

/**
 * 不安全反序列化漏洞示例
 */
public class DeserializeController {

    /**
     * 漏洞：不安全的Java原生反序列化
     */
    public void processObject(HttpServletRequest request, HttpServletResponse response) throws Exception {
        byte[] data = request.getParameter("obj").getBytes();

        // 不安全反序列化：直接反序列化用户输入
        ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data));
        Object obj = ois.readObject();
        ois.close();

        response.getWriter().write("Processed: " + obj.toString());
    }

    /**
     * 漏洞：从HTTP请求体读取并反序列化对象
     */
    public Object handleRequest(HttpServletRequest request) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(request.getInputStream());
        Object obj = ois.readObject();
        ois.close();
        return obj;
    }
}
