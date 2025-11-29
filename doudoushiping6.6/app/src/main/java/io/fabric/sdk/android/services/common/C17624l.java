package io.fabric.sdk.android.services.common;

import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.concurrency.internal.AbstractC17663a;
import io.fabric.sdk.android.services.concurrency.internal.AbstractC17667e;
import io.fabric.sdk.android.services.concurrency.internal.C17669g;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: io.fabric.sdk.android.services.common.l */
/* loaded from: classes.dex */
public final class C17624l {

    /* renamed from: a */
    private static final long f55955a = 2;

    private C17624l() {
    }

    /* renamed from: a */
    public static ExecutorService m17807a(String str) {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(m17802c(str));
        m17805a(str, newSingleThreadExecutor);
        return newSingleThreadExecutor;
    }

    /* renamed from: a */
    public static C17669g m17806a(String str, int i, AbstractC17667e eVar, AbstractC17663a aVar) {
        C17669g gVar = new C17669g(i, m17802c(str), eVar, aVar);
        m17805a(str, gVar);
        return gVar;
    }

    /* renamed from: b */
    public static ScheduledExecutorService m17803b(String str) {
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(m17802c(str));
        m17805a(str, newSingleThreadScheduledExecutor);
        return newSingleThreadScheduledExecutor;
    }

    /* renamed from: c */
    public static final ThreadFactory m17802c(final String str) {
        final AtomicLong atomicLong = new AtomicLong(1L);
        return new ThreadFactory() { // from class: io.fabric.sdk.android.services.common.l.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(final Runnable runnable) {
                Thread newThread = Executors.defaultThreadFactory().newThread(new AbstractRunnableC17618h() { // from class: io.fabric.sdk.android.services.common.l.1.1
                    @Override // io.fabric.sdk.android.services.common.AbstractRunnableC17618h
                    /* renamed from: a */
                    public void mo17801a() {
                        runnable.run();
                    }
                });
                newThread.setName(str + atomicLong.getAndIncrement());
                return newThread;
            }
        };
    }

    /* renamed from: a */
    private static final void m17805a(String str, ExecutorService executorService) {
        m17804a(str, executorService, 2L, TimeUnit.SECONDS);
    }

    /* renamed from: a */
    public static final void m17804a(final String str, final ExecutorService executorService, final long j, final TimeUnit timeUnit) {
        Runtime runtime = Runtime.getRuntime();
        AbstractRunnableC17618h hVar = new AbstractRunnableC17618h() { // from class: io.fabric.sdk.android.services.common.l.2
            @Override // io.fabric.sdk.android.services.common.AbstractRunnableC17618h
            /* renamed from: a */
            public void mo17801a() {
                try {
                    AbstractC17571l i = C17558d.m18063i();
                    i.mo18001a(C17558d.f55732a, "Executing shutdown hook for " + str);
                    executorService.shutdown();
                    if (!executorService.awaitTermination(j, timeUnit)) {
                        AbstractC17571l i2 = C17558d.m18063i();
                        i2.mo18001a(C17558d.f55732a, str + " did not shut down in the allocated time. Requesting immediate shutdown.");
                        executorService.shutdownNow();
                    }
                } catch (InterruptedException unused) {
                    C17558d.m18063i().mo18001a(C17558d.f55732a, String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", str));
                    executorService.shutdownNow();
                }
            }
        };
        runtime.addShutdownHook(new Thread(hVar, "Crashlytics Shutdown Hook for " + str));
    }
}
