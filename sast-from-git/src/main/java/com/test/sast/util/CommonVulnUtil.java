package com.test.sast.util;

import java.io.*;
import java.net.Socket;
import java.sql.*;
import javax.servlet.http.HttpServletRequest;

/**
 * 其他常见漏洞示例
 */
public class CommonVulnUtil {

    // 信息泄露：版本号暴露
    public static final String APP_VERSION = "v3.2.1-build-20240101";
    // 硬编码token
    private static final String ACCESS_TOKEN = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.hardcoded";

    /**
     * 漏洞：日志注入
     */
    public void logUserAction(HttpServletRequest request) {
        String action = request.getParameter("action");
        String username = request.getParameter("user");

        // 日志注入：用户输入中包含换行符可伪造日志条目
        System.out.println("User " + username + " performed action: " + action);
    }

    /**
     * 漏洞：不安全的随机数生成
     */
    public String generateToken() {
        // java.util.Random不是密码学安全的随机数生成器
        return String.valueOf(new java.util.Random().nextLong());
    }

    /**
     * 漏洞：资源未正确关闭（资源泄露）
     */
    public String readFile(String path) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(path));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        // reader未在finally块或try-with-resources中关闭
        return sb.toString();
    }

    /**
     * 漏洞：空密码或弱密码
     */
    public Connection getDatabaseConnection() throws SQLException {
        // 空密码连接数据库
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", "");
    }

    /**
     * 漏洞：未验证SSL证书（信任所有证书）
     */
    public void trustAllSsl() throws Exception {
        javax.net.ssl.TrustManager[] trustAllCerts = new javax.net.ssl.TrustManager[]{
            new javax.net.ssl.X509TrustManager() {
                public java.security.cert.X509Certificate[] getAcceptedIssuers() { return null; }
                public void checkClientTrusted(java.security.cert.X509Certificate[] certs, String authType) {}
                public void checkServerTrusted(java.security.cert.X509Certificate[] certs, String authType) {}
            }
        };
        javax.net.ssl.SSLContext sc = javax.net.ssl.SSLContext.getInstance("SSL");
        sc.init(null, trustAllCerts, new java.security.SecureRandom());
        javax.net.ssl.HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
        javax.net.ssl.HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
    }

    /**
     * 漏洞：socket连接未设置超时（DoS风险）
     */
    public String sendRawRequest(String host, int port, String payload) throws IOException {
        Socket socket = new Socket(host, port);
        // 未设置连接超时和读取超时
        OutputStream out = socket.getOutputStream();
        out.write(payload.getBytes());

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String response = in.readLine();
        socket.close();
        return response;
    }
}
