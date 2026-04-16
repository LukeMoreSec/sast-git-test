package com.test.sast.util;

import javax.crypto.Cipher;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.util.Base64;

/**
 * 加密/安全相关漏洞示例
 */
public class CryptoUtil {

    // 硬编码密钥
    private static final String AES_KEY = "1234567890abcdef";
    private static final String DES_KEY = "deskey12";
    private static final String API_SECRET = "aws_secret_access_key = wJalrXUtnFEMI/K7MDENG/bPxRfiCYEXAMPLEKEY";

    /**
     * 漏洞：使用不安全的DES加密
     */
    public String encryptDes(String plaintext) throws Exception {
        DESKeySpec keySpec = new DESKeySpec(DES_KEY.getBytes());
        SecretKeySpec key = new SecretKeySpec(keySpec.getKey(), "DES");

        Cipher cipher = Cipher.getInstance("DES");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encrypted = cipher.doFinal(plaintext.getBytes());
        return Base64.getEncoder().encodeToString(encrypted);
    }

    /**
     * 漏洞：使用ECB模式的AES（不安全）
     */
    public String encryptAesEcb(String plaintext) throws Exception {
        SecretKeySpec key = new SecretKeySpec(AES_KEY.getBytes(), "AES");

        // ECB模式不安全：相同明文产生相同密文
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encrypted = cipher.doFinal(plaintext.getBytes());
        return Base64.getEncoder().encodeToString(encrypted);
    }

    /**
     * 漏洞：使用MD5进行密码哈希（已被破解）
     */
    public String hashPassword(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(password.getBytes());
        return Base64.getEncoder().encodeToString(digest);
    }

    /**
     * 漏洞：使用SHA1进行校验（已被破解）
     */
    public String checksum(String data) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA1");
        byte[] digest = md.digest(data.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    /**
     * 漏洞：不使用盐值的密码比较（易受彩虹表攻击）
     */
    public boolean verifyPassword(String inputPassword, String storedHash) throws Exception {
        String inputHash = hashPassword(inputPassword);
        // 不安全的字符串比较（可能遭受时序攻击）
        return inputHash.equals(storedHash);
    }
}
