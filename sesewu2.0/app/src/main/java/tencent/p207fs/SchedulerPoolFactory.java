package tencent.p207fs;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: tencent.fs.i */
/* loaded from: classes.dex */
public final class SchedulerPoolFactory {

    /* renamed from: a */
    public static final boolean f9443a;

    /* renamed from: b */
    public static final int f9444b;

    /* renamed from: c */
    public static final AtomicReference<ScheduledExecutorService> f9445c = new AtomicReference<>();

    /* renamed from: d */
    public static final Map<ScheduledThreadPoolExecutor, Object> f9446d = new ConcurrentHashMap();

    /* compiled from: SchedulerPoolFactory.java */
    /* renamed from: tencent.fs.i$a */
    /* loaded from: classes.dex */
    public static final class RunnableC2057a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Iterator it = new ArrayList(SchedulerPoolFactory.f9446d.keySet()).iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    SchedulerPoolFactory.f9446d.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f A[LOOP:0: B:13:0x003f->B:18:0x006a, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e A[ORIG_RETURN, RETURN] */
    static {
        /*
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            tencent.p207fs.SchedulerPoolFactory.f9445c = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            tencent.p207fs.SchedulerPoolFactory.f9446d = r0
            java.util.Properties r0 = java.lang.System.getProperties()
            java.lang.String r1 = "rx2.purge-enabled"
            boolean r2 = r0.containsKey(r1)
            r3 = 1
            if (r2 == 0) goto L24
            java.lang.String r1 = r0.getProperty(r1)
            boolean r1 = java.lang.Boolean.parseBoolean(r1)
            goto L25
        L24:
            r1 = r3
        L25:
            if (r1 == 0) goto L38
            java.lang.String r2 = "rx2.purge-period-seconds"
            boolean r4 = r0.containsKey(r2)
            if (r4 == 0) goto L38
            java.lang.String r0 = r0.getProperty(r2)     // Catch: java.lang.NumberFormatException -> L38
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L38
            goto L39
        L38:
            r0 = r3
        L39:
            tencent.p207fs.SchedulerPoolFactory.f9443a = r1
            tencent.p207fs.SchedulerPoolFactory.f9444b = r0
            if (r1 == 0) goto L6e
        L3f:
            java.util.concurrent.atomic.AtomicReference<java.util.concurrent.ScheduledExecutorService> r0 = tencent.p207fs.SchedulerPoolFactory.f9445c
            java.lang.Object r1 = r0.get()
            java.util.concurrent.ScheduledExecutorService r1 = (java.util.concurrent.ScheduledExecutorService) r1
            if (r1 == 0) goto L4a
            goto L6e
        L4a:
            tencent.fs.f r2 = new tencent.fs.f
            java.lang.String r4 = "RxSchedulerPurge"
            r2.<init>(r4)
            java.util.concurrent.ScheduledExecutorService r5 = java.util.concurrent.Executors.newScheduledThreadPool(r3, r2)
            boolean r0 = r0.compareAndSet(r1, r5)
            if (r0 == 0) goto L6a
            tencent.fs.i$a r6 = new tencent.fs.i$a
            r6.<init>()
            int r0 = tencent.p207fs.SchedulerPoolFactory.f9444b
            long r9 = (long) r0
            java.util.concurrent.TimeUnit r11 = java.util.concurrent.TimeUnit.SECONDS
            r7 = r9
            r5.scheduleAtFixedRate(r6, r7, r9, r11)
            goto L6e
        L6a:
            r5.shutdownNow()
            goto L3f
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p207fs.SchedulerPoolFactory.<clinit>():void");
    }

    /* renamed from: a */
    public static ScheduledExecutorService m8531a(ThreadFactory threadFactory) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (f9443a && (newScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            f9446d.put((ScheduledThreadPoolExecutor) newScheduledThreadPool, newScheduledThreadPool);
        }
        return newScheduledThreadPool;
    }
}
