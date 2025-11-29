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

/* compiled from: ThreadUtils.java */
/* loaded from: classes.dex */
public final class b1 {

    /* renamed from: a  reason: collision with root package name */
    private static final Handler f3535a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Integer, Map<Integer, ExecutorService>> f3536b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private static final Map<g, ExecutorService> f3537c = new ConcurrentHashMap();

    /* renamed from: d  reason: collision with root package name */
    private static final int f3538d = Runtime.getRuntime().availableProcessors();
    private static final Timer e = new Timer();
    private static final byte f = -1;
    private static final byte g = -2;
    private static final byte h = -4;
    private static final byte i = -8;
    private static Executor j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadUtils.java */
    /* loaded from: classes.dex */
    public static class a extends TimerTask {
        final /* synthetic */ ExecutorService o0;
        final /* synthetic */ g p0;

        a(ExecutorService executorService, g gVar) {
            this.o0 = executorService;
            this.p0 = gVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.o0.execute(this.p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadUtils.java */
    /* loaded from: classes.dex */
    public static class b extends TimerTask {
        final /* synthetic */ ExecutorService o0;
        final /* synthetic */ g p0;

        b(ExecutorService executorService, g gVar) {
            this.o0 = executorService;
            this.p0 = gVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.o0.execute(this.p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadUtils.java */
    /* loaded from: classes.dex */
    public static class c implements Executor {
        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            if (runnable != null) {
                b1.a(runnable);
                return;
            }
            throw new NullPointerException("Argument 'command' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ThreadUtils.java */
    /* loaded from: classes.dex */
    public static final class d extends LinkedBlockingQueue<Runnable> {
        private int mCapacity;
        private volatile h mPool;

        d() {
            this.mCapacity = Integer.MAX_VALUE;
        }

        /* renamed from: a */
        public boolean offer(@NonNull Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("Argument 'runnable' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            } else if (this.mCapacity > size() || this.mPool == null || this.mPool.getPoolSize() >= this.mPool.getMaximumPoolSize()) {
                return super.offer(runnable);
            } else {
                return false;
            }
        }

        d(boolean z) {
            this.mCapacity = Integer.MAX_VALUE;
            if (z) {
                this.mCapacity = 0;
            }
        }

        d(int i) {
            this.mCapacity = Integer.MAX_VALUE;
            this.mCapacity = i;
        }
    }

    /* compiled from: ThreadUtils.java */
    /* loaded from: classes.dex */
    public static abstract class e<T> extends g<T> {
        @Override // com.blankj.utilcode.util.b1.g
        public void a(Throwable th) {
            Log.e("ThreadUtils", "onFail: ", th);
        }

        @Override // com.blankj.utilcode.util.b1.g
        public void e() {
            Log.e("ThreadUtils", "onCancel: " + Thread.currentThread());
        }
    }

    /* compiled from: ThreadUtils.java */
    /* loaded from: classes.dex */
    public static abstract class g<T> implements Runnable {
        private static final int A0 = 5;
        private static final int B0 = 6;
        private static final int v0 = 0;
        private static final int w0 = 1;
        private static final int x0 = 2;
        private static final int y0 = 3;
        private static final int z0 = 4;
        private final AtomicInteger o0 = new AtomicInteger(0);
        private volatile boolean p0;
        private volatile Thread q0;
        private Timer r0;
        private long s0;
        private f t0;
        private Executor u0;

        /* compiled from: ThreadUtils.java */
        /* loaded from: classes.dex */
        class a extends TimerTask {
            a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (!g.this.d() && g.this.t0 != null) {
                    g.this.h();
                    g.this.t0.a();
                    g.this.f();
                }
            }
        }

        /* compiled from: ThreadUtils.java */
        /* loaded from: classes.dex */
        class b implements Runnable {
            final /* synthetic */ Object o0;

            b(Object obj) {
                this.o0 = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                g.this.a((g) this.o0);
            }
        }

        /* compiled from: ThreadUtils.java */
        /* loaded from: classes.dex */
        class c implements Runnable {
            final /* synthetic */ Object o0;

            c(Object obj) {
                this.o0 = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                g.this.a((g) this.o0);
                g.this.f();
            }
        }

        /* compiled from: ThreadUtils.java */
        /* loaded from: classes.dex */
        class d implements Runnable {
            final /* synthetic */ Throwable o0;

            d(Throwable th) {
                this.o0 = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.a(this.o0);
                g.this.f();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ThreadUtils.java */
        /* loaded from: classes.dex */
        public class e implements Runnable {
            e() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.e();
                g.this.f();
            }
        }

        /* compiled from: ThreadUtils.java */
        /* loaded from: classes.dex */
        public interface f {
            void a();
        }

        private Executor g() {
            Executor executor = this.u0;
            return executor == null ? b1.f() : executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h() {
            synchronized (this.o0) {
                if (this.o0.get() <= 1) {
                    this.o0.set(6);
                    if (this.q0 != null) {
                        this.q0.interrupt();
                    }
                }
            }
        }

        public abstract void a(T t);

        public abstract void a(Throwable th);

        public abstract T b() throws Throwable;

        public boolean c() {
            return this.o0.get() >= 4;
        }

        public boolean d() {
            return this.o0.get() > 1;
        }

        public abstract void e();

        @CallSuper
        protected void f() {
            b1.f3537c.remove(this);
            Timer timer = this.r0;
            if (timer != null) {
                timer.cancel();
                this.r0 = null;
                this.t0 = null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.p0) {
                if (this.q0 == null) {
                    if (this.o0.compareAndSet(0, 1)) {
                        this.q0 = Thread.currentThread();
                        if (this.t0 != null) {
                            Log.w("ThreadUtils", "Scheduled task doesn't support timeout.");
                        }
                    } else {
                        return;
                    }
                } else if (this.o0.get() != 1) {
                    return;
                }
            } else if (this.o0.compareAndSet(0, 1)) {
                this.q0 = Thread.currentThread();
                if (this.t0 != null) {
                    this.r0 = new Timer();
                    this.r0.schedule(new a(), this.s0);
                }
            } else {
                return;
            }
            try {
                T b2 = b();
                if (this.p0) {
                    if (this.o0.get() == 1) {
                        g().execute(new b(b2));
                    }
                } else if (this.o0.compareAndSet(1, 3)) {
                    g().execute(new c(b2));
                }
            } catch (InterruptedException unused) {
                this.o0.compareAndSet(4, 5);
            } catch (Throwable th) {
                if (this.o0.compareAndSet(1, 2)) {
                    g().execute(new d(th));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(boolean z) {
            this.p0 = z;
        }

        public void a() {
            a(true);
        }

        public void a(boolean z) {
            synchronized (this.o0) {
                if (this.o0.get() <= 1) {
                    this.o0.set(4);
                    if (z && this.q0 != null) {
                        this.q0.interrupt();
                    }
                    g().execute(new e());
                }
            }
        }

        public g<T> a(Executor executor) {
            this.u0 = executor;
            return this;
        }

        public g<T> a(long j, f fVar) {
            this.s0 = j;
            this.t0 = fVar;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadUtils.java */
    /* loaded from: classes.dex */
    public static final class h extends ThreadPoolExecutor {
        private final AtomicInteger o0 = new AtomicInteger();
        private d p0;

        h(int i, int i2, long j, TimeUnit timeUnit, d dVar, ThreadFactory threadFactory) {
            super(i, i2, j, timeUnit, dVar, threadFactory);
            dVar.mPool = this;
            this.p0 = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static ExecutorService b(int i, int i2) {
            if (i == -8) {
                return new h(b1.f3538d + 1, (b1.f3538d * 2) + 1, 30L, TimeUnit.SECONDS, new d(true), new i("cpu", i2));
            }
            if (i == -4) {
                return new h((b1.f3538d * 2) + 1, (b1.f3538d * 2) + 1, 30L, TimeUnit.SECONDS, new d(), new i("io", i2));
            }
            if (i == -2) {
                return new h(0, 128, 60L, TimeUnit.SECONDS, new d(true), new i("cached", i2));
            }
            if (i == -1) {
                return new h(1, 1, 0L, TimeUnit.MILLISECONDS, new d(), new i("single", i2));
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            d dVar = new d();
            return new h(i, i, 0L, timeUnit, dVar, new i("fixed(" + i + ")", i2));
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void afterExecute(Runnable runnable, Throwable th) {
            this.o0.decrementAndGet();
            super.afterExecute(runnable, th);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("Argument 'command' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            } else if (!isShutdown()) {
                this.o0.incrementAndGet();
                try {
                    super.execute(runnable);
                } catch (RejectedExecutionException unused) {
                    Log.e("ThreadUtils", "This will not happen!");
                    this.p0.offer(runnable);
                } catch (Throwable unused2) {
                    this.o0.decrementAndGet();
                }
            }
        }

        private int a() {
            return this.o0.get();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadUtils.java */
    /* loaded from: classes.dex */
    public static final class i extends AtomicLong implements ThreadFactory {
        private static final AtomicInteger o0 = new AtomicInteger(1);
        private static final long serialVersionUID = -9209200509960368598L;
        private final boolean isDaemon;
        private final String namePrefix;
        private final int priority;

        /* compiled from: ThreadUtils.java */
        /* loaded from: classes.dex */
        class a extends Thread {
            a(Runnable runnable, String str) {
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

        /* compiled from: ThreadUtils.java */
        /* loaded from: classes.dex */
        class b implements Thread.UncaughtExceptionHandler {
            b() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                System.out.println(th);
            }
        }

        i(String str, int i) {
            this(str, i, false);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            if (runnable != null) {
                a aVar = new a(runnable, this.namePrefix + getAndIncrement());
                aVar.setDaemon(this.isDaemon);
                aVar.setUncaughtExceptionHandler(new b());
                aVar.setPriority(this.priority);
                return aVar;
            }
            throw new NullPointerException("Argument 'r' of type Runnable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        i(String str, int i, boolean z) {
            this.namePrefix = str + "-pool-" + o0.getAndIncrement() + "-thread-";
            this.priority = i;
            this.isDaemon = z;
        }
    }

    public static ExecutorService d() {
        return e(-2);
    }

    public static ExecutorService e() {
        return e(-8);
    }

    public static ExecutorService f(@IntRange(from = 1, to = 10) int i2) {
        return b(-1, i2);
    }

    public static ExecutorService g() {
        return e(-4);
    }

    public static Handler h() {
        return f3535a;
    }

    public static ExecutorService i() {
        return e(-1);
    }

    public static boolean j() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static void a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f3535a.post(runnable);
        }
    }

    public static ExecutorService b(@IntRange(from = 1, to = 10) int i2) {
        return b(-8, i2);
    }

    public static ExecutorService c(@IntRange(from = 1) int i2) {
        return e(i2);
    }

    public static ExecutorService d(@IntRange(from = 1, to = 10) int i2) {
        return b(-4, i2);
    }

    public static <T> void e(g<T> gVar) {
        a(e(-1), gVar);
    }

    public static <T> void f(g<T> gVar, long j2, TimeUnit timeUnit) {
        c(e(-4), gVar, j2, timeUnit);
    }

    public static <T> void g(g<T> gVar, long j2, TimeUnit timeUnit) {
        b(e(-1), gVar, 0L, j2, timeUnit);
    }

    public static <T> void h(g<T> gVar, long j2, TimeUnit timeUnit) {
        c(e(-1), gVar, j2, timeUnit);
    }

    /* compiled from: ThreadUtils.java */
    /* loaded from: classes.dex */
    public static class f<T> {

        /* renamed from: a  reason: collision with root package name */
        private CountDownLatch f3539a = new CountDownLatch(1);

        /* renamed from: b  reason: collision with root package name */
        private AtomicBoolean f3540b = new AtomicBoolean();

        /* renamed from: c  reason: collision with root package name */
        private T f3541c;

        public void a(T t) {
            if (this.f3540b.compareAndSet(false, true)) {
                this.f3541c = t;
                this.f3539a.countDown();
            }
        }

        public T a() {
            if (!this.f3540b.get()) {
                try {
                    this.f3539a.await();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            return this.f3541c;
        }

        public T a(long j, TimeUnit timeUnit, T t) {
            if (!this.f3540b.get()) {
                try {
                    this.f3539a.await(j, timeUnit);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    return t;
                }
            }
            return this.f3541c;
        }
    }

    public static <T> void b(@IntRange(from = 1) int i2, g<T> gVar, long j2, TimeUnit timeUnit) {
        c(e(i2), gVar, j2, timeUnit);
    }

    public static <T> void c(g<T> gVar, @IntRange(from = 1, to = 10) int i2) {
        a(b(-4, i2), gVar);
    }

    public static <T> void d(g<T> gVar, @IntRange(from = 1, to = 10) int i2) {
        a(b(-1, i2), gVar);
    }

    public static <T> void e(g<T> gVar, long j2, TimeUnit timeUnit) {
        b(e(-4), gVar, 0L, j2, timeUnit);
    }

    public static <T> void f(g<T> gVar, long j2, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i2) {
        c(b(-4, i2), gVar, j2, timeUnit);
    }

    public static <T> void g(g<T> gVar, long j2, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i2) {
        b(b(-1, i2), gVar, 0L, j2, timeUnit);
    }

    public static <T> void h(g<T> gVar, long j2, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i2) {
        c(b(-1, i2), gVar, j2, timeUnit);
    }

    public static <T> void b(@IntRange(from = 1) int i2, g<T> gVar, long j2, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i3) {
        c(b(i2, i3), gVar, j2, timeUnit);
    }

    public static <T> void c(g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        b(e(-4), gVar, j2, j3, timeUnit);
    }

    public static <T> void d(g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        b(e(-1), gVar, j2, j3, timeUnit);
    }

    public static <T> void e(g<T> gVar, long j2, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i2) {
        b(b(-4, i2), gVar, 0L, j2, timeUnit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Executor f() {
        if (j == null) {
            j = new c();
        }
        return j;
    }

    public static void a(Runnable runnable, long j2) {
        f3535a.postDelayed(runnable, j2);
    }

    public static <T> void b(g<T> gVar) {
        a(e(-2), gVar);
    }

    public static <T> void c(g<T> gVar, long j2, long j3, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i2) {
        b(b(-4, i2), gVar, j2, j3, timeUnit);
    }

    public static <T> void d(g<T> gVar, long j2, long j3, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i2) {
        b(b(-1, i2), gVar, j2, j3, timeUnit);
    }

    private static ExecutorService e(int i2) {
        return b(i2, 5);
    }

    public static ExecutorService a(@IntRange(from = 1) int i2, @IntRange(from = 1, to = 10) int i3) {
        return b(i2, i3);
    }

    public static <T> void b(g<T> gVar, long j2, TimeUnit timeUnit) {
        c(e(-2), gVar, j2, timeUnit);
    }

    public static ExecutorService a(@IntRange(from = 1, to = 10) int i2) {
        return b(-2, i2);
    }

    public static <T> void b(g<T> gVar, long j2, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i2) {
        c(b(-2, i2), gVar, j2, timeUnit);
    }

    public static <T> void c(g<T> gVar) {
        a(e(-8), gVar);
    }

    public static <T> void d(g<T> gVar) {
        a(e(-4), gVar);
    }

    public static <T> void a(@IntRange(from = 1) int i2, g<T> gVar) {
        a(e(i2), gVar);
    }

    public static <T> void b(g<T> gVar, @IntRange(from = 1, to = 10) int i2) {
        a(b(-8, i2), gVar);
    }

    public static <T> void c(g<T> gVar, long j2, TimeUnit timeUnit) {
        b(e(-8), gVar, 0L, j2, timeUnit);
    }

    public static <T> void d(g<T> gVar, long j2, TimeUnit timeUnit) {
        c(e(-8), gVar, j2, timeUnit);
    }

    public static <T> void a(@IntRange(from = 1) int i2, g<T> gVar, @IntRange(from = 1, to = 10) int i3) {
        a(b(i2, i3), gVar);
    }

    public static <T> void b(g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        b(e(-8), gVar, j2, j3, timeUnit);
    }

    public static <T> void c(g<T> gVar, long j2, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i2) {
        b(b(-8, i2), gVar, 0L, j2, timeUnit);
    }

    public static <T> void d(g<T> gVar, long j2, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i2) {
        c(b(-8, i2), gVar, j2, timeUnit);
    }

    public static <T> void a(@IntRange(from = 1) int i2, g<T> gVar, long j2, TimeUnit timeUnit) {
        b(e(i2), gVar, 0L, j2, timeUnit);
    }

    public static <T> void b(g<T> gVar, long j2, long j3, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i2) {
        b(b(-8, i2), gVar, j2, j3, timeUnit);
    }

    public static <T> void c(ExecutorService executorService, g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        b(executorService, gVar, j2, j3, timeUnit);
    }

    public static <T> void a(@IntRange(from = 1) int i2, g<T> gVar, long j2, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i3) {
        b(b(i2, i3), gVar, 0L, j2, timeUnit);
    }

    private static <T> void c(ExecutorService executorService, g<T> gVar, long j2, TimeUnit timeUnit) {
        a(executorService, gVar, j2, 0L, timeUnit);
    }

    public static <T> void a(@IntRange(from = 1) int i2, g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        b(e(i2), gVar, j2, j3, timeUnit);
    }

    public static <T> void b(ExecutorService executorService, g<T> gVar) {
        a(executorService, gVar);
    }

    public static <T> void a(@IntRange(from = 1) int i2, g<T> gVar, long j2, long j3, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i3) {
        b(b(i2, i3), gVar, j2, j3, timeUnit);
    }

    public static <T> void b(ExecutorService executorService, g<T> gVar, long j2, TimeUnit timeUnit) {
        c(executorService, gVar, j2, timeUnit);
    }

    public static <T> void a(g<T> gVar, @IntRange(from = 1, to = 10) int i2) {
        a(b(-2, i2), gVar);
    }

    private static <T> void b(ExecutorService executorService, g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        a(executorService, gVar, j2, j3, timeUnit);
    }

    public static <T> void a(g<T> gVar, long j2, TimeUnit timeUnit) {
        b(e(-2), gVar, 0L, j2, timeUnit);
    }

    private static ExecutorService b(int i2, int i3) {
        ExecutorService executorService;
        synchronized (f3536b) {
            Map<Integer, ExecutorService> map = f3536b.get(Integer.valueOf(i2));
            if (map == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                executorService = h.b(i2, i3);
                concurrentHashMap.put(Integer.valueOf(i3), executorService);
                f3536b.put(Integer.valueOf(i2), concurrentHashMap);
            } else {
                executorService = map.get(Integer.valueOf(i3));
                if (executorService == null) {
                    executorService = h.b(i2, i3);
                    map.put(Integer.valueOf(i3), executorService);
                }
            }
        }
        return executorService;
    }

    public static <T> void a(g<T> gVar, long j2, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i2) {
        b(b(-2, i2), gVar, 0L, j2, timeUnit);
    }

    public static <T> void a(g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        b(e(-2), gVar, j2, j3, timeUnit);
    }

    public static <T> void a(g<T> gVar, long j2, long j3, TimeUnit timeUnit, @IntRange(from = 1, to = 10) int i2) {
        b(b(-2, i2), gVar, j2, j3, timeUnit);
    }

    public static <T> void a(ExecutorService executorService, g<T> gVar, long j2, TimeUnit timeUnit) {
        b(executorService, gVar, 0L, j2, timeUnit);
    }

    public static void a(g gVar) {
        if (gVar != null) {
            gVar.a();
        }
    }

    public static void a(g... gVarArr) {
        if (!(gVarArr == null || gVarArr.length == 0)) {
            for (g gVar : gVarArr) {
                if (gVar != null) {
                    gVar.a();
                }
            }
        }
    }

    public static void a(List<g> list) {
        if (!(list == null || list.size() == 0)) {
            for (g gVar : list) {
                if (gVar != null) {
                    gVar.a();
                }
            }
        }
    }

    public static void a(ExecutorService executorService) {
        if (executorService instanceof h) {
            for (Map.Entry<g, ExecutorService> entry : f3537c.entrySet()) {
                if (entry.getValue() == executorService) {
                    a(entry.getKey());
                }
            }
            return;
        }
        Log.e("ThreadUtils", "The executorService is not ThreadUtils's pool.");
    }

    public static void a(Executor executor) {
        j = executor;
    }

    private static <T> void a(ExecutorService executorService, g<T> gVar) {
        a(executorService, gVar, 0L, 0L, (TimeUnit) null);
    }

    private static <T> void a(ExecutorService executorService, g<T> gVar, long j2, long j3, TimeUnit timeUnit) {
        synchronized (f3537c) {
            if (f3537c.get(gVar) != null) {
                Log.e("ThreadUtils", "Task can only be executed once.");
                return;
            }
            f3537c.put(gVar, executorService);
            if (j3 != 0) {
                gVar.b(true);
                e.scheduleAtFixedRate(new b(executorService, gVar), timeUnit.toMillis(j2), timeUnit.toMillis(j3));
            } else if (j2 == 0) {
                executorService.execute(gVar);
            } else {
                e.schedule(new a(executorService, gVar), timeUnit.toMillis(j2));
            }
        }
    }
}
