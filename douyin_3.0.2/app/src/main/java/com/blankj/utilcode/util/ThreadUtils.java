package com.blankj.utilcode.util;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.blankj.utilcode.util.av */
/* loaded from: classes.dex */
public final class ThreadUtils {

    /* renamed from: c */
    private static final byte f11021c = -1;

    /* renamed from: d */
    private static final byte f11022d = -2;

    /* renamed from: e */
    private static final byte f11023e = -4;

    /* renamed from: f */
    private static final byte f11024f = -8;

    /* renamed from: g */
    private static Executor f11025g;

    /* renamed from: a */
    private static final SparseArray<SparseArray<ExecutorService>> f11019a = new SparseArray<>();

    /* renamed from: b */
    private static final Map<AbstractRunnableC1692b, ScheduledExecutorService> f11020b = new HashMap();

    /* renamed from: h */
    private static final int f11026h = Runtime.getRuntime().availableProcessors();

    /* renamed from: a */
    public static boolean m26772a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: a */
    public static ExecutorService m26771a(@IntRange(from = 1) int i) {
        return m26715f(i);
    }

    /* renamed from: a */
    public static ExecutorService m26770a(@IntRange(from = 1) int i, @IntRange(from = 1, m38905to = 10) int i2) {
        return m26751b(i, i2);
    }

    /* renamed from: b */
    public static ExecutorService m26753b() {
        return m26715f(-1);
    }

    /* renamed from: b */
    public static ExecutorService m26752b(@IntRange(from = 1, m38905to = 10) int i) {
        return m26751b(-1, i);
    }

    /* renamed from: c */
    public static ExecutorService m26739c() {
        return m26715f(-2);
    }

    /* renamed from: c */
    public static ExecutorService m26738c(@IntRange(from = 1, m38905to = 10) int i) {
        return m26751b(-2, i);
    }

    /* renamed from: d */
    public static ExecutorService m26729d() {
        return m26715f(-4);
    }

    /* renamed from: d */
    public static ExecutorService m26728d(@IntRange(from = 1, m38905to = 10) int i) {
        return m26751b(-4, i);
    }

    /* renamed from: e */
    public static ExecutorService m26721e() {
        return m26715f(-8);
    }

    /* renamed from: e */
    public static ExecutorService m26720e(@IntRange(from = 1, m38905to = 10) int i) {
        return m26751b(-8, i);
    }

    /* renamed from: a */
    public static <T> void m26769a(@IntRange(from = 1) int i, AbstractRunnableC1692b<T> bVar) {
        m26742b(m26715f(i), bVar);
    }

    /* renamed from: a */
    public static <T> void m26768a(@IntRange(from = 1) int i, AbstractRunnableC1692b<T> bVar, @IntRange(from = 1, m38905to = 10) int i2) {
        m26742b(m26751b(i, i2), bVar);
    }

