package p393d.p394a.p401r.p406e.p409c;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p393d.p394a.AbstractC6883g;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p400q.AbstractC6917d;
import p393d.p394a.p401r.p402a.AbstractC6925e;
import p393d.p394a.p401r.p402a.C6926f;
import p393d.p394a.p401r.p402a.EnumC6922b;
import p393d.p394a.p413s.AbstractC7033a;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.r.e.c.n */
/* loaded from: classes2.dex */
public final class C6980n<T> extends AbstractC6883g<T> {

    /* renamed from: a */
    final AbstractC7033a<T> f26032a;

    /* renamed from: b */
    final int f26033b;

    /* renamed from: c */
    final long f26034c;

    /* renamed from: d */
    final TimeUnit f26035d;

    /* renamed from: e */
    final AbstractC6888k f26036e;

    /* renamed from: f */
    RunnableC6981a f26037f;

    /* renamed from: d.a.r.e.c.n$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC6981a extends AtomicReference<AbstractC6901b> implements Runnable, AbstractC6917d<AbstractC6901b> {

        /* renamed from: a */
        final C6980n<?> f26038a;

        /* renamed from: b */
        AbstractC6901b f26039b;

        /* renamed from: c */
        long f26040c;

        /* renamed from: d */
        boolean f26041d;

        /* renamed from: e */
        boolean f26042e;

        RunnableC6981a(C6980n<?> c6980n) {
            this.f26038a = c6980n;
        }

        @Override // p393d.p394a.p400q.AbstractC6917d
        /* renamed from: b */
        public void mo6760a(AbstractC6901b abstractC6901b) {
            EnumC6922b.replace(this, abstractC6901b);
            synchronized (this.f26038a) {
                if (this.f26042e) {
                    ((AbstractC6925e) this.f26038a.f26032a).mo24655e(abstractC6901b);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f26038a.mo24700J(this);
        }
    }

    /* renamed from: d.a.r.e.c.n$b */
    /* loaded from: classes2.dex */
    static final class C6982b<T> extends AtomicBoolean implements AbstractC6887j<T>, AbstractC6901b {

        /* renamed from: a */
        final AbstractC6887j<? super T> f26043a;

        /* renamed from: b */
        final C6980n<T> f26044b;

        /* renamed from: c */
        final RunnableC6981a f26045c;

        /* renamed from: d */
        AbstractC6901b f26046d;

        C6982b(AbstractC6887j<? super T> abstractC6887j, C6980n<T> c6980n, RunnableC6981a runnableC6981a) {
            this.f26043a = abstractC6887j;
            this.f26044b = c6980n;
            this.f26045c = runnableC6981a;
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            if (!compareAndSet(false, true)) {
                C7034a.m30179p(th);
                return;
            }
            this.f26044b.mo24699I(this.f26045c);
            this.f26043a.mo10572a(th);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            if (EnumC6922b.validate(this.f26046d, abstractC6901b)) {
                this.f26046d = abstractC6901b;
                this.f26043a.mo10573b(this);
            }
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: c */
        public void mo10574c(T t) {
            this.f26043a.mo10574c(t);
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            this.f26046d.dispose();
            if (compareAndSet(false, true)) {
                this.f26044b.mo24696F(this.f26045c);
            }
        }

        @Override // p393d.p394a.AbstractC6887j
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.f26044b.mo24699I(this.f26045c);
                this.f26043a.onComplete();
            }
        }
    }

