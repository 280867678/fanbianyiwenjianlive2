package com.amazonaws.util;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Date;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* loaded from: classes2.dex */
public class XpathUtils {

    /* renamed from: a */
    private static Log f9222a = LogFactory.m65837a(XpathUtils.class);

    /* renamed from: b */
    private static DocumentBuilderFactory f9223b = DocumentBuilderFactory.newInstance();

    /* renamed from: a */
    public static boolean m61825a(Node node) {
        return node == null;
    }

    /* renamed from: a */
    public static Document m61829a(InputStream inputStream) throws SAXException, IOException, ParserConfigurationException {
        NamespaceRemovingInputStream namespaceRemovingInputStream = new NamespaceRemovingInputStream(inputStream);
        Document parse = f9223b.newDocumentBuilder().parse(namespaceRemovingInputStream);
        namespaceRemovingInputStream.close();
        return parse;
    }

    /* renamed from: a */
    public static Document m61828a(String str) throws SAXException, IOException, ParserConfigurationException {
        return m61829a(new ByteArrayInputStream(str.getBytes(StringUtils.f9201a)));
    }

    /* renamed from: a */
    public static Document m61826a(URL url) throws SAXException, IOException, ParserConfigurationException {
        return m61829a(url.openStream());
    }

    /* renamed from: a */
    public static Double m61827a(String str, Node node) throws XPathExpressionException {
        String k = m61813k(str, node);
        if (m61823b(k)) {
            return null;
        }
        return Double.valueOf(k);
    }

    /* renamed from: b */
    public static String m61822b(String str, Node node) throws XPathExpressionException {
        return m61813k(str, node);
    }

    /* renamed from: c */
    public static Integer m61821c(String str, Node node) throws XPathExpressionException {
        String k = m61813k(str, node);
        if (m61823b(k)) {
            return null;
        }
        return Integer.valueOf(k);
    }

    /* renamed from: d */
    public static Boolean m61820d(String str, Node node) throws XPathExpressionException {
        String k = m61813k(str, node);
        if (m61823b(k)) {
            return null;
        }
        return Boolean.valueOf(k);
    }

    /* renamed from: e */
    public static Float m61819e(String str, Node node) throws XPathExpressionException {
        String k = m61813k(str, node);
        if (m61823b(k)) {
            return null;
        }
        return Float.valueOf(k);
    }

    /* renamed from: f */
    public static Long m61818f(String str, Node node) throws XPathExpressionException {
        String k = m61813k(str, node);
        if (m61823b(k)) {
            return null;
        }
        return Long.valueOf(k);
    }

    /* renamed from: g */
    public static Byte m61817g(String str, Node node) throws XPathExpressionException {
        String k = m61813k(str, node);
        if (m61823b(k)) {
            return null;
        }
        return Byte.valueOf(k);
    }

    /* renamed from: h */
    public static Date m61816h(String str, Node node) throws XPathExpressionException {
        String k = m61813k(str, node);
        if (m61823b(k)) {
            return null;
        }
        return DateUtils.m61956a(k);
    }

    /* renamed from: i */
    public static ByteBuffer m61815i(String str, Node node) throws XPathExpressionException {
        String k = m61813k(str, node);
        if (!m61823b(k) && !m61825a(node)) {
            return ByteBuffer.wrap(Base64.decode(k));
        }
        return null;
    }

    /* renamed from: a */
    public static int m61824a(NodeList nodeList) {
        if (nodeList == null) {
            return 0;
        }
        return nodeList.getLength();
    }

    /* renamed from: k */
    private static String m61813k(String str, Node node) throws XPathExpressionException {
        if (m61825a(node)) {
            return null;
        }
        if (".".equals(str) || m61814j(str, node) != null) {
            return m61830a().evaluate(str, node).trim();
        }
        return null;
    }

    /* renamed from: j */
    public static Node m61814j(String str, Node node) throws XPathExpressionException {
        if (node == null) {
            return null;
        }
        return (Node) m61830a().evaluate(str, node, XPathConstants.NODE);
    }

    /* renamed from: b */
    private static boolean m61823b(String str) {
        return str == null || "".equals(str.trim());
    }

    /* renamed from: a */
    public static XPath m61830a() {
        return XPathFactory.newInstance().newXPath();
    }
}
