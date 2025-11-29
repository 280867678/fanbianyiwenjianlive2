package org.jsoup.select;

import java.util.Iterator;
import org.jsoup.nodes.Element;

/* renamed from: org.jsoup.select.g */
/* loaded from: classes.dex */
abstract class AbstractC21404g extends AbstractC21363c {

    /* renamed from: a */
    AbstractC21363c f66153a;

    /* renamed from: org.jsoup.select.g$g */
    /* loaded from: classes.dex */
    static class C21411g extends AbstractC21363c {
        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return element == element2;
        }
    }

    AbstractC21404g() {
    }

    /* renamed from: org.jsoup.select.g$a */
    /* loaded from: classes.dex */
    static class C21405a extends AbstractC21404g {
        public C21405a(AbstractC21363c cVar) {
            this.f66153a = cVar;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            Iterator<Element> it2 = element2.m2243T().iterator();
            while (it2.hasNext()) {
                Element next = it2.next();
                if (next != element2 && this.f66153a.mo1651a(element2, next)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format(":has(%s)", this.f66153a);
        }
    }

    /* renamed from: org.jsoup.select.g$d */
    /* loaded from: classes.dex */
    static class C21408d extends AbstractC21404g {
        public C21408d(AbstractC21363c cVar) {
            this.f66153a = cVar;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            return !this.f66153a.mo1651a(element, element2);
        }

        public String toString() {
            return String.format(":not%s", this.f66153a);
        }
    }

    /* renamed from: org.jsoup.select.g$e */
    /* loaded from: classes.dex */
    static class C21409e extends AbstractC21404g {
        public C21409e(AbstractC21363c cVar) {
            this.f66153a = cVar;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            if (element == element2) {
                return false;
            }
            for (Element C = element2.mo2056ai(); !this.f66153a.mo1651a(element, C); C = C.mo2056ai()) {
                if (C == element) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return String.format(":parent%s", this.f66153a);
        }
    }

    /* renamed from: org.jsoup.select.g$b */
    /* loaded from: classes.dex */
    static class C21406b extends AbstractC21404g {
        public C21406b(AbstractC21363c cVar) {
            this.f66153a = cVar;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            Element C;
            return (element == element2 || (C = element2.mo2056ai()) == null || !this.f66153a.mo1651a(element, C)) ? false : true;
        }

        public String toString() {
            return String.format(":ImmediateParent%s", this.f66153a);
        }
    }

    /* renamed from: org.jsoup.select.g$f */
    /* loaded from: classes.dex */
    static class C21410f extends AbstractC21404g {
        public C21410f(AbstractC21363c cVar) {
            this.f66153a = cVar;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            if (element == element2) {
                return false;
            }
            for (Element O = element2.m2248O(); O != null; O = O.m2248O()) {
                if (this.f66153a.mo1651a(element, O)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format(":prev*%s", this.f66153a);
        }
    }

    /* renamed from: org.jsoup.select.g$c */
    /* loaded from: classes.dex */
    static class C21407c extends AbstractC21404g {
        public C21407c(AbstractC21363c cVar) {
            this.f66153a = cVar;
        }

        @Override // org.jsoup.select.AbstractC21363c
        /* renamed from: a */
        public boolean mo1651a(Element element, Element element2) {
            Element O;
            return (element == element2 || (O = element2.m2248O()) == null || !this.f66153a.mo1651a(element, O)) ? false : true;
        }

        public String toString() {
            return String.format(":prev%s", this.f66153a);
        }
    }
}
