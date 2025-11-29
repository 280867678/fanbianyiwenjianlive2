package e.t.a.h.f.k.y.b.d;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ThreadPoolManager.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static ExecutorService f13798a;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f13798a = new ThreadPoolExecutor(availableProcessors, (availableProcessors * 2) + 1, 20L, TimeUnit.SECONDS, new SynchronousQueue());
    }

    public static void a(Runnable runnable) {
        try {
            f13798a.execute(runnable);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
