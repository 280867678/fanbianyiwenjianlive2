package p397d.p398a.p405r.p415g;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p397d.p398a.p404q.AbstractC7287e;

/* renamed from: d.a.r.g.i */
/* loaded from: classes2.dex */
public final class C7380i {

    /* renamed from: a */
    public static final boolean f29736a;

    /* renamed from: b */
    public static final int f29737b;

    /* renamed from: c */
    static final AtomicReference<ScheduledExecutorService> f29738c = new AtomicReference<>();

    /* renamed from: d */
    static final Map<ScheduledThreadPoolExecutor, Object> f29739d = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.g.i$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC7381a implements Runnable {
        RunnableC7381a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = new ArrayList(C7380i.f29739d.keySet()).iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    C7380i.f29739d.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    /* renamed from: d.a.r.g.i$b */
    /* loaded from: classes2.dex */
    static final class C7382b implements AbstractC7287e<String, String> {
        C7382b() {
        }

        @Override // p397d.p398a.p404q.AbstractC7287e
        /* renamed from: a */
        public String apply(String str) {
            return System.getProperty(str);
        }
    }

    static {
        C7382b c7382b = new C7382b();
        boolean m2453b = m2453b(true, "rx2.purge-enabled", true, true, c7382b);
        f29736a = m2453b;
        f29737b = m2452c(m2453b, "rx2.purge-period-seconds", 1, 1, c7382b);
        m2451d();
    }

    /* renamed from: a */
    public static ScheduledExecutorService m2454a(ThreadFactory threadFactory) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        m2450e(f29736a, newScheduledThreadPool);
        return newScheduledThreadPool;
    }

    /* renamed from: b */
    static boolean m2453b(boolean z, String str, boolean z2, boolean z3, AbstractC7287e<String, String> abstractC7287e) {
        if (z) {
            try {
                String apply = abstractC7287e.apply(str);
                return apply == null ? z2 : "true".equals(apply);
            } catch (Throwable unused) {
                return z2;
            }
        }
        return z3;
    }

    /* renamed from: c */
    static int m2452c(boolean z, String str, int i, int i2, AbstractC7287e<String, String> abstractC7287e) {
        if (z) {
            try {
                String apply = abstractC7287e.apply(str);
                return apply == null ? i : Integer.parseInt(apply);
            } catch (Throwable unused) {
                return i;
            }
        }
        return i2;
    }

    /* renamed from: d */
    public static void m2451d() {
        m2449f(f29736a);
    }

    /* renamed from: e */
    static void m2450e(boolean z, ScheduledExecutorService scheduledExecutorService) {
        if (!z || !(scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            return;
        }
        f29739d.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
    }

    /* renamed from: f */
    static void m2449f(boolean z) {
        if (z) {
            while (true) {
                AtomicReference<ScheduledExecutorService> atomicReference = f29738c;
                ScheduledExecutorService scheduledExecutorService = atomicReference.get();
                if (scheduledExecutorService != null) {
                    return;
                }
                ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, new ThreadFactoryC7376f("RxSchedulerPurge"));
                if (atomicReference.compareAndSet(scheduledExecutorService, newScheduledThreadPool)) {
                    RunnableC7381a runnableC7381a = new RunnableC7381a();
                    int i = f29737b;
                    newScheduledThreadPool.scheduleAtFixedRate(runnableC7381a, i, i, TimeUnit.SECONDS);
                    return;
                }
                newScheduledThreadPool.shutdownNow();
            }
        }
    }
}
