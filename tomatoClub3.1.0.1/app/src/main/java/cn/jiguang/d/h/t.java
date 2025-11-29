package cn.jiguang.d.h;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class t {
    public static void a(ExecutorService executorService) {
        if (executorService != null) {
            try {
                executorService.shutdown();
                if (!executorService.awaitTermination(100L, TimeUnit.MILLISECONDS)) {
                    executorService.shutdownNow();
                    executorService.awaitTermination(100L, TimeUnit.MILLISECONDS);
                }
            } catch (InterruptedException unused) {
                executorService.shutdownNow();
                Thread.currentThread().interrupt();
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
        r0 = ((cn.jiguang.d.h.v) r3).a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(ExecutorService executorService, w wVar) {
        int i;
        if (executorService instanceof ThreadPoolExecutor) {
            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
            if (threadPoolExecutor.getQueue().size() > 30) {
                threadPoolExecutor.getPoolSize();
            }
        }
        if ((executorService instanceof v) && i > 0) {
            wVar.a = i;
        }
        executorService.execute(wVar);
    }
}
