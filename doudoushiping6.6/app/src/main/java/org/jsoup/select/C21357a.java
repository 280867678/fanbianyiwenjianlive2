package org.jsoup.select;

import org.jsoup.nodes.AbstractC21239j;
import org.jsoup.nodes.Element;
import org.jsoup.select.NodeFilter;

/* renamed from: org.jsoup.select.a */
/* loaded from: classes.dex */
public class C21357a {
    private C21357a() {
    }

    /* renamed from: a */
    public static Elements m1688a(AbstractC21363c cVar, Element element) {
        Elements elements = new Elements();
        C21401d.m1675a(new C21358a(element, elements, cVar), element);
        return elements;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.jsoup.select.a$a */
    /* loaded from: classes.dex */
    public static class C21358a implements AbstractC21402e {

        /* renamed from: a */
        private final Element f66120a;

        /* renamed from: b */
        private final Elements f66121b;

        /* renamed from: c */
        private final AbstractC21363c f66122c;

        @Override // org.jsoup.select.AbstractC21402e
        /* renamed from: b */
        public void mo1672b(AbstractC21239j jVar, int i) {
        }

        C21358a(Element element, Elements elements, AbstractC21363c cVar) {
            this.f66120a = element;
            this.f66121b = elements;
            this.f66122c = cVar;
        }

        @Override // org.jsoup.select.AbstractC21402e
        /* renamed from: a */
        public void mo1673a(AbstractC21239j jVar, int i) {
            if (jVar instanceof Element) {
                Element element = (Element) jVar;
                if (this.f66122c.mo1651a(this.f66120a, element)) {
                    this.f66121b.add(element);
                }
            }
        }
    }

    /* renamed from: b */
    public static Element m1687b(AbstractC21363c cVar, Element element) {
        C21359b bVar = new C21359b(element, cVar);
        C21401d.m1677a(bVar, element);
        return bVar.f66124b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.jsoup.select.a$b */
    /* loaded from: classes.dex */
    public static class C21359b implements NodeFilter {

        /* renamed from: a */
        private final Element f66123a;

        /* renamed from: b */
        private Element f66124b = null;

        /* renamed from: c */
        private final AbstractC21363c f66125c;

        C21359b(Element element, AbstractC21363c cVar) {
            this.f66123a = element;
            this.f66125c = cVar;
        }

        @Override // org.jsoup.select.NodeFilter
        /* renamed from: a */
        public NodeFilter.FilterResult mo1686a(AbstractC21239j jVar, int i) {
            if (jVar instanceof Element) {
                Element element = (Element) jVar;
                if (this.f66125c.mo1651a(this.f66123a, element)) {
                    this.f66124b = element;
                    return NodeFilter.FilterResult.STOP;
                }
            }
            return NodeFilter.FilterResult.CONTINUE;
        }

        @Override // org.jsoup.select.NodeFilter
        /* renamed from: b */
        public NodeFilter.FilterResult mo1684b(AbstractC21239j jVar, int i) {
            return NodeFilter.FilterResult.CONTINUE;
        }
    }
}
