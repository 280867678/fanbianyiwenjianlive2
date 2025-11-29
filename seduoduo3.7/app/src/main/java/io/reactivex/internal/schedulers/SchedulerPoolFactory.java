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

/* loaded from: classes2.dex */
public final class SchedulerPoolFactory {

    /* renamed from: a */
    public static final boolean f39683a;

    /* renamed from: b */
    public static final int f39684b;

    /* renamed from: c */
    public static final AtomicReference<ScheduledExecutorService> f39685c = new AtomicReference<>();

    /* renamed from: d */
    public static final Map<ScheduledThreadPoolExecutor, Object> f39686d = new ConcurrentHashMap();

    /* loaded from: classes2.dex */
    static final class PurgeProperties {

        /* renamed from: a */
        public boolean f39687a;

        /* renamed from: b */
        public int f39688b;

        /* renamed from: a */
        public void m4757a(Properties properties) {
            if (properties.containsKey("rx2.purge-enabled")) {
                this.f39687a = Boolean.parseBoolean(properties.getProperty("rx2.purge-enabled"));
            } else {
                this.f39687a = true;
            }
            if (!this.f39687a || !properties.containsKey("rx2.purge-period-seconds")) {
                this.f39688b = 1;
                return;
            }
            try {
                this.f39688b = Integer.parseInt(properties.getProperty("rx2.purge-period-seconds"));
            } catch (NumberFormatException unused) {
                this.f39688b = 1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ScheduledTask implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Iterator it = new ArrayList(SchedulerPoolFactory.f39686d.keySet()).iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    SchedulerPoolFactory.f39686d.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    static {
        Properties properties = System.getProperties();
        PurgeProperties purgeProperties = new PurgeProperties();
        purgeProperties.m4757a(properties);
        f39683a = purgeProperties.f39687a;
        f39684b = purgeProperties.f39688b;
        m4761a();
    }

    public SchedulerPoolFactory() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static void m4761a() {
        m4759a(f39683a);
    }

    /* renamed from: a */
    public static void m4759a(boolean z) {
        if (z) {
            while (true) {
                ScheduledExecutorService scheduledExecutorService = f39685c.get();
                if (scheduledExecutorService == null) {
                    ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge"));
                    if (f39685c.compareAndSet(scheduledExecutorService, newScheduledThreadPool)) {
                        ScheduledTask scheduledTask = new ScheduledTask();
                        int i = f39684b;
                        newScheduledThreadPool.scheduleAtFixedRate(scheduledTask, i, i, TimeUnit.SECONDS);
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
    public static ScheduledExecutorService m4760a(ThreadFactory threadFactory) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        m4758a(f39683a, newScheduledThreadPool);
        return newScheduledThreadPool;
    }

    /* renamed from: a */
    public static void m4758a(boolean z, ScheduledExecutorService scheduledExecutorService) {
        if (z && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            f39686d.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
        }
    }
}
