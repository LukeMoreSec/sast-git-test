package com.test.sast.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 * 配置类 - 包含安全问题的配置
 */
@Configuration
public class AppConfig {

    // 硬编码数据库密码
    private static final String DB_HOST = "10.0.0.1";
    private static final String DB_PORT = "3306";
    private static final String DB_NAME = "production_db";
    private static final String DB_USERNAME = "sa";
    private static final String DB_PASSWORD = "Admin@123";

    /**
     * 漏洞：使用明文密码创建数据源
     */
    @Bean
    public DataSource dataSource() {
        org.springframework.jdbc.datasource.DriverManagerDataSource ds =
                new org.springframework.jdbc.datasource.DriverManagerDataSource();
        ds.setUrl("jdbc:mysql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME);
        ds.setUsername(DB_USERNAME);
        ds.setPassword(DB_PASSWORD);
        return ds;
    }

    /**
     * 漏洞：CORS配置过于宽松
     */
    @Bean
    public Object corsFilter() {
        return new Object() {
            public void addCorsMappings() {
                // 允许所有来源的跨域请求
                System.out.println("CORS: Allow all origins: *");
            }
        };
    }
}
