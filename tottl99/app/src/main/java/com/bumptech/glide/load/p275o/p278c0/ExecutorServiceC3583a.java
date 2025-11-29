package com.bumptech.glide.load.p275o.p278c0;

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
public final class ExecutorServiceC3583a implements ExecutorService {

    /* renamed from: a */
    private static final long f14190a = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: b */
    private static volatile int f14191b;

    /* renamed from: c */
    private final ExecutorService f14192c;

    /* renamed from: com.bumptech.glide.load.o.c0.a$a */
    /* loaded from: classes.dex */
    public static final class C3584a {

        /* renamed from: a */
        private final boolean f14193a;

        /* renamed from: b */
        private int f14194b;

        /* renamed from: c */
        private int f14195c;

        /* renamed from: d */
        private AbstractC3587c f14196d = AbstractC3587c.f14207d;

        /* renamed from: e */
        private String f14197e;

        /* renamed from: f */
        private long f14198f;

        C3584a(boolean z) {
            this.f14193a = z;
        }

        /* renamed from: a */
        public ExecutorServiceC3583a mo13122a() {
            if (!TextUtils.isEmpty(this.f14197e)) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f14194b, this.f14195c, this.f14198f, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC3585b(this.f14197e, this.f14196d, this.f14193a));
                if (this.f14198f != 0) {
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
                return new ExecutorServiceC3583a(threadPoolExecutor);
            }
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f14197e);
        }

        /* renamed from: b */
        public C3584a mo13123b(String str) {
            this.f14197e = str;
            return this;
        }

        /* renamed from: c */
        public C3584a mo13124c(int i) {
            this.f14194b = i;
            this.f14195c = i;
            return this;
        }

        /* renamed from: d */
        public C3584a mo13125d(AbstractC3587c abstractC3587c) {
            this.f14196d = abstractC3587c;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.c0.a$b */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC3585b implements ThreadFactory {

        /* renamed from: a */
        private final String f14199a;

        /* renamed from: b */
        final AbstractC3587c f14200b;

        /* renamed from: c */
        final boolean f14201c;

        /* renamed from: d */
        private int f14202d;

        /* renamed from: com.bumptech.glide.load.o.c0.a$b$a */
        /* loaded from: classes.dex */
        class C3586a extends Thread {
            C3586a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (ThreadFactoryC3585b.this.f14201c) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    ThreadFactoryC3585b.this.f14200b.mo13128a(th);
                }
            }
        }

        ThreadFactoryC3585b(String str, AbstractC3587c abstractC3587c, boolean z) {
            this.f14199a = str;
            this.f14200b = abstractC3587c;
            this.f14201c = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            C3586a c3586a;
            c3586a = new C3586a(runnable, "glide-" + this.f14199a + "-thread-" + this.f14202d);
            this.f14202d = this.f14202d + 1;
            return c3586a;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.c0.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC3587c {

        /* renamed from: b */
        public static final AbstractC3587c f14205b;

        /* renamed from: d */
        public static final AbstractC3587c f14207d;

        /* renamed from: a */
        public static final AbstractC3587c f14204a = new C3588a();

        /* renamed from: c */
        public static final AbstractC3587c f14206c = new C3590c();

        /* renamed from: com.bumptech.glide.load.o.c0.a$c$a */
        /* loaded from: classes.dex */
        class C3588a implements AbstractC3587c {
            C3588a() {
            }

            @Override // com.bumptech.glide.load.p275o.p278c0.ExecutorServiceC3583a.AbstractC3587c
            /* renamed from: a */
            public void mo13128a(Throwable th) {
            }
        }

        /* renamed from: com.bumptech.glide.load.o.c0.a$c$b */
        /* loaded from: classes.dex */
        class C3589b implements AbstractC3587c {
            C3589b() {
            }

            @Override // com.bumptech.glide.load.p275o.p278c0.ExecutorServiceC3583a.AbstractC3587c
            /* renamed from: a */
            public void mo13128a(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        /* renamed from: com.bumptech.glide.load.o.c0.a$c$c */
        /* loaded from: classes.dex */
        class C3590c implements AbstractC3587c {
            C3590c() {
            }

            @Override // com.bumptech.glide.load.p275o.p278c0.ExecutorServiceC3583a.AbstractC3587c
            /* renamed from: a */
            public void mo13128a(Throwable th) {
                if (th == null) {
                    return;
                }
                throw new RuntimeException("Request threw uncaught throwable", th);
            }
        }

        static {
            C3589b c3589b = new C3589b();
            f14205b = c3589b;
            f14207d = c3589b;
        }

        /* renamed from: a */
        void mo13128a(Throwable th);
    }

    ExecutorServiceC3583a(ExecutorService executorService) {
        this.f14192c = executorService;
    }

    /* renamed from: a */
    public static int m16213a() {
        if (f14191b == 0) {
            f14191b = Math.min(4, C3591b.m16229a());
        }
        return f14191b;
    }

    /* renamed from: b */
    public static C3584a m16214b() {
        return new C3584a(true).mo13124c(m16213a() >= 4 ? 2 : 1).mo13123b("animation");
    }

    /* renamed from: c */
    public static ExecutorServiceC3583a m16215c() {
        return m16214b().mo13122a();
    }

    /* renamed from: d */
    public static C3584a m16216d() {
        return new C3584a(true).mo13124c(1).mo13123b("disk-cache");
    }

    /* renamed from: e */
    public static ExecutorServiceC3583a m16217e() {
        return m16216d().mo13122a();
    }

    /* renamed from: f */
    public static C3584a m16218f() {
        return new C3584a(false).mo13124c(m16213a()).mo13123b("source");
    }

    /* renamed from: g */
    public static ExecutorServiceC3583a m16219g() {
        return m16218f().mo13122a();
    }

    /* renamed from: h */
    public static ExecutorServiceC3583a m16220h() {
        return new ExecutorServiceC3583a(new ThreadPoolExecutor(0, (int) SubsamplingScaleImageView.TILE_SIZE_AUTO, f14190a, TimeUnit.MILLISECONDS, new SynchronousQueue(), new ThreadFactoryC3585b("source-unlimited", AbstractC3587c.f14207d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f14192c.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f14192c.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f14192c.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return this.f14192c.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f14192c.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return (T) this.f14192c.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f14192c.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f14192c.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f14192c.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f14192c.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f14192c.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.f14192c.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f14192c.submit(callable);
    }

    public String toString() {
        return this.f14192c.toString();
    }
}
