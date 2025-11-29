package e.t.a.i.k0;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* compiled from: LiveDataTimer.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: b  reason: collision with root package name */
    public static j f13973b;

    /* renamed from: a  reason: collision with root package name */
    public ScheduledExecutorService f13974a;

    /* compiled from: LiveDataTimer.java */
    /* loaded from: classes2.dex */
    public static class a implements ThreadFactory {

        /* renamed from: b  reason: collision with root package name */
        public final String f13975b;

        public a(String str) {
            this.f13975b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, this.f13975b);
        }
    }

    public static j c() {
        if (f13973b == null) {
            f13973b = new j();
        }
        return f13973b;
    }

    public void a(Runnable runnable, long j, long j2) {
        if (a()) {
            this.f13974a = Executors.newSingleThreadScheduledExecutor(new a("SA.AppEndDataSaveTimerThread"));
            this.f13974a.scheduleAtFixedRate(runnable, j, j2, TimeUnit.MILLISECONDS);
        }
    }

    public void b() {
        ScheduledExecutorService scheduledExecutorService = this.f13974a;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    public final boolean a() {
        ScheduledExecutorService scheduledExecutorService = this.f13974a;
        return scheduledExecutorService == null || scheduledExecutorService.isShutdown();
    }
}
