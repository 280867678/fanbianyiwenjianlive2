package org.seamless.xhtml;

import javax.xml.xpath.XPath;
import org.seamless.xhtml.XHTML;
import org.seamless.xml.AbstractC21513c;
import org.w3c.dom.Element;

/* renamed from: org.seamless.xhtml.h */
/* loaded from: classes.dex */
public class C21502h extends C21505i {
    public C21502h(XPath xPath, Element element) {
        super(xPath, element);
    }

    /* renamed from: a */
    public C21495c m1171a() {
        return new AbstractC21513c<C21505i, C21505i>.AbstractC21515b<C21495c>(this) { // from class: org.seamless.xhtml.h.1
            /* renamed from: a */
            public C21495c build(Element element) {
                return new C21495c(C21502h.this.getXpath(), element);
            }
        }.firstChildOrNull(XHTML.ELEMENT.head.name());
    }

    /* renamed from: b */
    public C21494b m1170b() {
        return new AbstractC21513c<C21505i, C21505i>.AbstractC21515b<C21494b>(this) { // from class: org.seamless.xhtml.h.2
            /* renamed from: a */
            public C21494b build(Element element) {
                return new C21494b(C21502h.this.getXpath(), element);
            }
        }.firstChildOrNull(XHTML.ELEMENT.body.name());
    }
}
