package p392d.p393a.p400r.p405e.p408c;

import p392d.p393a.AbstractC6912h;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p399q.AbstractC6945e;
import p392d.p393a.p400r.p402b.C6968b;
import p392d.p393a.p400r.p404d.AbstractC6973a;

/* renamed from: d.a.r.e.c.h */
/* loaded from: classes2.dex */
public final class C6993h<T, U> extends AbstractC6983a<T, U> {

    /* renamed from: b */
    final AbstractC6945e<? super T, ? extends U> f28841b;

    /* renamed from: d.a.r.e.c.h$a */
    /* loaded from: classes2.dex */
    static final class C6994a<T, U> extends AbstractC6973a<T, U> {

        /* renamed from: f */
        final AbstractC6945e<? super T, ? extends U> f28842f;

        C6994a(AbstractC6914j<? super U> abstractC6914j, AbstractC6945e<? super T, ? extends U> abstractC6945e) {
            super(abstractC6914j);
            this.f28842f = abstractC6945e;
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: c */
        public void mo214c(T t) {
            if (this.f28801d) {
                return;
            }
            if (this.f28802e != 0) {
                this.f28798a.mo214c(null);
                return;
            }
            try {
                this.f28798a.mo214c(C6968b.m2399d(this.f28842f.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                m2395f(th);
            }
        }

        @Override // p392d.p393a.p400r.p403c.AbstractC6972c
        public U poll() {
            T poll = this.f28800c.poll();
            if (poll != null) {
                return (U) C6968b.m2399d(this.f28842f.apply(poll), "The mapper function returned a null value.");
            }
            return null;
        }

        @Override // p392d.p393a.p400r.p403c.AbstractC6971b
        public int requestFusion(int i) {
            return m2394g(i);
        }
    }

    public C6993h(AbstractC6912h<T> abstractC6912h, AbstractC6945e<? super T, ? extends U> abstractC6945e) {
        super(abstractC6912h);
        this.f28841b = abstractC6945e;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    public void mo217z(AbstractC6914j<? super U> abstractC6914j) {
        this.f28815a.mo2376d(new C6994a(abstractC6914j, this.f28841b));
    }
}
