package p393d.p394a;

import java.util.concurrent.TimeUnit;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p401r.p411g.C7006e;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.k */
/* loaded from: classes2.dex */
public abstract class AbstractC6888k {

    /* renamed from: a */
    static final long f25910a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.k$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC6889a implements AbstractC6901b, Runnable {

        /* renamed from: a */
        final Runnable f25911a;

        /* renamed from: b */
        final AbstractC6890b f25912b;

        /* renamed from: c */
        Thread f25913c;

        RunnableC6889a(Runnable runnable, AbstractC6890b abstractC6890b) {
            this.f25911a = runnable;
            this.f25912b = abstractC6890b;
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            if (this.f25913c == Thread.currentThread()) {
                AbstractC6890b abstractC6890b = this.f25912b;
                if (abstractC6890b instanceof C7006e) {
                    ((C7006e) abstractC6890b).mo24722f();
                    return;
                }
            }
            this.f25912b.dispose();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f25913c = Thread.currentThread();
            try {
                this.f25911a.run();
            } finally {
                dispose();
                this.f25913c = null;
            }
        }
    }

    /* renamed from: d.a.k$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6890b implements AbstractC6901b {
        /* renamed from: a */
        public long mo24619a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        /* renamed from: b */
        public AbstractC6901b mo24620b(Runnable runnable) {
            return mo24621c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        /* renamed from: c */
        public abstract AbstractC6901b mo24621c(Runnable runnable, long j, TimeUnit timeUnit);
    }

    /* renamed from: a */
    public abstract AbstractC6890b mo24614a();

    /* renamed from: b */
    public AbstractC6901b mo24615b(Runnable runnable) {
        return mo24616c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    /* renamed from: c */
    public AbstractC6901b mo24616c(Runnable runnable, long j, TimeUnit timeUnit) {
        AbstractC6890b mo24614a = mo24614a();
        RunnableC6889a runnableC6889a = new RunnableC6889a(C7034a.m30181r(runnable), mo24614a);
        mo24614a.mo24621c(runnableC6889a, j, timeUnit);
        return runnableC6889a;
    }
}
