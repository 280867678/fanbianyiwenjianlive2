package com.blankj.utilcode.util;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0250x;
import android.util.Log;
import com.umeng.commonsdk.proguard.C16041ao;
import java.lang.Thread;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class ThreadUtils {

    /* renamed from: a */
    private static final HashMap<Integer, Map<Integer, ExecutorService>> f10794a = new HashMap<>();

    /* renamed from: b */
    private static final Map<AbstractRunnableC3596b, ScheduledExecutorService> f10795b = new HashMap();

    /* renamed from: c */
    private static final int f10796c = Runtime.getRuntime().availableProcessors();

    /* renamed from: d */
    private static final ScheduledExecutorService f10797d = Executors.newScheduledThreadPool(f10796c, new UtilsThreadFactory("scheduled", 10));

    /* renamed from: e */
    private static final byte f10798e = -1;

    /* renamed from: f */
    private static final byte f10799f = -2;

    /* renamed from: g */
    private static final byte f10800g = -4;

    /* renamed from: h */
    private static final byte f10801h = -8;

    /* renamed from: i */
    private static Executor f10802i;

    /* renamed from: a */
    public static boolean m59872a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: a */
    public static ExecutorService m59871a(@AbstractC0250x(m72204a = 1) int i) {
        return m59808g(i);
    }

    /* renamed from: a */
    public static ExecutorService m59870a(@AbstractC0250x(m72204a = 1) int i, @AbstractC0250x(m72204a = 1, m72203b = 10) int i2) {
        return m59849b(i, i2);
    }

    /* renamed from: b */
    public static ExecutorService m59851b() {
        return m59808g(-1);
    }

    /* renamed from: b */
    public static ExecutorService m59850b(@AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        return m59849b(-1, i);
    }

    /* renamed from: c */
    public static ExecutorService m59837c() {
        return m59808g(-2);
    }

    /* renamed from: c */
    public static ExecutorService m59836c(@AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        return m59849b(-2, i);
    }

    /* renamed from: d */
    public static ExecutorService m59827d() {
        return m59808g(-4);
    }

    /* renamed from: d */
    public static ExecutorService m59826d(@AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        return m59849b(-4, i);
    }

    /* renamed from: e */
    public static ExecutorService m59819e() {
        return m59808g(-8);
    }

    /* renamed from: e */
    public static ExecutorService m59818e(@AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        return m59849b(-8, i);
    }

    /* renamed from: a */
    public static <T> void m59869a(@AbstractC0250x(m72204a = 1) int i, AbstractRunnableC3596b<T> bVar) {
        m59840b(m59808g(i), bVar);
    }

    /* renamed from: a */
    public static <T> void m59868a(@AbstractC0250x(m72204a = 1) int i, AbstractRunnableC3596b<T> bVar, @AbstractC0250x(m72204a = 1, m72203b = 10) int i2) {
        m59840b(m59849b(i, i2), bVar);
    }

    /* renamed from: a */
    public static <T> void m59865a(@AbstractC0250x(m72204a = 1) int i, AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit) {
        m59828c(m59808g(i), bVar, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m59864a(@AbstractC0250x(m72204a = 1) int i, AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i2) {
        m59828c(m59849b(i, i2), bVar, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m59848b(@AbstractC0250x(m72204a = 1) int i, AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit) {
        m59839b(m59808g(i), bVar, 0L, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m59847b(@AbstractC0250x(m72204a = 1) int i, AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i2) {
        m59839b(m59849b(i, i2), bVar, 0L, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m59867a(@AbstractC0250x(m72204a = 1) int i, AbstractRunnableC3596b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        m59839b(m59808g(i), bVar, j, j2, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m59866a(@AbstractC0250x(m72204a = 1) int i, AbstractRunnableC3596b<T> bVar, long j, long j2, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i2) {
        m59839b(m59849b(i, i2), bVar, j, j2, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m59863a(final AbstractRunnableC3596b<T> bVar) {
        m59807g(bVar).execute(new Runnable() { // from class: com.blankj.utilcode.util.ThreadUtils.1
            @Override // java.lang.Runnable
            public void run() {
                ThreadUtils.m59808g(-1).execute(AbstractRunnableC3596b.this);
            }
        });
    }

    /* renamed from: a */
    public static <T> void m59862a(AbstractRunnableC3596b<T> bVar, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59840b(m59849b(-1, i), bVar);
    }

    /* renamed from: a */
    public static <T> void m59859a(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit) {
        m59828c(m59808g(-1), bVar, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m59858a(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59828c(m59849b(-1, i), bVar, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m59842b(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit) {
        m59839b(m59808g(-1), bVar, 0L, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m59841b(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59839b(m59849b(-1, i), bVar, 0L, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m59861a(AbstractRunnableC3596b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        m59839b(m59808g(-1), bVar, j, j2, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m59860a(AbstractRunnableC3596b<T> bVar, long j, long j2, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59839b(m59849b(-1, i), bVar, j, j2, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m59846b(AbstractRunnableC3596b<T> bVar) {
        m59840b(m59808g(-2), bVar);
    }

    /* renamed from: b */
    public static <T> void m59845b(AbstractRunnableC3596b<T> bVar, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59840b(m59849b(-2, i), bVar);
    }

    /* renamed from: c */
    public static <T> void m59830c(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit) {
        m59828c(m59808g(-2), bVar, j, timeUnit);
    }

    /* renamed from: c */
    public static <T> void m59829c(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59828c(m59849b(-2, i), bVar, j, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m59821d(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit) {
        m59839b(m59808g(-2), bVar, 0L, j, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m59820d(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59839b(m59849b(-2, i), bVar, 0L, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m59844b(AbstractRunnableC3596b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        m59839b(m59808g(-2), bVar, j, j2, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m59843b(AbstractRunnableC3596b<T> bVar, long j, long j2, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59839b(m59849b(-2, i), bVar, j, j2, timeUnit);
    }

    /* renamed from: c */
    public static <T> void m59834c(AbstractRunnableC3596b<T> bVar) {
        m59840b(m59808g(-4), bVar);
    }

    /* renamed from: c */
    public static <T> void m59833c(AbstractRunnableC3596b<T> bVar, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59840b(m59849b(-4, i), bVar);
    }

    /* renamed from: e */
    public static <T> void m59816e(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit) {
        m59828c(m59808g(-4), bVar, j, timeUnit);
    }

    /* renamed from: e */
    public static <T> void m59815e(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59828c(m59849b(-4, i), bVar, j, timeUnit);
    }

    /* renamed from: f */
    public static <T> void m59811f(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit) {
        m59839b(m59808g(-4), bVar, 0L, j, timeUnit);
    }

    /* renamed from: f */
    public static <T> void m59810f(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59839b(m59849b(-4, i), bVar, 0L, j, timeUnit);
    }

    /* renamed from: c */
    public static <T> void m59832c(AbstractRunnableC3596b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        m59839b(m59808g(-4), bVar, j, j2, timeUnit);
    }

    /* renamed from: c */
    public static <T> void m59831c(AbstractRunnableC3596b<T> bVar, long j, long j2, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59839b(m59849b(-4, i), bVar, j, j2, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m59825d(AbstractRunnableC3596b<T> bVar) {
        m59840b(m59808g(-8), bVar);
    }

    /* renamed from: d */
    public static <T> void m59824d(AbstractRunnableC3596b<T> bVar, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59840b(m59849b(-8, i), bVar);
    }

    /* renamed from: g */
    public static <T> void m59806g(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit) {
        m59828c(m59808g(-8), bVar, j, timeUnit);
    }

    /* renamed from: g */
    public static <T> void m59805g(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59828c(m59849b(-8, i), bVar, j, timeUnit);
    }

    /* renamed from: h */
    public static <T> void m59803h(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit) {
        m59839b(m59808g(-8), bVar, 0L, j, timeUnit);
    }

    /* renamed from: h */
    public static <T> void m59802h(AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59839b(m59849b(-8, i), bVar, 0L, j, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m59823d(AbstractRunnableC3596b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        m59839b(m59808g(-8), bVar, j, j2, timeUnit);
    }

    /* renamed from: d */
    public static <T> void m59822d(AbstractRunnableC3596b<T> bVar, long j, long j2, TimeUnit timeUnit, @AbstractC0250x(m72204a = 1, m72203b = 10) int i) {
        m59839b(m59849b(-8, i), bVar, j, j2, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m59855a(ExecutorService executorService, AbstractRunnableC3596b<T> bVar) {
        m59840b(executorService, bVar);
    }

    /* renamed from: a */
    public static <T> void m59853a(ExecutorService executorService, AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit) {
        m59828c(executorService, bVar, j, timeUnit);
    }

    /* renamed from: b */
    public static <T> void m59838b(ExecutorService executorService, AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit) {
        m59839b(executorService, bVar, 0L, j, timeUnit);
    }

    /* renamed from: a */
    public static <T> void m59854a(ExecutorService executorService, AbstractRunnableC3596b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        m59839b(executorService, bVar, j, j2, timeUnit);
    }

    /* renamed from: e */
    public static void m59817e(AbstractRunnableC3596b bVar) {
        if (bVar != null) {
            bVar.m59794c();
        }
    }

    /* renamed from: a */
    public static void m59852a(AbstractRunnableC3596b... bVarArr) {
        if (!(bVarArr == null || bVarArr.length == 0)) {
            for (AbstractRunnableC3596b bVar : bVarArr) {
                if (bVar != null) {
                    bVar.m59794c();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m59857a(List<AbstractRunnableC3596b> list) {
        if (!(list == null || list.size() == 0)) {
            for (AbstractRunnableC3596b bVar : list) {
                if (bVar != null) {
                    bVar.m59794c();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m59856a(Executor executor) {
        f10802i = executor;
    }

    /* renamed from: b */
    private static <T> void m59840b(ExecutorService executorService, AbstractRunnableC3596b<T> bVar) {
        m59828c(executorService, bVar, 0L, TimeUnit.MILLISECONDS);
    }

    /* renamed from: c */
    private static <T> void m59828c(final ExecutorService executorService, final AbstractRunnableC3596b<T> bVar, long j, TimeUnit timeUnit) {
        if (j <= 0) {
            m59807g(bVar).execute(new Runnable() { // from class: com.blankj.utilcode.util.ThreadUtils.2
                @Override // java.lang.Runnable
                public void run() {
                    executorService.execute(bVar);
                }
            });
        } else {
            m59807g(bVar).schedule(new Runnable() { // from class: com.blankj.utilcode.util.ThreadUtils.3
                @Override // java.lang.Runnable
                public void run() {
                    executorService.execute(bVar);
                }
            }, j, timeUnit);
        }
    }

    /* renamed from: b */
    private static <T> void m59839b(final ExecutorService executorService, final AbstractRunnableC3596b<T> bVar, long j, long j2, TimeUnit timeUnit) {
        bVar.m59795b(true);
        m59807g(bVar).scheduleAtFixedRate(new Runnable() { // from class: com.blankj.utilcode.util.ThreadUtils.4
            @Override // java.lang.Runnable
            public void run() {
                executorService.execute(bVar);
            }
        }, j, j2, timeUnit);
    }

    /* renamed from: g */
    private static synchronized ScheduledExecutorService m59807g(AbstractRunnableC3596b bVar) {
        ScheduledExecutorService scheduledExecutorService;
        synchronized (ThreadUtils.class) {
            scheduledExecutorService = f10795b.get(bVar);
            if (scheduledExecutorService == null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, new UtilsThreadFactory("scheduled", 10));
                f10795b.put(bVar, scheduledExecutorService);
            }
        }
        return scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static synchronized void m59804h(AbstractRunnableC3596b bVar) {
        synchronized (ThreadUtils.class) {
            ScheduledExecutorService scheduledExecutorService = f10795b.get(bVar);
            if (scheduledExecutorService != null) {
                f10795b.remove(bVar);
                scheduledExecutorService.shutdownNow();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static ExecutorService m59808g(int i) {
        return m59849b(i, 5);
    }

    /* renamed from: b */
    private static synchronized ExecutorService m59849b(int i, int i2) {
        ExecutorService executorService;
        synchronized (ThreadUtils.class) {
            Map<Integer, ExecutorService> map = f10794a.get(Integer.valueOf(i));
            if (map == null) {
                HashMap hashMap = new HashMap();
                executorService = m59835c(i, i2);
                hashMap.put(Integer.valueOf(i2), executorService);
                f10794a.put(Integer.valueOf(i), hashMap);
            } else {
                executorService = map.get(Integer.valueOf(i2));
                if (executorService == null) {
                    executorService = m59835c(i, i2);
                    map.put(Integer.valueOf(i2), executorService);
                }
            }
        }
        return executorService;
    }

    /* renamed from: c */
    private static ExecutorService m59835c(int i, int i2) {
        if (i == -8) {
            int i3 = f10796c;
            return new ThreadPoolExecutor(i3 + 1, (i3 * 2) + 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new UtilsThreadFactory(C16041ao.f49894v, i2));
        } else if (i == -4) {
            int i4 = f10796c;
            return new ThreadPoolExecutor((i4 * 2) + 1, (i4 * 2) + 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new UtilsThreadFactory("io", i2));
        } else if (i == -2) {
            return new ThreadPoolExecutor(1, Math.max(f10796c * 8, 64), 60L, TimeUnit.SECONDS, new SynchronousQueue(), new UtilsThreadFactory("cached", i2, false), new ThreadPoolExecutor.CallerRunsPolicy());
        } else {
            if (i == -1) {
                return new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new UtilsThreadFactory("single", i2, true));
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(128);
            return new ThreadPoolExecutor(i, i, 0L, timeUnit, linkedBlockingQueue, new UtilsThreadFactory("fixed(" + i + ")", i2), new ThreadPoolExecutor.DiscardOldestPolicy());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static Executor m59809g() {
        if (f10802i == null) {
            f10802i = new Executor() { // from class: com.blankj.utilcode.util.ThreadUtils.5

                /* renamed from: a */
                private final Handler f10810a = new Handler(Looper.getMainLooper());

                @Override // java.util.concurrent.Executor
                public void execute(@AbstractC0208af Runnable runnable) {
                    if (runnable != null) {
                        this.f10810a.post(runnable);
                        return;
                    }
                    throw new NullPointerException("Argument 'command' of type Runnable (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
                }
            };
        }
        return f10802i;
    }

    /* renamed from: com.blankj.utilcode.util.ThreadUtils$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC3595a<T> extends AbstractRunnableC3596b<T> {
        @Override // com.blankj.utilcode.util.ThreadUtils.AbstractRunnableC3596b
        /* renamed from: a */
        public void mo59801a() {
            Log.e("ThreadUtils", "onCancel: " + Thread.currentThread());
        }

        @Override // com.blankj.utilcode.util.ThreadUtils.AbstractRunnableC3596b
        /* renamed from: a */
        public void mo59798a(Throwable th) {
            Log.e("ThreadUtils", "onFail: ", th);
        }
    }

    /* renamed from: com.blankj.utilcode.util.ThreadUtils$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractRunnableC3596b<T> implements Runnable {

        /* renamed from: a */
        private static final int f10814a = 0;

        /* renamed from: b */
        private static final int f10815b = 1;

        /* renamed from: c */
        private static final int f10816c = 2;

        /* renamed from: d */
        private static final int f10817d = 3;

        /* renamed from: e */
        private static final Object f10818e = "";

        /* renamed from: f */
        private volatile int f10819f = 0;

        /* renamed from: g */
        private volatile boolean f10820g;

        /* renamed from: h */
        private volatile Thread f10821h;

        /* renamed from: a */
        public abstract void mo59801a();

        /* renamed from: a */
        public abstract void m59799a(T t);

        /* renamed from: a */
        public abstract void mo59798a(Throwable th);

        /* renamed from: b */
        public abstract T m59796b() throws Throwable;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10819f == 0) {
                synchronized (f10818e) {
                    this.f10821h = Thread.currentThread();
                }
                try {
                    final T b = m59796b();
                    if (this.f10819f == 0) {
                        if (this.f10820g) {
                            ThreadUtils.m59809g().execute(new Runnable() { // from class: com.blankj.utilcode.util.ThreadUtils.b.1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.lang.Runnable
                                public void run() {
                                    AbstractRunnableC3596b.this.m59799a((AbstractRunnableC3596b) b);
                                }
                            });
                        } else {
                            this.f10819f = 1;
                            ThreadUtils.m59809g().execute(new Runnable() { // from class: com.blankj.utilcode.util.ThreadUtils.b.2
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.lang.Runnable
                                public void run() {
                                    AbstractRunnableC3596b.this.m59799a((AbstractRunnableC3596b) b);
                                    ThreadUtils.m59804h(AbstractRunnableC3596b.this);
                                }
                            });
                        }
                    }
                } catch (InterruptedException unused) {
                    System.out.println("InterruptedException");
                } catch (Throwable th) {
                    if (this.f10819f == 0) {
                        this.f10819f = 3;
                        ThreadUtils.m59809g().execute(new Runnable() { // from class: com.blankj.utilcode.util.ThreadUtils.b.3
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractRunnableC3596b.this.mo59798a(th);
                                ThreadUtils.m59804h(AbstractRunnableC3596b.this);
                            }
                        });
                    }
                }
            }
        }

        /* renamed from: c */
        public void m59794c() {
            m59797a(true);
        }

        /* renamed from: a */
        public void m59797a(boolean z) {
            if (this.f10819f == 0) {
                if (z) {
                    synchronized (f10818e) {
                        if (this.f10821h != null) {
                            this.f10821h.interrupt();
                        }
                    }
                }
                this.f10819f = 2;
                ThreadUtils.m59809g().execute(new Runnable() { // from class: com.blankj.utilcode.util.ThreadUtils.b.4
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractRunnableC3596b.this.mo59801a();
                        ThreadUtils.m59804h(AbstractRunnableC3596b.this);
                    }
                });
            }
        }

        /* renamed from: d */
        public boolean m59793d() {
            return this.f10819f == 2;
        }

        /* renamed from: e */
        public boolean m59792e() {
            return this.f10819f != 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m59795b(boolean z) {
            this.f10820g = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class UtilsThreadFactory extends AtomicLong implements ThreadFactory {

        /* renamed from: a */
        private static final AtomicInteger f10811a = new AtomicInteger(1);
        private static final long serialVersionUID = -9209200509960368598L;
        private final boolean isDaemon;
        private final String namePrefix;
        private final int priority;

        UtilsThreadFactory(String str, int i) {
            this(str, i, false);
        }

        UtilsThreadFactory(String str, int i, boolean z) {
            this.namePrefix = str + "-pool-" + f10811a.getAndIncrement() + "-thread-";
            this.priority = i;
            this.isDaemon = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@AbstractC0208af Runnable runnable) {
            if (runnable != null) {
                Thread thread = new Thread(runnable, this.namePrefix + getAndIncrement()) { // from class: com.blankj.utilcode.util.ThreadUtils.UtilsThreadFactory.1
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
                thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.blankj.utilcode.util.ThreadUtils.UtilsThreadFactory.2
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
}
