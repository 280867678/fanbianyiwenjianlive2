package org.dom4j;

import java.io.StringReader;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import javax.xml.transform.OutputKeys;
import org.dom4j.p553b.AbstractC20374d;
import org.dom4j.p556io.SAXReader;
import org.jaxen.VariableContext;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* renamed from: org.dom4j.g */
/* loaded from: classes.dex */
public final class C20393g {
    private C20393g() {
    }

    /* renamed from: b */
    private static DocumentFactory m6661b() {
        return DocumentFactory.getInstance();
    }

    /* renamed from: a */
    public static AbstractC20392f m6676a() {
        return m6661b().createDocument();
    }

    /* renamed from: a */
    public static AbstractC20392f m6664a(AbstractC20395i iVar) {
        return m6661b().createDocument(iVar);
    }

    /* renamed from: a */
    public static AbstractC20395i m6666a(QName qName) {
        return m6661b().createElement(qName);
    }

    /* renamed from: a */
    public static AbstractC20395i m6675a(String str) {
        return m6661b().createElement(str);
    }

    /* renamed from: a */
    public static AbstractC20362a m6662a(AbstractC20395i iVar, QName qName, String str) {
        return m6661b().createAttribute(iVar, qName, str);
    }

    /* renamed from: a */
    public static AbstractC20362a m6663a(AbstractC20395i iVar, String str, String str2) {
        return m6661b().createAttribute(iVar, str, str2);
    }

    /* renamed from: b */
    public static AbstractC20382c m6660b(String str) {
        return DocumentFactory.getInstance().createCDATA(str);
    }

    /* renamed from: c */
    public static AbstractC20391e m6658c(String str) {
        return DocumentFactory.getInstance().createComment(str);
    }

    /* renamed from: d */
    public static AbstractC20444p m6656d(String str) {
        return DocumentFactory.getInstance().createText(str);
    }

    /* renamed from: a */
    public static AbstractC20440l m6674a(String str, String str2) {
        return DocumentFactory.getInstance().createEntity(str, str2);
    }

    /* renamed from: b */
    public static Namespace m6659b(String str, String str2) {
        return DocumentFactory.getInstance().createNamespace(str, str2);
    }

    /* renamed from: c */
    public static AbstractC20443o m6657c(String str, String str2) {
        return m6661b().createProcessingInstruction(str, str2);
    }

    /* renamed from: a */
    public static AbstractC20443o m6672a(String str, Map<String, String> map) {
        return m6661b().createProcessingInstruction(str, map);
    }

    /* renamed from: a */
    public static QName m6671a(String str, Namespace namespace) {
        return m6661b().createQName(str, namespace);
    }

    /* renamed from: e */
    public static QName m6655e(String str) {
        return m6661b().createQName(str);
    }

    /* renamed from: f */
    public static AbstractC20447s m6654f(String str) throws InvalidXPathException {
        return m6661b().createXPath(str);
    }

    /* renamed from: a */
    public static AbstractC20447s m6669a(String str, VariableContext variableContext) throws InvalidXPathException {
        return m6661b().createXPath(str, variableContext);
    }

    /* renamed from: g */
    public static AbstractC20442n m6653g(String str) {
        return m6661b().createXPathFilter(str);
    }

    /* renamed from: h */
    public static AbstractC20374d m6652h(String str) {
        return m6661b().createPattern(str);
    }

    /* renamed from: a */
    public static List<AbstractC20441m> m6673a(String str, List<AbstractC20441m> list) {
        return m6654f(str).selectNodes(list);
    }

    /* renamed from: a */
    public static List<AbstractC20441m> m6670a(String str, AbstractC20441m mVar) {
        return m6654f(str).selectNodes(mVar);
    }

    /* renamed from: a */
    public static void m6668a(List<AbstractC20441m> list, String str) {
        m6654f(str).sort(list);
    }

    /* renamed from: a */
    public static void m6667a(List<AbstractC20441m> list, String str, boolean z) {
        m6654f(str).sort(list, z);
    }

    /* renamed from: i */
    public static AbstractC20392f m6651i(String str) throws DocumentException {
        SAXReader sAXReader = new SAXReader();
        try {
            sAXReader.m6641a("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            sAXReader.m6641a("http://xml.org/sax/features/external-general-entities", false);
            sAXReader.m6641a("http://xml.org/sax/features/external-parameter-entities", false);
        } catch (SAXException unused) {
        }
        String j = m6650j(str);
        InputSource inputSource = new InputSource(new StringReader(str));
        inputSource.setEncoding(j);
        AbstractC20392f a = sAXReader.m6634a(inputSource);
        if (a.getXMLEncoding() == null) {
            a.setXMLEncoding(j);
        }
        return a;
    }

    /* renamed from: j */
    private static String m6650j(String str) {
        String trim = str.trim();
        if (trim.startsWith("<?xml")) {
            StringTokenizer stringTokenizer = new StringTokenizer(trim.substring(0, trim.indexOf("?>")), " =\"'");
            while (true) {
                if (!stringTokenizer.hasMoreTokens()) {
                    break;
                } else if (OutputKeys.ENCODING.equals(stringTokenizer.nextToken())) {
                    if (stringTokenizer.hasMoreTokens()) {
                        return stringTokenizer.nextToken();
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static AbstractC20395i m6665a(AbstractC20368b bVar, String str) {
        AbstractC20395i iVar;
        AbstractC20395i iVar2;
        StringTokenizer stringTokenizer = new StringTokenizer(str, "/");
        if (bVar instanceof AbstractC20392f) {
            AbstractC20392f fVar = (AbstractC20392f) bVar;
            iVar = fVar.getRootElement();
            String nextToken = stringTokenizer.nextToken();
            if (iVar == null) {
                iVar = fVar.addElement(nextToken);
            }
        } else {
            iVar = (AbstractC20395i) bVar;
        }
        AbstractC20395i iVar3 = null;
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken2 = stringTokenizer.nextToken();
            if (nextToken2.indexOf(58) > 0) {
                iVar2 = iVar.element(iVar.getQName(nextToken2));
            } else {
                iVar2 = iVar.element(nextToken2);
            }
            iVar = iVar2 == null ? iVar.addElement(nextToken2) : iVar2;
            iVar3 = iVar;
        }
        return iVar3;
    }
}
