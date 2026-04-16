package com.test.sast.service;

import javax.servlet.http.HttpServletRequest;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

/**
 * SSRF (Server-Side Request Forgery) 漏洞示例
 */
public class SsrfService {

    /**
     * 漏洞：SSRF，用户控制请求目标URL
     */
    public String fetchUrl(HttpServletRequest request) throws Exception {
        String targetUrl = request.getParameter("url");

        // SSRF：攻击者可让服务器请求内网资源
        CloseableHttpClient client = HttpClients.createDefault();
        HttpGet httpGet = new HttpGet(targetUrl);
        String responseBody = EntityUtils.toString(client.execute(httpGet).getEntity());
        client.close();

        return responseBody;
    }

    /**
     * 漏洞：图片代理导致的SSRF
     */
    public byte[] proxyImage(HttpServletRequest request) throws Exception {
        String imageUrl = request.getParameter("img");

        CloseableHttpClient client = HttpClients.createDefault();
        HttpGet httpGet = new HttpGet(imageUrl);
        byte[] data = EntityUtils.toByteArray(client.execute(httpGet).getEntity());
        client.close();

        return data;
    }
}
