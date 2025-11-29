package com.blankj.utilcode.util;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.umeng.analytics.pro.C6475am;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.blankj.utilcode.util.x */
/* loaded from: classes.dex */
public final class C3425x {

    /* renamed from: a */
    private static final Handler f13820a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    private static final Map<Integer, Map<Integer, ExecutorService>> f13821b = new HashMap();

    /* renamed from: c */
    private static final Map<?, ExecutorService> f13822c = new ConcurrentHashMap();

    /* renamed from: d */
    private static final int f13823d = Runtime.getRuntime().availableProcessors();

    /* renamed from: e */
    private static final Timer f13824e = new Timer();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.x$a */
    /* loaded from: classes.dex */
    public static final class C3426a extends LinkedBlockingQueue<Runnable> {

        /* renamed from: a */
        private volatile C3427b f13825a;

        /* renamed from: b */
        private int f13826b;

        C3426a() {
            this.f13826b = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        }

        C3426a(boolean z) {
            this.f13826b = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            if (z) {
                this.f13826b = 0;
            }
        }

        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        /* renamed from: c */
        public boolean offer(Runnable runnable) {
            Objects.requireNonNull(runnable, "Argument 'runnable' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            if (this.f13826b > size() || this.f13825a == null || this.f13825a.getPoolSize() >= this.f13825a.getMaximumPoolSize()) {
                return super.offer(runnable);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.x$b */
    /* loaded from: classes.dex */
    public static final class C3427b extends ThreadPoolExecutor {

        /* renamed from: a */
        private final AtomicInteger f13827a = new AtomicInteger();

        /* renamed from: b */
        private C3426a f13828b;

        C3427b(int i, int i2, long j, TimeUnit timeUnit, C3426a c3426a, ThreadFactory threadFactory) {
            super(i, i2, j, timeUnit, c3426a, threadFactory);
            c3426a.f13825a = this;
            this.f13828b = c3426a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static ExecutorService m14204b(int i, int i2) {
            if (i != -8) {
                if (i == -4) {
                    return new C3427b((C3425x.f13823d * 2) + 1, (C3425x.f13823d * 2) + 1, 30L, TimeUnit.SECONDS, new C3426a(), new ThreadFactoryC3428c("io", i2));
                }
                if (i == -2) {
                    return new C3427b(0, 128, 60L, TimeUnit.SECONDS, new C3426a(true), new ThreadFactoryC3428c("cached", i2));
                }
                if (i == -1) {
                    return new C3427b(1, 1, 0L, TimeUnit.MILLISECONDS, new C3426a(), new ThreadFactoryC3428c("single", i2));
                }
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                C3426a c3426a = new C3426a();
                return new C3427b(i, i, 0L, timeUnit, c3426a, new ThreadFactoryC3428c("fixed(" + i + ")", i2));
            }
            return new C3427b(C3425x.f13823d + 1, (C3425x.f13823d * 2) + 1, 30L, TimeUnit.SECONDS, new C3426a(true), new ThreadFactoryC3428c(C6475am.f26221w, i2));
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void afterExecute(Runnable runnable, Throwable th) {
            this.f13827a.decrementAndGet();
            super.afterExecute(runnable, th);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            Objects.requireNonNull(runnable, "Argument 'command' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            if (isShutdown()) {
                return;
            }
            this.f13827a.incrementAndGet();
            try {
                super.execute(runnable);
            } catch (RejectedExecutionException unused) {
                Log.e("ThreadUtils", "This will not happen!");
                this.f13828b.offer(runnable);
            } catch (Throwable unused2) {
                this.f13827a.decrementAndGet();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.x$c */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC3428c extends AtomicLong implements ThreadFactory {

        /* renamed from: a */
        private static final AtomicInteger f13829a = new AtomicInteger(1);

        /* renamed from: b */
        private final String f13830b;

        /* renamed from: c */
        private final int f13831c;

        /* renamed from: d */
        private final boolean f13832d;

        /* renamed from: com.blankj.utilcode.util.x$c$a */
        /* loaded from: classes.dex */
        class C3429a extends Thread {
            C3429a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    super.run();
                } catch (Throwable th) {
                    Log.e("ThreadUtils", "Request threw uncaught throwable", th);
                }
            }
        }

        /* renamed from: com.blankj.utilcode.util.x$c$b */
        /* loaded from: classes.dex */
        class C3430b implements Thread.UncaughtExceptionHandler {
            C3430b() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                System.out.println(th);
            }
        }

        ThreadFactoryC3428c(String str, int i) {
            this(str, i, false);
        }

        ThreadFactoryC3428c(String str, int i, boolean z) {
            this.f13830b = str + "-pool-" + f13829a.getAndIncrement() + "-thread-";
            this.f13831c = i;
            this.f13832d = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Objects.requireNonNull(runnable, "Argument 'r' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            C3429a c3429a = new C3429a(runnable, this.f13830b + getAndIncrement());
            c3429a.setDaemon(this.f13832d);
            c3429a.setUncaughtExceptionHandler(new C3430b());
            c3429a.setPriority(this.f13831c);
            return c3429a;
        }
    }

    /* renamed from: b */
    public static ExecutorService m14212b() {
        return m14211c(-2);
    }

    /* renamed from: c */
    private static ExecutorService m14211c(int i) {
        return m14210d(i, 5);
    }

    /* renamed from: d */
    private static ExecutorService m14210d(int i, int i2) {
        ExecutorService executorService;
        Map<Integer, Map<Integer, ExecutorService>> map = f13821b;
        synchronized (map) {
            Map<Integer, ExecutorService> map2 = map.get(Integer.valueOf(i));
            if (map2 == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                executorService = C3427b.m14204b(i, i2);
                concurrentHashMap.put(Integer.valueOf(i2), executorService);
                map.put(Integer.valueOf(i), concurrentHashMap);
            } else {
                executorService = map2.get(Integer.valueOf(i2));
                if (executorService == null) {
                    executorService = C3427b.m14204b(i, i2);
                    map2.put(Integer.valueOf(i2), executorService);
                }
            }
        }
        return executorService;
    }

    /* renamed from: e */
    public static void m14209e(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f13820a.post(runnable);
        }
    }

    /* renamed from: f */
    public static void m14208f(Runnable runnable, long j) {
        f13820a.postDelayed(runnable, j);
    }
}
