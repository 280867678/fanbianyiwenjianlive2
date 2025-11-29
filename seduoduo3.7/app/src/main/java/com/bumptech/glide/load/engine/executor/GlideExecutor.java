package com.bumptech.glide.load.engine.executor;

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

/* loaded from: classes.dex */
public final class GlideExecutor implements ExecutorService {

    /* renamed from: a */
    public static final long f11775a = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: b */
    public static volatile int f11776b;

    /* renamed from: c */
    public final ExecutorService f11777c;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class DefaultThreadFactory implements ThreadFactory {

        /* renamed from: a */
        public final String f11784a;

        /* renamed from: b */
        public final UncaughtThrowableStrategy f11785b;

        /* renamed from: c */
        public final boolean f11786c;

        /* renamed from: d */
        public int f11787d;

        public DefaultThreadFactory(String str, UncaughtThrowableStrategy uncaughtThrowableStrategy, boolean z) {
            this.f11784a = str;
            this.f11785b = uncaughtThrowableStrategy;
            this.f11786c = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(@NonNull Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-" + this.f11784a + "-thread-" + this.f11787d) { // from class: com.bumptech.glide.load.engine.executor.GlideExecutor.DefaultThreadFactory.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Process.setThreadPriority(9);
                    if (DefaultThreadFactory.this.f11786c) {
                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                    }
                    try {
                        super.run();
                    } catch (Throwable th) {
                        DefaultThreadFactory.this.f11785b.mo32703a(th);
                    }
                }
            };
            this.f11787d = this.f11787d + 1;
            return thread;
        }
    }

    /* loaded from: classes.dex */
    public interface UncaughtThrowableStrategy {

        /* renamed from: a */
        public static final UncaughtThrowableStrategy f11788a = new UncaughtThrowableStrategy() { // from class: com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy.1
            @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy
            /* renamed from: a */
            public void mo32703a(Throwable th) {
            }
        };

        /* renamed from: b */
        public static final UncaughtThrowableStrategy f11789b = new UncaughtThrowableStrategy() { // from class: com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy.2
            @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy
            /* renamed from: a */
            public void mo32703a(Throwable th) {
                if (th != null && Log.isLoggable("GlideExecutor", 6)) {
                    Log.e("GlideExecutor", "Request threw uncaught throwable", th);
                }
            }
        };

        /* renamed from: c */
        public static final UncaughtThrowableStrategy f11790c = new UncaughtThrowableStrategy() { // from class: com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy.3
            @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy
            /* renamed from: a */
            public void mo32703a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        };

        /* renamed from: d */
        public static final UncaughtThrowableStrategy f11791d = f11789b;

        /* renamed from: a */
        void mo32703a(Throwable th);
    }

    @VisibleForTesting
    public GlideExecutor(ExecutorService executorService) {
        this.f11777c = executorService;
    }

    /* renamed from: a */
    public static int m32714a() {
        if (f11776b == 0) {
            f11776b = Math.min(4, RuntimeCompat.m32702a());
        }
        return f11776b;
    }

    /* renamed from: b */
    public static Builder m32713b() {
        return new Builder(true).m32705a(m32714a() >= 4 ? 2 : 1).m32704a("animation");
    }

    /* renamed from: c */
    public static GlideExecutor m32712c() {
        return m32713b().m32706a();
    }

    /* renamed from: d */
    public static Builder m32711d() {
        return new Builder(true).m32705a(1).m32704a("disk-cache");
    }

    /* renamed from: e */
    public static GlideExecutor m32710e() {
        return m32711d().m32706a();
    }

    /* renamed from: f */
    public static Builder m32709f() {
        return new Builder(false).m32705a(m32714a()).m32704a("source");
    }

    /* renamed from: g */
    public static GlideExecutor m32708g() {
        return m32709f().m32706a();
    }

    /* renamed from: h */
    public static GlideExecutor m32707h() {
        return new GlideExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f11775a, TimeUnit.MILLISECONDS, new SynchronousQueue(), new DefaultThreadFactory("source-unlimited", UncaughtThrowableStrategy.f11791d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f11777c.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f11777c.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f11777c.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException, ExecutionException {
        return (T) this.f11777c.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f11777c.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f11777c.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f11777c.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public List<Runnable> shutdownNow() {
        return this.f11777c.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public Future<?> submit(@NonNull Runnable runnable) {
        return this.f11777c.submit(runnable);
    }

    public String toString() {
        return this.f11777c.toString();
    }

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public final boolean f11778a;

        /* renamed from: b */
        public int f11779b;

        /* renamed from: c */
        public int f11780c;
        @NonNull

        /* renamed from: d */
        public UncaughtThrowableStrategy f11781d = UncaughtThrowableStrategy.f11791d;

        /* renamed from: e */
        public String f11782e;

        /* renamed from: f */
        public long f11783f;

        public Builder(boolean z) {
            this.f11778a = z;
        }

        /* renamed from: a */
        public Builder m32705a(@IntRange(from = 1) int i) {
            this.f11779b = i;
            this.f11780c = i;
            return this;
        }

        /* renamed from: a */
        public Builder m32704a(String str) {
            this.f11782e = str;
            return this;
        }

        /* renamed from: a */
        public GlideExecutor m32706a() {
            if (!TextUtils.isEmpty(this.f11782e)) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f11779b, this.f11780c, this.f11783f, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new DefaultThreadFactory(this.f11782e, this.f11781d, this.f11778a));
                if (this.f11783f != 0) {
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
                return new GlideExecutor(threadPoolExecutor);
            }
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f11782e);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f11777c.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return (T) this.f11777c.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> Future<T> submit(@NonNull Runnable runnable, T t) {
        return this.f11777c.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@NonNull Callable<T> callable) {
        return this.f11777c.submit(callable);
    }
}
