package org.dom4j.p556io;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.PrintStream;
import java.util.List;
import javax.xml.XMLConstants;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20382c;
import org.dom4j.AbstractC20391e;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20440l;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20443o;
import org.dom4j.AbstractC20444p;
import org.dom4j.DocumentException;
import org.dom4j.Namespace;
import org.dom4j.tree.C20460g;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/* renamed from: org.dom4j.io.d */
/* loaded from: classes.dex */
public class C20402d {

    /* renamed from: a */
    private static boolean f62850a;

    /* renamed from: b */
    private static final String[] f62851b = {"org.apache.xerces.dom.DocumentImpl", "gnu.xml.dom.DomDocument", "org.apache.crimson.tree.XmlDocument", "com.sun.xml.tree.XmlDocument", "oracle.xml.parser.v2.XMLDocument", "oracle.xml.parser.XMLDocument", "org.dom4j.dom.DOMDocument"};

    /* renamed from: c */
    private Class<?> f62852c;

    /* renamed from: d */
    private C20460g f62853d = new C20460g();

    public C20402d() {
    }

    public C20402d(Class<?> cls) {
        this.f62852c = cls;
    }

    /* renamed from: a */
    public Class<?> m6473a() throws DocumentException {
        Class<?> cls = this.f62852c;
        if (cls == null) {
            String[] strArr = f62851b;
            int length = strArr.length;
            for (String str : strArr) {
                try {
                    cls = Class.forName(str, true, C20402d.class.getClassLoader());
                } catch (Exception unused) {
                }
                if (cls != null) {
                    break;
                }
            }
        }
        return cls;
    }

    /* renamed from: a */
    public void m6472a(Class<?> cls) {
        this.f62852c = cls;
    }

    /* renamed from: a */
    public void m6471a(String str) throws DocumentException {
        try {
            this.f62852c = Class.forName(str, true, C20402d.class.getClassLoader());
        } catch (Exception e) {
            throw new DocumentException("Could not load the DOM Document class: " + str, e);
        }
    }

    /* renamed from: a */
    public Document m6469a(AbstractC20392f fVar) throws DocumentException {
        if (fVar instanceof Document) {
            return (Document) fVar;
        }
        m6455c();
        Document b = m6457b(fVar);
        m6466a(b, b, fVar.content());
        this.f62853d.m6083c();
        return b;
    }

    /* renamed from: a */
    public Document m6468a(AbstractC20392f fVar, DOMImplementation dOMImplementation) throws DocumentException {
        if (fVar instanceof Document) {
            return (Document) fVar;
        }
        m6455c();
        Document b = m6456b(fVar, dOMImplementation);
        m6466a(b, b, fVar.content());
        this.f62853d.m6083c();
        return b;
    }

    /* renamed from: a */
    protected void m6466a(Document document, Node node, List<AbstractC20441m> list) {
        for (AbstractC20441m mVar : list) {
            if (mVar instanceof AbstractC20395i) {
                m6463a(document, node, (AbstractC20395i) mVar);
            } else if (mVar instanceof AbstractC20444p) {
                m6467a(document, node, ((AbstractC20444p) mVar).getText());
            } else if (mVar instanceof AbstractC20382c) {
                m6465a(document, node, (AbstractC20382c) mVar);
            } else if (mVar instanceof AbstractC20391e) {
                m6464a(document, node, (AbstractC20391e) mVar);
            } else if (mVar instanceof AbstractC20440l) {
                m6462a(document, node, (AbstractC20440l) mVar);
            } else if (mVar instanceof AbstractC20443o) {
                m6461a(document, node, (AbstractC20443o) mVar);
            }
        }
    }

