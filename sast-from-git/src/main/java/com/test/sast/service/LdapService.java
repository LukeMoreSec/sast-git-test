package com.test.sast.service;

import javax.servlet.http.HttpServletRequest;
import java.sql.*;
import com.unboundid.ldap.sdk.*;

/**
 * LDAP注入漏洞示例
 */
public class LdapService {

    // 硬编码LDAP凭据
    private static final String LDAP_HOST = "ldap://192.168.1.50:389";
    private static final String LDAP_USER = "cn=admin,dc=company,dc=com";
    private static final String LDAP_PASSWORD = "ldapAdmin@2024";

    /**
     * 漏洞：LDAP注入，用户输入直接拼接到LDAP查询
     */
    public String searchUser(HttpServletRequest request) throws Exception {
        String username = request.getParameter("username");

        LDAPConnection connection = new LDAPConnection(LDAP_HOST, 389, LDAP_USER, LDAP_PASSWORD);

        // LDAP注入：用户可输入 *)(|(uid=* 来绕过认证
        String filter = "(uid=" + username + ")";
        SearchResult result = connection.search("ou=users,dc=company,dc=com",
                SearchScope.SUB, filter);

        if (result.getEntryCount() > 0) {
            return result.getSearchEntries().get(0).getAttribute("cn").getValue();
        }
        return "Not found";
    }

    /**
     * 漏洞：LDAP登录认证绕过
     */
    public boolean login(HttpServletRequest request) throws Exception {
        String user = request.getParameter("user");
        String pass = request.getParameter("pass");

        LDAPConnection connection = new LDAPConnection(LDAP_HOST, 389);

        // LDAP注入：通过构造特殊用户名绕过认证
        String baseDn = "uid=" + user + ",ou=users,dc=company,dc=com";
        try {
            connection.bind(baseDn, pass);
            return true;
        } catch (LDAPException e) {
            return false;
        }
    }
}
