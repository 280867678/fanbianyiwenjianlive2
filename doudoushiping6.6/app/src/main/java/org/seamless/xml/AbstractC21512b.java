package org.seamless.xml;

import java.net.URI;
import javax.xml.xpath.XPath;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/* renamed from: org.seamless.xml.b */
/* loaded from: classes.dex */
public abstract class AbstractC21512b {
    public static final String CDATA_BEGIN = "<![CDATA[";
    public static final String CDATA_END = "]]>";
    public static final URI XML_SCHEMA_NAMESPACE = URI.create("http://www.w3.org/2001/xml.xsd");
    private Document dom;

    public abstract AbstractC21512b copy();

    public abstract AbstractC21513c getRoot(XPath xPath);

    public abstract String getRootElementNamespace();

    public AbstractC21512b(Document document) {
        this.dom = document;
    }

    public Document getW3CDocument() {
        return this.dom;
    }

    public Element createRoot(String str) {
        Element createElementNS = getW3CDocument().createElementNS(getRootElementNamespace(), str);
        getW3CDocument().appendChild(createElementNS);
        return createElementNS;
    }
}