    /* renamed from: a */
    protected void m6463a(Document document, Node node, AbstractC20395i iVar) {
        Element createElementNS = document.createElementNS(iVar.getNamespaceURI(), iVar.getQualifiedName());
        int b = this.f62853d.m6089b();
        Namespace namespace = iVar.getNamespace();
        if (m6458b(namespace)) {
            this.f62853d.m6090a(namespace);
            m6460a(createElementNS, namespace);
        }
        List<Namespace> declaredNamespaces = iVar.declaredNamespaces();
        int size = declaredNamespaces.size();
        for (int i = 0; i < size; i++) {
            Namespace namespace2 = declaredNamespaces.get(i);
            if (m6458b(namespace2)) {
                this.f62853d.m6090a(namespace2);
                m6460a(createElementNS, namespace2);
            }
        }
        for (AbstractC20362a aVar : iVar.attributes()) {
            createElementNS.setAttributeNS(aVar.getNamespaceURI(), aVar.getQualifiedName(), aVar.getValue());
        }
        m6466a(document, createElementNS, iVar.content());
        node.appendChild(createElementNS);
        while (this.f62853d.m6089b() > b) {
            this.f62853d.m6098a();
        }
    }

    /* renamed from: a */
    protected void m6465a(Document document, Node node, AbstractC20382c cVar) {
        node.appendChild(document.createCDATASection(cVar.getText()));
    }

    /* renamed from: a */
    protected void m6464a(Document document, Node node, AbstractC20391e eVar) {
        node.appendChild(document.createComment(eVar.getText()));
    }

    /* renamed from: a */
    protected void m6467a(Document document, Node node, String str) {
        node.appendChild(document.createTextNode(str));
    }

    /* renamed from: a */
    protected void m6462a(Document document, Node node, AbstractC20440l lVar) {
        node.appendChild(document.createEntityReference(lVar.getName()));
    }

    /* renamed from: a */
    protected void m6461a(Document document, Node node, AbstractC20443o oVar) {
        node.appendChild(document.createProcessingInstruction(oVar.getTarget(), oVar.getText()));
    }

    /* renamed from: a */
    protected void m6460a(Element element, Namespace namespace) {
        element.setAttribute(m6470a(namespace), namespace.getURI());
    }

    /* renamed from: a */
    protected String m6470a(Namespace namespace) {
        String prefix = namespace.getPrefix();
        if (prefix.length() <= 0) {
            return XMLConstants.XMLNS_ATTRIBUTE;
        }
        return XMLConstants.XMLNS_ATTRIBUTE + C16737c.f52579I + prefix;
    }

    /* renamed from: b */
    protected Document m6457b(AbstractC20392f fVar) throws DocumentException {
        Class<?> cls = this.f62852c;
        if (cls != null) {
            try {
                return (Document) cls.newInstance();
            } catch (Exception e) {
                throw new DocumentException("Could not instantiate an instance of DOM Document with class: " + this.f62852c.getName(), e);
            }
        } else {
            Document b = m6459b();
            if (b != null) {
                return b;
            }
            Class<?> a = m6473a();
            try {
                return (Document) a.newInstance();
            } catch (Exception e2) {
                throw new DocumentException("Could not instantiate an instance of DOM Document with class: " + a.getName(), e2);
            }
        }
    }

    /* renamed from: b */
    protected Document m6459b() throws DocumentException {
        try {
            return C20412l.m6409b(false, true);
        } catch (Throwable th) {
            if (f62850a) {
                return null;
            }
            f62850a = true;
            if (C20417q.m6347a()) {
                System.out.println("Warning: Caught exception attempting to use JAXP to create a W3C DOM document");
                PrintStream printStream = System.out;
                printStream.println("Warning: Exception was: " + th);
                th.printStackTrace();
                return null;
            }
            System.out.println("Warning: Error occurred using JAXP to create a DOM document.");
            return null;
        }
    }

    /* renamed from: b */
    protected Document m6456b(AbstractC20392f fVar, DOMImplementation dOMImplementation) throws DocumentException {
        return dOMImplementation.createDocument(null, null, null);
    }

    /* renamed from: b */
    protected boolean m6458b(Namespace namespace) {
        String uri;
        return (namespace == null || namespace == Namespace.NO_NAMESPACE || namespace == Namespace.XML_NAMESPACE || (uri = namespace.getURI()) == null || uri.length() <= 0 || this.f62853d.m6084b(namespace)) ? false : true;
    }

    /* renamed from: c */
    protected void m6455c() {
        this.f62853d.m6083c();
        this.f62853d.m6090a(Namespace.XML_NAMESPACE);
    }
}
