package org.seamless.xhtml;

import javax.xml.xpath.XPath;
import org.seamless.xhtml.XHTML;
import org.w3c.dom.Element;

/* renamed from: org.seamless.xhtml.e */
/* loaded from: classes.dex */
public class C21499e extends C21505i {
    public C21499e(XPath xPath, Element element) {
        super(xPath, element);
    }

    /* renamed from: a */
    public C21498d m1180a() {
        return C21498d.m1181a(m1166a(XHTML.ATTR.href));
    }

    /* renamed from: b */
    public String m1179b() {
        return m1166a(XHTML.ATTR.rel);
    }

    /* renamed from: c */
    public String m1178c() {
        return m1166a(XHTML.ATTR.rev);
    }
}
