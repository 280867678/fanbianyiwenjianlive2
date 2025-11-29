package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.Document;
import org.jsoup.p588a.C21201c;

/* renamed from: org.jsoup.nodes.m */
/* loaded from: classes.dex */
public class C21243m extends AbstractC21238i {
    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    public String mo2011a() {
        return "#text";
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

    public C21243m(String str) {
        this.f65948c = str;
    }

    /* renamed from: b */
    public String mo2018b() {
        return C21201c.m2513c(m2016f());
    }

    /* renamed from: a */
    public C21243m m2020a(String str) {
        m2072f(str);
        return this;
    }

    /* renamed from: f */
    public String m2016f() {
        return m2071j();
    }

    /* renamed from: k */
    public boolean m2012k() {
        return C21201c.m2526a(m2071j());
    }

    /* renamed from: a */
    public C21243m m2021a(int i) {
        String j = m2071j();
        C21220c.m2332a(i >= 0, "Split offset must be not be negative");
        C21220c.m2332a(i < j.length(), "Split offset must not be greater than current text length");
        String substring = j.substring(0, i);
        String substring2 = j.substring(i);
        m2020a(substring);
        C21243m mVar = new C21243m(substring2);
        if (mo2056ai() != null) {
            mo2056ai().m2042b(m2043av() + 1, mVar);
        }
        return mVar;
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    void mo2010a(Appendable appendable, int i, Document.OutputSettings outputSettings) throws IOException {
        boolean f = outputSettings.m2278f();
        if (f && ((m2043av() == 0 && (this.f65950e instanceof Element) && ((Element) this.f65950e).m2169y().m1783d() && !m2012k()) || (outputSettings.m2277g() && m2046as().size() > 0 && !m2012k()))) {
            m2038c(appendable, i, outputSettings);
        }
        Entities.m2165a(appendable, m2071j(), outputSettings, false, f && !Element.m2192e(this.f65950e), f && (this.f65950e instanceof Document));
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    public String toString() {
        return mo2029l();
    }

    /* renamed from: d */
    public C21243m mo2000e() {
        return (C21243m) super.clone();
    }

    /* renamed from: g */
    public static C21243m m2015g(String str) {
        return new C21243m(Entities.m2153e(str));
    }

    /* renamed from: h */
    static String m2014h(String str) {
        return C21201c.m2513c(str);
    }

    /* renamed from: j */
    static String m2013j(String str) {
        return str.replaceFirst("^\\s+", "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m2019a(StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() - 1) == ' ';
    }
}
