package org.jetbrains.anko;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.h;

/* compiled from: Async.kt */
/* loaded from: classes2.dex */
public final class c {
    private static ExecutorService a;
    public static final c b = null;

    static {
        new c();
    }

    private c() {
        b = this;
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(Runtime.getRuntime().availableProcessors() * 2);
        h.a((Object) newScheduledThreadPool, "Executors.newScheduledTh…().availableProcessors())");
        a = newScheduledThreadPool;
    }

    public final <T> Future<T> a(vt<? extends T> vtVar) {
        h.b(vtVar, "task");
        Future<T> submit = a.submit(vtVar == null ? null : new b(vtVar));
        h.a((Object) submit, "executor.submit(task)");
        return submit;
    }
}
