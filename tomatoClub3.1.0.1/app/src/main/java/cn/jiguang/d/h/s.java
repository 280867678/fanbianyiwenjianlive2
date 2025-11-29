package cn.jiguang.d.h;

import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
abstract class s {
    private ExecutorService a;

    abstract ExecutorService a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ExecutorService a(boolean z) {
        ExecutorService executorService = this.a;
        if (executorService == null || executorService.isShutdown()) {
            this.a = a();
        }
        return this.a;
    }
}
