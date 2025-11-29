package p397d.p398a;

import java.util.concurrent.TimeUnit;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p405r.p415g.C7375e;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.k */
/* loaded from: classes2.dex */
public abstract class AbstractC7257k {

    /* renamed from: a */
    static final long f29517a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.k$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC7258a implements AbstractC7270b, Runnable {

        /* renamed from: a */
        final Runnable f29518a;

        /* renamed from: b */
        final AbstractC7259b f29519b;

        /* renamed from: c */
        Thread f29520c;

        RunnableC7258a(Runnable runnable, AbstractC7259b abstractC7259b) {
            this.f29518a = runnable;
            this.f29519b = abstractC7259b;
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            if (this.f29520c == Thread.currentThread()) {
                AbstractC7259b abstractC7259b = this.f29519b;
                if (abstractC7259b instanceof C7375e) {
                    ((C7375e) abstractC7259b).m2457f();
                    return;
                }
            }
            this.f29519b.dispose();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f29520c = Thread.currentThread();
            try {
                this.f29518a.run();
            } finally {
                dispose();
                this.f29520c = null;
            }
        }
    }

    /* renamed from: d.a.k$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7259b implements AbstractC7270b {
        /* renamed from: a */
        public long m2567a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        /* renamed from: b */
        public AbstractC7270b mo2441b(Runnable runnable) {
            return mo2440c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        /* renamed from: c */
        public abstract AbstractC7270b mo2440c(Runnable runnable, long j, TimeUnit timeUnit);
    }

    /* renamed from: a */
    public abstract AbstractC7259b mo2446a();

    /* renamed from: b */
    public AbstractC7270b mo2445b(Runnable runnable) {
        return mo2444c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    /* renamed from: c */
    public AbstractC7270b mo2444c(Runnable runnable, long j, TimeUnit timeUnit) {
        AbstractC7259b mo2446a = mo2446a();
        RunnableC7258a runnableC7258a = new RunnableC7258a(C7403a.m2401r(runnable), mo2446a);
        mo2446a.mo2440c(runnableC7258a, j, timeUnit);
        return runnableC7258a;
    }
}
