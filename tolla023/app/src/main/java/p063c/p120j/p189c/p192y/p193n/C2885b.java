package p063c.p120j.p189c.p192y.p193n;

import java.lang.reflect.Type;
import java.util.Collection;
import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.AbstractC2833w;
import p063c.p120j.p189c.C2807f;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p190a0.EnumC2794b;
import p063c.p120j.p189c.p192y.AbstractC2872i;
import p063c.p120j.p189c.p192y.C2840b;
import p063c.p120j.p189c.p192y.C2844c;
import p063c.p120j.p189c.p196z.C2954a;

/* renamed from: c.j.c.y.n.b */
/* loaded from: classes.dex */
public final class C2885b implements AbstractC2833w {

    /* renamed from: a */
    private final C2844c f12350a;

    /* renamed from: c.j.c.y.n.b$a */
    /* loaded from: classes.dex */
    private static final class C2886a<E> extends AbstractC2831v<Collection<E>> {

        /* renamed from: a */
        private final AbstractC2831v<E> f12351a;

        /* renamed from: b */
        private final AbstractC2872i<? extends Collection<E>> f12352b;

        public C2886a(C2807f c2807f, Type type, AbstractC2831v<E> abstractC2831v, AbstractC2872i<? extends Collection<E>> abstractC2872i) {
            this.f12351a = new C2910m(c2807f, abstractC2831v, type);
            this.f12352b = abstractC2872i;
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: g */
        public Collection<E> mo16794d(C2792a c2792a) {
            if (c2792a.mo16897X() == EnumC2794b.NULL) {
                c2792a.mo16899T();
                return null;
            }
            Collection<E> mo16928a = this.f12352b.mo16928a();
            c2792a.mo16896b();
            while (c2792a.mo16906J()) {
                mo16928a.add(this.f12351a.mo16794d(c2792a));
            }
            c2792a.mo16909F();
            return mo16928a;
        }

        @Override // p063c.p120j.p189c.AbstractC2831v
        /* renamed from: h */
        public void mo16793f(C2795c c2795c, Collection<E> collection) {
            if (collection == null) {
                c2795c.mo16884M();
                return;
            }
            c2795c.mo16875n();
            for (E e : collection) {
                this.f12351a.mo16793f(c2795c, e);
            }
            c2795c.mo16887F();
        }
    }

    public C2885b(C2844c c2844c) {
        this.f12350a = c2844c;
    }

    @Override // p063c.p120j.p189c.AbstractC2833w
    /* renamed from: a */
    public <T> AbstractC2831v<T> mo16790a(C2807f c2807f, C2954a<T> c2954a) {
        Type m16776e = c2954a.m16776e();
        Class<? super T> m16778c = c2954a.m16778c();
        if (!Collection.class.isAssignableFrom(m16778c)) {
            return null;
        }
        Type m16980h = C2840b.m16980h(m16776e, m16778c);
        return new C2886a(c2807f, m16980h, c2807f.m17048k(C2954a.m16779b(m16980h)), this.f12350a.m16966a(c2954a));
    }
}
