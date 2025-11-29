package org.seamless.xhtml;

import java.util.HashSet;
import javax.xml.xpath.XPath;
import org.seamless.xhtml.XHTML;
import org.seamless.xml.AbstractC21516d;
import org.seamless.xml.NamespaceContextMap;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/* renamed from: org.seamless.xhtml.j */
/* loaded from: classes.dex */
public class C21508j extends AbstractC21516d<XHTML> {
    public C21508j() {
        super(XHTML.m1199a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public XHTML createDOM(Document document) {
        if (document != null) {
            return new XHTML(document);
        }
        return null;
    }

    /* renamed from: a */
    public void m1141a(XHTML xhtml) throws IllegalStateException {
        final HashSet hashSet = new HashSet();
        accept(xhtml.getW3CDocument().getDocumentElement(), new AbstractC21516d.AbstractC21518a((short) 1) { // from class: org.seamless.xhtml.j.1
            @Override // org.seamless.xml.AbstractC21516d.AbstractC21518a
            /* renamed from: a */
            public void mo1136a(Node node) {
                String attribute = ((Element) node).getAttribute(XHTML.ATTR.id.name());
                if ("".equals(attribute)) {
                    return;
                }
                if (!hashSet.contains(attribute)) {
                    hashSet.add(attribute);
                    return;
                }
                throw new IllegalStateException("Duplicate identifier, override/change value: " + attribute);
            }
        });
    }

    /* renamed from: a */
    public NamespaceContextMap m1139a(String... strArr) {
        NamespaceContextMap xHTMLParser$2 = new NamespaceContextMap() { // from class: org.seamless.xhtml.XHTMLParser$2
            @Override // org.seamless.xml.NamespaceContextMap
            protected String getDefaultNamespaceURI() {
                return XHTML.f66625a;
            }
        };
        for (String str : strArr) {
            xHTMLParser$2.put(str, XHTML.f66625a);
        }
        return xHTMLParser$2;
    }

    /* renamed from: a */
    public XPath m1142a() {
        return super.createXPath(m1139a("h"));
    }
}
