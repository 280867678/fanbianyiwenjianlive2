package org.jsoup.p589b;

import java.util.Iterator;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.AbstractC21239j;
import org.jsoup.nodes.C21226a;
import org.jsoup.nodes.C21227b;
import org.jsoup.nodes.C21234e;
import org.jsoup.nodes.C21243m;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.C21350e;
import org.jsoup.parser.C21351f;
import org.jsoup.parser.ParseErrorList;
import org.jsoup.select.AbstractC21402e;
import org.jsoup.select.C21401d;

/* renamed from: org.jsoup.b.a */
/* loaded from: classes.dex */
public class C21202a {

    /* renamed from: a */
    private C21206b f65810a;

    public C21202a(C21206b bVar) {
        C21220c.m2337a(bVar);
        this.f65810a = bVar;
    }

    /* renamed from: a */
    public Document m2508a(Document document) {
        C21220c.m2337a(document);
        Document a = Document.m2314a(document.mo1996i());
        if (document.m2301f() != null) {
            m2506a(document.m2301f(), a.m2301f());
        }
        return a;
    }

    /* renamed from: b */
    public boolean m2505b(Document document) {
        C21220c.m2337a(document);
        return m2506a(document.m2301f(), Document.m2314a(document.mo1996i()).m2301f()) == 0 && document.m2302d().m2053al().isEmpty();
    }

    /* renamed from: a */
    public boolean m2511a(String str) {
        Document a = Document.m2314a("");
        Document a2 = Document.m2314a("");
        ParseErrorList tracking = ParseErrorList.tracking(1);
        a2.m2301f().m2235a(0, C21350e.m1803a(str, a2.m2301f(), "", tracking));
        return m2506a(a2.m2301f(), a.m2301f()) == 0 && tracking.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.jsoup.b.a$a */
    /* loaded from: classes.dex */
    public final class C21204a implements AbstractC21402e {

        /* renamed from: b */
        private int f65812b;

        /* renamed from: c */
        private final Element f65813c;

        /* renamed from: d */
        private Element f65814d;

        private C21204a(Element element, Element element2) {
            this.f65812b = 0;
            this.f65813c = element;
            this.f65814d = element2;
        }

        @Override // org.jsoup.select.AbstractC21402e
        /* renamed from: a */
        public void mo1673a(AbstractC21239j jVar, int i) {
            if (jVar instanceof Element) {
                Element element = (Element) jVar;
                if (C21202a.this.f65810a.m2502a(element.m2171x())) {
                    C21205b a = C21202a.this.m2507a(element);
                    Element element2 = a.f65815a;
                    this.f65814d.m2221a((AbstractC21239j) element2);
                    this.f65812b += a.f65816b;
                    this.f65814d = element2;
                } else if (jVar != this.f65813c) {
                    this.f65812b++;
                }
            } else if (jVar instanceof C21243m) {
                this.f65814d.m2221a((AbstractC21239j) new C21243m(((C21243m) jVar).m2016f()));
            } else if (!(jVar instanceof C21234e) || !C21202a.this.f65810a.m2502a(jVar.mo2056ai().mo2011a())) {
                this.f65812b++;
            } else {
                this.f65814d.m2221a((AbstractC21239j) new C21234e(((C21234e) jVar).m2089b()));
            }
        }

        @Override // org.jsoup.select.AbstractC21402e
        /* renamed from: b */
        public void mo1672b(AbstractC21239j jVar, int i) {
            if ((jVar instanceof Element) && C21202a.this.f65810a.m2502a(jVar.mo2011a())) {
                this.f65814d = this.f65814d.mo2056ai();
            }
        }
    }

    /* renamed from: a */
    private int m2506a(Element element, Element element2) {
        C21204a aVar = new C21204a(element, element2);
        C21401d.m1675a(aVar, element);
        return aVar.f65812b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C21205b m2507a(Element element) {
        String w = element.m2173w();
        C21227b bVar = new C21227b();
        Element element2 = new Element(C21351f.m1789a(w), element.mo1996i(), bVar);
        Iterator<C21226a> it2 = element.mo2024v().iterator();
        int i = 0;
        while (it2.hasNext()) {
            C21226a next = it2.next();
            if (this.f65810a.m2498a(w, element, next)) {
                bVar.m2130a(next);
            } else {
                i++;
            }
        }
        bVar.m2129a(this.f65810a.m2492b(w));
        return new C21205b(element2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.jsoup.b.a$b */
    /* loaded from: classes.dex */
    public static class C21205b {

        /* renamed from: a */
        Element f65815a;

        /* renamed from: b */
        int f65816b;

        C21205b(Element element, int i) {
            this.f65815a = element;
            this.f65816b = i;
        }
    }
}
