package p397d.p398a.p405r.p410e.p413c;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p397d.p398a.AbstractC7252g;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.AbstractC7257k;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p404q.AbstractC7286d;
import p397d.p398a.p405r.p406a.AbstractC7294e;
import p397d.p398a.p405r.p406a.C7295f;
import p397d.p398a.p405r.p406a.EnumC7291b;
import p397d.p398a.p417s.AbstractC7402a;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.r.e.c.n */
/* loaded from: classes2.dex */
public final class C7349n<T> extends AbstractC7252g<T> {

    /* renamed from: a */
    final AbstractC7402a<T> f29639a;

    /* renamed from: b */
    final int f29640b;

    /* renamed from: c */
    final long f29641c;

    /* renamed from: d */
    final TimeUnit f29642d;

    /* renamed from: e */
    final AbstractC7257k f29643e;

    /* renamed from: f */
    RunnableC7350a f29644f;

    /* renamed from: d.a.r.e.c.n$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC7350a extends AtomicReference<AbstractC7270b> implements Runnable, AbstractC7286d<AbstractC7270b> {

        /* renamed from: a */
        final C7349n<?> f29645a;

        /* renamed from: b */
        AbstractC7270b f29646b;

        /* renamed from: c */
        long f29647c;

        /* renamed from: d */
        boolean f29648d;

        /* renamed from: e */
        boolean f29649e;

        RunnableC7350a(C7349n<?> c7349n) {
            this.f29645a = c7349n;
        }

        @Override // p397d.p398a.p404q.AbstractC7286d
        /* renamed from: b */
        public void mo2493a(AbstractC7270b abstractC7270b) {
            EnumC7291b.replace(this, abstractC7270b);
            synchronized (this.f29645a) {
                if (this.f29649e) {
                    ((AbstractC7294e) this.f29645a.f29639a).mo2504e(abstractC7270b);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f29645a.m2494J(this);
        }
    }

    /* renamed from: d.a.r.e.c.n$b */
    /* loaded from: classes2.dex */
    static final class C7351b<T> extends AtomicBoolean implements AbstractC7256j<T>, AbstractC7270b {

        /* renamed from: a */
        final AbstractC7256j<? super T> f29650a;

        /* renamed from: b */
        final C7349n<T> f29651b;

        /* renamed from: c */
        final RunnableC7350a f29652c;

        /* renamed from: d */
        AbstractC7270b f29653d;

        C7351b(AbstractC7256j<? super T> abstractC7256j, C7349n<T> c7349n, RunnableC7350a runnableC7350a) {
            this.f29650a = abstractC7256j;
            this.f29651b = c7349n;
            this.f29652c = runnableC7350a;
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            if (!compareAndSet(false, true)) {
                C7403a.m2403p(th);
                return;
            }
            this.f29651b.m2495I(this.f29652c);
            this.f29650a.mo248a(th);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            if (EnumC7291b.validate(this.f29653d, abstractC7270b)) {
                this.f29653d = abstractC7270b;
                this.f29650a.mo247b(this);
            }
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: c */
        public void mo246c(T t) {
            this.f29650a.mo246c(t);
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            this.f29653d.dispose();
            if (compareAndSet(false, true)) {
                this.f29651b.m2498F(this.f29652c);
            }
        }

        @Override // p397d.p398a.AbstractC7256j
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.f29651b.m2495I(this.f29652c);
                this.f29650a.onComplete();
            }
        }
    }

