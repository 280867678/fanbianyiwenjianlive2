package p392d.p393a;

import java.util.concurrent.TimeUnit;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p400r.p410g.C7033e;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.k */
/* loaded from: classes2.dex */
public abstract class AbstractC6915k {

    /* renamed from: a */
    static final long f28759a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.k$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC6916a implements AbstractC6928b, Runnable {

        /* renamed from: a */
        final Runnable f28760a;

        /* renamed from: b */
        final AbstractC6917b f28761b;

        /* renamed from: c */
        Thread f28762c;

        RunnableC6916a(Runnable runnable, AbstractC6917b abstractC6917b) {
            this.f28760a = runnable;
            this.f28761b = abstractC6917b;
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            if (this.f28762c == Thread.currentThread()) {
                AbstractC6917b abstractC6917b = this.f28761b;
                if (abstractC6917b instanceof C7033e) {
                    ((C7033e) abstractC6917b).m2328f();
                    return;
                }
            }
            this.f28761b.dispose();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f28762c = Thread.currentThread();
            try {
                this.f28760a.run();
            } finally {
                dispose();
                this.f28762c = null;
            }
        }
    }

    /* renamed from: d.a.k$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6917b implements AbstractC6928b {
        /* renamed from: a */
        public long m2438a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        /* renamed from: b */
        public AbstractC6928b mo2312b(Runnable runnable) {
            return mo2311c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        /* renamed from: c */
        public abstract AbstractC6928b mo2311c(Runnable runnable, long j, TimeUnit timeUnit);
    }

    /* renamed from: a */
    public abstract AbstractC6917b mo2317a();

    /* renamed from: b */
    public AbstractC6928b mo2316b(Runnable runnable) {
        return mo2315c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    /* renamed from: c */
    public AbstractC6928b mo2315c(Runnable runnable, long j, TimeUnit timeUnit) {
        AbstractC6917b mo2317a = mo2317a();
        RunnableC6916a runnableC6916a = new RunnableC6916a(C7061a.m2272r(runnable), mo2317a);
        mo2317a.mo2311c(runnableC6916a, j, timeUnit);
        return runnableC6916a;
    }
}
