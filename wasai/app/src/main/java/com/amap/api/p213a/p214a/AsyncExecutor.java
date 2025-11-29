package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.ia */
/* loaded from: classes.dex */
final class AsyncExecutor implements Runnable {
    /* JADX INFO: Access modifiers changed from: package-private */
    public AsyncExecutor(IExecutor icVar) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Thread.sleep(5000L);
        } catch (InterruptedException unused) {
        }
    }
}
