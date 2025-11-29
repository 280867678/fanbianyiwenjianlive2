package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.j;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* compiled from: WorkTimer.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class q {
    private static final String f = j.a("WorkTimer");

    /* renamed from: a  reason: collision with root package name */
    private final ThreadFactory f2378a = new a();

    /* renamed from: c  reason: collision with root package name */
    final Map<String, c> f2380c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    final Map<String, b> f2381d = new HashMap();
    final Object e = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final ScheduledExecutorService f2379b = Executors.newSingleThreadScheduledExecutor(this.f2378a);

    /* compiled from: WorkTimer.java */
    /* loaded from: classes.dex */
    class a implements ThreadFactory {
        private int o0 = 0;

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
            newThread.setName("WorkManager-WorkTimer-thread-" + this.o0);
            this.o0 = this.o0 + 1;
            return newThread;
        }
    }

    /* compiled from: WorkTimer.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public interface b {
        void a(@NonNull String str);
    }

    /* compiled from: WorkTimer.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public static class c implements Runnable {
        static final String q0 = "WrkTimerRunnable";
        private final q o0;
        private final String p0;

        c(@NonNull q qVar, @NonNull String str) {
            this.o0 = qVar;
            this.p0 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.o0.e) {
                if (this.o0.f2380c.remove(this.p0) != null) {
                    b remove = this.o0.f2381d.remove(this.p0);
                    if (remove != null) {
                        remove.a(this.p0);
                    }
                } else {
                    j.a().a(q0, String.format("Timer with %s is already marked as complete.", this.p0), new Throwable[0]);
                }
            }
        }
    }

    public void a(@NonNull String str, long j, @NonNull b bVar) {
        synchronized (this.e) {
            j.a().a(f, String.format("Starting timer for %s", str), new Throwable[0]);
            a(str);
            c cVar = new c(this, str);
            this.f2380c.put(str, cVar);
            this.f2381d.put(str, bVar);
            this.f2379b.schedule(cVar, j, TimeUnit.MILLISECONDS);
        }
    }

    @NonNull
    @VisibleForTesting
    public synchronized Map<String, b> b() {
        return this.f2381d;
    }

    @NonNull
    @VisibleForTesting
    public synchronized Map<String, c> c() {
        return this.f2380c;
    }

    public void d() {
        if (!this.f2379b.isShutdown()) {
            this.f2379b.shutdownNow();
        }
    }

    public void a(@NonNull String str) {
        synchronized (this.e) {
            if (this.f2380c.remove(str) != null) {
                j.a().a(f, String.format("Stopping timer for %s", str), new Throwable[0]);
                this.f2381d.remove(str);
            }
        }
    }

    @NonNull
    @VisibleForTesting
    public ScheduledExecutorService a() {
        return this.f2379b;
    }
}
