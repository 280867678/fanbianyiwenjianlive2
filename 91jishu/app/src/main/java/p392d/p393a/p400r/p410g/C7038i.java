package p392d.p393a.p400r.p410g;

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
import p392d.p393a.p399q.AbstractC6945e;

/* renamed from: d.a.r.g.i */
/* loaded from: classes2.dex */
public final class C7038i {

    /* renamed from: a */
    public static final boolean f28978a;

    /* renamed from: b */
    public static final int f28979b;

    /* renamed from: c */
    static final AtomicReference<ScheduledExecutorService> f28980c = new AtomicReference<>();

    /* renamed from: d */
    static final Map<ScheduledThreadPoolExecutor, Object> f28981d = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.g.i$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC7039a implements Runnable {
        RunnableC7039a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = new ArrayList(C7038i.f28981d.keySet()).iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    C7038i.f28981d.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    /* renamed from: d.a.r.g.i$b */
    /* loaded from: classes2.dex */
    static final class C7040b implements AbstractC6945e<String, String> {
        C7040b() {
        }

        @Override // p392d.p393a.p399q.AbstractC6945e
        /* renamed from: a */
        public String apply(String str) {
            return System.getProperty(str);
        }
    }

    static {
        C7040b c7040b = new C7040b();
        boolean m2324b = m2324b(true, "rx2.purge-enabled", true, true, c7040b);
        f28978a = m2324b;
        f28979b = m2323c(m2324b, "rx2.purge-period-seconds", 1, 1, c7040b);
        m2322d();
    }

    /* renamed from: a */
    public static ScheduledExecutorService m2325a(ThreadFactory threadFactory) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        m2321e(f28978a, newScheduledThreadPool);
        return newScheduledThreadPool;
    }

    /* renamed from: b */
    static boolean m2324b(boolean z, String str, boolean z2, boolean z3, AbstractC6945e<String, String> abstractC6945e) {
        if (z) {
            try {
                String apply = abstractC6945e.apply(str);
                return apply == null ? z2 : "true".equals(apply);
            } catch (Throwable unused) {
                return z2;
            }
        }
        return z3;
    }

    /* renamed from: c */
    static int m2323c(boolean z, String str, int i, int i2, AbstractC6945e<String, String> abstractC6945e) {
        if (z) {
            try {
                String apply = abstractC6945e.apply(str);
                return apply == null ? i : Integer.parseInt(apply);
            } catch (Throwable unused) {
                return i;
            }
        }
        return i2;
    }

    /* renamed from: d */
    public static void m2322d() {
        m2320f(f28978a);
    }

    /* renamed from: e */
    static void m2321e(boolean z, ScheduledExecutorService scheduledExecutorService) {
        if (!z || !(scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            return;
        }
        f28981d.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
    }

    /* renamed from: f */
    static void m2320f(boolean z) {
        if (z) {
            while (true) {
                AtomicReference<ScheduledExecutorService> atomicReference = f28980c;
                ScheduledExecutorService scheduledExecutorService = atomicReference.get();
                if (scheduledExecutorService != null) {
                    return;
                }
                ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, new ThreadFactoryC7034f("RxSchedulerPurge"));
                if (atomicReference.compareAndSet(scheduledExecutorService, newScheduledThreadPool)) {
                    RunnableC7039a runnableC7039a = new RunnableC7039a();
                    int i = f28979b;
                    newScheduledThreadPool.scheduleAtFixedRate(runnableC7039a, i, i, TimeUnit.SECONDS);
                    return;
                }
                newScheduledThreadPool.shutdownNow();
            }
        }
    }
}
