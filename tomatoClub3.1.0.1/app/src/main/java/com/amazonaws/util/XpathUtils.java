package com.amazonaws.util;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;

/* loaded from: classes.dex */
public class XpathUtils {
    private static DocumentBuilderFactory a = DocumentBuilderFactory.newInstance();

    static {
        LogFactory.a(XpathUtils.class);
    }

    public static Document a(InputStream inputStream) throws SAXException, IOException, ParserConfigurationException {
        NamespaceRemovingInputStream namespaceRemovingInputStream = new NamespaceRemovingInputStream(inputStream);
        Document parse = a.newDocumentBuilder().parse(namespaceRemovingInputStream);
        namespaceRemovingInputStream.close();
        return parse;
    }

    public static boolean a(Node node) {
        return node == null;
    }

    public static String b(String str, Node node) throws XPathExpressionException {
        return c(str, node);
    }

    private static String c(String str, Node node) throws XPathExpressionException {
        if (a(node)) {
            return null;
        }
        if (InstructionFileId.DOT.equals(str) || a(str, node) != null) {
            return a().evaluate(str, node).trim();
        }
        return null;
    }

    public static Document a(String str) throws SAXException, IOException, ParserConfigurationException {
        return a(new ByteArrayInputStream(str.getBytes(StringUtils.a)));
    }

    public static Node a(String str, Node node) throws XPathExpressionException {
        if (node == null) {
            return null;
        }
        return (Node) a().evaluate(str, node, XPathConstants.NODE);
    }

    public static XPath a() {
        return XPathFactory.newInstance().newXPath();
    }
}
