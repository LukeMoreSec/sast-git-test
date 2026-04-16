package com.test.sast.controller;

import javax.servlet.http.HttpServletRequest;
import java.io.*;

/**
 * 命令注入漏洞示例
 */
public class CommandInjectController {

    /**
     * 漏洞：直接拼接用户输入执行系统命令
     */
    public String executeCommand(HttpServletRequest request) throws Exception {
        String ip = request.getParameter("ip");

        // 命令注入：用户输入直接拼接进系统命令
        Runtime runtime = Runtime.getRuntime();
        Process process = runtime.exec("ping -c 4 " + ip);

        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            output.append(line).append("\n");
        }
        return output.toString();
    }

    /**
     * 漏洞：通过ProcessBuilder注入命令
     */
    public String nslookup(HttpServletRequest request) throws Exception {
        String domain = request.getParameter("domain");

        // 命令注入：ProcessBuilder拼接用户输入
        String[] cmd = {"/bin/sh", "-c", "nslookup " + domain};
        ProcessBuilder pb = new ProcessBuilder(cmd);
        Process process = pb.start();

        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            output.append(line).append("\n");
        }
        return output.toString();
    }

    /**
     * 漏洞：文件路径拼接用户输入导致的命令注入
     */
    public String readFileContent(HttpServletRequest request) throws Exception {
        String filename = request.getParameter("file");

        // 通过cat命令读取文件，文件名由用户控制
        Runtime runtime = Runtime.getRuntime();
        Process process = runtime.exec(new String[]{"cat", filename});

        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            output.append(line).append("\n");
        }
        return output.toString();
    }
}
