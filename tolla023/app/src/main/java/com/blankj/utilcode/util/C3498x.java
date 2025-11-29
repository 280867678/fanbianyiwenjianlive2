package com.blankj.utilcode.util;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.umeng.analytics.pro.C6817am;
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
public final class C3498x {

    /* renamed from: a */
    private static final Handler f13993a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    private static final Map<Integer, Map<Integer, ExecutorService>> f13994b = new HashMap();

    /* renamed from: c */
    private static final Map<?, ExecutorService> f13995c = new ConcurrentHashMap();

    /* renamed from: d */
    private static final int f13996d = Runtime.getRuntime().availableProcessors();

    /* renamed from: e */
    private static final Timer f13997e = new Timer();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.x$a */
    /* loaded from: classes.dex */
    public static final class C3499a extends LinkedBlockingQueue<Runnable> {

        /* renamed from: a */
        private volatile C3500b f13998a;

        /* renamed from: b */
        private int f13999b;

        C3499a() {
            this.f13999b = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        }

        C3499a(boolean z) {
            this.f13999b = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            if (z) {
                this.f13999b = 0;
            }
        }

        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        /* renamed from: c */
        public boolean offer(Runnable runnable) {
            Objects.requireNonNull(runnable, "Argument 'runnable' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            if (this.f13999b > size() || this.f13998a == null || this.f13998a.getPoolSize() >= this.f13998a.getMaximumPoolSize()) {
                return super.offer(runnable);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.x$b */
    /* loaded from: classes.dex */
    public static final class C3500b extends ThreadPoolExecutor {

        /* renamed from: a */
        private final AtomicInteger f14000a = new AtomicInteger();

        /* renamed from: b */
        private C3499a f14001b;

        C3500b(int i, int i2, long j, TimeUnit timeUnit, C3499a c3499a, ThreadFactory threadFactory) {
            super(i, i2, j, timeUnit, c3499a, threadFactory);
            c3499a.f13998a = this;
            this.f14001b = c3499a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static ExecutorService m15115b(int i, int i2) {
            if (i != -8) {
                if (i == -4) {
                    return new C3500b((C3498x.f13996d * 2) + 1, (C3498x.f13996d * 2) + 1, 30L, TimeUnit.SECONDS, new C3499a(), new ThreadFactoryC3501c("io", i2));
                }
                if (i == -2) {
                    return new C3500b(0, 128, 60L, TimeUnit.SECONDS, new C3499a(true), new ThreadFactoryC3501c("cached", i2));
                }
                if (i == -1) {
                    return new C3500b(1, 1, 0L, TimeUnit.MILLISECONDS, new C3499a(), new ThreadFactoryC3501c("single", i2));
                }
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                C3499a c3499a = new C3499a();
                return new C3500b(i, i, 0L, timeUnit, c3499a, new ThreadFactoryC3501c("fixed(" + i + ")", i2));
            }
            return new C3500b(C3498x.f13996d + 1, (C3498x.f13996d * 2) + 1, 30L, TimeUnit.SECONDS, new C3499a(true), new ThreadFactoryC3501c(C6817am.f26979w, i2));
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void afterExecute(Runnable runnable, Throwable th) {
            this.f14000a.decrementAndGet();
            super.afterExecute(runnable, th);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            Objects.requireNonNull(runnable, "Argument 'command' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            if (isShutdown()) {
                return;
            }
            this.f14000a.incrementAndGet();
            try {
                super.execute(runnable);
            } catch (RejectedExecutionException unused) {
                Log.e("ThreadUtils", "This will not happen!");
                this.f14001b.offer(runnable);
            } catch (Throwable unused2) {
                this.f14000a.decrementAndGet();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.x$c */
    /* loaded from: classes.dex */
    public static final class ThreadFactoryC3501c extends AtomicLong implements ThreadFactory {

        /* renamed from: a */
        private static final AtomicInteger f14002a = new AtomicInteger(1);

        /* renamed from: b */
        private final String f14003b;

        /* renamed from: c */
        private final int f14004c;

        /* renamed from: d */
        private final boolean f14005d;

        /* renamed from: com.blankj.utilcode.util.x$c$a */
        /* loaded from: classes.dex */
        class C3502a extends Thread {
            C3502a(Runnable runnable, String str) {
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
        class C3503b implements Thread.UncaughtExceptionHandler {
            C3503b() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                System.out.println(th);
            }
        }

        ThreadFactoryC3501c(String str, int i) {
            this(str, i, false);
        }

        ThreadFactoryC3501c(String str, int i, boolean z) {
            this.f14003b = str + "-pool-" + f14002a.getAndIncrement() + "-thread-";
            this.f14004c = i;
            this.f14005d = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Objects.requireNonNull(runnable, "Argument 'r' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            C3502a c3502a = new C3502a(runnable, this.f14003b + getAndIncrement());
            c3502a.setDaemon(this.f14005d);
            c3502a.setUncaughtExceptionHandler(new C3503b());
            c3502a.setPriority(this.f14004c);
            return c3502a;
        }
    }

    /* renamed from: b */
    public static ExecutorService m15123b() {
        return m15122c(-2);
    }

    /* renamed from: c */
    private static ExecutorService m15122c(int i) {
        return m15121d(i, 5);
    }

    /* renamed from: d */
    private static ExecutorService m15121d(int i, int i2) {
        ExecutorService executorService;
        Map<Integer, Map<Integer, ExecutorService>> map = f13994b;
        synchronized (map) {
            Map<Integer, ExecutorService> map2 = map.get(Integer.valueOf(i));
            if (map2 == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                executorService = C3500b.m15115b(i, i2);
                concurrentHashMap.put(Integer.valueOf(i2), executorService);
                map.put(Integer.valueOf(i), concurrentHashMap);
            } else {
                executorService = map2.get(Integer.valueOf(i2));
                if (executorService == null) {
                    executorService = C3500b.m15115b(i, i2);
                    map2.put(Integer.valueOf(i2), executorService);
                }
            }
        }
        return executorService;
    }

    /* renamed from: e */
    public static void m15120e(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f13993a.post(runnable);
        }
    }

    /* renamed from: f */
    public static void m15119f(Runnable runnable, long j) {
        f13993a.postDelayed(runnable, j);
    }
}
