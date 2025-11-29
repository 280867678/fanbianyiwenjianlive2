package org.seamless.xhtml;

import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import javax.xml.xpath.XPath;
import org.seamless.xml.AbstractC21512b;
import org.w3c.dom.Document;

/* loaded from: classes.dex */
public class XHTML extends AbstractC21512b {

    /* renamed from: a */
    public static final String f66625a = "http://www.w3.org/1999/xhtml";

    /* renamed from: b */
    public static final String f66626b = "org/seamless/schemas/xhtml1-strict.xsd";

    /* loaded from: classes.dex */
    public enum ATTR {
        id,
        style,
        title,
        type,
        href,
        name,
        content,
        scheme,
        rel,
        rev,
        colspan,
        rowspan,
        src,
        alt,
        action,
        method;
        
        public static final String CLASS = "class";
    }

    /* loaded from: classes.dex */
    public enum ELEMENT {
        html,
        head,
        title,
        meta,
        link,
        script,
        style,
        body,
        div,
        span,
        p,
        object,
        a,
        img,
        pre,
        h1,
        h2,
        h3,
        h4,
        h5,
        h6,
        table,
        thead,
        tfoot,
        tbody,
        tr,
        th,
        td,
        ul,
        ol,
        li,
        dl,
        dt,
        dd,
        form,
        input,
        select,
        option
    }

    @Override // org.seamless.xml.AbstractC21512b
    public String getRootElementNamespace() {
        return f66625a;
    }

    /* renamed from: a */
    public static Source[] m1199a() {
        return new Source[]{new StreamSource(XHTML.class.getClassLoader().getResourceAsStream(f66626b))};
    }

    public XHTML(Document document) {
        super(document);
    }

    /* renamed from: a */
    public C21502h m1197a(XPath xPath, ELEMENT element) {
        super.createRoot(element.name());
        return getRoot(xPath);
    }

    /* renamed from: a */
    public C21502h getRoot(XPath xPath) {
        return new C21502h(xPath, getW3CDocument().getDocumentElement());
    }

    /* renamed from: b */
    public XHTML copy() {
        return new XHTML((Document) getW3CDocument().cloneNode(true));
    }
}
