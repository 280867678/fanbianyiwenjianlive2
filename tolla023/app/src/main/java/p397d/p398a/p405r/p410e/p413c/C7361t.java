package p397d.p398a.p405r.p410e.p413c;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p397d.p398a.AbstractC7254h;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p405r.p406a.EnumC7291b;
import p397d.p398a.p405r.p416h.C7392b;
import p397d.p398a.p405r.p416h.C7395d;

/* renamed from: d.a.r.e.c.t */
/* loaded from: classes2.dex */
public final class C7361t<T, U> extends AbstractC7325a<T, T> {

    /* renamed from: b */
    final AbstractC7254h<? extends U> f29671b;

    /* renamed from: d.a.r.e.c.t$a */
    /* loaded from: classes2.dex */
    static final class C7362a<T, U> extends AtomicInteger implements AbstractC7256j<T>, AbstractC7270b {

        /* renamed from: a */
        final AbstractC7256j<? super T> f29672a;

        /* renamed from: b */
        final AtomicReference<AbstractC7270b> f29673b = new AtomicReference<>();

        /* renamed from: c */
        final C7362a<T, U>.C7363a f29674c = new C7363a();

        /* renamed from: d */
        final C7392b f29675d = new C7392b();

        /* renamed from: d.a.r.e.c.t$a$a */
        /* loaded from: classes2.dex */
        final class C7363a extends AtomicReference<AbstractC7270b> implements AbstractC7256j<U> {
            C7363a() {
            }

            @Override // p397d.p398a.AbstractC7256j
            /* renamed from: a */
            public void mo248a(Throwable th) {
                C7362a.this.m2489e(th);
            }

            @Override // p397d.p398a.AbstractC7256j
            /* renamed from: b */
            public void mo247b(AbstractC7270b abstractC7270b) {
                EnumC7291b.setOnce(this, abstractC7270b);
            }

            @Override // p397d.p398a.AbstractC7256j
            /* renamed from: c */
            public void mo246c(U u) {
                EnumC7291b.dispose(this);
                C7362a.this.m2490d();
            }

            @Override // p397d.p398a.AbstractC7256j
            public void onComplete() {
                C7362a.this.m2490d();
            }
        }

        C7362a(AbstractC7256j<? super T> abstractC7256j) {
            this.f29672a = abstractC7256j;
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            EnumC7291b.dispose(this.f29674c);
            C7395d.m2430b(this.f29672a, th, this, this.f29675d);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            EnumC7291b.setOnce(this.f29673b, abstractC7270b);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: c */
        public void mo246c(T t) {
            C7395d.m2429c(this.f29672a, t, this, this.f29675d);
        }

        /* renamed from: d */
        void m2490d() {
            EnumC7291b.dispose(this.f29673b);
            C7395d.m2431a(this.f29672a, this, this.f29675d);
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            EnumC7291b.dispose(this.f29673b);
            EnumC7291b.dispose(this.f29674c);
        }

        /* renamed from: e */
        void m2489e(Throwable th) {
            EnumC7291b.dispose(this.f29673b);
            C7395d.m2430b(this.f29672a, th, this, this.f29675d);
        }

        @Override // p397d.p398a.AbstractC7256j
        public void onComplete() {
            EnumC7291b.dispose(this.f29674c);
            C7395d.m2431a(this.f29672a, this, this.f29675d);
        }
    }

    public C7361t(AbstractC7254h<T> abstractC7254h, AbstractC7254h<? extends U> abstractC7254h2) {
        super(abstractC7254h);
        this.f29671b = abstractC7254h2;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    public void mo249z(AbstractC7256j<? super T> abstractC7256j) {
        C7362a c7362a = new C7362a(abstractC7256j);
        abstractC7256j.mo247b(c7362a);
        this.f29671b.mo2505d(c7362a.f29674c);
        this.f29573a.mo2505d(c7362a);
    }
}
