package com.bumptech.glide.load.engine.p148c;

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
    private static final String f13552a = "source";

    /* renamed from: b */
    private static final String f13553b = "disk-cache";

    /* renamed from: c */
    private static final int f13554c = 1;

    /* renamed from: d */
    private static final String f13555d = "GlideExecutor";

    /* renamed from: e */
    private static final String f13556e = "source-unlimited";

    /* renamed from: f */
    private static final String f13557f = "animation";

    /* renamed from: g */
    private static final long f13558g = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: h */
    private static final int f13559h = 4;

    /* renamed from: i */
    private static volatile int f13560i;

    /* renamed from: j */
    private final ExecutorService f13561j;

    /* compiled from: GlideExecutor.java */
    /* renamed from: com.bumptech.glide.load.engine.c.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC2162c {

        /* renamed from: a */
        public static final AbstractC2162c f13575a = new AbstractC2162c() { // from class: com.bumptech.glide.load.engine.c.a.c.1
            @Override // com.bumptech.glide.load.engine.p148c.GlideExecutor.AbstractC2162c
            /* renamed from: a */
            public void mo28099a(Throwable th) {
            }
        };

        /* renamed from: b */
        public static final AbstractC2162c f13576b = new AbstractC2162c() { // from class: com.bumptech.glide.load.engine.c.a.c.2
            @Override // com.bumptech.glide.load.engine.p148c.GlideExecutor.AbstractC2162c
            /* renamed from: a */
            public void mo28099a(Throwable th) {
                if (th != null && Log.isLoggable(GlideExecutor.f13555d, 6)) {
                    Log.e(GlideExecutor.f13555d, "Request threw uncaught throwable", th);
                }
            }
        };

        /* renamed from: c */
        public static final AbstractC2162c f13577c = new AbstractC2162c() { // from class: com.bumptech.glide.load.engine.c.a.c.3
            @Override // com.bumptech.glide.load.engine.p148c.GlideExecutor.AbstractC2162c
            /* renamed from: a */
            public void mo28099a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        };

        /* renamed from: d */
        public static final AbstractC2162c f13578d = f13576b;

        /* renamed from: a */
        void mo28099a(Throwable th);
    }

    /* renamed from: a */
    public static C2159a m28117a() {
        return new C2159a(true).m28103a(1).m28100a(f13553b);
    }

    /* renamed from: b */
    public static GlideExecutor m28113b() {
        return m28117a().m28104a();
    }

    @Deprecated
    /* renamed from: a */
    public static GlideExecutor m28114a(AbstractC2162c cVar) {
        return m28117a().m28101a(cVar).m28104a();
    }

    @Deprecated
    /* renamed from: a */
    public static GlideExecutor m28115a(int i, String str, AbstractC2162c cVar) {
        return m28117a().m28103a(i).m28100a(str).m28101a(cVar).m28104a();
    }

    /* renamed from: c */
    public static C2159a m28110c() {
        return new C2159a(false).m28103a(m28105h()).m28100a("source");
    }

    /* renamed from: d */
    public static GlideExecutor m28109d() {
        return m28110c().m28104a();
    }

    @Deprecated
    /* renamed from: b */
    public static GlideExecutor m28111b(AbstractC2162c cVar) {
        return m28110c().m28101a(cVar).m28104a();
    }

    @Deprecated
    /* renamed from: b */
    public static GlideExecutor m28112b(int i, String str, AbstractC2162c cVar) {
        return m28110c().m28103a(i).m28100a(str).m28101a(cVar).m28104a();
    }

    /* renamed from: e */
    public static GlideExecutor m28108e() {
        return new GlideExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f13558g, TimeUnit.MILLISECONDS, new SynchronousQueue(), new ThreadFactoryC2160b(f13556e, AbstractC2162c.f13578d, false)));
    }

    /* renamed from: f */
    public static C2159a m28107f() {
        return new C2159a(true).m28103a(m28105h() >= 4 ? 2 : 1).m28100a(f13557f);
    }

    /* renamed from: g */
    public static GlideExecutor m28106g() {
        return m28107f().m28104a();
    }

    @Deprecated
    /* renamed from: a */
    public static GlideExecutor m28116a(int i, AbstractC2162c cVar) {
        return m28107f().m28103a(i).m28101a(cVar).m28104a();
    }

    @VisibleForTesting
    GlideExecutor(ExecutorService executorService) {
        this.f13561j = executorService;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f13561j.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public Future<?> submit(@NonNull Runnable runnable) {
        return this.f13561j.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f13561j.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f13561j.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException, ExecutionException {
        return (T) this.f13561j.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return (T) this.f13561j.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> Future<T> submit(@NonNull Runnable runnable, T t) {
        return this.f13561j.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@NonNull Callable<T> callable) {
        return this.f13561j.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f13561j.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public List<Runnable> shutdownNow() {
        return this.f13561j.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f13561j.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f13561j.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f13561j.awaitTermination(j, timeUnit);
    }

    public String toString() {
        return this.f13561j.toString();
    }

    /* renamed from: h */
    public static int m28105h() {
        if (f13560i == 0) {
            f13560i = Math.min(4, RuntimeCompat.m28098a());
        }
        return f13560i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GlideExecutor.java */
    /* renamed from: com.bumptech.glide.load.engine.c.a$b */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC2160b implements ThreadFactory {

        /* renamed from: c */
        private static final int f13569c = 9;

        /* renamed from: a */
        final AbstractC2162c f13570a;

        /* renamed from: b */
        final boolean f13571b;

        /* renamed from: d */
        private final String f13572d;

        /* renamed from: e */
        private int f13573e;

        ThreadFactoryC2160b(String str, AbstractC2162c cVar, boolean z) {
            this.f13572d = str;
            this.f13570a = cVar;
            this.f13571b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(@NonNull Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-" + this.f13572d + "-thread-" + this.f13573e) { // from class: com.bumptech.glide.load.engine.c.a.b.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Process.setThreadPriority(9);
                    if (ThreadFactoryC2160b.this.f13571b) {
                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                    }
                    try {
                        super.run();
                    } catch (Throwable th) {
                        ThreadFactoryC2160b.this.f13570a.mo28099a(th);
                    }
                }
            };
            this.f13573e = this.f13573e + 1;
            return thread;
        }
    }

    /* compiled from: GlideExecutor.java */
    /* renamed from: com.bumptech.glide.load.engine.c.a$a */
    /* loaded from: classes.dex */
    public static final class C2159a {

        /* renamed from: a */
        public static final long f13562a = 0;

        /* renamed from: b */
        private final boolean f13563b;

        /* renamed from: c */
        private int f13564c;

        /* renamed from: d */
        private int f13565d;
        @NonNull

        /* renamed from: e */
        private AbstractC2162c f13566e = AbstractC2162c.f13578d;

        /* renamed from: f */
        private String f13567f;

        /* renamed from: g */
        private long f13568g;

        C2159a(boolean z) {
            this.f13563b = z;
        }

        /* renamed from: a */
        public C2159a m28102a(long j) {
            this.f13568g = j;
            return this;
        }

        /* renamed from: a */
        public C2159a m28103a(@IntRange(from = 1) int i) {
            this.f13564c = i;
            this.f13565d = i;
            return this;
        }

        /* renamed from: a */
        public C2159a m28101a(@NonNull AbstractC2162c cVar) {
            this.f13566e = cVar;
            return this;
        }

        /* renamed from: a */
        public C2159a m28100a(String str) {
            this.f13567f = str;
            return this;
        }

        /* renamed from: a */
        public GlideExecutor m28104a() {
            if (!TextUtils.isEmpty(this.f13567f)) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f13564c, this.f13565d, this.f13568g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC2160b(this.f13567f, this.f13566e, this.f13563b));
                if (this.f13568g != 0) {
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
                return new GlideExecutor(threadPoolExecutor);
            }
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f13567f);
        }
    }
}
