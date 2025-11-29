package p397d.p398a.p405r.p410e.p413c;

import p397d.p398a.AbstractC7254h;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p405r.p406a.EnumC7291b;
import p397d.p398a.p405r.p406a.EnumC7292c;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.r.e.c.s */
/* loaded from: classes2.dex */
public final class C7359s<T> extends AbstractC7325a<T, T> {

    /* renamed from: b */
    final long f29666b;

    /* renamed from: d.a.r.e.c.s$a */
    /* loaded from: classes2.dex */
    static final class C7360a<T> implements AbstractC7256j<T>, AbstractC7270b {

        /* renamed from: a */
        final AbstractC7256j<? super T> f29667a;

        /* renamed from: b */
        boolean f29668b;

        /* renamed from: c */
        AbstractC7270b f29669c;

        /* renamed from: d */
        long f29670d;

        C7360a(AbstractC7256j<? super T> abstractC7256j, long j) {
            this.f29667a = abstractC7256j;
            this.f29670d = j;
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            if (this.f29668b) {
                C7403a.m2403p(th);
                return;
            }
            this.f29668b = true;
            this.f29669c.dispose();
            this.f29667a.mo248a(th);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            if (EnumC7291b.validate(this.f29669c, abstractC7270b)) {
                this.f29669c = abstractC7270b;
                if (this.f29670d != 0) {
                    this.f29667a.mo247b(this);
                    return;
                }
                this.f29668b = true;
                abstractC7270b.dispose();
                EnumC7292c.complete(this.f29667a);
            }
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: c */
        public void mo246c(T t) {
            if (!this.f29668b) {
                long j = this.f29670d;
                long j2 = j - 1;
                this.f29670d = j2;
                if (j <= 0) {
                    return;
                }
                boolean z = j2 == 0;
                this.f29667a.mo246c(t);
                if (!z) {
                    return;
                }
                onComplete();
            }
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            this.f29669c.dispose();
        }

        @Override // p397d.p398a.AbstractC7256j
        public void onComplete() {
            if (!this.f29668b) {
                this.f29668b = true;
                this.f29669c.dispose();
                this.f29667a.onComplete();
            }
        }
    }

    public C7359s(AbstractC7254h<T> abstractC7254h, long j) {
        super(abstractC7254h);
        this.f29666b = j;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    protected void mo249z(AbstractC7256j<? super T> abstractC7256j) {
        this.f29573a.mo2505d(new C7360a(abstractC7256j, this.f29666b));
    }
}
