package p063c.p118i.p187c.p190y.p191n;

import java.lang.reflect.Type;
import java.util.Collection;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.AbstractC2791w;
import p063c.p118i.p187c.C2765f;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p188a0.EnumC2752b;
import p063c.p118i.p187c.p190y.AbstractC2830i;
import p063c.p118i.p187c.p190y.C2798b;
import p063c.p118i.p187c.p190y.C2802c;
import p063c.p118i.p187c.p194z.C2912a;

/* renamed from: c.i.c.y.n.b */
/* loaded from: classes.dex */
public final class C2843b implements AbstractC2791w {

    /* renamed from: a */
    private final C2802c f12316a;

    /* renamed from: c.i.c.y.n.b$a */
    /* loaded from: classes.dex */
    private static final class C2844a<E> extends AbstractC2789v<Collection<E>> {

        /* renamed from: a */
        private final AbstractC2789v<E> f12317a;

        /* renamed from: b */
        private final AbstractC2830i<? extends Collection<E>> f12318b;

        public C2844a(C2765f c2765f, Type type, AbstractC2789v<E> abstractC2789v, AbstractC2830i<? extends Collection<E>> abstractC2830i) {
            this.f12317a = new C2868m(c2765f, abstractC2789v, type);
            this.f12318b = abstractC2830i;
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: g */
        public Collection<E> mo9816d(C2750a c2750a) {
            if (c2750a.mo9835V() == EnumC2752b.NULL) {
                c2750a.mo9833R();
                return null;
            }
            Collection<E> mo9963a = this.f12318b.mo9963a();
            c2750a.mo9837b();
            while (c2750a.mo9825H()) {
                mo9963a.add(this.f12317a.mo9816d(c2750a));
            }
            c2750a.mo9822D();
            return mo9963a;
        }

        @Override // p063c.p118i.p187c.AbstractC2789v
        /* renamed from: h */
        public void mo9817f(C2753c c2753c, Collection<E> collection) {
            if (collection == null) {
                c2753c.mo9850K();
                return;
            }
            c2753c.mo9862l();
            for (E e : collection) {
                this.f12317a.mo9817f(c2753c, e);
            }
            c2753c.mo9844D();
        }
    }

    public C2843b(C2802c c2802c) {
        this.f12316a = c2802c;
    }

    @Override // p063c.p118i.p187c.AbstractC2791w
    /* renamed from: a */
    public <T> AbstractC2789v<T> mo9937a(C2765f c2765f, C2912a<T> c2912a) {
        Type mo10111e = c2912a.mo10111e();
        Class<? super T> mo10110c = c2912a.mo10110c();
        if (!Collection.class.isAssignableFrom(mo10110c)) {
            return null;
        }
        Type m13613h = C2798b.m13613h(mo10111e, mo10110c);
        return new C2844a(c2765f, m13613h, c2765f.mo9870k(C2912a.m13934b(m13613h)), this.f12316a.mo9961a(c2912a));
    }
}
