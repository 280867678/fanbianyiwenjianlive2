package org.seamless.xhtml;

import javax.xml.xpath.XPath;
import org.seamless.xhtml.XHTML;
import org.w3c.dom.Element;

/* renamed from: org.seamless.xhtml.a */
/* loaded from: classes.dex */
public class C21493a extends C21505i {
    public C21493a(XPath xPath, Element element) {
        super(xPath, element);
    }

    /* renamed from: a */
    public String m1195a() {
        return m1166a(XHTML.ATTR.type);
    }

    /* renamed from: a */
    public C21493a m1194a(String str) {
        m1165a(XHTML.ATTR.type, str);
        return this;
    }

    /* renamed from: b */
    public C21498d m1193b() {
        return C21498d.m1181a(m1166a(XHTML.ATTR.href));
    }

    /* renamed from: b */
    public C21493a m1192b(String str) {
        m1165a(XHTML.ATTR.href, str);
        return this;
    }

    @Override // org.seamless.xml.AbstractC21513c
    public String toString() {
        return "(Anchor) " + m1166a(XHTML.ATTR.href);
    }
}
