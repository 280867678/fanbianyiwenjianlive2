package p067e.p304t.p305a.p316h.p328f.p352k.p423y.p425b.p426d;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: e.t.a.h.f.k.y.b.d.a */
/* loaded from: classes2.dex */
public class ThreadPoolManager {

    /* renamed from: a */
    public static ExecutorService f19988a;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f19988a = new ThreadPoolExecutor(availableProcessors, (availableProcessors * 2) + 1, 20L, TimeUnit.SECONDS, new SynchronousQueue());
    }

    /* renamed from: a */
    public static void m1699a(Runnable runnable) {
        try {
            f19988a.execute(runnable);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
