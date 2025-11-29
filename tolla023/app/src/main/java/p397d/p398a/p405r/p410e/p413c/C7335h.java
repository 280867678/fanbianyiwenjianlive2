package p397d.p398a.p405r.p410e.p413c;

import p397d.p398a.AbstractC7254h;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p404q.AbstractC7287e;
import p397d.p398a.p405r.p407b.C7310b;
import p397d.p398a.p405r.p409d.AbstractC7315a;

/* renamed from: d.a.r.e.c.h */
/* loaded from: classes2.dex */
public final class C7335h<T, U> extends AbstractC7325a<T, U> {

    /* renamed from: b */
    final AbstractC7287e<? super T, ? extends U> f29599b;

    /* renamed from: d.a.r.e.c.h$a */
    /* loaded from: classes2.dex */
    static final class C7336a<T, U> extends AbstractC7315a<T, U> {

        /* renamed from: f */
        final AbstractC7287e<? super T, ? extends U> f29600f;

        C7336a(AbstractC7256j<? super U> abstractC7256j, AbstractC7287e<? super T, ? extends U> abstractC7287e) {
            super(abstractC7256j);
            this.f29600f = abstractC7287e;
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: c */
        public void mo246c(T t) {
            if (this.f29559d) {
                return;
            }
            if (this.f29560e != 0) {
                this.f29556a.mo246c(null);
                return;
            }
            try {
                this.f29556a.mo246c(C7310b.m2528d(this.f29600f.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                m2524f(th);
            }
        }

        @Override // p397d.p398a.p405r.p408c.AbstractC7314c
        public U poll() {
            T poll = this.f29558c.poll();
            if (poll != null) {
                return (U) C7310b.m2528d(this.f29600f.apply(poll), "The mapper function returned a null value.");
            }
            return null;
        }

        @Override // p397d.p398a.p405r.p408c.AbstractC7313b
        public int requestFusion(int i) {
            return m2523g(i);
        }
    }

    public C7335h(AbstractC7254h<T> abstractC7254h, AbstractC7287e<? super T, ? extends U> abstractC7287e) {
        super(abstractC7254h);
        this.f29599b = abstractC7287e;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    public void mo249z(AbstractC7256j<? super U> abstractC7256j) {
        this.f29573a.mo2505d(new C7336a(abstractC7256j, this.f29599b));
    }
}