    /* renamed from: a */
    public static <T> void m26765a(@IntRange(from = 1) int i, AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit) {
        m26730c(m26715f(i), bVar, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m26764a(@IntRange(from = 1) int i, AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i2) {
        m26730c(m26751b(i, i2), bVar, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m26750b(@IntRange(from = 1) int i, AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit) {
        m26741b(m26715f(i), bVar, 0L, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m26749b(@IntRange(from = 1) int i, AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i2) {
        m26741b(m26751b(i, i2), bVar, 0L, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m26767a(@IntRange(from = 1) int i, AbstractRunnableC1692b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        m26741b(m26715f(i), bVar, j, j2, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m26766a(@IntRange(from = 1) int i, AbstractRunnableC1692b<T> bVar, long j, long j2, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i2) {
        m26741b(m26751b(i, i2), bVar, j, j2, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m26763a(AbstractRunnableC1692b<T> bVar) {
        m26742b(m26715f(-1), bVar);
    }

    /* renamed from: a */
    public static <T> void m26762a(AbstractRunnableC1692b<T> bVar, @IntRange(from = 1, m38905to = 10) int i) {
        m26742b(m26751b(-1, i), bVar);
    }

    /* renamed from: a */
    public static <T> void m26759a(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit) {
        m26730c(m26715f(-1), bVar, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m26758a(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i) {
        m26730c(m26751b(-1, i), bVar, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m26744b(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit) {
        m26741b(m26715f(-1), bVar, 0L, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m26743b(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i) {
        m26741b(m26751b(-1, i), bVar, 0L, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m26761a(AbstractRunnableC1692b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        m26741b(m26715f(-1), bVar, j, j2, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m26760a(AbstractRunnableC1692b<T> bVar, long j, long j2, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i) {
        m26741b(m26751b(-1, i), bVar, j, j2, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m26748b(AbstractRunnableC1692b<T> bVar) {
        m26742b(m26715f(-2), bVar);
    }

    /* renamed from: b */
    public static <T> void m26747b(AbstractRunnableC1692b<T> bVar, @IntRange(from = 1, m38905to = 10) int i) {
        m26742b(m26751b(-2, i), bVar);
    }

    /* renamed from: c */
    public static <T> void m26732c(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit) {
        m26730c(m26715f(-2), bVar, j, timeUnit);
    }

    /* renamed from: c */
    public static <T> void m26731c(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i) {
        m26730c(m26751b(-2, i), bVar, j, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m26723d(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit) {
        m26741b(m26715f(-2), bVar, 0L, j, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m26722d(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i) {
        m26741b(m26751b(-2, i), bVar, 0L, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m26746b(AbstractRunnableC1692b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        m26741b(m26715f(-2), bVar, j, j2, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m26745b(AbstractRunnableC1692b<T> bVar, long j, long j2, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i) {
        m26741b(m26751b(-2, i), bVar, j, j2, timeUnit);
    }

    /* renamed from: c */
    public static <T> void m26736c(AbstractRunnableC1692b<T> bVar) {
        m26742b(m26715f(-4), bVar);
    }

    /* renamed from: c */
    public static <T> void m26735c(AbstractRunnableC1692b<T> bVar, @IntRange(from = 1, m38905to = 10) int i) {
        m26742b(m26751b(-4, i), bVar);
    }

    /* renamed from: e */
    public static <T> void m26718e(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit) {
        m26730c(m26715f(-4), bVar, j, timeUnit);
    }

    /* renamed from: e */
    public static <T> void m26717e(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i) {
        m26730c(m26751b(-4, i), bVar, j, timeUnit);
    }

    /* renamed from: f */
    public static <T> void m26713f(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit) {
        m26741b(m26715f(-4), bVar, 0L, j, timeUnit);
    }

    /* renamed from: f */
    public static <T> void m26712f(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i) {
        m26741b(m26751b(-4, i), bVar, 0L, j, timeUnit);
    }

    /* renamed from: c */
    public static <T> void m26734c(AbstractRunnableC1692b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        m26741b(m26715f(-4), bVar, j, j2, timeUnit);
    }

    /* renamed from: c */
    public static <T> void m26733c(AbstractRunnableC1692b<T> bVar, long j, long j2, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i) {
        m26741b(m26751b(-4, i), bVar, j, j2, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m26727d(AbstractRunnableC1692b<T> bVar) {
        m26742b(m26715f(-8), bVar);
    }

    /* renamed from: d */
    public static <T> void m26726d(AbstractRunnableC1692b<T> bVar, @IntRange(from = 1, m38905to = 10) int i) {
        m26742b(m26751b(-8, i), bVar);
    }

    /* renamed from: g */
    public static <T> void m26709g(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit) {
        m26730c(m26715f(-8), bVar, j, timeUnit);
    }

    /* renamed from: g */
    public static <T> void m26708g(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i) {
        m26730c(m26751b(-8, i), bVar, j, timeUnit);
    }

    /* renamed from: h */
    public static <T> void m26706h(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit) {
        m26741b(m26715f(-8), bVar, 0L, j, timeUnit);
    }

    /* renamed from: h */
    public static <T> void m26705h(AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i) {
        m26741b(m26751b(-8, i), bVar, 0L, j, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m26725d(AbstractRunnableC1692b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        m26741b(m26715f(-8), bVar, j, j2, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m26724d(AbstractRunnableC1692b<T> bVar, long j, long j2, TimeUnit timeUnit, @IntRange(from = 1, m38905to = 10) int i) {
        m26741b(m26751b(-8, i), bVar, j, j2, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m26756a(ExecutorService executorService, AbstractRunnableC1692b<T> bVar) {
        m26742b(executorService, bVar);
    }

    /* renamed from: a */
    public static <T> void m26754a(ExecutorService executorService, AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit) {
        m26730c(executorService, bVar, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m26740b(ExecutorService executorService, AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit) {
        m26741b(executorService, bVar, 0L, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m26755a(ExecutorService executorService, AbstractRunnableC1692b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        m26741b(executorService, bVar, j, j2, timeUnit);
    }

    /* renamed from: e */
    public static void m26719e(AbstractRunnableC1692b bVar) {
        bVar.m26699c();
    }

    /* renamed from: a */
    public static void m26757a(Executor executor) {
        f11025g = executor;
    }

    /* renamed from: b */
    private static <T> void m26742b(ExecutorService executorService, AbstractRunnableC1692b<T> bVar) {
        m26730c(executorService, bVar, 0L, TimeUnit.MILLISECONDS);
    }

    /* renamed from: c */
    private static <T> void m26730c(final ExecutorService executorService, final AbstractRunnableC1692b<T> bVar, long j, TimeUnit timeUnit) {
        if (j <= 0) {
            m26710g(bVar).execute(new Runnable() { // from class: com.blankj.utilcode.util.av.1
                @Override // java.lang.Runnable
                public void run() {
                    executorService.execute(bVar);
                }
            });
        } else {
            m26710g(bVar).schedule(new Runnable() { // from class: com.blankj.utilcode.util.av.2
                @Override // java.lang.Runnable
                public void run() {
                    executorService.execute(bVar);
                }
            }, j, timeUnit);
        }
    }

    /* renamed from: b */
    private static <T> void m26741b(final ExecutorService executorService, final AbstractRunnableC1692b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        ((AbstractRunnableC1692b) bVar).f11039f = true;
        m26710g(bVar).scheduleAtFixedRate(new Runnable() { // from class: com.blankj.utilcode.util.av.3
            @Override // java.lang.Runnable
            public void run() {
                executorService.execute(bVar);
            }
        }, j, j2, timeUnit);
    }

    /* renamed from: g */
    private static synchronized ScheduledExecutorService m26710g(AbstractRunnableC1692b bVar) {
        ScheduledExecutorService scheduledExecutorService;
        synchronized (ThreadUtils.class) {
            scheduledExecutorService = f11020b.get(bVar);
            if (scheduledExecutorService == null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, new ThreadFactoryC1697c("scheduled", 10));
                f11020b.put(bVar, scheduledExecutorService);
            }
        }
        return scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static synchronized void m26707h(AbstractRunnableC1692b bVar) {
        synchronized (ThreadUtils.class) {
            ScheduledExecutorService scheduledExecutorService = f11020b.get(bVar);
            if (scheduledExecutorService != null) {
                f11020b.remove(bVar);
                scheduledExecutorService.shutdownNow();
            }
        }
    }

    /* renamed from: f */
    private static ExecutorService m26715f(int i) {
        return m26751b(i, 5);
    }

    /* renamed from: b */
    private static synchronized ExecutorService m26751b(int i, int i2) {
        ExecutorService executorService;
        synchronized (ThreadUtils.class) {
            SparseArray<ExecutorService> sparseArray = f11019a.get(i);
            if (sparseArray == null) {
                SparseArray<ExecutorService> sparseArray2 = new SparseArray<>();
                executorService = m26737c(i, i2);
                sparseArray2.put(i2, executorService);
                f11019a.put(i, sparseArray2);
            } else {
                executorService = sparseArray.get(i2);
                if (executorService == null) {
                    executorService = m26737c(i, i2);
                    sparseArray.put(i2, executorService);
                }
            }
        }
        return executorService;
    }

    /* renamed from: c */
    private static ExecutorService m26737c(int i, int i2) {
        if (i == -8) {
            int i3 = f11026h;
            return new ThreadPoolExecutor(i3 + 1, (i3 * 2) + 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new ThreadFactoryC1697c("cpu", i2));
        } else if (i != -4) {
            switch (i) {
                case -2:
                    return Executors.newCachedThreadPool(new ThreadFactoryC1697c("cached", i2));
                case -1:
                    return Executors.newSingleThreadExecutor(new ThreadFactoryC1697c("single", i2));
                default:
                    return Executors.newFixedThreadPool(i, new ThreadFactoryC1697c("fixed(" + i + ")", i2));
            }
        } else {
            int i4 = f11026h;
            return new ThreadPoolExecutor((i4 * 2) + 1, (i4 * 2) + 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new ThreadFactoryC1697c("io", i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static Executor m26711g() {
        if (f11025g == null) {
            f11025g = new Executor() { // from class: com.blankj.utilcode.util.av.4

                /* renamed from: a */
                private final Handler f11033a = new Handler(Looper.getMainLooper());

                @Override // java.util.concurrent.Executor
                public void execute(@NonNull Runnable runnable) {
                    if (runnable != null) {
                        this.f11033a.post(runnable);
                        return;
                    }
                    throw new NullPointerException("Argument 'command' of type Runnable (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
                }
            };
        }
        return f11025g;
    }

    /* compiled from: ThreadUtils.java */
    /* renamed from: com.blankj.utilcode.util.av$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1691a<T> extends AbstractRunnableC1692b<T> {
        @Override // com.blankj.utilcode.util.ThreadUtils.AbstractRunnableC1692b
        /* renamed from: a */
        public void mo26704a() {
            Log.e("ThreadUtils", "onCancel: " + Thread.currentThread());
        }

        @Override // com.blankj.utilcode.util.ThreadUtils.AbstractRunnableC1692b
        /* renamed from: a */
        public void mo26701a(Throwable th) {
            Log.e("ThreadUtils", "onFail: ", th);
        }
    }

    /* compiled from: ThreadUtils.java */
    /* renamed from: com.blankj.utilcode.util.av$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractRunnableC1692b<T> implements Runnable {

        /* renamed from: a */
        private static final int f11034a = 0;

        /* renamed from: b */
        private static final int f11035b = 1;

        /* renamed from: c */
        private static final int f11036c = 2;

        /* renamed from: d */
        private static final int f11037d = 3;

        /* renamed from: e */
        private volatile int f11038e = 0;

        /* renamed from: f */
        private boolean f11039f;

        /* renamed from: a */
        public abstract void mo26704a();

        /* renamed from: a */
        public abstract void m26702a(@Nullable T t);

        /* renamed from: a */
        public abstract void mo26701a(Throwable th);

        @Nullable
        /* renamed from: b */
        public abstract T m26700b() throws Throwable;

        @Override // java.lang.Runnable
        public void run() {
            try {
                final T b = m26700b();
                if (this.f11038e == 0) {
                    if (this.f11039f) {
                        ThreadUtils.m26711g().execute(new Runnable() { // from class: com.blankj.utilcode.util.av.b.1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractRunnableC1692b.this.m26702a((AbstractRunnableC1692b) b);
                            }
                        });
                    } else {
                        this.f11038e = 1;
                        ThreadUtils.m26711g().execute(new Runnable() { // from class: com.blankj.utilcode.util.av.b.2
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractRunnableC1692b.this.m26702a((AbstractRunnableC1692b) b);
                                ThreadUtils.m26707h(AbstractRunnableC1692b.this);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                if (this.f11038e == 0) {
                    this.f11038e = 3;
                    ThreadUtils.m26711g().execute(new Runnable() { // from class: com.blankj.utilcode.util.av.b.3
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractRunnableC1692b.this.mo26701a(th);
                            ThreadUtils.m26707h(AbstractRunnableC1692b.this);
                        }
                    });
                }
            }
        }

        /* renamed from: c */
        public void m26699c() {
            if (this.f11038e == 0) {
                this.f11038e = 2;
                ThreadUtils.m26711g().execute(new Runnable() { // from class: com.blankj.utilcode.util.av.b.4
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractRunnableC1692b.this.mo26704a();
                        ThreadUtils.m26707h(AbstractRunnableC1692b.this);
                    }
                });
            }
        }

        /* renamed from: d */
        public boolean m26698d() {
            return this.f11038e == 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ThreadUtils.java */
    /* renamed from: com.blankj.utilcode.util.av$c */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC1697c extends AtomicLong implements ThreadFactory {

        /* renamed from: a */
        private static final AtomicInteger f11047a = new AtomicInteger(1);
        private static final long serialVersionUID = -9209200509960368598L;
        private final String namePrefix;
        private final int priority;

        ThreadFactoryC1697c(String str, int i) {
            this.namePrefix = str + "-pool-" + f11047a.getAndIncrement() + "-thread-";
            this.priority = i;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            if (runnable != null) {
                Thread thread = new Thread(runnable, this.namePrefix + getAndIncrement()) { // from class: com.blankj.utilcode.util.av.c.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            super.run();
                        } catch (Throwable th) {
                            Log.e("ThreadUtils", "Request threw uncaught throwable", th);
                        }
                    }
                };
                if (thread.isDaemon()) {
                    thread.setDaemon(false);
                }
                thread.setPriority(this.priority);
                return thread;
            }
            throw new NullPointerException("Argument 'r' of type Runnable (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }
}
