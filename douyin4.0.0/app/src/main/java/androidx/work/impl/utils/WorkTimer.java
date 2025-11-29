package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.q */
/* loaded from: classes.dex */
public class WorkTimer {

    /* renamed from: d */
    private static final String f10024d = Logger.m34417a("WorkTimer");

    /* renamed from: e */
    private final ThreadFactory f10028e = new ThreadFactory() { // from class: androidx.work.impl.utils.q.1

        /* renamed from: b */
        private int f10031b = 0;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
            newThread.setName("WorkManager-WorkTimer-thread-" + this.f10031b);
            this.f10031b = this.f10031b + 1;
            return newThread;
        }
    };

    /* renamed from: a */
    final Map<String, RunnableC1407b> f10025a = new HashMap();

    /* renamed from: b */
    final Map<String, AbstractC1406a> f10026b = new HashMap();

    /* renamed from: c */
    final Object f10027c = new Object();

    /* renamed from: f */
    private final ScheduledExecutorService f10029f = Executors.newSingleThreadScheduledExecutor(this.f10028e);

    /* compiled from: WorkTimer.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: androidx.work.impl.utils.q$a */
    /* loaded from: classes.dex */
    public interface AbstractC1406a {
        /* renamed from: a */
        void mo34433a(@NonNull String str);
    }

    /* renamed from: a */
    public void m34437a(@NonNull String str, long j, @NonNull AbstractC1406a aVar) {
        synchronized (this.f10027c) {
            Logger.m34419a().mo34415b(f10024d, String.format("Starting timer for %s", str), new Throwable[0]);
            m34438a(str);
            RunnableC1407b bVar = new RunnableC1407b(this, str);
            this.f10025a.put(str, bVar);
            this.f10026b.put(str, aVar);
            this.f10029f.schedule(bVar, j, TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: a */
    public void m34438a(@NonNull String str) {
        synchronized (this.f10027c) {
            if (this.f10025a.remove(str) != null) {
                Logger.m34419a().mo34415b(f10024d, String.format("Stopping timer for %s", str), new Throwable[0]);
                this.f10026b.remove(str);
            }
        }
    }

    /* renamed from: a */
    public void m34439a() {
        if (!this.f10029f.isShutdown()) {
            this.f10029f.shutdownNow();
        }
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: b */
    public synchronized Map<String, RunnableC1407b> m34436b() {
        return this.f10025a;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: c */
    public synchronized Map<String, AbstractC1406a> m34435c() {
        return this.f10026b;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: d */
    public ScheduledExecutorService m34434d() {
        return this.f10029f;
    }

    /* compiled from: WorkTimer.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: androidx.work.impl.utils.q$b */
    /* loaded from: classes.dex */
    public static class RunnableC1407b implements Runnable {

        /* renamed from: a */
        static final String f10032a = "WrkTimerRunnable";

        /* renamed from: b */
        private final WorkTimer f10033b;

        /* renamed from: c */
        private final String f10034c;

        RunnableC1407b(@NonNull WorkTimer qVar, @NonNull String str) {
            this.f10033b = qVar;
            this.f10034c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f10033b.f10027c) {
                if (this.f10033b.f10025a.remove(this.f10034c) != null) {
                    AbstractC1406a remove = this.f10033b.f10026b.remove(this.f10034c);
                    if (remove != null) {
                        remove.mo34433a(this.f10034c);
                    }
                } else {
                    Logger.m34419a().mo34415b(f10032a, String.format("Timer with %s is already marked as complete.", this.f10034c), new Throwable[0]);
                }
            }
        }
    }
}
