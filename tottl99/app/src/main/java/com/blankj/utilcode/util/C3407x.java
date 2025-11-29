package com.blankj.utilcode.util;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.umeng.analytics.pro.C6448am;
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
public final class C3407x {

    /* renamed from: a */
    private static final Handler f13814a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    private static final Map<Integer, Map<Integer, ExecutorService>> f13815b = new HashMap();

    /* renamed from: c */
    private static final Map<?, ExecutorService> f13816c = new ConcurrentHashMap();

    /* renamed from: d */
    private static final int f13817d = Runtime.getRuntime().availableProcessors();

    /* renamed from: e */
    private static final Timer f13818e = new Timer();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.x$a */
    /* loaded from: classes.dex */
    public static final class C3408a extends LinkedBlockingQueue<Runnable> {

        /* renamed from: a */
        private volatile C3409b f13819a;

        /* renamed from: b */
        private int f13820b;

        C3408a() {
            this.f13820b = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        }

        C3408a(boolean z) {
            this.f13820b = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            if (z) {
                this.f13820b = 0;
            }
        }

        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        /* renamed from: c */
        public boolean offer(Runnable runnable) {
            Objects.requireNonNull(runnable, "Argument 'runnable' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            if (this.f13820b > size() || this.f13819a == null || this.f13819a.getPoolSize() >= this.f13819a.getMaximumPoolSize()) {
                return super.offer(runnable);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.x$b */
    /* loaded from: classes.dex */
    public static final class C3409b extends ThreadPoolExecutor {

        /* renamed from: a */
        private final AtomicInteger f13821a = new AtomicInteger();

        /* renamed from: b */
        private C3408a f13822b;

        C3409b(int i, int i2, long j, TimeUnit timeUnit, C3408a c3408a, ThreadFactory threadFactory) {
            super(i, i2, j, timeUnit, c3408a, threadFactory);
            c3408a.f13819a = this;
            this.f13822b = c3408a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static ExecutorService m15622b(int i, int i2) {
            if (i != -8) {
                if (i == -4) {
                    return new C3409b((C3407x.f13817d * 2) + 1, (C3407x.f13817d * 2) + 1, 30L, TimeUnit.SECONDS, new C3408a(), new ThreadFactoryC3410c("io", i2));
                }
                if (i == -2) {
                    return new C3409b(0, 128, 60L, TimeUnit.SECONDS, new C3408a(true), new ThreadFactoryC3410c("cached", i2));
                }
                if (i == -1) {
                    return new C3409b(1, 1, 0L, TimeUnit.MILLISECONDS, new C3408a(), new ThreadFactoryC3410c("single", i2));
                }
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                C3408a c3408a = new C3408a();
                return new C3409b(i, i, 0L, timeUnit, c3408a, new ThreadFactoryC3410c("fixed(" + i + ")", i2));
            }
            return new C3409b(C3407x.f13817d + 1, (C3407x.f13817d * 2) + 1, 30L, TimeUnit.SECONDS, new C3408a(true), new ThreadFactoryC3410c(C6448am.f24060w, i2));
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void afterExecute(Runnable runnable, Throwable th) {
            this.f13821a.decrementAndGet();
            super.afterExecute(runnable, th);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            Objects.requireNonNull(runnable, "Argument 'command' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            if (isShutdown()) {
                return;
            }
            this.f13821a.incrementAndGet();
            try {
                super.execute(runnable);
            } catch (RejectedExecutionException unused) {
                Log.e("ThreadUtils", "This will not happen!");
                this.f13822b.offer(runnable);
            } catch (Throwable unused2) {
                this.f13821a.decrementAndGet();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.x$c */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC3410c extends AtomicLong implements ThreadFactory {

        /* renamed from: a */
        private static final AtomicInteger f13823a = new AtomicInteger(1);

        /* renamed from: b */
        private final String f13824b;

        /* renamed from: c */
        private final int f13825c;

        /* renamed from: d */
        private final boolean f13826d;

        /* renamed from: com.blankj.utilcode.util.x$c$a */
        /* loaded from: classes.dex */
        class C3411a extends Thread {
            C3411a(Runnable runnable, String str) {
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
        class C3412b implements Thread.UncaughtExceptionHandler {
            C3412b() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                System.out.println(th);
            }
        }

        ThreadFactoryC3410c(String str, int i) {
            this(str, i, false);
        }

        ThreadFactoryC3410c(String str, int i, boolean z) {
            this.f13824b = str + "-pool-" + f13823a.getAndIncrement() + "-thread-";
            this.f13825c = i;
            this.f13826d = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Objects.requireNonNull(runnable, "Argument 'r' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            C3411a c3411a = new C3411a(runnable, this.f13824b + getAndIncrement());
            c3411a.setDaemon(this.f13826d);
            c3411a.setUncaughtExceptionHandler(new C3412b());
            c3411a.setPriority(this.f13825c);
            return c3411a;
        }
    }

    /* renamed from: b */
    public static ExecutorService m15614b() {
        return m15615c(-2);
    }

    /* renamed from: c */
    private static ExecutorService m15615c(int i) {
        return m15616d(i, 5);
    }

    /* renamed from: d */
    private static ExecutorService m15616d(int i, int i2) {
        ExecutorService executorService;
        Map<Integer, Map<Integer, ExecutorService>> map = f13815b;
        synchronized (map) {
            Map<Integer, ExecutorService> map2 = map.get(Integer.valueOf(i));
            if (map2 == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                executorService = C3409b.m15622b(i, i2);
                concurrentHashMap.put(Integer.valueOf(i2), executorService);
                map.put(Integer.valueOf(i), concurrentHashMap);
            } else {
                executorService = map2.get(Integer.valueOf(i2));
                if (executorService == null) {
                    executorService = C3409b.m15622b(i, i2);
                    map2.put(Integer.valueOf(i2), executorService);
                }
            }
        }
        return executorService;
    }

    /* renamed from: e */
    public static void m15617e(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f13814a.post(runnable);
        }
    }

    /* renamed from: f */
    public static void m15618f(Runnable runnable, long j) {
        f13814a.postDelayed(runnable, j);
    }
}
