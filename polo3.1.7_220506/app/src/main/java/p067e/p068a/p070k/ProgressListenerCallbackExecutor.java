package p067e.p068a.p070k;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* renamed from: e.a.k.c */
/* loaded from: classes.dex */
public class ProgressListenerCallbackExecutor {

    /* renamed from: b */
    public static ExecutorService f11810b = m10890a();

    /* renamed from: a */
    public final ProgressListener f11811a;

    /* compiled from: ProgressListenerCallbackExecutor.java */
    /* renamed from: e.a.k.c$a */
    /* loaded from: classes.dex */
    public class RunnableC3915a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ ProgressEvent f11812b;

        public RunnableC3915a(ProgressEvent aVar) {
            this.f11812b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ProgressListenerCallbackExecutor.this.f11811a.mo10564a(this.f11812b);
        }
    }

    /* compiled from: ProgressListenerCallbackExecutor.java */
    /* renamed from: e.a.k.c$b */
    /* loaded from: classes.dex */
    public static class ThreadFactoryC3916b implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("android-sdk-progress-listener-callback-thread");
            thread.setDaemon(true);
            return thread;
        }
    }

    public ProgressListenerCallbackExecutor(ProgressListener bVar) {
        this.f11811a = bVar;
    }

    /* renamed from: a */
    public void m10889a(ProgressEvent aVar) {
        if (this.f11811a != null) {
            f11810b.submit(new RunnableC3915a(aVar));
        }
    }

    /* renamed from: a */
    public static ProgressListenerCallbackExecutor m10888a(ProgressListener bVar) {
        if (bVar == null) {
            return null;
        }
        return new ProgressListenerCallbackExecutor(bVar);
    }

    /* renamed from: a */
    public static ExecutorService m10890a() {
        return Executors.newSingleThreadExecutor(new ThreadFactoryC3916b());
    }
}
