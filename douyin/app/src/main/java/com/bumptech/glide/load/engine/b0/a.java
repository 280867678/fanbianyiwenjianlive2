package com.bumptech.glide.load.engine.b0;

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

/* compiled from: GlideExecutor.java */
/* loaded from: classes.dex */
public final class a implements ExecutorService {
    private static final String p0 = "source";
    private static final String q0 = "disk-cache";
    private static final int r0 = 1;
    private static final String s0 = "GlideExecutor";
    private static final String t0 = "source-unlimited";
    private static final String u0 = "animation";
    private static final long v0 = TimeUnit.SECONDS.toMillis(10);
    private static final int w0 = 4;
    private static volatile int x0;
    private final ExecutorService o0;

    /* compiled from: GlideExecutor.java */
    /* renamed from: com.bumptech.glide.load.engine.b0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0142a {
        public static final long g = 0;

        /* renamed from: a  reason: collision with root package name */
        private final boolean f3776a;

        /* renamed from: b  reason: collision with root package name */
        private int f3777b;

        /* renamed from: c  reason: collision with root package name */
        private int f3778c;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        private c f3779d = c.f3783d;
        private String e;
        private long f;

        C0142a(boolean z) {
            this.f3776a = z;
        }

        public C0142a a(long j) {
            this.f = j;
            return this;
        }

        public C0142a a(@IntRange(from = 1) int i) {
            this.f3777b = i;
            this.f3778c = i;
            return this;
        }

        public C0142a a(@NonNull c cVar) {
            this.f3779d = cVar;
            return this;
        }

        public C0142a a(String str) {
            this.e = str;
            return this;
        }

        public a a() {
            if (!TextUtils.isEmpty(this.e)) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f3777b, this.f3778c, this.f, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new b(this.e, this.f3779d, this.f3776a));
                if (this.f != 0) {
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
                return new a(threadPoolExecutor);
            }
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GlideExecutor.java */
    /* loaded from: classes.dex */
    public static final class b implements ThreadFactory {
        private static final int s0 = 9;
        private final String o0;
        final c p0;
        final boolean q0;
        private int r0;

        /* compiled from: GlideExecutor.java */
        /* renamed from: com.bumptech.glide.load.engine.b0.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0143a extends Thread {
            C0143a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (b.this.q0) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    b.this.p0.a(th);
                }
            }
        }

        b(String str, c cVar, boolean z) {
            this.o0 = str;
            this.p0 = cVar;
            this.q0 = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(@NonNull Runnable runnable) {
            C0143a aVar;
            aVar = new C0143a(runnable, "glide-" + this.o0 + "-thread-" + this.r0);
            this.r0 = this.r0 + 1;
            return aVar;
        }
    }

    /* compiled from: GlideExecutor.java */
    /* loaded from: classes.dex */
    public interface c {

        /* renamed from: a  reason: collision with root package name */
        public static final c f3780a = new C0144a();

        /* renamed from: b  reason: collision with root package name */
        public static final c f3781b = new b();

        /* renamed from: c  reason: collision with root package name */
        public static final c f3782c = new C0145c();

        /* renamed from: d  reason: collision with root package name */
        public static final c f3783d = f3781b;

        /* compiled from: GlideExecutor.java */
        /* renamed from: com.bumptech.glide.load.engine.b0.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0144a implements c {
            C0144a() {
            }

            @Override // com.bumptech.glide.load.engine.b0.a.c
            public void a(Throwable th) {
            }
        }

        /* compiled from: GlideExecutor.java */
        /* loaded from: classes.dex */
        class b implements c {
            b() {
            }

            @Override // com.bumptech.glide.load.engine.b0.a.c
            public void a(Throwable th) {
                if (th != null && Log.isLoggable(a.s0, 6)) {
                    Log.e(a.s0, "Request threw uncaught throwable", th);
                }
            }
        }

        /* compiled from: GlideExecutor.java */
        /* renamed from: com.bumptech.glide.load.engine.b0.a$c$c  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0145c implements c {
            C0145c() {
            }

            @Override // com.bumptech.glide.load.engine.b0.a.c
            public void a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        void a(Throwable th);
    }

    @VisibleForTesting
    a(ExecutorService executorService) {
        this.o0 = executorService;
    }

    @Deprecated
    public static a a(c cVar) {
        return d().a(cVar).a();
    }

    @Deprecated
    public static a b(c cVar) {
        return f().a(cVar).a();
    }

    public static a c() {
        return b().a();
    }

    public static C0142a d() {
        return new C0142a(true).a(1).a(q0);
    }

    public static a e() {
        return d().a();
    }

    public static C0142a f() {
        return new C0142a(false).a(a()).a("source");
    }

    public static a g() {
        return f().a();
    }

    public static a h() {
        return new a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, v0, TimeUnit.MILLISECONDS, new SynchronousQueue(), new b(t0, c.f3783d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.o0.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.o0.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.o0.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException, ExecutionException {
        return (T) this.o0.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.o0.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.o0.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.o0.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public List<Runnable> shutdownNow() {
        return this.o0.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public Future<?> submit(@NonNull Runnable runnable) {
        return this.o0.submit(runnable);
    }

    public String toString() {
        return this.o0.toString();
    }

    @Deprecated
    public static a a(int i, String str, c cVar) {
        return d().a(i).a(str).a(cVar).a();
    }

    @Deprecated
    public static a b(int i, String str, c cVar) {
        return f().a(i).a(str).a(cVar).a();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.o0.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return (T) this.o0.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> Future<T> submit(@NonNull Runnable runnable, T t) {
        return this.o0.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@NonNull Callable<T> callable) {
        return this.o0.submit(callable);
    }

    @Deprecated
    public static a a(int i, c cVar) {
        return b().a(i).a(cVar).a();
    }

    public static C0142a b() {
        return new C0142a(true).a(a() >= 4 ? 2 : 1).a(u0);
    }

    public static int a() {
        if (x0 == 0) {
            x0 = Math.min(4, com.bumptech.glide.load.engine.b0.b.a());
        }
        return x0;
    }
}
