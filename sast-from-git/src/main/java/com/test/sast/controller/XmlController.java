package com.test.sast.controller;

import javax.servlet.http.HttpServletRequest;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import java.io.StringReader;

import org.jdom2.Document;
import org.jdom2.input.SAXBuilder;
import java.io.ByteArrayInputStream;

/**
 * XXE (XML External Entity) 漏洞示例
 */
public class XmlController {

    /**
     * 漏洞：未禁用外部实体的XML解析（XXE）
     */
    public Object parseXml(HttpServletRequest request) throws Exception {
        String xmlData = request.getParameter("xml");

        // XXE：默认情况下JAXB允许外部实体
        JAXBContext context = JAXBContext.newInstance(Object.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();
        return unmarshaller.unmarshal(new StringReader(xmlData));
    }

    /**
     * 漏洞：SAXBuilder未禁用外部实体
     */
    public Document parseSaxXml(HttpServletRequest request) throws Exception {
        String xmlInput = request.getParameter("data");

        // XXE：SAXBuilder默认启用外部实体
        SAXBuilder builder = new SAXBuilder();
        return builder.build(new ByteArrayInputStream(xmlInput.getBytes()));
    }
}
