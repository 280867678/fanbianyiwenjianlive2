package io.reactivex.internal.schedulers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.internal.schedulers.j */
/* loaded from: classes3.dex */
public final class C18496j {

    /* renamed from: a */
    static final String f58876a = "rx2.purge-enabled";

    /* renamed from: b */
    public static final boolean f58877b;

    /* renamed from: c */
    static final String f58878c = "rx2.purge-period-seconds";

    /* renamed from: d */
    public static final int f58879d;

    /* renamed from: e */
    static final AtomicReference<ScheduledExecutorService> f58880e = new AtomicReference<>();

    /* renamed from: f */
    static final Map<ScheduledThreadPoolExecutor, Object> f58881f = new ConcurrentHashMap();

    private C18496j() {
        throw new IllegalStateException("No instances!");
    }

    static {
        Properties properties = System.getProperties();
        C18497a aVar = new C18497a();
        aVar.m16615a(properties);
        f58877b = aVar.f58882a;
        f58879d = aVar.f58883b;
        m16620a();
    }

    /* renamed from: a */
    public static void m16620a() {
        m16618a(f58877b);
    }

    /* renamed from: a */
    static void m16618a(boolean z) {
        if (z) {
            while (true) {
                ScheduledExecutorService scheduledExecutorService = f58880e.get();
                if (scheduledExecutorService == null) {
                    ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge"));
                    if (f58880e.compareAndSet(scheduledExecutorService, newScheduledThreadPool)) {
                        RunnableC18498b bVar = new RunnableC18498b();
                        int i = f58879d;
                        newScheduledThreadPool.scheduleAtFixedRate(bVar, i, i, TimeUnit.SECONDS);
                        return;
                    }
                    newScheduledThreadPool.shutdownNow();
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    public static void m16616b() {
        ScheduledExecutorService andSet = f58880e.getAndSet(null);
        if (andSet != null) {
            andSet.shutdownNow();
        }
        f58881f.clear();
    }

    /* renamed from: io.reactivex.internal.schedulers.j$a */
    /* loaded from: classes3.dex */
    static final class C18497a {

        /* renamed from: a */
        boolean f58882a;

        /* renamed from: b */
        int f58883b;

        C18497a() {
        }

        /* renamed from: a */
        void m16615a(Properties properties) {
            if (properties.containsKey(C18496j.f58876a)) {
                this.f58882a = Boolean.parseBoolean(properties.getProperty(C18496j.f58876a));
            } else {
                this.f58882a = true;
            }
            if (!this.f58882a || !properties.containsKey(C18496j.f58878c)) {
                this.f58883b = 1;
                return;
            }
            try {
                this.f58883b = Integer.parseInt(properties.getProperty(C18496j.f58878c));
            } catch (NumberFormatException unused) {
                this.f58883b = 1;
            }
        }
    }

    /* renamed from: a */
    public static ScheduledExecutorService m16619a(ThreadFactory threadFactory) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        m16617a(f58877b, newScheduledThreadPool);
        return newScheduledThreadPool;
    }

    /* renamed from: a */
    static void m16617a(boolean z, ScheduledExecutorService scheduledExecutorService) {
        if (z && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            f58881f.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.schedulers.j$b */
    /* loaded from: classes3.dex */
    public static final class RunnableC18498b implements Runnable {
        RunnableC18498b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it2 = new ArrayList(C18496j.f58881f.keySet()).iterator();
            while (it2.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it2.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    C18496j.f58881f.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }
}
