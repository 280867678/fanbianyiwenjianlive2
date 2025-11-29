package p392d.p393a.p400r.p405e.p408c;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p392d.p393a.AbstractC6910g;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.AbstractC6915k;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p399q.AbstractC6944d;
import p392d.p393a.p400r.p401a.AbstractC6952e;
import p392d.p393a.p400r.p401a.C6953f;
import p392d.p393a.p400r.p401a.EnumC6949b;
import p392d.p393a.p412s.AbstractC7060a;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.r.e.c.n */
/* loaded from: classes2.dex */
public final class C7007n<T> extends AbstractC6910g<T> {

    /* renamed from: a */
    final AbstractC7060a<T> f28881a;

    /* renamed from: b */
    final int f28882b;

    /* renamed from: c */
    final long f28883c;

    /* renamed from: d */
    final TimeUnit f28884d;

    /* renamed from: e */
    final AbstractC6915k f28885e;

    /* renamed from: f */
    RunnableC7008a f28886f;

    /* renamed from: d.a.r.e.c.n$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC7008a extends AtomicReference<AbstractC6928b> implements Runnable, AbstractC6944d<AbstractC6928b> {

        /* renamed from: a */
        final C7007n<?> f28887a;

        /* renamed from: b */
        AbstractC6928b f28888b;

        /* renamed from: c */
        long f28889c;

        /* renamed from: d */
        boolean f28890d;

        /* renamed from: e */
        boolean f28891e;

        RunnableC7008a(C7007n<?> c7007n) {
            this.f28887a = c7007n;
        }

        @Override // p392d.p393a.p399q.AbstractC6944d
        /* renamed from: b */
        public void mo2364a(AbstractC6928b abstractC6928b) {
            EnumC6949b.replace(this, abstractC6928b);
            synchronized (this.f28887a) {
                if (this.f28891e) {
                    ((AbstractC6952e) this.f28887a.f28881a).mo2375e(abstractC6928b);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f28887a.m2365J(this);
        }
    }

    /* renamed from: d.a.r.e.c.n$b */
    /* loaded from: classes2.dex */
    static final class C7009b<T> extends AtomicBoolean implements AbstractC6914j<T>, AbstractC6928b {

        /* renamed from: a */
        final AbstractC6914j<? super T> f28892a;

        /* renamed from: b */
        final C7007n<T> f28893b;

        /* renamed from: c */
        final RunnableC7008a f28894c;

        /* renamed from: d */
        AbstractC6928b f28895d;

        C7009b(AbstractC6914j<? super T> abstractC6914j, C7007n<T> c7007n, RunnableC7008a runnableC7008a) {
            this.f28892a = abstractC6914j;
            this.f28893b = c7007n;
            this.f28894c = runnableC7008a;
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            if (!compareAndSet(false, true)) {
                C7061a.m2274p(th);
                return;
            }
            this.f28893b.m2366I(this.f28894c);
            this.f28892a.mo216a(th);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            if (EnumC6949b.validate(this.f28895d, abstractC6928b)) {
                this.f28895d = abstractC6928b;
                this.f28892a.mo215b(this);
            }
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: c */
        public void mo214c(T t) {
            this.f28892a.mo214c(t);
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            this.f28895d.dispose();
            if (compareAndSet(false, true)) {
                this.f28893b.m2369F(this.f28894c);
            }
        }

        @Override // p392d.p393a.AbstractC6914j
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.f28893b.m2366I(this.f28894c);
                this.f28892a.onComplete();
            }
        }
    }

