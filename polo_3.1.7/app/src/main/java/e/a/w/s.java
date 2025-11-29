package e.a.w;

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

/* compiled from: XpathUtils.java */
/* loaded from: classes.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    public static DocumentBuilderFactory f7861a = DocumentBuilderFactory.newInstance();

    static {
        LogFactory.a(s.class);
    }

    public static Document a(InputStream inputStream) throws SAXException, IOException, ParserConfigurationException {
        j jVar = new j(inputStream);
        Document parse = f7861a.newDocumentBuilder().parse(jVar);
        jVar.close();
        return parse;
    }

    public static boolean a(Node node) {
        return node == null;
    }

    public static String b(String str, Node node) throws XPathExpressionException {
        return c(str, node);
    }

    public static String c(String str, Node node) throws XPathExpressionException {
        if (a(node)) {
            return null;
        }
        if (InstructionFileId.DOT.equals(str) || a(str, node) != null) {
            return a().evaluate(str, node).trim();
        }
        return null;
    }

    public static Document a(String str) throws SAXException, IOException, ParserConfigurationException {
        return a(new ByteArrayInputStream(str.getBytes(m.f7853a)));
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
