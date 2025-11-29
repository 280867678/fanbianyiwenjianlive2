package org.seamless.xhtml;

import javax.xml.xpath.XPath;
import org.seamless.xhtml.XHTML;
import org.seamless.xml.AbstractC21513c;
import org.w3c.dom.Element;

/* renamed from: org.seamless.xhtml.c */
/* loaded from: classes.dex */
public class C21495c extends C21505i {
    public C21495c(XPath xPath, Element element) {
        super(xPath, element);
    }

    /* renamed from: a */
    public C21505i m1191a() {
        return (C21505i) this.CHILD_BUILDER.firstChildOrNull(XHTML.ELEMENT.title.name());
    }

    /* renamed from: b */
    public C21499e[] m1190b() {
        return new AbstractC21513c<C21505i, C21505i>.AbstractC21514a<C21499e>(this) { // from class: org.seamless.xhtml.c.1
            /* renamed from: a */
            public C21499e build(Element element) {
                return new C21499e(C21495c.this.getXpath(), element);
            }

            /* renamed from: a */
            public C21499e[] newChildrenArray(int i) {
                return new C21499e[i];
            }
        }.getChildElements(XHTML.ELEMENT.link.name());
    }

    /* renamed from: c */
    public C21500f[] m1189c() {
        return new AbstractC21513c<C21505i, C21505i>.AbstractC21514a<C21500f>(this) { // from class: org.seamless.xhtml.c.2
            /* renamed from: a */
            public C21500f build(Element element) {
                return new C21500f(C21495c.this.getXpath(), element);
            }

            /* renamed from: a */
            public C21500f[] newChildrenArray(int i) {
                return new C21500f[i];
            }
        }.getChildElements(XHTML.ELEMENT.meta.name());
    }

    /* renamed from: d */
    public C21505i[] m1188d() {
        return (C21505i[]) this.CHILD_BUILDER.getChildElements(XHTML.ELEMENT.style.name());
    }

    /* renamed from: e */
    public C21505i[] m1187e() {
        return (C21505i[]) this.CHILD_BUILDER.getChildElements(XHTML.ELEMENT.script.name());
    }
}
