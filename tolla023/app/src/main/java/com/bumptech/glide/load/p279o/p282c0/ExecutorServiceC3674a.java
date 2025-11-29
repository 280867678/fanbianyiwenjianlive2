package com.bumptech.glide.load.p279o.p282c0;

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
public final class ExecutorServiceC3674a implements ExecutorService {

    /* renamed from: a */
    private static final long f14369a = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: b */
    private static volatile int f14370b;

    /* renamed from: c */
    private final ExecutorService f14371c;

    /* renamed from: com.bumptech.glide.load.o.c0.a$a */
    /* loaded from: classes.dex */
    public static final class C3675a {

        /* renamed from: a */
        private final boolean f14372a;

        /* renamed from: b */
        private int f14373b;

        /* renamed from: c */
        private int f14374c;

        /* renamed from: d */
        private AbstractC3678c f14375d = AbstractC3678c.f14386d;

        /* renamed from: e */
        private String f14376e;

        /* renamed from: f */
        private long f14377f;

        C3675a(boolean z) {
            this.f14372a = z;
        }

        /* renamed from: a */
        public ExecutorServiceC3674a m14710a() {
            if (!TextUtils.isEmpty(this.f14376e)) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f14373b, this.f14374c, this.f14377f, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC3676b(this.f14376e, this.f14375d, this.f14372a));
                if (this.f14377f != 0) {
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
                return new ExecutorServiceC3674a(threadPoolExecutor);
            }
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f14376e);
        }

        /* renamed from: b */
        public C3675a m14709b(String str) {
            this.f14376e = str;
            return this;
        }

        /* renamed from: c */
        public C3675a m14708c(int i) {
            this.f14373b = i;
            this.f14374c = i;
            return this;
        }

        /* renamed from: d */
        public C3675a m14707d(AbstractC3678c abstractC3678c) {
            this.f14375d = abstractC3678c;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.o.c0.a$b */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC3676b implements ThreadFactory {

        /* renamed from: a */
        private final String f14378a;

        /* renamed from: b */
        final AbstractC3678c f14379b;

        /* renamed from: c */
        final boolean f14380c;

        /* renamed from: d */
        private int f14381d;

        /* renamed from: com.bumptech.glide.load.o.c0.a$b$a */
        /* loaded from: classes.dex */
        class C3677a extends Thread {
            C3677a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (ThreadFactoryC3676b.this.f14380c) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    ThreadFactoryC3676b.this.f14379b.mo14706a(th);
                }
            }
        }

        ThreadFactoryC3676b(String str, AbstractC3678c abstractC3678c, boolean z) {
            this.f14378a = str;
            this.f14379b = abstractC3678c;
            this.f14380c = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            C3677a c3677a;
            c3677a = new C3677a(runnable, "glide-" + this.f14378a + "-thread-" + this.f14381d);
            this.f14381d = this.f14381d + 1;
            return c3677a;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.c0.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC3678c {

        /* renamed from: b */
        public static final AbstractC3678c f14384b;

        /* renamed from: d */
        public static final AbstractC3678c f14386d;

        /* renamed from: a */
        public static final AbstractC3678c f14383a = new C3679a();

        /* renamed from: c */
        public static final AbstractC3678c f14385c = new C3681c();

        /* renamed from: com.bumptech.glide.load.o.c0.a$c$a */
        /* loaded from: classes.dex */
        class C3679a implements AbstractC3678c {
            C3679a() {
            }

            @Override // com.bumptech.glide.load.p279o.p282c0.ExecutorServiceC3674a.AbstractC3678c
            /* renamed from: a */
            public void mo14706a(Throwable th) {
            }
        }

        /* renamed from: com.bumptech.glide.load.o.c0.a$c$b */
        /* loaded from: classes.dex */
        class C3680b implements AbstractC3678c {
            C3680b() {
            }

            @Override // com.bumptech.glide.load.p279o.p282c0.ExecutorServiceC3674a.AbstractC3678c
            /* renamed from: a */
            public void mo14706a(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        /* renamed from: com.bumptech.glide.load.o.c0.a$c$c */
        /* loaded from: classes.dex */
        class C3681c implements AbstractC3678c {
            C3681c() {
            }

            @Override // com.bumptech.glide.load.p279o.p282c0.ExecutorServiceC3674a.AbstractC3678c
            /* renamed from: a */
            public void mo14706a(Throwable th) {
                if (th == null) {
                    return;
                }
                throw new RuntimeException("Request threw uncaught throwable", th);
            }
        }

        static {
            C3680b c3680b = new C3680b();
            f14384b = c3680b;
            f14386d = c3680b;
        }

        /* renamed from: a */
        void mo14706a(Throwable th);
    }

    ExecutorServiceC3674a(ExecutorService executorService) {
        this.f14371c = executorService;
    }

    /* renamed from: a */
    public static int m14718a() {
        if (f14370b == 0) {
            f14370b = Math.min(4, C3682b.m14705a());
        }
        return f14370b;
    }

    /* renamed from: b */
    public static C3675a m14717b() {
        return new C3675a(true).m14708c(m14718a() >= 4 ? 2 : 1).m14709b("animation");
    }

    /* renamed from: c */
    public static ExecutorServiceC3674a m14716c() {
        return m14717b().m14710a();
    }

    /* renamed from: d */
    public static C3675a m14715d() {
        return new C3675a(true).m14708c(1).m14709b("disk-cache");
    }

    /* renamed from: e */
    public static ExecutorServiceC3674a m14714e() {
        return m14715d().m14710a();
    }

    /* renamed from: f */
    public static C3675a m14713f() {
        return new C3675a(false).m14708c(m14718a()).m14709b("source");
    }

    /* renamed from: g */
    public static ExecutorServiceC3674a m14712g() {
        return m14713f().m14710a();
    }

    /* renamed from: h */
    public static ExecutorServiceC3674a m14711h() {
        return new ExecutorServiceC3674a(new ThreadPoolExecutor(0, (int) SubsamplingScaleImageView.TILE_SIZE_AUTO, f14369a, TimeUnit.MILLISECONDS, new SynchronousQueue(), new ThreadFactoryC3676b("source-unlimited", AbstractC3678c.f14386d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f14371c.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f14371c.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f14371c.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return this.f14371c.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f14371c.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return (T) this.f14371c.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f14371c.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f14371c.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f14371c.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f14371c.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f14371c.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.f14371c.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f14371c.submit(callable);
    }

    public String toString() {
        return this.f14371c.toString();
    }
}
