package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.C21198a;
import org.jsoup.nodes.Document;
import org.jsoup.parser.C21350e;

/* renamed from: org.jsoup.nodes.d */
/* loaded from: classes.dex */
public class C21233d extends AbstractC21238i {
    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    public String mo2011a() {
        return "#comment";
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: b */
    void mo2006b(Appendable appendable, int i, Document.OutputSettings outputSettings) {
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    public /* bridge */ /* synthetic */ AbstractC21239j mo2008a(String str, String str2) {
        return super.mo2008a(str, str2);
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: b */
    public /* bridge */ /* synthetic */ String mo2005b(String str) {
        return super.mo2005b(str);
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: c */
    public /* bridge */ /* synthetic */ AbstractC21239j mo2003c(String str) {
        return super.mo2003c(str);
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: d */
    public /* bridge */ /* synthetic */ boolean mo2001d(String str) {
        return super.mo2001d(str);
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: e */
    public /* bridge */ /* synthetic */ String mo1999e(String str) {
        return super.mo1999e(str);
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: g */
    public /* bridge */ /* synthetic */ AbstractC21239j mo1998g() {
        return super.mo1998g();
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: h */
    public /* bridge */ /* synthetic */ int mo1997h() {
        return super.mo1997h();
    }

    @Override // org.jsoup.nodes.AbstractC21238i, org.jsoup.nodes.AbstractC21239j
    /* renamed from: i */
    public /* bridge */ /* synthetic */ String mo1996i() {
        return super.mo1996i();
    }

    public C21233d(String str) {
        this.f65948c = str;
    }

    /* renamed from: b */
    public String m2094b() {
        return m2071j();
    }

    /* renamed from: a */
    public C21233d m2095a(String str) {
        m2072f(str);
        return this;
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    void mo2010a(Appendable appendable, int i, Document.OutputSettings outputSettings) throws IOException {
        if (outputSettings.m2278f() && ((m2043av() == 0 && (this.f65950e instanceof Element) && ((Element) this.f65950e).m2169y().m1783d()) || outputSettings.m2277g())) {
            m2038c(appendable, i, outputSettings);
        }
        appendable.append("<!--").append(m2094b()).append("-->");
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    public String toString() {
        return mo2029l();
    }

    /* renamed from: c */
    public C21233d mo2000e() {
        return (C21233d) super.clone();
    }

    /* renamed from: d */
    public boolean m2092d() {
        String b = m2094b();
        return b.length() > 1 && (b.startsWith("!") || b.startsWith("?"));
    }

    /* renamed from: f */
    public C21244n m2091f() {
        String b = m2094b();
        Document a = C21198a.m2542a("<" + b.substring(1, b.length() - 1) + ">", mo1996i(), C21350e.m1791f());
        if (a.m2264F().size() <= 0) {
            return null;
        }
        Element a2 = a.m2236a(0);
        C21244n nVar = new C21244n(C21241k.m2022b(a).m1794d().m1812a(a2.m2173w()), b.startsWith("!"));
        nVar.mo2024v().m2129a(a2.mo2024v());
        return nVar;
    }
}
