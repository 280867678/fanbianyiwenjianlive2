package p067e.p068a.p097w;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p010s3.model.InstructionFileId;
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

/* renamed from: e.a.w.s */
/* loaded from: classes.dex */
public class XpathUtils {

    /* renamed from: a */
    public static DocumentBuilderFactory f12103a = DocumentBuilderFactory.newInstance();

    static {
        LogFactory.m21444a(XpathUtils.class);
    }

    /* renamed from: a */
    public static Document m10439a(InputStream inputStream) throws SAXException, IOException, ParserConfigurationException {
        NamespaceRemovingInputStream jVar = new NamespaceRemovingInputStream(inputStream);
        Document parse = f12103a.newDocumentBuilder().parse(jVar);
        jVar.close();
        return parse;
    }

    /* renamed from: a */
    public static boolean m10436a(Node node) {
        return node == null;
    }

    /* renamed from: b */
    public static String m10435b(String str, Node node) throws XPathExpressionException {
        return m10434c(str, node);
    }

    /* renamed from: c */
    public static String m10434c(String str, Node node) throws XPathExpressionException {
        if (m10436a(node)) {
            return null;
        }
        if (InstructionFileId.DOT.equals(str) || m10437a(str, node) != null) {
            return m10440a().evaluate(str, node).trim();
        }
        return null;
    }

    /* renamed from: a */
    public static Document m10438a(String str) throws SAXException, IOException, ParserConfigurationException {
        return m10439a(new ByteArrayInputStream(str.getBytes(StringUtils.f12095a)));
    }

    /* renamed from: a */
    public static Node m10437a(String str, Node node) throws XPathExpressionException {
        if (node == null) {
            return null;
        }
        return (Node) m10440a().evaluate(str, node, XPathConstants.NODE);
    }

    /* renamed from: a */
    public static XPath m10440a() {
        return XPathFactory.newInstance().newXPath();
    }
}
