package com.blankj.utilcode.util;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import java.lang.Thread;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.blankj.utilcode.util.ba */
/* loaded from: classes.dex */
public final class ThreadUtils {

    /* renamed from: a */
    private static final Handler f12706a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    private static final Map<Integer, Map<Integer, ExecutorService>> f12707b = new HashMap();

    /* renamed from: c */
    private static final Map<AbstractRunnableC1945d, ExecutorService> f12708c = new ConcurrentHashMap();

    /* renamed from: d */
    private static final int f12709d = Runtime.getRuntime().availableProcessors();

    /* renamed from: e */
    private static final Timer f12710e = new Timer();

    /* renamed from: f */
    private static final byte f12711f = -1;

    /* renamed from: g */
    private static final byte f12712g = -2;

    /* renamed from: h */
    private static final byte f12713h = -4;

    /* renamed from: i */
    private static final byte f12714i = -8;

    /* renamed from: j */
    private static Executor f12715j;

    /* renamed from: a */
    public static boolean m30270a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: b */
    public static Handler m30246b() {
        return f12706a;
    }

    /* renamed from: a */
    public static void m30255a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f12706a.post(runnable);
        }
    }

    /* renamed from: a */
    public static void m30254a(Runnable runnable, long j) {
        f12706a.postDelayed(runnable, j);
    }

    /* renamed from: a */
    public static ExecutorService m30269a(@IntRange(from = 1) int i) {
        return m30208f(i);
    }

    /* renamed from: a */
    public static ExecutorService m30268a(@IntRange(from = 1) int i, @IntRange(from = 1, m43838to = 10) int i2) {
        return m30244b(i, i2);
    }

    /* renamed from: c */
    public static ExecutorService m30232c() {
        return m30208f(-1);
    }

    /* renamed from: b */
    public static ExecutorService m30245b(@IntRange(from = 1, m43838to = 10) int i) {
        return m30244b(-1, i);
    }

    /* renamed from: d */
    public static ExecutorService m30222d() {
        return m30208f(-2);
    }

    /* renamed from: c */
    public static ExecutorService m30231c(@IntRange(from = 1, m43838to = 10) int i) {
        return m30244b(-2, i);
    }

    /* renamed from: e */
    public static ExecutorService m30214e() {
        return m30208f(-4);
    }

    /* renamed from: d */
    public static ExecutorService m30221d(@IntRange(from = 1, m43838to = 10) int i) {
        return m30244b(-4, i);
    }

    /* renamed from: f */
    public static ExecutorService m30209f() {
        return m30208f(-8);
    }

    /* renamed from: e */
    public static ExecutorService m30213e(@IntRange(from = 1, m43838to = 10) int i) {
        return m30244b(-8, i);
    }

    /* renamed from: a */
    public static <T> void m30267a(@IntRange(from = 1) int i, AbstractRunnableC1945d<T> dVar) {
        m30235b(m30208f(i), dVar);
    }

    /* renamed from: a */
    public static <T> void m30266a(@IntRange(from = 1) int i, AbstractRunnableC1945d<T> dVar, @IntRange(from = 1, m43838to = 10) int i2) {
        m30235b(m30244b(i, i2), dVar);
    }

    /* renamed from: a */
    public static <T> void m30263a(@IntRange(from = 1) int i, AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit) {
        m30223c(m30208f(i), dVar, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m30262a(@IntRange(from = 1) int i, AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i2) {
        m30223c(m30244b(i, i2), dVar, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m30243b(@IntRange(from = 1) int i, AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit) {
        m30234b(m30208f(i), dVar, 0L, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m30242b(@IntRange(from = 1) int i, AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i2) {
        m30234b(m30244b(i, i2), dVar, 0L, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m30265a(@IntRange(from = 1) int i, AbstractRunnableC1945d<T> dVar, long j, long j2, TimeUnit timeUnit) {
        m30234b(m30208f(i), dVar, j, j2, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m30264a(@IntRange(from = 1) int i, AbstractRunnableC1945d<T> dVar, long j, long j2, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i2) {
        m30234b(m30244b(i, i2), dVar, j, j2, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m30261a(AbstractRunnableC1945d<T> dVar) {
        m30235b(m30208f(-1), dVar);
    }

    /* renamed from: a */
    public static <T> void m30260a(AbstractRunnableC1945d<T> dVar, @IntRange(from = 1, m43838to = 10) int i) {
        m30235b(m30244b(-1, i), dVar);
    }

    /* renamed from: a */
    public static <T> void m30257a(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit) {
        m30223c(m30208f(-1), dVar, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m30256a(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i) {
        m30223c(m30244b(-1, i), dVar, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m30237b(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit) {
        m30234b(m30208f(-1), dVar, 0L, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m30236b(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i) {
        m30234b(m30244b(-1, i), dVar, 0L, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m30259a(AbstractRunnableC1945d<T> dVar, long j, long j2, TimeUnit timeUnit) {
        m30234b(m30208f(-1), dVar, j, j2, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m30258a(AbstractRunnableC1945d<T> dVar, long j, long j2, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i) {
        m30234b(m30244b(-1, i), dVar, j, j2, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m30241b(AbstractRunnableC1945d<T> dVar) {
        m30235b(m30208f(-2), dVar);
    }

    /* renamed from: b */
    public static <T> void m30240b(AbstractRunnableC1945d<T> dVar, @IntRange(from = 1, m43838to = 10) int i) {
        m30235b(m30244b(-2, i), dVar);
    }

    /* renamed from: c */
    public static <T> void m30226c(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit) {
        m30223c(m30208f(-2), dVar, j, timeUnit);
    }

    /* renamed from: c */
    public static <T> void m30225c(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i) {
        m30223c(m30244b(-2, i), dVar, j, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m30216d(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit) {
        m30234b(m30208f(-2), dVar, 0L, j, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m30215d(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i) {
        m30234b(m30244b(-2, i), dVar, 0L, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m30239b(AbstractRunnableC1945d<T> dVar, long j, long j2, TimeUnit timeUnit) {
        m30234b(m30208f(-2), dVar, j, j2, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m30238b(AbstractRunnableC1945d<T> dVar, long j, long j2, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i) {
        m30234b(m30244b(-2, i), dVar, j, j2, timeUnit);
    }

    /* renamed from: c */
    public static <T> void m30230c(AbstractRunnableC1945d<T> dVar) {
        m30235b(m30208f(-4), dVar);
    }

    /* renamed from: c */
    public static <T> void m30229c(AbstractRunnableC1945d<T> dVar, @IntRange(from = 1, m43838to = 10) int i) {
        m30235b(m30244b(-4, i), dVar);
    }

    /* renamed from: e */
    public static <T> void m30211e(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit) {
        m30223c(m30208f(-4), dVar, j, timeUnit);
    }

    /* renamed from: e */
    public static <T> void m30210e(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i) {
        m30223c(m30244b(-4, i), dVar, j, timeUnit);
    }

    /* renamed from: f */
    public static <T> void m30207f(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit) {
        m30234b(m30208f(-4), dVar, 0L, j, timeUnit);
    }

    /* renamed from: f */
    public static <T> void m30206f(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i) {
        m30234b(m30244b(-4, i), dVar, 0L, j, timeUnit);
    }

    /* renamed from: c */
    public static <T> void m30228c(AbstractRunnableC1945d<T> dVar, long j, long j2, TimeUnit timeUnit) {
        m30234b(m30208f(-4), dVar, j, j2, timeUnit);
    }

    /* renamed from: c */
    public static <T> void m30227c(AbstractRunnableC1945d<T> dVar, long j, long j2, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i) {
        m30234b(m30244b(-4, i), dVar, j, j2, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m30220d(AbstractRunnableC1945d<T> dVar) {
        m30235b(m30208f(-8), dVar);
    }

    /* renamed from: d */
    public static <T> void m30219d(AbstractRunnableC1945d<T> dVar, @IntRange(from = 1, m43838to = 10) int i) {
        m30235b(m30244b(-8, i), dVar);
    }

    /* renamed from: g */
    public static <T> void m30204g(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit) {
        m30223c(m30208f(-8), dVar, j, timeUnit);
    }

    /* renamed from: g */
    public static <T> void m30203g(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i) {
        m30223c(m30244b(-8, i), dVar, j, timeUnit);
    }

    /* renamed from: h */
    public static <T> void m30201h(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit) {
        m30234b(m30208f(-8), dVar, 0L, j, timeUnit);
    }

    /* renamed from: h */
    public static <T> void m30200h(AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i) {
        m30234b(m30244b(-8, i), dVar, 0L, j, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m30218d(AbstractRunnableC1945d<T> dVar, long j, long j2, TimeUnit timeUnit) {
        m30234b(m30208f(-8), dVar, j, j2, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m30217d(AbstractRunnableC1945d<T> dVar, long j, long j2, TimeUnit timeUnit, @IntRange(from = 1, m43838to = 10) int i) {
        m30234b(m30244b(-8, i), dVar, j, j2, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m30250a(ExecutorService executorService, AbstractRunnableC1945d<T> dVar) {
        m30235b(executorService, dVar);
    }

    /* renamed from: a */
    public static <T> void m30248a(ExecutorService executorService, AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit) {
        m30223c(executorService, dVar, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m30233b(ExecutorService executorService, AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit) {
        m30234b(executorService, dVar, 0L, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m30249a(ExecutorService executorService, AbstractRunnableC1945d<T> dVar, long j, long j2, TimeUnit timeUnit) {
        m30234b(executorService, dVar, j, j2, timeUnit);
    }

    /* renamed from: e */
    public static void m30212e(AbstractRunnableC1945d dVar) {
        if (dVar != null) {
            dVar.m30182d();
        }
    }

    /* renamed from: a */
    public static void m30247a(AbstractRunnableC1945d... dVarArr) {
        if (!(dVarArr == null || dVarArr.length == 0)) {
            for (AbstractRunnableC1945d dVar : dVarArr) {
                if (dVar != null) {
                    dVar.m30182d();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m30253a(List<AbstractRunnableC1945d> list) {
        if (!(list == null || list.size() == 0)) {
            for (AbstractRunnableC1945d dVar : list) {
                if (dVar != null) {
                    dVar.m30182d();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m30251a(ExecutorService executorService) {
        if (executorService instanceof C1952e) {
            for (Map.Entry<AbstractRunnableC1945d, ExecutorService> entry : f12708c.entrySet()) {
                if (entry.getValue() == executorService) {
                    m30212e(entry.getKey());
                }
            }
            return;
        }
        Log.e("ThreadUtils", "The executorService is not ThreadUtils's pool.");
    }

    /* renamed from: a */
    public static void m30252a(Executor executor) {
        f12715j = executor;
    }

    /* renamed from: b */
    private static <T> void m30235b(ExecutorService executorService, AbstractRunnableC1945d<T> dVar) {
        m30224c(executorService, dVar, 0L, 0L, (TimeUnit) null);
    }

    /* renamed from: c */
    private static <T> void m30223c(ExecutorService executorService, AbstractRunnableC1945d<T> dVar, long j, TimeUnit timeUnit) {
        m30224c(executorService, dVar, j, 0L, timeUnit);
    }

    /* renamed from: b */
    private static <T> void m30234b(ExecutorService executorService, AbstractRunnableC1945d<T> dVar, long j, long j2, TimeUnit timeUnit) {
        m30224c(executorService, dVar, j, j2, timeUnit);
    }

    /* renamed from: c */
    private static <T> void m30224c(final ExecutorService executorService, final AbstractRunnableC1945d<T> dVar, long j, long j2, TimeUnit timeUnit) {
        synchronized (f12708c) {
            if (f12708c.get(dVar) != null) {
                Log.e("ThreadUtils", "Task can only be executed once.");
                return;
            }
            f12708c.put(dVar, executorService);
            if (j2 != 0) {
                dVar.m30184b(true);
                f12710e.scheduleAtFixedRate(new TimerTask() { // from class: com.blankj.utilcode.util.ba.2
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        executorService.execute(dVar);
                    }
                }, timeUnit.toMillis(j), timeUnit.toMillis(j2));
            } else if (j == 0) {
                executorService.execute(dVar);
            } else {
                f12710e.schedule(new TimerTask() { // from class: com.blankj.utilcode.util.ba.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        executorService.execute(dVar);
                    }
                }, timeUnit.toMillis(j));
            }
        }
    }

    /* renamed from: f */
    private static ExecutorService m30208f(int i) {
        return m30244b(i, 5);
    }

    /* renamed from: b */
    private static ExecutorService m30244b(int i, int i2) {
        ExecutorService executorService;
        synchronized (f12707b) {
            Map<Integer, ExecutorService> map = f12707b.get(Integer.valueOf(i));
            if (map == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                executorService = C1952e.m30174b(i, i2);
                concurrentHashMap.put(Integer.valueOf(i2), executorService);
                f12707b.put(Integer.valueOf(i), concurrentHashMap);
            } else {
                executorService = map.get(Integer.valueOf(i2));
                if (executorService == null) {
                    executorService = C1952e.m30174b(i, i2);
                    map.put(Integer.valueOf(i2), executorService);
                }
            }
        }
        return executorService;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadUtils.java */
    /* renamed from: com.blankj.utilcode.util.ba$e */
    /* loaded from: classes.dex */
    public static final class C1952e extends ThreadPoolExecutor {

        /* renamed from: a */
        private final AtomicInteger f12745a = new AtomicInteger();

        /* renamed from: b */
        private C1942a f12746b;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static ExecutorService m30174b(int i, int i2) {
            if (i == -8) {
                return new C1952e(ThreadUtils.f12709d + 1, (ThreadUtils.f12709d * 2) + 1, 30L, TimeUnit.SECONDS, new C1942a(true), new ThreadFactoryC1953f("cpu", i2));
            }
            if (i == -4) {
                return new C1952e((ThreadUtils.f12709d * 2) + 1, (ThreadUtils.f12709d * 2) + 1, 30L, TimeUnit.SECONDS, new C1942a(), new ThreadFactoryC1953f("io", i2));
            }
            switch (i) {
                case -2:
                    return new C1952e(0, 128, 60L, TimeUnit.SECONDS, new C1942a(true), new ThreadFactoryC1953f("cached", i2));
                case -1:
                    return new C1952e(1, 1, 0L, TimeUnit.MILLISECONDS, new C1942a(), new ThreadFactoryC1953f("single", i2));
                default:
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    C1942a aVar = new C1942a();
                    return new C1952e(i, i, 0L, timeUnit, aVar, new ThreadFactoryC1953f("fixed(" + i + ")", i2));
            }
        }

        C1952e(int i, int i2, long j, TimeUnit timeUnit, C1942a aVar, ThreadFactory threadFactory) {
            super(i, i2, j, timeUnit, aVar, threadFactory);
            aVar.mPool = this;
            this.f12746b = aVar;
        }

        /* renamed from: a */
        private int m30176a() {
            return this.f12745a.get();
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void afterExecute(Runnable runnable, Throwable th) {
            this.f12745a.decrementAndGet();
            super.afterExecute(runnable, th);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("Argument 'command' of type Runnable (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            } else if (!isShutdown()) {
                this.f12745a.incrementAndGet();
                try {
                    super.execute(runnable);
                } catch (RejectedExecutionException unused) {
                    Log.e("ThreadUtils", "This will not happen!");
                    this.f12746b.offer(runnable);
                } catch (Throwable unused2) {
                    this.f12745a.decrementAndGet();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ThreadUtils.java */
    /* renamed from: com.blankj.utilcode.util.ba$a */
    /* loaded from: classes.dex */
    public static final class C1942a extends LinkedBlockingQueue<Runnable> {
        private int mCapacity;
        private volatile C1952e mPool;

        C1942a() {
            this.mCapacity = Integer.MAX_VALUE;
        }

        C1942a(boolean z) {
            this.mCapacity = Integer.MAX_VALUE;
            if (z) {
                this.mCapacity = 0;
            }
        }

        C1942a(int i) {
            this.mCapacity = Integer.MAX_VALUE;
            this.mCapacity = i;
        }

        /* renamed from: a */
        public boolean offer(@NonNull Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("Argument 'runnable' of type Runnable (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            } else if (this.mCapacity > size() || this.mPool == null || this.mPool.getPoolSize() >= this.mPool.getMaximumPoolSize()) {
                return super.offer(runnable);
            } else {
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadUtils.java */
    /* renamed from: com.blankj.utilcode.util.ba$f */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC1953f extends AtomicLong implements ThreadFactory {

        /* renamed from: a */
        private static final AtomicInteger f12747a = new AtomicInteger(1);
        private static final long serialVersionUID = -9209200509960368598L;
        private final boolean isDaemon;
        private final String namePrefix;
        private final int priority;

        ThreadFactoryC1953f(String str, int i) {
            this(str, i, false);
        }

        ThreadFactoryC1953f(String str, int i, boolean z) {
            this.namePrefix = str + "-pool-" + f12747a.getAndIncrement() + "-thread-";
            this.priority = i;
            this.isDaemon = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            if (runnable != null) {
                Thread thread = new Thread(runnable, this.namePrefix + getAndIncrement()) { // from class: com.blankj.utilcode.util.ba.f.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            super.run();
                        } catch (Throwable th) {
                            Log.e("ThreadUtils", "Request threw uncaught throwable", th);
                        }
                    }
                };
                thread.setDaemon(this.isDaemon);
                thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.blankj.utilcode.util.ba.f.2
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public void uncaughtException(Thread thread2, Throwable th) {
                        System.out.println(th);
                    }
                });
                thread.setPriority(this.priority);
                return thread;
            }
            throw new NullPointerException("Argument 'r' of type Runnable (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* compiled from: ThreadUtils.java */
    /* renamed from: com.blankj.utilcode.util.ba$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1943b<T> extends AbstractRunnableC1945d<T> {
        @Override // com.blankj.utilcode.util.ThreadUtils.AbstractRunnableC1945d
        /* renamed from: c */
        public void mo30183c() {
            Log.e("ThreadUtils", "onCancel: " + Thread.currentThread());
        }

        @Override // com.blankj.utilcode.util.ThreadUtils.AbstractRunnableC1945d
        /* renamed from: a */
        public void mo30189a(Throwable th) {
            Log.e("ThreadUtils", "onFail: ", th);
        }
    }

    /* compiled from: ThreadUtils.java */
    /* renamed from: com.blankj.utilcode.util.ba$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractRunnableC1945d<T> implements Runnable {

        /* renamed from: a */
        private static final int f12723a = 0;

        /* renamed from: b */
        private static final int f12724b = 1;

        /* renamed from: c */
        private static final int f12725c = 2;

        /* renamed from: d */
        private static final int f12726d = 3;

        /* renamed from: e */
        private static final int f12727e = 4;

        /* renamed from: f */
        private static final int f12728f = 5;

        /* renamed from: g */
        private static final int f12729g = 6;

        /* renamed from: h */
        private final AtomicInteger f12730h = new AtomicInteger(0);

        /* renamed from: i */
        private volatile boolean f12731i;

        /* renamed from: j */
        private volatile Thread f12732j;

        /* renamed from: k */
        private Timer f12733k;

        /* renamed from: l */
        private long f12734l;

        /* renamed from: m */
        private AbstractC1951a f12735m;

        /* renamed from: n */
        private Executor f12736n;

        /* compiled from: ThreadUtils.java */
        /* renamed from: com.blankj.utilcode.util.ba$d$a */
        /* loaded from: classes.dex */
        public interface AbstractC1951a {
            /* renamed from: a */
            void m30177a();
        }

        /* renamed from: a */
        public abstract void mo29978a(T t);

        /* renamed from: a */
        public abstract void mo30189a(Throwable th);

        /* renamed from: b */
        public abstract T mo30186b() throws Throwable;

        /* renamed from: c */
        public abstract void mo30183c();

        @Override // java.lang.Runnable
        public void run() {
            if (this.f12731i) {
                if (this.f12732j == null) {
                    if (this.f12730h.compareAndSet(0, 1)) {
                        this.f12732j = Thread.currentThread();
                        if (this.f12735m != null) {
                            Log.w("ThreadUtils", "Scheduled task doesn't support timeout.");
                        }
                    } else {
                        return;
                    }
                } else if (this.f12730h.get() != 1) {
                    return;
                }
            } else if (this.f12730h.compareAndSet(0, 1)) {
                this.f12732j = Thread.currentThread();
                if (this.f12735m != null) {
                    this.f12733k = new Timer();
                    this.f12733k.schedule(new TimerTask() { // from class: com.blankj.utilcode.util.ba.d.1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            if (!AbstractRunnableC1945d.this.m30180f() && AbstractRunnableC1945d.this.f12735m != null) {
                                AbstractRunnableC1945d.this.m30193a();
                                AbstractRunnableC1945d.this.f12735m.m30177a();
                            }
                        }
                    }, this.f12734l);
                }
            } else {
                return;
            }
            try {
                final T b = mo30186b();
                if (this.f12731i) {
                    if (this.f12730h.get() == 1) {
                        m30178h().execute(new Runnable() { // from class: com.blankj.utilcode.util.ba.d.2
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractRunnableC1945d.this.mo29978a((AbstractRunnableC1945d) b);
                            }
                        });
                    }
                } else if (this.f12730h.compareAndSet(1, 3)) {
                    m30178h().execute(new Runnable() { // from class: com.blankj.utilcode.util.ba.d.3
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractRunnableC1945d.this.mo29978a((AbstractRunnableC1945d) b);
                            AbstractRunnableC1945d.this.m30179g();
                        }
                    });
                }
            } catch (InterruptedException unused) {
                this.f12730h.compareAndSet(4, 5);
            } catch (Throwable th) {
                if (this.f12730h.compareAndSet(1, 2)) {
                    m30178h().execute(new Runnable() { // from class: com.blankj.utilcode.util.ba.d.4
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractRunnableC1945d.this.mo30189a(th);
                            AbstractRunnableC1945d.this.m30179g();
                        }
                    });
                }
            }
        }

        /* renamed from: d */
        public void m30182d() {
            m30187a(true);
        }

        /* renamed from: a */
        public void m30187a(boolean z) {
            synchronized (this.f12730h) {
                if (this.f12730h.get() <= 1) {
                    this.f12730h.set(4);
                    if (z && this.f12732j != null) {
                        this.f12732j.interrupt();
                    }
                    m30178h().execute(new Runnable() { // from class: com.blankj.utilcode.util.ba.d.5
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractRunnableC1945d.this.mo30183c();
                            AbstractRunnableC1945d.this.m30179g();
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m30193a() {
            synchronized (this.f12730h) {
                if (this.f12730h.get() <= 1) {
                    this.f12730h.set(6);
                    if (this.f12732j != null) {
                        this.f12732j.interrupt();
                    }
                    m30179g();
                }
            }
        }

        /* renamed from: e */
        public boolean m30181e() {
            return this.f12730h.get() >= 4;
        }

        /* renamed from: f */
        public boolean m30180f() {
            return this.f12730h.get() > 1;
        }

        /* renamed from: a */
        public AbstractRunnableC1945d<T> m30188a(Executor executor) {
            this.f12736n = executor;
            return this;
        }

        /* renamed from: a */
        public AbstractRunnableC1945d<T> m30192a(long j, AbstractC1951a aVar) {
            this.f12734l = j;
            this.f12735m = aVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m30184b(boolean z) {
            this.f12731i = z;
        }

        /* renamed from: h */
        private Executor m30178h() {
            Executor executor = this.f12736n;
            return executor == null ? ThreadUtils.m30198j() : executor;
        }

        @CallSuper
        /* renamed from: g */
        protected void m30179g() {
            ThreadUtils.f12708c.remove(this);
            Timer timer = this.f12733k;
            if (timer != null) {
                timer.cancel();
                this.f12733k = null;
                this.f12735m = null;
            }
        }
    }

    /* compiled from: ThreadUtils.java */
    /* renamed from: com.blankj.utilcode.util.ba$c */
    /* loaded from: classes.dex */
    public static class C1944c<T> {

        /* renamed from: a */
        private CountDownLatch f12720a = new CountDownLatch(1);

        /* renamed from: b */
        private AtomicBoolean f12721b = new AtomicBoolean();

        /* renamed from: c */
        private T f12722c;

        /* renamed from: a */
        public void m30194a(T t) {
            if (this.f12721b.compareAndSet(false, true)) {
                this.f12722c = t;
                this.f12720a.countDown();
            }
        }

        /* renamed from: a */
        public T m30195a() {
            if (!this.f12721b.get()) {
                try {
                    this.f12720a.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            return this.f12722c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static Executor m30198j() {
        if (f12715j == null) {
            f12715j = new Executor() { // from class: com.blankj.utilcode.util.ba.3
                @Override // java.util.concurrent.Executor
                public void execute(@NonNull Runnable runnable) {
                    if (runnable != null) {
                        ThreadUtils.m30255a(runnable);
                        return;
                    }
                    throw new NullPointerException("Argument 'command' of type Runnable (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
                }
            };
        }
        return f12715j;
    }
}