    public C7349n(AbstractC7402a<T> abstractC7402a) {
        this(abstractC7402a, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    public C7349n(AbstractC7402a<T> abstractC7402a, int i, long j, TimeUnit timeUnit, AbstractC7257k abstractC7257k) {
        this.f29639a = abstractC7402a;
        this.f29640b = i;
        this.f29641c = j;
        this.f29642d = timeUnit;
        this.f29643e = abstractC7257k;
    }

    /* renamed from: F */
    void m2498F(RunnableC7350a runnableC7350a) {
        synchronized (this) {
            RunnableC7350a runnableC7350a2 = this.f29644f;
            if (runnableC7350a2 != null && runnableC7350a2 == runnableC7350a) {
                long j = runnableC7350a.f29647c - 1;
                runnableC7350a.f29647c = j;
                if (j == 0 && runnableC7350a.f29648d) {
                    if (this.f29641c == 0) {
                        m2494J(runnableC7350a);
                        return;
                    }
                    C7295f c7295f = new C7295f();
                    runnableC7350a.f29646b = c7295f;
                    c7295f.m2537a(this.f29643e.mo2444c(runnableC7350a, this.f29641c, this.f29642d));
                }
            }
        }
    }

    /* renamed from: G */
    void m2497G(RunnableC7350a runnableC7350a) {
        AbstractC7270b abstractC7270b = runnableC7350a.f29646b;
        if (abstractC7270b != null) {
            abstractC7270b.dispose();
            runnableC7350a.f29646b = null;
        }
    }

    /* renamed from: H */
    void m2496H(RunnableC7350a runnableC7350a) {
        AbstractC7402a<T> abstractC7402a = this.f29639a;
        if (abstractC7402a instanceof AbstractC7270b) {
            ((AbstractC7270b) abstractC7402a).dispose();
        } else if (!(abstractC7402a instanceof AbstractC7294e)) {
        } else {
            ((AbstractC7294e) abstractC7402a).mo2504e(runnableC7350a.get());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
        if (r0 == 0) goto L11;
     */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m2495I(RunnableC7350a runnableC7350a) {
        synchronized (this) {
            if (this.f29639a instanceof AbstractC7348m) {
                RunnableC7350a runnableC7350a2 = this.f29644f;
                if (runnableC7350a2 != null && runnableC7350a2 == runnableC7350a) {
                    this.f29644f = null;
                    m2497G(runnableC7350a);
                }
                long j = runnableC7350a.f29647c - 1;
                runnableC7350a.f29647c = j;
            } else {
                RunnableC7350a runnableC7350a3 = this.f29644f;
                if (runnableC7350a3 != null && runnableC7350a3 == runnableC7350a) {
                    m2497G(runnableC7350a);
                    long j2 = runnableC7350a.f29647c - 1;
                    runnableC7350a.f29647c = j2;
                    if (j2 == 0) {
                        this.f29644f = null;
                        m2496H(runnableC7350a);
                    }
                }
            }
        }
    }

    /* renamed from: J */
    void m2494J(RunnableC7350a runnableC7350a) {
        synchronized (this) {
            if (runnableC7350a.f29647c == 0 && runnableC7350a == this.f29644f) {
                this.f29644f = null;
                AbstractC7270b abstractC7270b = runnableC7350a.get();
                EnumC7291b.dispose(runnableC7350a);
                AbstractC7402a<T> abstractC7402a = this.f29639a;
                if (abstractC7402a instanceof AbstractC7270b) {
                    ((AbstractC7270b) abstractC7402a).dispose();
                } else if (abstractC7402a instanceof AbstractC7294e) {
                    if (abstractC7270b == null) {
                        runnableC7350a.f29649e = true;
                    } else {
                        ((AbstractC7294e) abstractC7402a).mo2504e(abstractC7270b);
                    }
                }
            }
        }
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    protected void mo249z(AbstractC7256j<? super T> abstractC7256j) {
        RunnableC7350a runnableC7350a;
        boolean z;
        AbstractC7270b abstractC7270b;
        synchronized (this) {
            runnableC7350a = this.f29644f;
            if (runnableC7350a == null) {
                runnableC7350a = new RunnableC7350a(this);
                this.f29644f = runnableC7350a;
            }
            long j = runnableC7350a.f29647c;
            if (j == 0 && (abstractC7270b = runnableC7350a.f29646b) != null) {
                abstractC7270b.dispose();
            }
            long j2 = j + 1;
            runnableC7350a.f29647c = j2;
            z = true;
            if (runnableC7350a.f29648d || j2 != this.f29640b) {
                z = false;
            } else {
                runnableC7350a.f29648d = true;
            }
        }
        this.f29639a.mo2505d(new C7351b(abstractC7256j, this, runnableC7350a));
        if (z) {
            this.f29639a.mo2421F(runnableC7350a);
        }
    }
}
