package com.bumptech.glide.load.engine.p141c;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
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

/* renamed from: com.bumptech.glide.load.engine.c.a */
/* loaded from: classes.dex */
public final class GlideExecutor implements ExecutorService {

    /* renamed from: a */
    private static final String f11808a = "source";

    /* renamed from: b */
    private static final String f11809b = "disk-cache";

    /* renamed from: c */
    private static final int f11810c = 1;

    /* renamed from: d */
    private static final String f11811d = "GlideExecutor";

    /* renamed from: e */
    private static final String f11812e = "source-unlimited";

    /* renamed from: f */
    private static final String f11813f = "animation";

    /* renamed from: g */
    private static final long f11814g = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: h */
    private static final int f11815h = 4;

    /* renamed from: i */
    private static volatile int f11816i;

    /* renamed from: j */
    private final ExecutorService f11817j;

    /* compiled from: GlideExecutor.java */
    /* renamed from: com.bumptech.glide.load.engine.c.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC1877c {

        /* renamed from: a */
        public static final AbstractC1877c f11831a = new AbstractC1877c() { // from class: com.bumptech.glide.load.engine.c.a.c.1
            @Override // com.bumptech.glide.load.engine.p141c.GlideExecutor.AbstractC1877c
            /* renamed from: a */
            public void mo24966a(Throwable th) {
            }
        };

        /* renamed from: b */
        public static final AbstractC1877c f11832b = new AbstractC1877c() { // from class: com.bumptech.glide.load.engine.c.a.c.2
            @Override // com.bumptech.glide.load.engine.p141c.GlideExecutor.AbstractC1877c
            /* renamed from: a */
            public void mo24966a(Throwable th) {
                if (th != null && Log.isLoggable(GlideExecutor.f11811d, 6)) {
                    Log.e(GlideExecutor.f11811d, "Request threw uncaught throwable", th);
                }
            }
        };

        /* renamed from: c */
        public static final AbstractC1877c f11833c = new AbstractC1877c() { // from class: com.bumptech.glide.load.engine.c.a.c.3
            @Override // com.bumptech.glide.load.engine.p141c.GlideExecutor.AbstractC1877c
            /* renamed from: a */
            public void mo24966a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        };

        /* renamed from: d */
        public static final AbstractC1877c f11834d = f11832b;