    public C7007n(AbstractC7060a<T> abstractC7060a) {
        this(abstractC7060a, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    public C7007n(AbstractC7060a<T> abstractC7060a, int i, long j, TimeUnit timeUnit, AbstractC6915k abstractC6915k) {
        this.f28881a = abstractC7060a;
        this.f28882b = i;
        this.f28883c = j;
        this.f28884d = timeUnit;
        this.f28885e = abstractC6915k;
    }

    /* renamed from: F */
    void m2369F(RunnableC7008a runnableC7008a) {
        synchronized (this) {
            RunnableC7008a runnableC7008a2 = this.f28886f;
            if (runnableC7008a2 != null && runnableC7008a2 == runnableC7008a) {
                long j = runnableC7008a.f28889c - 1;
                runnableC7008a.f28889c = j;
                if (j == 0 && runnableC7008a.f28890d) {
                    if (this.f28883c == 0) {
                        m2365J(runnableC7008a);
                        return;
                    }
                    C6953f c6953f = new C6953f();
                    runnableC7008a.f28888b = c6953f;
                    c6953f.m2408a(this.f28885e.mo2315c(runnableC7008a, this.f28883c, this.f28884d));
                }
            }
        }
    }

    /* renamed from: G */
    void m2368G(RunnableC7008a runnableC7008a) {
        AbstractC6928b abstractC6928b = runnableC7008a.f28888b;
        if (abstractC6928b != null) {
            abstractC6928b.dispose();
            runnableC7008a.f28888b = null;
        }
    }

    /* renamed from: H */
    void m2367H(RunnableC7008a runnableC7008a) {
        AbstractC7060a<T> abstractC7060a = this.f28881a;
        if (abstractC7060a instanceof AbstractC6928b) {
            ((AbstractC6928b) abstractC7060a).dispose();
        } else if (!(abstractC7060a instanceof AbstractC6952e)) {
        } else {
            ((AbstractC6952e) abstractC7060a).mo2375e(runnableC7008a.get());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
        if (r0 == 0) goto L11;
     */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m2366I(RunnableC7008a runnableC7008a) {
        synchronized (this) {
            if (this.f28881a instanceof AbstractC7006m) {
                RunnableC7008a runnableC7008a2 = this.f28886f;
                if (runnableC7008a2 != null && runnableC7008a2 == runnableC7008a) {
                    this.f28886f = null;
                    m2368G(runnableC7008a);
                }
                long j = runnableC7008a.f28889c - 1;
                runnableC7008a.f28889c = j;
            } else {
                RunnableC7008a runnableC7008a3 = this.f28886f;
                if (runnableC7008a3 != null && runnableC7008a3 == runnableC7008a) {
                    m2368G(runnableC7008a);
                    long j2 = runnableC7008a.f28889c - 1;
                    runnableC7008a.f28889c = j2;
                    if (j2 == 0) {
                        this.f28886f = null;
                        m2367H(runnableC7008a);
                    }
                }
            }
        }
    }

    /* renamed from: J */
    void m2365J(RunnableC7008a runnableC7008a) {
        synchronized (this) {
            if (runnableC7008a.f28889c == 0 && runnableC7008a == this.f28886f) {
                this.f28886f = null;
                AbstractC6928b abstractC6928b = runnableC7008a.get();
                EnumC6949b.dispose(runnableC7008a);
                AbstractC7060a<T> abstractC7060a = this.f28881a;
                if (abstractC7060a instanceof AbstractC6928b) {
                    ((AbstractC6928b) abstractC7060a).dispose();
                } else if (abstractC7060a instanceof AbstractC6952e) {
                    if (abstractC6928b == null) {
                        runnableC7008a.f28891e = true;
                    } else {
                        ((AbstractC6952e) abstractC7060a).mo2375e(abstractC6928b);
                    }
                }
            }
        }
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    protected void mo217z(AbstractC6914j<? super T> abstractC6914j) {
        RunnableC7008a runnableC7008a;
        boolean z;
        AbstractC6928b abstractC6928b;
        synchronized (this) {
            runnableC7008a = this.f28886f;
            if (runnableC7008a == null) {
                runnableC7008a = new RunnableC7008a(this);
                this.f28886f = runnableC7008a;
            }
            long j = runnableC7008a.f28889c;
            if (j == 0 && (abstractC6928b = runnableC7008a.f28888b) != null) {
                abstractC6928b.dispose();
            }
            long j2 = j + 1;
            runnableC7008a.f28889c = j2;
            z = true;
            if (runnableC7008a.f28890d || j2 != this.f28882b) {
                z = false;
            } else {
                runnableC7008a.f28890d = true;
            }
        }
        this.f28881a.mo2376d(new C7009b(abstractC6914j, this, runnableC7008a));
        if (z) {
            this.f28881a.mo2292F(runnableC7008a);
        }
    }
}
