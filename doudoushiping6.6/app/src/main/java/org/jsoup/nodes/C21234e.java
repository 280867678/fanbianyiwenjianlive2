package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.nodes.Document;

/* renamed from: org.jsoup.nodes.e */
/* loaded from: classes.dex */
public class C21234e extends AbstractC21238i {
    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    public String mo2011a() {
        return "#data";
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

    public C21234e(String str) {
        this.f65948c = str;
    }

    /* renamed from: b */
    public String m2089b() {
        return m2071j();
    }

    /* renamed from: a */
    public C21234e m2090a(String str) {
        m2072f(str);
        return this;
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    void mo2010a(Appendable appendable, int i, Document.OutputSettings outputSettings) throws IOException {
        appendable.append(m2089b());
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    public String toString() {
        return mo2029l();
    }

    /* renamed from: c */
    public C21234e mo2000e() {
        return (C21234e) super.clone();
    }

    /* renamed from: b */
    public static C21234e m2088b(String str, String str2) {
        return new C21234e(Entities.m2153e(str));
    }
}
