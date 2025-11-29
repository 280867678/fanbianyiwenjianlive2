package org.seamless.xhtml;

import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import javax.xml.xpath.XPath;
import org.seamless.xhtml.XHTML;
import org.seamless.xml.AbstractC21513c;
import org.w3c.dom.Element;

/* renamed from: org.seamless.xhtml.i */
/* loaded from: classes.dex */
public class C21505i extends AbstractC21513c<C21505i, C21505i> {

    /* renamed from: a */
    public static final String f66654a = "h";

    public C21505i(XPath xPath, Element element) {
        super(xPath, element);
    }

    @Override // org.seamless.xml.AbstractC21513c
    protected AbstractC21513c<C21505i, C21505i>.AbstractC21515b<C21505i> createParentBuilder(AbstractC21513c cVar) {
        return new AbstractC21513c<C21505i, C21505i>.AbstractC21515b<C21505i>(cVar) { // from class: org.seamless.xhtml.i.1
            /* renamed from: a */
            public C21505i build(Element element) {
                return new C21505i(C21505i.this.getXpath(), element);
            }
        };
    }

    @Override // org.seamless.xml.AbstractC21513c
    protected AbstractC21513c<C21505i, C21505i>.AbstractC21514a<C21505i> createChildBuilder(AbstractC21513c cVar) {
        return new AbstractC21513c<C21505i, C21505i>.AbstractC21514a<C21505i>(cVar) { // from class: org.seamless.xhtml.i.2
            /* renamed from: a */
            public C21505i[] newChildrenArray(int i) {
                return new C21505i[i];
            }

            /* renamed from: a */
            public C21505i build(Element element) {
                return new C21505i(C21505i.this.getXpath(), element);
            }
        };
    }

    @Override // org.seamless.xml.AbstractC21513c
    protected String prefix(String str) {
        return "h:" + str;
    }

    /* renamed from: f */
    public XHTML.ELEMENT m1154f() {
        return XHTML.ELEMENT.valueOf(getElementName());
    }

    /* renamed from: a */
    public C21505i[] m1164a(XHTML.ELEMENT element) {
        return (C21505i[]) super.getChildren(element.name());
    }

    /* renamed from: b */
    public C21505i m1160b(XHTML.ELEMENT element) {
        return (C21505i) super.getFirstChild(element.name());
    }

    /* renamed from: c */
    public C21505i[] m1158c(XHTML.ELEMENT element) {
        return (C21505i[]) super.findChildren(element.name());
    }

    /* renamed from: d */
    public C21505i m1156d(XHTML.ELEMENT element) {
        return (C21505i) super.createChild(element.name(), XHTML.f66625a);
    }

    /* renamed from: a */
    public String m1166a(XHTML.ATTR attr) {
        return getAttribute(attr.name());
    }

    /* renamed from: a */
    public C21505i m1165a(XHTML.ATTR attr, String str) {
        super.setAttribute(attr.name(), str);
        return this;
    }

    /* renamed from: g */
    public String m1152g() {
        return m1166a(XHTML.ATTR.id);
    }

    /* renamed from: c */
    public C21505i m1159c(String str) {
        m1165a(XHTML.ATTR.id, str);
        return this;
    }

    /* renamed from: h */
    public String m1150h() {
        return m1166a(XHTML.ATTR.title);
    }

    /* renamed from: d */
    public C21505i m1157d(String str) {
        m1165a(XHTML.ATTR.title, str);
        return this;
    }

    /* renamed from: e */
    public C21505i m1155e(String str) {
        setAttribute(XHTML.ATTR.CLASS, str);
        return this;
    }

    /* renamed from: a */
    public C21505i m1162a(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArr.length; i++) {
            sb.append(strArr[i]);
            if (i != strArr.length - 1) {
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            }
        }
        setAttribute(XHTML.ATTR.CLASS, sb.toString());
        return this;
    }

    /* renamed from: i */
    public String[] m1148i() {
        String attribute = getAttribute(XHTML.ATTR.CLASS);
        if (attribute == null) {
            return new String[0];
        }
        return attribute.split(ConstantUtils.PLACEHOLDER_STR_ONE);
    }

    /* renamed from: j */
    public C21501g[] m1147j() {
        return C21501g.m1176a(m1166a(XHTML.ATTR.style));
    }

    /* renamed from: f */
    public C21501g m1153f(String str) {
        C21501g[] j;
        for (C21501g gVar : m1147j()) {
            if (gVar.m1177a().equals(str)) {
                return gVar;
            }
        }
        return null;
    }

    /* renamed from: k */
    public C21493a[] m1146k() {
        return m1167a((String) null, (String) null);
    }

    /* renamed from: g */
    public C21493a[] m1151g(String str) {
        return m1167a(str, (String) null);
    }

    /* renamed from: a */
    public C21493a[] m1167a(String str, String str2) {
        C21505i[] a = m1163a(XHTML.ELEMENT.a, str2);
        ArrayList arrayList = new ArrayList(a.length);
        for (C21505i iVar : a) {
            String a2 = iVar.m1166a(XHTML.ATTR.href);
            if (str == null || (a2 != null && a2.startsWith(str))) {
                arrayList.add(new C21493a(getXpath(), iVar.getW3CElement()));
            }
        }
        return (C21493a[]) arrayList.toArray(new C21493a[arrayList.size()]);
    }

    /* renamed from: a */
    public C21505i[] m1163a(XHTML.ELEMENT element, String str) {
        C21505i[] c;
        ArrayList arrayList = new ArrayList();
        for (C21505i iVar : m1158c(element)) {
            if (str == null) {
                arrayList.add(iVar);
            } else {
                String[] i = iVar.m1148i();
                int length = i.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (i[i2].matches(str)) {
                        arrayList.add(iVar);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        return (C21505i[]) arrayList.toArray(this.CHILD_BUILDER.newChildrenArray(arrayList.size()));
    }

    /* renamed from: h */
    public C21505i setContent(String str) {
        super.setContent(str);
        return this;
    }

    /* renamed from: b */
    public C21505i setAttribute(String str, String str2) {
        super.setAttribute(str, str2);
        return this;
    }
}
