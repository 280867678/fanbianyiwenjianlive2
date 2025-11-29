package e.a.k;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* compiled from: ProgressListenerCallbackExecutor.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    public static ExecutorService f7590b = a();

    /* renamed from: a  reason: collision with root package name */
    public final e.a.k.b f7591a;

    /* compiled from: ProgressListenerCallbackExecutor.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.a.k.a f7592b;

        public a(e.a.k.a aVar) {
            this.f7592b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f7591a.a(this.f7592b);
        }
    }

    /* compiled from: ProgressListenerCallbackExecutor.java */
    /* loaded from: classes.dex */
    public static class b implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("android-sdk-progress-listener-callback-thread");
            thread.setDaemon(true);
            return thread;
        }
    }

    public c(e.a.k.b bVar) {
        this.f7591a = bVar;
    }

    public void a(e.a.k.a aVar) {
        if (this.f7591a != null) {
            f7590b.submit(new a(aVar));
        }
    }

    public static c a(e.a.k.b bVar) {
        if (bVar == null) {
            return null;
        }
        return new c(bVar);
    }

    public static ExecutorService a() {
        return Executors.newSingleThreadExecutor(new b());
    }
}
