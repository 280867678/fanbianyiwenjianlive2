package e.t.a.d.x;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* compiled from: SensorsDataTimer.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: b  reason: collision with root package name */
    public static e f11810b;

    /* renamed from: a  reason: collision with root package name */
    public ScheduledExecutorService f11811a;

    /* compiled from: SensorsDataTimer.java */
    /* loaded from: classes2.dex */
    public static class a implements ThreadFactory {

        /* renamed from: b  reason: collision with root package name */
        public final String f11812b;

        public a(String str) {
            this.f11812b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, this.f11812b);
        }
    }

    public static e c() {
        if (f11810b == null) {
            f11810b = new e();
        }
        return f11810b;
    }

    public void a(Runnable runnable, long j, long j2) {
        if (a()) {
            this.f11811a = Executors.newSingleThreadScheduledExecutor(new a("SA.AppEndDataSaveTimerThread"));
            this.f11811a.scheduleAtFixedRate(runnable, j, j2, TimeUnit.MILLISECONDS);
        }
    }

    public void b() {
        ScheduledExecutorService scheduledExecutorService = this.f11811a;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    public final boolean a() {
        ScheduledExecutorService scheduledExecutorService = this.f11811a;
        return scheduledExecutorService == null || scheduledExecutorService.isShutdown();
    }
}
