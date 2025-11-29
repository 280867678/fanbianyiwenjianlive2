package org.jsoup.nodes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jsoup.C21198a;
import org.jsoup.Connection;
import org.jsoup.helper.C21214b;
import org.jsoup.helper.C21220c;
import org.jsoup.parser.C21351f;
import org.jsoup.select.Elements;

/* renamed from: org.jsoup.nodes.h */
/* loaded from: classes.dex */
public class C21237h extends Element {

    /* renamed from: b */
    private final Elements f65946b = new Elements();

    public C21237h(C21351f fVar, String str, C21227b bVar) {
        super(fVar, str, bVar);
    }

    /* renamed from: b */
    public Elements m2080b() {
        return this.f65946b;
    }

    /* renamed from: c */
    public C21237h m2078c(Element element) {
        this.f65946b.add(element);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.AbstractC21239j
    /* renamed from: j */
    public void mo2031j(AbstractC21239j jVar) {
        super.mo2031j(jVar);
        this.f65946b.remove(jVar);
    }

    /* renamed from: c */
    public Connection m2079c() {
        String b = mo2001d("action") ? mo2005b("action") : mo1996i();
        C21220c.m2334a(b, "Could not determine a form action URL for submit. Ensure you set a base URI when parsing.");
        return C21198a.m2539b(b).mo2458a(m2077d()).mo2455a(mo1999e("method").toUpperCase().equals("POST") ? Connection.Method.POST : Connection.Method.GET);
    }

    /* renamed from: d */
    public List<Connection.AbstractC21195b> m2077d() {
        Element first;
        ArrayList arrayList = new ArrayList();
        Iterator<Element> it2 = this.f65946b.iterator();
        while (it2.hasNext()) {
            Element next = it2.next();
            if (next.m2169y().m1776k() && !next.mo2001d("disabled")) {
                String e = next.mo1999e("name");
                if (e.length() != 0) {
                    String e2 = next.mo1999e("type");
                    if (!e2.equalsIgnoreCase("button")) {
                        if ("select".equals(next.m2171x())) {
                            boolean z = false;
                            Iterator<Element> it3 = next.m2185k("option[selected]").iterator();
                            while (it3.hasNext()) {
                                arrayList.add(C21214b.C21217b.m2418a(e, it3.next().m2215ab()));
                                z = true;
                            }
                            if (!z && (first = next.m2185k("option").first()) != null) {
                                arrayList.add(C21214b.C21217b.m2418a(e, first.m2215ab()));
                            }
                        } else if (!"checkbox".equalsIgnoreCase(e2) && !"radio".equalsIgnoreCase(e2)) {
                            arrayList.add(C21214b.C21217b.m2418a(e, next.m2215ab()));
                        } else if (next.mo2001d("checked")) {
                            arrayList.add(C21214b.C21217b.m2418a(e, next.m2215ab().length() > 0 ? next.m2215ab() : "on"));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public C21237h mo2075s() {
        return (C21237h) super.mo2000e();
    }
}
