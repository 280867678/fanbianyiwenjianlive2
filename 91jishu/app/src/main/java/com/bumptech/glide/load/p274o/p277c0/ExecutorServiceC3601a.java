package com.bumptech.glide.load.p274o.p277c0;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.bumptech.glide.load.o.c0.a */
/* loaded from: classes.dex */
public final class ExecutorServiceC3601a implements ExecutorService {

    /* renamed from: a */
    private static final long f14196a = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: b */
    private static volatile int f14197b;

    /* renamed from: c */
    private final ExecutorService f14198c;

    /* renamed from: com.bumptech.glide.load.o.c0.a$a */
    /* loaded from: classes.dex */
    public static final class C3602a {

        /* renamed from: a */
        private final boolean f14199a;

        /* renamed from: b */
        private int f14200b;

        /* renamed from: c */
        private int f14201c;

        /* renamed from: d */
        private AbstractC3605c f14202d = AbstractC3605c.f14213d;

        /* renamed from: e */
        private String f14203e;

        /* renamed from: f */
        private long f14204f;

        C3602a(boolean z) {
            this.f14199a = z;
        }

        /* renamed from: a */
        public ExecutorServiceC3601a m13799a() {
            if (!TextUtils.isEmpty(this.f14203e)) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f14200b, this.f14201c, this.f14204f, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC3603b(this.f14203e, this.f14202d, this.f14199a));
                if (this.f14204f != 0) {
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
                return new ExecutorServiceC3601a(threadPoolExecutor);
            }
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f14203e);
        }

        /* renamed from: b */
        public C3602a m13798b(String str) {
            this.f14203e = str;
            return this;
        }

        /* renamed from: c */
        public C3602a m13797c(int i) {
            this.f14200b = i;
            this.f14201c = i;
            return this;
        }

        /* renamed from: d */
        public C3602a m13796d(AbstractC3605c abstractC3605c) {
            this.f14202d = abstractC3605c;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.c0.a$b */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC3603b implements ThreadFactory {

        /* renamed from: a */
        private final String f14205a;

        /* renamed from: b */
        final AbstractC3605c f14206b;

        /* renamed from: c */
        final boolean f14207c;

        /* renamed from: d */
        private int f14208d;

        /* renamed from: com.bumptech.glide.load.o.c0.a$b$a */
        /* loaded from: classes.dex */
        class C3604a extends Thread {
            C3604a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (ThreadFactoryC3603b.this.f14207c) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    ThreadFactoryC3603b.this.f14206b.mo13795a(th);
                }
            }
        }

        ThreadFactoryC3603b(String str, AbstractC3605c abstractC3605c, boolean z) {
            this.f14205a = str;
            this.f14206b = abstractC3605c;
            this.f14207c = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            C3604a c3604a;
            c3604a = new C3604a(runnable, "glide-" + this.f14205a + "-thread-" + this.f14208d);
            this.f14208d = this.f14208d + 1;
            return c3604a;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.c0.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC3605c {

        /* renamed from: b */
        public static final AbstractC3605c f14211b;

        /* renamed from: d */
        public static final AbstractC3605c f14213d;

        /* renamed from: a */
        public static final AbstractC3605c f14210a = new C3606a();

        /* renamed from: c */
        public static final AbstractC3605c f14212c = new C3608c();

        /* renamed from: com.bumptech.glide.load.o.c0.a$c$a */
        /* loaded from: classes.dex */
        class C3606a implements AbstractC3605c {
            C3606a() {
            }

            @Override // com.bumptech.glide.load.p274o.p277c0.ExecutorServiceC3601a.AbstractC3605c
            /* renamed from: a */
            public void mo13795a(Throwable th) {
            }
        }

        /* renamed from: com.bumptech.glide.load.o.c0.a$c$b */
        /* loaded from: classes.dex */
        class C3607b implements AbstractC3605c {
            C3607b() {
            }

            @Override // com.bumptech.glide.load.p274o.p277c0.ExecutorServiceC3601a.AbstractC3605c
            /* renamed from: a */
            public void mo13795a(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        /* renamed from: com.bumptech.glide.load.o.c0.a$c$c */
        /* loaded from: classes.dex */
        class C3608c implements AbstractC3605c {
            C3608c() {
            }

            @Override // com.bumptech.glide.load.p274o.p277c0.ExecutorServiceC3601a.AbstractC3605c
            /* renamed from: a */
            public void mo13795a(Throwable th) {
                if (th == null) {
                    return;
                }
                throw new RuntimeException("Request threw uncaught throwable", th);
            }
        }

        static {
            C3607b c3607b = new C3607b();
            f14211b = c3607b;
            f14213d = c3607b;
        }

        /* renamed from: a */
        void mo13795a(Throwable th);
    }

    ExecutorServiceC3601a(ExecutorService executorService) {
        this.f14198c = executorService;
    }

    /* renamed from: a */
    public static int m13807a() {
        if (f14197b == 0) {
            f14197b = Math.min(4, C3609b.m13794a());
        }
        return f14197b;
    }

    /* renamed from: b */
    public static C3602a m13806b() {
        return new C3602a(true).m13797c(m13807a() >= 4 ? 2 : 1).m13798b("animation");
    }

    /* renamed from: c */
    public static ExecutorServiceC3601a m13805c() {
        return m13806b().m13799a();
    }

    /* renamed from: d */
    public static C3602a m13804d() {
        return new C3602a(true).m13797c(1).m13798b("disk-cache");
    }

    /* renamed from: e */
    public static ExecutorServiceC3601a m13803e() {
        return m13804d().m13799a();
    }

    /* renamed from: f */
    public static C3602a m13802f() {
        return new C3602a(false).m13797c(m13807a()).m13798b("source");
    }

    /* renamed from: g */
    public static ExecutorServiceC3601a m13801g() {
        return m13802f().m13799a();
    }

    /* renamed from: h */
    public static ExecutorServiceC3601a m13800h() {
        return new ExecutorServiceC3601a(new ThreadPoolExecutor(0, (int) SubsamplingScaleImageView.TILE_SIZE_AUTO, f14196a, TimeUnit.MILLISECONDS, new SynchronousQueue(), new ThreadFactoryC3603b("source-unlimited", AbstractC3605c.f14213d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f14198c.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f14198c.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f14198c.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return this.f14198c.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f14198c.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return (T) this.f14198c.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f14198c.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f14198c.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f14198c.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f14198c.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f14198c.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.f14198c.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f14198c.submit(callable);
    }

    public String toString() {
        return this.f14198c.toString();
    }
}
