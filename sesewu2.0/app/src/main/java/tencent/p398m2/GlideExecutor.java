package tencent.p398m2;

import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: tencent.m2.a */
/* loaded from: classes.dex */
public final class GlideExecutor implements ExecutorService {

    /* renamed from: b */
    public static final long f13639b = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: c */
    public static volatile int f13640c;

    /* renamed from: a */
    public final ExecutorService f13641a;

    /* compiled from: GlideExecutor.java */
    /* renamed from: tencent.m2.a$a */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC3212a implements ThreadFactory {

        /* renamed from: a */
        public final String f13642a;

        /* renamed from: b */
        public final boolean f13643b;

        /* renamed from: c */
        public int f13644c;

        /* compiled from: GlideExecutor.java */
        /* renamed from: tencent.m2.a$a$a */
        /* loaded from: classes.dex */
        public class C3213a extends Thread {
            public C3213a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (ThreadFactoryC3212a.this.f13643b) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    Objects.requireNonNull(ThreadFactoryC3212a.this);
                    ((AbstractC3214b.C3215a) AbstractC3214b.f13646b).m7073a(th);
                }
            }
        }

        public ThreadFactoryC3212a(String str, AbstractC3214b bVar, boolean z) {
            this.f13642a = str;
            this.f13643b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            C3213a aVar;
            aVar = new C3213a(runnable, "glide-" + this.f13642a + "-thread-" + this.f13644c);
            this.f13644c = this.f13644c + 1;
            return aVar;
        }
    }

    /* compiled from: GlideExecutor.java */
    /* renamed from: tencent.m2.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC3214b {

        /* renamed from: a */
        public static final AbstractC3214b f13645a;

        /* renamed from: b */
        public static final AbstractC3214b f13646b;

        /* compiled from: GlideExecutor.java */
        /* renamed from: tencent.m2.a$b$a */
        /* loaded from: classes.dex */
        public class C3215a implements AbstractC3214b {
            /* renamed from: a */
            public void m7073a(Throwable th) {
                if (Log.isLoggable("GlideExecutor", 6)) {
                    Log.e("GlideExecutor", "Request threw uncaught throwable", th);
                }
            }
        }

        static {
            C3215a aVar = new C3215a();
            f13645a = aVar;
            f13646b = aVar;
        }
    }

    public GlideExecutor(ExecutorService executorService) {
        this.f13641a = executorService;
    }

    /* renamed from: a */
    public static int m7074a() {
        if (f13640c == 0) {
            f13640c = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        return f13640c;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f13641a.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f13641a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f13641a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f13641a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f13641a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f13641a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f13641a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f13641a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f13641a.submit(runnable);
    }

    public String toString() {
        return this.f13641a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return this.f13641a.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return (T) this.f13641a.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.f13641a.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f13641a.submit(callable);
    }
}