        /* renamed from: a */
        void mo24966a(Throwable th);
    }

    /* renamed from: a */
    public static C1874a m24984a() {
        return new C1874a(true).m24970a(1).m24967a(f11809b);
    }

    /* renamed from: b */
    public static GlideExecutor m24980b() {
        return m24984a().m24971a();
    }

    @Deprecated
    /* renamed from: a */
    public static GlideExecutor m24981a(AbstractC1877c cVar) {
        return m24984a().m24968a(cVar).m24971a();
    }

    @Deprecated
    /* renamed from: a */
    public static GlideExecutor m24982a(int i, String str, AbstractC1877c cVar) {
        return m24984a().m24970a(i).m24967a(str).m24968a(cVar).m24971a();
    }

    /* renamed from: c */
    public static C1874a m24977c() {
        return new C1874a(false).m24970a(m24972h()).m24967a("source");
    }

    /* renamed from: d */
    public static GlideExecutor m24976d() {
        return m24977c().m24971a();
    }

    @Deprecated
    /* renamed from: b */
    public static GlideExecutor m24978b(AbstractC1877c cVar) {
        return m24977c().m24968a(cVar).m24971a();
    }

    @Deprecated
    /* renamed from: b */
    public static GlideExecutor m24979b(int i, String str, AbstractC1877c cVar) {
        return m24977c().m24970a(i).m24967a(str).m24968a(cVar).m24971a();
    }

    /* renamed from: e */
    public static GlideExecutor m24975e() {
        return new GlideExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f11814g, TimeUnit.MILLISECONDS, new SynchronousQueue(), new ThreadFactoryC1875b(f11812e, AbstractC1877c.f11834d, false)));
    }

    /* renamed from: f */
    public static C1874a m24974f() {
        return new C1874a(true).m24970a(m24972h() >= 4 ? 2 : 1).m24967a(f11813f);
    }

    /* renamed from: g */
    public static GlideExecutor m24973g() {
        return m24974f().m24971a();
    }

    @Deprecated
    /* renamed from: a */
    public static GlideExecutor m24983a(int i, AbstractC1877c cVar) {
        return m24974f().m24970a(i).m24968a(cVar).m24971a();
    }

    @VisibleForTesting
    GlideExecutor(ExecutorService executorService) {
        this.f11817j = executorService;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f11817j.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public Future<?> submit(@NonNull Runnable runnable) {
        return this.f11817j.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f11817j.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f11817j.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException, ExecutionException {
        return (T) this.f11817j.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return (T) this.f11817j.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> Future<T> submit(@NonNull Runnable runnable, T t) {
        return this.f11817j.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@NonNull Callable<T> callable) {
        return this.f11817j.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f11817j.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public List<Runnable> shutdownNow() {
        return this.f11817j.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f11817j.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f11817j.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f11817j.awaitTermination(j, timeUnit);
    }

    public String toString() {
        return this.f11817j.toString();
    }

    /* renamed from: h */
    public static int m24972h() {
        if (f11816i == 0) {
            f11816i = Math.min(4, RuntimeCompat.m24965a());
        }
        return f11816i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GlideExecutor.java */
    /* renamed from: com.bumptech.glide.load.engine.c.a$b */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC1875b implements ThreadFactory {

        /* renamed from: c */
        private static final int f11825c = 9;

        /* renamed from: a */
        final AbstractC1877c f11826a;

        /* renamed from: b */
        final boolean f11827b;

        /* renamed from: d */
        private final String f11828d;

        /* renamed from: e */
        private int f11829e;

        ThreadFactoryC1875b(String str, AbstractC1877c cVar, boolean z) {
            this.f11828d = str;
            this.f11826a = cVar;
            this.f11827b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(@NonNull Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-" + this.f11828d + "-thread-" + this.f11829e) { // from class: com.bumptech.glide.load.engine.c.a.b.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Process.setThreadPriority(9);
                    if (ThreadFactoryC1875b.this.f11827b) {
                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                    }
                    try {
                        super.run();
                    } catch (Throwable th) {
                        ThreadFactoryC1875b.this.f11826a.mo24966a(th);
                    }
                }
            };
            this.f11829e = this.f11829e + 1;
            return thread;
        }
    }

    /* compiled from: GlideExecutor.java */
    /* renamed from: com.bumptech.glide.load.engine.c.a$a */
    /* loaded from: classes.dex */
    public static final class C1874a {

        /* renamed from: a */
        public static final long f11818a = 0;

        /* renamed from: b */
        private final boolean f11819b;

        /* renamed from: c */
        private int f11820c;

        /* renamed from: d */
        private int f11821d;
        @NonNull

        /* renamed from: e */
        private AbstractC1877c f11822e = AbstractC1877c.f11834d;

        /* renamed from: f */
        private String f11823f;

        /* renamed from: g */
        private long f11824g;

        C1874a(boolean z) {
            this.f11819b = z;
        }

        /* renamed from: a */
        public C1874a m24969a(long j) {
            this.f11824g = j;
            return this;
        }

        /* renamed from: a */
        public C1874a m24970a(@IntRange(from = 1) int i) {
            this.f11820c = i;
            this.f11821d = i;
            return this;
        }

        /* renamed from: a */
        public C1874a m24968a(@NonNull AbstractC1877c cVar) {
            this.f11822e = cVar;
            return this;
        }

        /* renamed from: a */
        public C1874a m24967a(String str) {
            this.f11823f = str;
            return this;
        }

        /* renamed from: a */
        public GlideExecutor m24971a() {
            if (!TextUtils.isEmpty(this.f11823f)) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f11820c, this.f11821d, this.f11824g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC1875b(this.f11823f, this.f11822e, this.f11819b));
                if (this.f11824g != 0) {
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
                return new GlideExecutor(threadPoolExecutor);
            }
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f11823f);
        }
    }
}
