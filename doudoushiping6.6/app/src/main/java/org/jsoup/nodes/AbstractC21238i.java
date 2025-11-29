package org.jsoup.nodes;

import java.util.Collections;
import java.util.List;
import org.jsoup.helper.C21220c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.jsoup.nodes.i */
/* loaded from: classes.dex */
public abstract class AbstractC21238i extends AbstractC21239j {

    /* renamed from: a */
    private static final List<AbstractC21239j> f65947a = Collections.emptyList();

    /* renamed from: c */
    Object f65948c;

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: g */
    public AbstractC21239j mo1998g() {
        return this;
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: h */
    public int mo1997h() {
        return 0;
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: i */
    protected void mo2033i(String str) {
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: u */
    protected final boolean mo2025u() {
        return this.f65948c instanceof C21227b;
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: v */
    public final C21227b mo2024v() {
        m2073b();
        return (C21227b) this.f65948c;
    }

    /* renamed from: b */
    private void m2073b() {
        if (!mo2025u()) {
            Object obj = this.f65948c;
            C21227b bVar = new C21227b();
            this.f65948c = bVar;
            if (obj != null) {
                bVar.m2121b(mo2011a(), (String) obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public String m2071j() {
        return mo1999e(mo2011a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m2072f(String str) {
        mo2008a(mo2011a(), str);
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: e */
    public String mo1999e(String str) {
        C21220c.m2337a((Object) str);
        if (!mo2025u()) {
            return str.equals(mo2011a()) ? (String) this.f65948c : "";
        }
        return super.mo1999e(str);
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: a */
    public AbstractC21239j mo2008a(String str, String str2) {
        if (mo2025u() || !str.equals(mo2011a())) {
            m2073b();
            super.mo2008a(str, str2);
        } else {
            this.f65948c = str2;
        }
        return this;
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: d */
    public boolean mo2001d(String str) {
        m2073b();
        return super.mo2001d(str);
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: c */
    public AbstractC21239j mo2003c(String str) {
        m2073b();
        return super.mo2003c(str);
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: b */
    public String mo2005b(String str) {
        m2073b();
        return super.mo2005b(str);
    }

    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: i */
    public String mo1996i() {
        return m2054ak() ? mo2056ai().mo1996i() : "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: t */
    public List<AbstractC21239j> mo2026t() {
        return f65947a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public AbstractC21238i mo2035g(AbstractC21239j jVar) {
        AbstractC21238i iVar = (AbstractC21238i) super.mo2035g(jVar);
        if (mo2025u()) {
            iVar.f65948c = ((C21227b) this.f65948c).clone();
        }
        return iVar;
    }
}
