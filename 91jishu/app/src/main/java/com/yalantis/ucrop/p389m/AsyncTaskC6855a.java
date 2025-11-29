package p392d.p393a.p400r.p405e.p408c;

import p392d.p393a.AbstractC6912h;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p399q.AbstractC6947g;
import p392d.p393a.p400r.p404d.AbstractC6973a;

/* renamed from: d.a.r.e.c.e */
/* loaded from: classes2.dex */
public final class C6989e<T> extends AbstractC6983a<T, T> {

    /* renamed from: b */
    final AbstractC6947g<? super T> f28837b;

    /* renamed from: d.a.r.e.c.e$a */
    /* loaded from: classes2.dex */
    static final class C6990a<T> extends AbstractC6973a<T, T> {

        /* renamed from: f */
        final AbstractC6947g<? super T> f28838f;

        C6990a(AbstractC6914j<? super T> abstractC6914j, AbstractC6947g<? super T> abstractC6947g) {
            super(abstractC6914j);
            this.f28838f = abstractC6947g;
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: c */
        public void mo214c(T t) {
            if (this.f28802e != 0) {
                this.f28798a.mo214c(null);
                return;
            }
            try {
                if (!this.f28838f.mo2259a(t)) {
                    return;
                }
                this.f28798a.mo214c(t);
            } catch (Throwable th) {
                m2395f(th);
            }
        }

        @Override // p392d.p393a.p400r.p403c.AbstractC6972c
        public T poll() {
            T poll;
            do {
                poll = this.f28800c.poll();
                if (poll == null) {
                    break;
                }
            } while (!this.f28838f.mo2259a(poll));
            return poll;
        }

        @Override // p392d.p393a.p400r.p403c.AbstractC6971b
        public int requestFusion(int i) {
            return m2394g(i);
        }
    }

    public C6989e(AbstractC6912h<T> abstractC6912h, AbstractC6947g<? super T> abstractC6947g) {
        super(abstractC6912h);
        this.f28837b = abstractC6947g;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    public void mo217z(AbstractC6914j<? super T> abstractC6914j) {
        this.f28815a.mo2376d(new C6990a(abstractC6914j, this.f28837b));
    }
}
