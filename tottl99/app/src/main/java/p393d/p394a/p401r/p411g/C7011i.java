package p393d.p394a.p401r.p411g;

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
import p393d.p394a.p400q.AbstractC6918e;

/* renamed from: d.a.r.g.i */
/* loaded from: classes2.dex */
public final class C7011i {

    /* renamed from: a */
    public static final boolean f26129a;

    /* renamed from: b */
    public static final int f26130b;

    /* renamed from: c */
    static final AtomicReference<ScheduledExecutorService> f26131c = new AtomicReference<>();

    /* renamed from: d */
    static final Map<ScheduledThreadPoolExecutor, Object> f26132d = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.g.i$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC7012a implements Runnable {
        RunnableC7012a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = new ArrayList(C7011i.f26132d.keySet()).iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    C7011i.f26132d.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    /* renamed from: d.a.r.g.i$b */
    /* loaded from: classes2.dex */
    static final class C7013b implements AbstractC6918e<String, String> {
        C7013b() {
        }

        @Override // p393d.p394a.p400q.AbstractC6918e
        /* renamed from: a */
        public String apply(String str) {
            return System.getProperty(str);
        }
    }

    static {
        C7013b c7013b = new C7013b();
        boolean m30125b = m30125b(true, "rx2.purge-enabled", true, true, c7013b);
        f26129a = m30125b;
        f26130b = m30126c(m30125b, "rx2.purge-period-seconds", 1, 1, c7013b);
        m30127d();
    }

    /* renamed from: a */
    public static ScheduledExecutorService m30124a(ThreadFactory threadFactory) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        m30128e(f26129a, newScheduledThreadPool);
        return newScheduledThreadPool;
    }

    /* renamed from: b */
    static boolean m30125b(boolean z, String str, boolean z2, boolean z3, AbstractC6918e<String, String> abstractC6918e) {
        if (z) {
            try {
                String apply = abstractC6918e.apply(str);
                return apply == null ? z2 : "true".equals(apply);
            } catch (Throwable unused) {
                return z2;
            }
        }
        return z3;
    }

    /* renamed from: c */
    static int m30126c(boolean z, String str, int i, int i2, AbstractC6918e<String, String> abstractC6918e) {
        if (z) {
            try {
                String apply = abstractC6918e.apply(str);
                return apply == null ? i : Integer.parseInt(apply);
            } catch (Throwable unused) {
                return i;
            }
        }
        return i2;
    }

    /* renamed from: d */
    public static void m30127d() {
        m30129f(f26129a);
    }

    /* renamed from: e */
    static void m30128e(boolean z, ScheduledExecutorService scheduledExecutorService) {
        if (!z || !(scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            return;
        }
        f26132d.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
    }

    /* renamed from: f */
    static void m30129f(boolean z) {
        if (z) {
            while (true) {
                AtomicReference<ScheduledExecutorService> atomicReference = f26131c;
                ScheduledExecutorService scheduledExecutorService = atomicReference.get();
                if (scheduledExecutorService != null) {
                    return;
                }
                ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, new ThreadFactoryC7007f("RxSchedulerPurge"));
                if (atomicReference.compareAndSet(scheduledExecutorService, newScheduledThreadPool)) {
                    RunnableC7012a runnableC7012a = new RunnableC7012a();
                    int i = f26130b;
                    newScheduledThreadPool.scheduleAtFixedRate(runnableC7012a, i, i, TimeUnit.SECONDS);
                    return;
                }
                newScheduledThreadPool.shutdownNow();
            }
        }
    }
}