    public C6980n(AbstractC7033a<T> abstractC7033a) {
        this(abstractC7033a, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    public C6980n(AbstractC7033a<T> abstractC7033a, int i, long j, TimeUnit timeUnit, AbstractC6888k abstractC6888k) {
        this.f26032a = abstractC7033a;
        this.f26033b = i;
        this.f26034c = j;
        this.f26035d = timeUnit;
        this.f26036e = abstractC6888k;
    }

    /* renamed from: F */
    void mo24696F(RunnableC6981a runnableC6981a) {
        synchronized (this) {
            RunnableC6981a runnableC6981a2 = this.f26037f;
            if (runnableC6981a2 != null && runnableC6981a2 == runnableC6981a) {
                long j = runnableC6981a.f26040c - 1;
                runnableC6981a.f26040c = j;
                if (j == 0 && runnableC6981a.f26041d) {
                    if (this.f26034c == 0) {
                        mo24700J(runnableC6981a);
                        return;
                    }
                    C6926f c6926f = new C6926f();
                    runnableC6981a.f26039b = c6926f;
                    c6926f.mo24656a(this.f26036e.mo24616c(runnableC6981a, this.f26034c, this.f26035d));
                }
            }
        }
    }

    /* renamed from: G */
    void mo24697G(RunnableC6981a runnableC6981a) {
        AbstractC6901b abstractC6901b = runnableC6981a.f26039b;
        if (abstractC6901b != null) {
            abstractC6901b.dispose();
            runnableC6981a.f26039b = null;
        }
    }

    /* renamed from: H */
    void mo24698H(RunnableC6981a runnableC6981a) {
        AbstractC7033a<T> abstractC7033a = this.f26032a;
        if (abstractC7033a instanceof AbstractC6901b) {
            ((AbstractC6901b) abstractC7033a).dispose();
        } else if (!(abstractC7033a instanceof AbstractC6925e)) {
        } else {
            ((AbstractC6925e) abstractC7033a).mo24655e(runnableC6981a.get());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
        if (r0 == 0) goto L11;
     */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void mo24699I(RunnableC6981a runnableC6981a) {
        synchronized (this) {
            if (this.f26032a instanceof AbstractC6979m) {
                RunnableC6981a runnableC6981a2 = this.f26037f;
                if (runnableC6981a2 != null && runnableC6981a2 == runnableC6981a) {
                    this.f26037f = null;
                    mo24697G(runnableC6981a);
                }
                long j = runnableC6981a.f26040c - 1;
                runnableC6981a.f26040c = j;
            } else {
                RunnableC6981a runnableC6981a3 = this.f26037f;
                if (runnableC6981a3 != null && runnableC6981a3 == runnableC6981a) {
                    mo24697G(runnableC6981a);
                    long j2 = runnableC6981a.f26040c - 1;
                    runnableC6981a.f26040c = j2;
                    if (j2 == 0) {
                        this.f26037f = null;
                        mo24698H(runnableC6981a);
                    }
                }
            }
        }
    }

    /* renamed from: J */
    void mo24700J(RunnableC6981a runnableC6981a) {
        synchronized (this) {
            if (runnableC6981a.f26040c == 0 && runnableC6981a == this.f26037f) {
                this.f26037f = null;
                AbstractC6901b abstractC6901b = runnableC6981a.get();
                EnumC6922b.dispose(runnableC6981a);
                AbstractC7033a<T> abstractC7033a = this.f26032a;
                if (abstractC7033a instanceof AbstractC6901b) {
                    ((AbstractC6901b) abstractC7033a).dispose();
                } else if (abstractC7033a instanceof AbstractC6925e) {
                    if (abstractC6901b == null) {
                        runnableC6981a.f26042e = true;
                    } else {
                        ((AbstractC6925e) abstractC7033a).mo24655e(abstractC6901b);
                    }
                }
            }
        }
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    protected void mo24613z(AbstractC6887j<? super T> abstractC6887j) {
        RunnableC6981a runnableC6981a;
        boolean z;
        AbstractC6901b abstractC6901b;
        synchronized (this) {
            runnableC6981a = this.f26037f;
            if (runnableC6981a == null) {
                runnableC6981a = new RunnableC6981a(this);
                this.f26037f = runnableC6981a;
            }
            long j = runnableC6981a.f26040c;
            if (j == 0 && (abstractC6901b = runnableC6981a.f26039b) != null) {
                abstractC6901b.dispose();
            }
            long j2 = j + 1;
            runnableC6981a.f26040c = j2;
            z = true;
            if (runnableC6981a.f26041d || j2 != this.f26033b) {
                z = false;
            } else {
                runnableC6981a.f26041d = true;
            }
        }
        this.f26032a.mo24598d(new C6982b(abstractC6887j, this, runnableC6981a));
        if (z) {
            this.f26032a.mo24686F(runnableC6981a);
        }
    }
}
