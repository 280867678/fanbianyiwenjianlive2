package org.apache.http.impl.bootstrap;

import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes3.dex */
public class WorkerPoolExecutor extends ThreadPoolExecutor {

    /* renamed from: a */
    public final Map<Worker, Boolean> f43212a;

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        if (runnable instanceof Worker) {
            this.f43212a.remove(runnable);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        if (runnable instanceof Worker) {
            this.f43212a.put((Worker) runnable, Boolean.TRUE);
        }
    }
}
