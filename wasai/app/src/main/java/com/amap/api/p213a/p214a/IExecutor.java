package com.amap.api.p213a.p214a;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.amap.api.a.a.ic */
/* loaded from: classes.dex */
public class IExecutor {

    /* renamed from: a */
    private ExecutorService f10158a = Executors.newSingleThreadExecutor(new ThreadFactoryC2132ib(null));

    /* renamed from: a */
    public void m14574a(Runnable runnable) {
        if (runnable != null) {
            this.f10158a.execute(runnable);
        }
    }

    /* renamed from: a */
    public void m14575a() {
        ExecutorService executorService = this.f10158a;
        if (executorService != null) {
            executorService.execute(new AsyncExecutor(this));
        }
    }
}
