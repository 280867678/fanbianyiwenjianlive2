package p063c.p118i.p187c.p190y.p191n;

import java.lang.reflect.Type;
import java.util.Collection;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.AbstractC2809w;
import p063c.p118i.p187c.C2783f;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p188a0.EnumC2770b;
import p063c.p118i.p187c.p190y.AbstractC2848i;
import p063c.p118i.p187c.p190y.C2816b;
import p063c.p118i.p187c.p190y.C2820c;
import p063c.p118i.p187c.p194z.C2930a;

/* renamed from: c.i.c.y.n.b */
/* loaded from: classes.dex */
public final class C2861b implements AbstractC2809w {

    /* renamed from: a */
    private final C2820c f12322a;

    /* renamed from: c.i.c.y.n.b$a */
    /* loaded from: classes.dex */
    private static final class C2862a<E> extends AbstractC2807v<Collection<E>> {

        /* renamed from: a */
        private final AbstractC2807v<E> f12323a;

        /* renamed from: b */
        private final AbstractC2848i<? extends Collection<E>> f12324b;

        public C2862a(C2783f c2783f, Type type, AbstractC2807v<E> abstractC2807v, AbstractC2848i<? extends Collection<E>> abstractC2848i) {
            this.f12323a = new C2886m(c2783f, abstractC2807v, type);
            this.f12324b = abstractC2848i;
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: g */
        public Collection<E> mo15787d(C2768a c2768a) {
            if (c2768a.mo15890V() == EnumC2770b.NULL) {
                c2768a.mo15892R();
                return null;
            }
            Collection<E> mo15921a = this.f12324b.mo15921a();
            c2768a.mo15889b();
            while (c2768a.mo15899H()) {
                mo15921a.add(this.f12323a.mo15787d(c2768a));
            }
            c2768a.mo15902D();
            return mo15921a;
        }

        @Override // p063c.p118i.p187c.AbstractC2807v
        /* renamed from: h */
        public void mo15786f(C2771c c2771c, Collection<E> collection) {
            if (collection == null) {
                c2771c.mo15877K();
                return;
            }
            c2771c.mo15868l();
            for (E e : collection) {
                this.f12323a.mo15786f(c2771c, e);
            }
            c2771c.mo15880D();
        }
    }

    public C2861b(C2820c c2820c) {
        this.f12322a = c2820c;
    }

    @Override // p063c.p118i.p187c.AbstractC2809w
    /* renamed from: a */
    public <T> AbstractC2807v<T> mo15783a(C2783f c2783f, C2930a<T> c2930a) {
        Type m15769e = c2930a.m15769e();
        Class<? super T> m15771c = c2930a.m15771c();
        if (!Collection.class.isAssignableFrom(m15771c)) {
            return null;
        }
        Type m15973h = C2816b.m15973h(m15769e, m15771c);
        return new C2862a(c2783f, m15973h, c2783f.m16041k(C2930a.m15772b(m15973h)), this.f12322a.m15959a(c2930a));
    }
}
