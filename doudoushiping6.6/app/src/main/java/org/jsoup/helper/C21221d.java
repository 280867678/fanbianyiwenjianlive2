package org.jsoup.helper;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Stack;
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.jsoup.nodes.AbstractC21239j;
import org.jsoup.nodes.C21226a;
import org.jsoup.nodes.C21233d;
import org.jsoup.nodes.C21234e;
import org.jsoup.nodes.C21235f;
import org.jsoup.nodes.C21243m;
import org.jsoup.p588a.C21201c;
import org.jsoup.select.AbstractC21402e;
import org.jsoup.select.C21401d;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;

/* renamed from: org.jsoup.helper.d */
/* loaded from: classes.dex */
public class C21221d {

    /* renamed from: a */
    protected DocumentBuilderFactory f65875a = DocumentBuilderFactory.newInstance();

    public C21221d() {
        this.f65875a.setNamespaceAware(true);
    }

    /* renamed from: a */
    public static Document m2322a(org.jsoup.nodes.Document document) {
        return new C21221d().m2317b(document);
    }

    /* renamed from: a */
    public static String m2319a(Document document, Map<String, String> map) {
        try {
            DOMSource dOMSource = new DOMSource(document);
            StringWriter stringWriter = new StringWriter();
            StreamResult streamResult = new StreamResult(stringWriter);
            Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
            if (map != null) {
                newTransformer.setOutputProperties(m2323a(map));
            }
            if (document.getDoctype() != null) {
                DocumentType doctype = document.getDoctype();
                if (!C21201c.m2526a(doctype.getPublicId())) {
                    newTransformer.setOutputProperty(OutputKeys.DOCTYPE_PUBLIC, doctype.getPublicId());
                }
                if (!C21201c.m2526a(doctype.getSystemId())) {
                    newTransformer.setOutputProperty(OutputKeys.DOCTYPE_SYSTEM, doctype.getSystemId());
                } else if (doctype.getName().equalsIgnoreCase("html") && C21201c.m2526a(doctype.getPublicId()) && C21201c.m2526a(doctype.getSystemId())) {
                    newTransformer.setOutputProperty(OutputKeys.DOCTYPE_SYSTEM, "about:legacy-compat");
                }
            }
            newTransformer.transform(dOMSource, streamResult);
            return stringWriter.toString();
        } catch (TransformerException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: a */
    static Properties m2323a(Map<String, String> map) {
        Properties properties = new Properties();
        properties.putAll(map);
        return properties;
    }

    /* renamed from: a */
    public static HashMap<String, String> m2325a() {
        return m2324a("html");
    }

    /* renamed from: b */
    public static HashMap<String, String> m2318b() {
        return m2324a(XMLConstants.XML_NS_PREFIX);
    }

    /* renamed from: a */
    private static HashMap<String, String> m2324a(String str) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("method", str);
        return hashMap;
    }

    /* renamed from: b */
    public Document m2317b(org.jsoup.nodes.Document document) {
        C21220c.m2337a(document);
        try {
            DocumentBuilder newDocumentBuilder = this.f65875a.newDocumentBuilder();
            DOMImplementation dOMImplementation = newDocumentBuilder.getDOMImplementation();
            Document newDocument = newDocumentBuilder.newDocument();
            C21235f c = document.m2304c();
            if (c != null) {
                newDocument.appendChild(dOMImplementation.createDocumentType(c.m2085b(), c.m2084c(), c.m2083d()));
            }
            newDocument.setXmlStandalone(true);
            m2321a(document, newDocument);
            return newDocument;
        } catch (ParserConfigurationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: a */
    public void m2321a(org.jsoup.nodes.Document document, Document document2) {
        if (!C21201c.m2526a(document.m2305b())) {
            document2.setDocumentURI(document.m2305b());
        }
        C21401d.m1675a(new C21222a(document2), document.m2236a(0));
    }

    /* renamed from: a */
    public String m2320a(Document document) {
        return m2319a(document, (Map<String, String>) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: org.jsoup.helper.d$a */
    /* loaded from: classes.dex */
    public static class C21222a implements AbstractC21402e {

        /* renamed from: a */
        private static final String f65876a = "xmlns";

        /* renamed from: b */
        private static final String f65877b = "xmlns:";

        /* renamed from: c */
        private final Document f65878c;

        /* renamed from: d */
        private final Stack<HashMap<String, String>> f65879d = new Stack<>();

        /* renamed from: e */
        private Element f65880e;

        public C21222a(Document document) {
            this.f65878c = document;
            this.f65879d.push(new HashMap<>());
        }

        @Override // org.jsoup.select.AbstractC21402e
        /* renamed from: a */
        public void mo1673a(AbstractC21239j jVar, int i) {
            Element element;
            Stack<HashMap<String, String>> stack = this.f65879d;
            stack.push(new HashMap<>(stack.peek()));
            if (jVar instanceof org.jsoup.nodes.Element) {
                org.jsoup.nodes.Element element2 = (org.jsoup.nodes.Element) jVar;
                String str = this.f65879d.peek().get(m2316a(element2));
                String w = element2.m2173w();
                if (str != null || !w.contains(C16737c.f52579I)) {
                    element = this.f65878c.createElementNS(str, w);
                } else {
                    element = this.f65878c.createElementNS("", w);
                }
                m2315a(element2, element);
                Element element3 = this.f65880e;
                if (element3 == null) {
                    this.f65878c.appendChild(element);
                } else {
                    element3.appendChild(element);
                }
                this.f65880e = element;
            } else if (jVar instanceof C21243m) {
                this.f65880e.appendChild(this.f65878c.createTextNode(((C21243m) jVar).m2016f()));
            } else if (jVar instanceof C21233d) {
                this.f65880e.appendChild(this.f65878c.createComment(((C21233d) jVar).m2094b()));
            } else if (jVar instanceof C21234e) {
                this.f65880e.appendChild(this.f65878c.createTextNode(((C21234e) jVar).m2089b()));
            }
        }

        @Override // org.jsoup.select.AbstractC21402e
        /* renamed from: b */
        public void mo1672b(AbstractC21239j jVar, int i) {
            if ((jVar instanceof org.jsoup.nodes.Element) && (this.f65880e.getParentNode() instanceof Element)) {
                this.f65880e = (Element) this.f65880e.getParentNode();
            }
            this.f65879d.pop();
        }

        /* renamed from: a */
        private void m2315a(AbstractC21239j jVar, Element element) {
            Iterator<C21226a> it2 = jVar.mo2024v().iterator();
            while (it2.hasNext()) {
                C21226a next = it2.next();
                String replaceAll = next.getKey().replaceAll("[^-a-zA-Z0-9_:.]", "");
                if (replaceAll.matches("[a-zA-Z_:][-a-zA-Z0-9_:.]*")) {
                    element.setAttribute(replaceAll, next.getValue());
                }
            }
        }

        /* renamed from: a */
        private String m2316a(org.jsoup.nodes.Element element) {
            String str;
            Iterator<C21226a> it2 = element.mo2024v().iterator();
            while (true) {
                str = "";
                if (!it2.hasNext()) {
                    break;
                }
                C21226a next = it2.next();
                String a = next.getKey();
                if (!a.equals("xmlns")) {
                    if (a.startsWith(f65877b)) {
                        str = a.substring(6);
                    }
                }
                this.f65879d.peek().put(str, next.getValue());
            }
            int indexOf = element.m2173w().indexOf(C16737c.f52579I);
            return indexOf > 0 ? element.m2173w().substring(0, indexOf) : str;
        }
    }
}
