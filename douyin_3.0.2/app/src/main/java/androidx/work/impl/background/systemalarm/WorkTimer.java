package androidx.work.impl.background.systemalarm;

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
/* renamed from: androidx.work.impl.background.systemalarm.g */
/* loaded from: classes.dex */
class WorkTimer {

    /* renamed from: d */
    private static final String f8312d = Logger.m30898a("WorkTimer");

    /* renamed from: e */
    private final ThreadFactory f8316e = new ThreadFactory() { // from class: androidx.work.impl.background.systemalarm.g.1

        /* renamed from: b */
        private int f8319b = 0;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
            newThread.setName("WorkManager-WorkTimer-thread-" + this.f8319b);
            this.f8319b = this.f8319b + 1;
            return newThread;
        }
    };

    /* renamed from: a */
    final Map<String, RunnableC1169b> f8313a = new HashMap();

    /* renamed from: b */
    final Map<String, AbstractC1168a> f8314b = new HashMap();

    /* renamed from: c */
    final Object f8315c = new Object();

    /* renamed from: f */
    private final ScheduledExecutorService f8317f = Executors.newSingleThreadScheduledExecutor(this.f8316e);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkTimer.java */
    /* renamed from: androidx.work.impl.background.systemalarm.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC1168a {
        /* renamed from: a */
        void mo30699a(@NonNull String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m30703a(@NonNull String str, long j, @NonNull AbstractC1168a aVar) {
        synchronized (this.f8315c) {
            Logger.m30900a().mo30896b(f8312d, String.format("Starting timer for %s", str), new Throwable[0]);
            m30704a(str);
            RunnableC1169b bVar = new RunnableC1169b(this, str);
            this.f8313a.put(str, bVar);
            this.f8314b.put(str, aVar);
            this.f8317f.schedule(bVar, j, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m30704a(@NonNull String str) {
        synchronized (this.f8315c) {
            if (this.f8313a.remove(str) != null) {
                Logger.m30900a().mo30896b(f8312d, String.format("Stopping timer for %s", str), new Throwable[0]);
                this.f8314b.remove(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m30705a() {
        this.f8317f.shutdownNow();
    }

    @VisibleForTesting
    /* renamed from: b */
    synchronized Map<String, RunnableC1169b> m30702b() {
        return this.f8313a;
    }

    @VisibleForTesting
    /* renamed from: c */
    synchronized Map<String, AbstractC1168a> m30701c() {
        return this.f8314b;
    }

    @VisibleForTesting
    /* renamed from: d */
    ScheduledExecutorService m30700d() {
        return this.f8317f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkTimer.java */
    /* renamed from: androidx.work.impl.background.systemalarm.g$b */
    /* loaded from: classes.dex */
    public static class RunnableC1169b implements Runnable {

        /* renamed from: a */
        static final String f8320a = "WrkTimerRunnable";

        /* renamed from: b */
        private final WorkTimer f8321b;

        /* renamed from: c */
        private final String f8322c;

        RunnableC1169b(@NonNull WorkTimer gVar, @NonNull String str) {
            this.f8321b = gVar;
            this.f8322c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f8321b.f8315c) {
                if (this.f8321b.f8313a.remove(this.f8322c) != null) {
                    AbstractC1168a remove = this.f8321b.f8314b.remove(this.f8322c);
                    if (remove != null) {
                        remove.mo30699a(this.f8322c);
                    }
                } else {
                    Logger.m30900a().mo30896b(f8320a, String.format("Timer with %s is already marked as complete.", this.f8322c), new Throwable[0]);
                }
            }
        }
    }
}
