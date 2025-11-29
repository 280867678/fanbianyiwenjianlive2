package tencent.p578rr;

import java.util.Objects;
import java.util.concurrent.TimeUnit;
import tencent.p207fs.NewThreadWorker;
import tencent.p640tr.Disposable;

/* compiled from: Scheduler.java */
/* renamed from: tencent.rr.j */
/* loaded from: classes.dex */
public abstract class AbstractC5237j {

    /* compiled from: Scheduler.java */
    /* renamed from: tencent.rr.j$a */
    /* loaded from: classes.dex */
    public static final class RunnableC5238a implements Disposable, Runnable {

        /* renamed from: a */
        public final Runnable f20055a;

        /* renamed from: b */
        public final AbstractC5239b f20056b;

        /* renamed from: c */
        public Thread f20057c;

        public RunnableC5238a(Runnable runnable, AbstractC5239b bVar) {
            this.f20055a = runnable;
            this.f20056b = bVar;
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            if (this.f20057c == Thread.currentThread()) {
                AbstractC5239b bVar = this.f20056b;
                if (bVar instanceof NewThreadWorker) {
                    NewThreadWorker eVar = (NewThreadWorker) bVar;
                    if (!eVar.f9438b) {
                        eVar.f9438b = true;
                        eVar.f9437a.shutdown();
                        return;
                    }
                    return;
                }
            }
            this.f20056b.mo21f();
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return this.f20056b.mo20i();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20057c = Thread.currentThread();
            try {
                this.f20055a.run();
            } finally {
                mo21f();
                this.f20057c = null;
            }
        }
    }

    /* compiled from: Scheduler.java */
    /* renamed from: tencent.rr.j$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC5239b implements Disposable {
        /* renamed from: a */
        public long m3715a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        /* renamed from: b */
        public Disposable mo3714b(Runnable runnable) {
            return mo3433c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        /* renamed from: c */
        public abstract Disposable mo3433c(Runnable runnable, long j, TimeUnit timeUnit);
    }

    static {
        TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15L).longValue());
    }

    /* renamed from: a */
    public abstract AbstractC5239b mo3435a();

    /* renamed from: b */
    public Disposable mo3716b(Runnable runnable) {
        return mo3434c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    /* renamed from: c */
    public Disposable mo3434c(Runnable runnable, long j, TimeUnit timeUnit) {
        AbstractC5239b a = mo3435a();
        Objects.requireNonNull(runnable, "run is null");
        RunnableC5238a aVar = new RunnableC5238a(runnable, a);
        a.mo3433c(aVar, j, timeUnit);
        return aVar;
    }
}
