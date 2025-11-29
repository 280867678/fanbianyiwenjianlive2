package io1.reactivex.p484b0.p495g;

import io.reactivex.internal.schedulers.RxThreadFactory;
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
import io1.reactivex.functions.Function;

/* renamed from: f.a.b0.g.h */
/* loaded from: classes2.dex */
public final class SchedulerPoolFactory {

    /* renamed from: a */
    public static final boolean f20727a;

    /* renamed from: b */
    public static final int f20728b;

    /* renamed from: c */
    public static final AtomicReference<ScheduledExecutorService> f20729c = new AtomicReference<>();

    /* renamed from: d */
    public static final Map<ScheduledThreadPoolExecutor, Object> f20730d = new ConcurrentHashMap();

    /* compiled from: SchedulerPoolFactory.java */
    /* renamed from: f.a.b0.g.h$a */
    /* loaded from: classes2.dex */
    public static final class RunnableC6193a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Iterator it = new ArrayList(SchedulerPoolFactory.f20730d.keySet()).iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    SchedulerPoolFactory.f20730d.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    /* compiled from: SchedulerPoolFactory.java */
    /* renamed from: f.a.b0.g.h$b */
    /* loaded from: classes2.dex */
    public static final class C6194b implements Function<String, String> {
        /* renamed from: a */
        public String apply(String str) throws Exception {
            return System.getProperty(str);
        }
    }

    static {
        C6194b bVar = new C6194b();
        f20727a = m648a(true, "rx2.purge-enabled", true, true, (Function<String, String>) bVar);
        f20728b = m649a(f20727a, "rx2.purge-period-seconds", 1, 1, bVar);
        m652a();
    }

    /* renamed from: a */
    public static void m652a() {
        m650a(f20727a);
    }

    /* renamed from: a */
    public static void m650a(boolean z) {
        if (z) {
            while (true) {
                ScheduledExecutorService scheduledExecutorService = f20729c.get();
                if (scheduledExecutorService == null) {
                    ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge"));
                    if (f20729c.compareAndSet(scheduledExecutorService, newScheduledThreadPool)) {
                        RunnableC6193a aVar = new RunnableC6193a();
                        int i = f20728b;
                        newScheduledThreadPool.scheduleAtFixedRate(aVar, i, i, TimeUnit.SECONDS);
                        return;
                    }
                    newScheduledThreadPool.shutdownNow();
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public static int m649a(boolean z, String str, int i, int i2, Function<String, String> hVar) {
        if (!z) {
            return i2;
        }
        try {
            String apply = hVar.apply(str);
            return apply == null ? i : Integer.parseInt(apply);
        } catch (Throwable unused) {
            return i;
        }
    }

    /* renamed from: a */
    public static boolean m648a(boolean z, String str, boolean z2, boolean z3, Function<String, String> hVar) {
        if (!z) {
            return z3;
        }
        try {
            String apply = hVar.apply(str);
            return apply == null ? z2 : "true".equals(apply);
        } catch (Throwable unused) {
            return z2;
        }
    }

    /* renamed from: a */
    public static ScheduledExecutorService m651a(ThreadFactory threadFactory) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        m647a(f20727a, newScheduledThreadPool);
        return newScheduledThreadPool;
    }

    /* renamed from: a */
    public static void m647a(boolean z, ScheduledExecutorService scheduledExecutorService) {
        if (z && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            f20730d.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
        }
    }
}
