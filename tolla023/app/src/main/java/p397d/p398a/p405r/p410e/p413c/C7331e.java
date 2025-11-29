package p397d.p398a.p405r.p410e.p413c;

import p397d.p398a.AbstractC7254h;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p404q.AbstractC7289g;
import p397d.p398a.p405r.p409d.AbstractC7315a;

/* renamed from: d.a.r.e.c.e */
/* loaded from: classes2.dex */
public final class C7331e<T> extends AbstractC7325a<T, T> {

    /* renamed from: b */
    final AbstractC7289g<? super T> f29595b;

    /* renamed from: d.a.r.e.c.e$a */
    /* loaded from: classes2.dex */
    static final class C7332a<T> extends AbstractC7315a<T, T> {

        /* renamed from: f */
        final AbstractC7289g<? super T> f29596f;

        C7332a(AbstractC7256j<? super T> abstractC7256j, AbstractC7289g<? super T> abstractC7289g) {
            super(abstractC7256j);
            this.f29596f = abstractC7289g;
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: c */
        public void mo246c(T t) {
            if (this.f29560e != 0) {
                this.f29556a.mo246c(null);
                return;
            }
            try {
                if (!this.f29596f.mo2388a(t)) {
                    return;
                }
                this.f29556a.mo246c(t);
            } catch (Throwable th) {
                m2524f(th);
            }
        }

        @Override // p397d.p398a.p405r.p408c.AbstractC7314c
        public T poll() {
            T poll;
            do {
                poll = this.f29558c.poll();
                if (poll == null) {
                    break;
                }
            } while (!this.f29596f.mo2388a(poll));
            return poll;
        }

        @Override // p397d.p398a.p405r.p408c.AbstractC7313b
        public int requestFusion(int i) {
            return m2523g(i);
        }
    }

    public C7331e(AbstractC7254h<T> abstractC7254h, AbstractC7289g<? super T> abstractC7289g) {
        super(abstractC7254h);
        this.f29595b = abstractC7289g;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    public void mo249z(AbstractC7256j<? super T> abstractC7256j) {
        this.f29573a.mo2505d(new C7332a(abstractC7256j, this.f29595b));
    }
}
