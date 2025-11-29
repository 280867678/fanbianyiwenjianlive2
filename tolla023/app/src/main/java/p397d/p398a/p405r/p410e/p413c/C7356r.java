package p397d.p398a.p405r.p410e.p413c;

import java.util.concurrent.atomic.AtomicReference;
import p397d.p398a.AbstractC7254h;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.AbstractC7257k;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p405r.p406a.EnumC7291b;

/* renamed from: d.a.r.e.c.r */
/* loaded from: classes2.dex */
public final class C7356r<T> extends AbstractC7325a<T, T> {

    /* renamed from: b */
    final AbstractC7257k f29661b;

    /* renamed from: d.a.r.e.c.r$a */
    /* loaded from: classes2.dex */
    static final class C7357a<T> extends AtomicReference<AbstractC7270b> implements AbstractC7256j<T>, AbstractC7270b {

        /* renamed from: a */
        final AbstractC7256j<? super T> f29662a;

        /* renamed from: b */
        final AtomicReference<AbstractC7270b> f29663b = new AtomicReference<>();

        C7357a(AbstractC7256j<? super T> abstractC7256j) {
            this.f29662a = abstractC7256j;
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            this.f29662a.mo248a(th);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            EnumC7291b.setOnce(this.f29663b, abstractC7270b);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: c */
        public void mo246c(T t) {
            this.f29662a.mo246c(t);
        }

        /* renamed from: d */
        void m2491d(AbstractC7270b abstractC7270b) {
            EnumC7291b.setOnce(this, abstractC7270b);
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            EnumC7291b.dispose(this.f29663b);
            EnumC7291b.dispose(this);
        }

        @Override // p397d.p398a.AbstractC7256j
        public void onComplete() {
            this.f29662a.onComplete();
        }
    }

    /* renamed from: d.a.r.e.c.r$b */
    /* loaded from: classes2.dex */
    final class RunnableC7358b implements Runnable {

        /* renamed from: a */
        private final C7357a<T> f29664a;

        RunnableC7358b(C7357a<T> c7357a) {
            this.f29664a = c7357a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7356r.this.f29573a.mo2505d(this.f29664a);
        }
    }

    public C7356r(AbstractC7254h<T> abstractC7254h, AbstractC7257k abstractC7257k) {
        super(abstractC7254h);
        this.f29661b = abstractC7257k;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    public void mo249z(AbstractC7256j<? super T> abstractC7256j) {
        C7357a c7357a = new C7357a(abstractC7256j);
        abstractC7256j.mo247b(c7357a);
        c7357a.m2491d(this.f29661b.mo2445b(new RunnableC7358b(c7357a)));
    }
}
