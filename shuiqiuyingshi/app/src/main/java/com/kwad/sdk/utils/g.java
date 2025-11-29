package com.kwad.sdk.utils;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private static volatile Executor f3761a = com.kwad.sdk.core.threads.b.j();

    /* renamed from: b  reason: collision with root package name */
    private static volatile ScheduledExecutorService f3762b;

    public static void a(Runnable runnable) {
        f3761a.execute(runnable);
    }

    public static void a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (f3762b == null) {
            f3762b = com.kwad.sdk.core.threads.b.k();
        }
        f3762b.schedule(runnable, j, timeUnit);
    }

    public static void b(Runnable runnable) {
        f3761a.execute(runnable);
    }
}
