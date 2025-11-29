package p397d.p398a.p405r.p410e.p413c;

import p397d.p398a.AbstractC7254h;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p405r.p406a.EnumC7291b;

/* renamed from: d.a.r.e.c.q */
/* loaded from: classes2.dex */
public final class C7354q<T> extends AbstractC7325a<T, T> {

    /* renamed from: b */
    final long f29657b;

    /* renamed from: d.a.r.e.c.q$a */
    /* loaded from: classes2.dex */
    static final class C7355a<T> implements AbstractC7256j<T>, AbstractC7270b {

        /* renamed from: a */
        final AbstractC7256j<? super T> f29658a;

        /* renamed from: b */
        long f29659b;

        /* renamed from: c */
        AbstractC7270b f29660c;

        C7355a(AbstractC7256j<? super T> abstractC7256j, long j) {
            this.f29658a = abstractC7256j;
            this.f29659b = j;
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            this.f29658a.mo248a(th);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            if (EnumC7291b.validate(this.f29660c, abstractC7270b)) {
                this.f29660c = abstractC7270b;
                this.f29658a.mo247b(this);
            }
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: c */
        public void mo246c(T t) {
            long j = this.f29659b;
            if (j != 0) {
                this.f29659b = j - 1;
            } else {
                this.f29658a.mo246c(t);
            }
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            this.f29660c.dispose();
        }

        @Override // p397d.p398a.AbstractC7256j
        public void onComplete() {
            this.f29658a.onComplete();
        }
    }

    public C7354q(AbstractC7254h<T> abstractC7254h, long j) {
        super(abstractC7254h);
        this.f29657b = j;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    public void mo249z(AbstractC7256j<? super T> abstractC7256j) {
        this.f29573a.mo2505d(new C7355a(abstractC7256j, this.f29657b));
    }
}
