package com.bumptech.glide.load.p245b.p248c;

import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import com.tencent.open.SocialConstants;
import com.zhihu.matisse.filter.Filter;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.bumptech.glide.load.b.c.a */
/* loaded from: classes.dex */
public final class GlideExecutor implements ExecutorService {

    /* renamed from: a */
    private static final long f13862a = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: b */
    private static volatile int f13863b;

    /* renamed from: c */
    private final ExecutorService f13864c;

    /* compiled from: GlideExecutor.java */
    /* renamed from: com.bumptech.glide.load.b.c.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC2775b {

        /* renamed from: a */
        public static final AbstractC2775b f13870a = new AbstractC2775b() { // from class: com.bumptech.glide.load.b.c.a.b.1
            @Override // com.bumptech.glide.load.p245b.p248c.GlideExecutor.AbstractC2775b
            /* renamed from: a */
            public void mo10948a(Throwable th) {
            }
        };

        /* renamed from: b */
        public static final AbstractC2775b f13871b = new AbstractC2775b() { // from class: com.bumptech.glide.load.b.c.a.b.2
            @Override // com.bumptech.glide.load.p245b.p248c.GlideExecutor.AbstractC2775b
            /* renamed from: a */
            public void mo10948a(Throwable th) {
                if (th != null && Log.isLoggable("GlideExecutor", 6)) {
                    Log.e("GlideExecutor", "Request threw uncaught throwable", th);
                }
            }
        };

        /* renamed from: c */
        public static final AbstractC2775b f13872c = new AbstractC2775b() { // from class: com.bumptech.glide.load.b.c.a.b.3
            @Override // com.bumptech.glide.load.p245b.p248c.GlideExecutor.AbstractC2775b
            /* renamed from: a */
            public void mo10948a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        };

        /* renamed from: d */
        public static final AbstractC2775b f13873d = f13871b;

        /* renamed from: a */
        void mo10948a(Throwable th);
    }

    /* renamed from: a */
    public static GlideExecutor m10956a() {
        return m10954a(1, "disk-cache", AbstractC2775b.f13873d);
    }

    /* renamed from: a */
    public static GlideExecutor m10954a(int i, String str, AbstractC2775b bVar) {
        return new GlideExecutor(new ThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC2773a(str, bVar, true)));
    }

    /* renamed from: b */
    public static GlideExecutor m10953b() {
        return m10952b(m10949e(), SocialConstants.PARAM_SOURCE, AbstractC2775b.f13873d);
    }

    /* renamed from: b */
    public static GlideExecutor m10952b(int i, String str, AbstractC2775b bVar) {
        return new GlideExecutor(new ThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC2773a(str, bVar, false)));
    }

    /* renamed from: c */
    public static GlideExecutor m10951c() {
        return new GlideExecutor(new ThreadPoolExecutor(0, (int) Filter.MAX, f13862a, TimeUnit.MILLISECONDS, new SynchronousQueue(), new ThreadFactoryC2773a("source-unlimited", AbstractC2775b.f13873d, false)));
    }

    /* renamed from: d */
    public static GlideExecutor m10950d() {
        return m10955a(m10949e() >= 4 ? 2 : 1, AbstractC2775b.f13873d);
    }

    /* renamed from: a */
    public static GlideExecutor m10955a(int i, AbstractC2775b bVar) {
        return new GlideExecutor(new ThreadPoolExecutor(0, i, f13862a, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC2773a("animation", bVar, true)));
    }

    GlideExecutor(ExecutorService executorService) {
        this.f13864c = executorService;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f13864c.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f13864c.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f13864c.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException {
        return this.f13864c.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws InterruptedException, ExecutionException {
        return (T) this.f13864c.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return (T) this.f13864c.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.f13864c.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f13864c.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f13864c.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f13864c.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f13864c.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f13864c.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.f13864c.awaitTermination(j, timeUnit);
    }

    public String toString() {
        return this.f13864c.toString();
    }

    /* renamed from: e */
    public static int m10949e() {
        if (f13863b == 0) {
            f13863b = Math.min(4, RuntimeCompat.m10947a());
        }
        return f13863b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GlideExecutor.java */
    /* renamed from: com.bumptech.glide.load.b.c.a$a */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC2773a implements ThreadFactory {

        /* renamed from: a */
        final AbstractC2775b f13865a;

        /* renamed from: b */
        final boolean f13866b;

        /* renamed from: c */
        private final String f13867c;

        /* renamed from: d */
        private int f13868d;

        ThreadFactoryC2773a(String str, AbstractC2775b bVar, boolean z) {
            this.f13867c = str;
            this.f13865a = bVar;
            this.f13866b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-" + this.f13867c + "-thread-" + this.f13868d) { // from class: com.bumptech.glide.load.b.c.a.a.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Process.setThreadPriority(9);
                    if (ThreadFactoryC2773a.this.f13866b) {
                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                    }
                    try {
                        super.run();
                    } catch (Throwable th) {
                        ThreadFactoryC2773a.this.f13865a.mo10948a(th);
                    }
                }
            };
            this.f13868d = this.f13868d + 1;
            return thread;
        }
    }
}
