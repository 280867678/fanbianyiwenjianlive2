package org.jsoup.nodes;

import java.io.IOException;
import java.util.Iterator;
import org.jsoup.SerializationException;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.Document;
import org.jsoup.p588a.C21201c;

/* renamed from: org.jsoup.nodes.n */
/* loaded from: classes.dex */
public class C21244n extends AbstractC21238i {

    /* renamed from: a */
    private final boolean f65954a;

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    public String mo2011a() {
        return "#declaration";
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

    public C21244n(String str, boolean z) {
        C21220c.m2337a((Object) str);
        this.f65948c = str;
        this.f65954a = z;
    }

    /* renamed from: b */
    public String m2007b() {
        return m2071j();
    }

    /* renamed from: c */
    public String m2004c() {
        StringBuilder a = C21201c.m2528a();
        try {
            m2009a(a, new Document.OutputSettings());
            return C21201c.m2523a(a).trim();
        } catch (IOException e) {
            throw new SerializationException(e);
        }
    }

    /* renamed from: a */
    private void m2009a(Appendable appendable, Document.OutputSettings outputSettings) throws IOException {
        Iterator<C21226a> it2 = mo2024v().iterator();
        while (it2.hasNext()) {
            C21226a next = it2.next();
            if (!next.getKey().equals(mo2011a())) {
                appendable.append(' ');
                next.m2150a(appendable, outputSettings);
            }
        }
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    void mo2010a(Appendable appendable, int i, Document.OutputSettings outputSettings) throws IOException {
        String str = "!";
        appendable.append("<").append(this.f65954a ? str : "?").append(m2071j());
        m2009a(appendable, outputSettings);
        if (!this.f65954a) {
            str = "?";
        }
        appendable.append(str).append(">");
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    public String toString() {
        return mo2029l();
    }

    /* renamed from: d */
    public C21244n mo2000e() {
        return (C21244n) super.clone();
    }
}
