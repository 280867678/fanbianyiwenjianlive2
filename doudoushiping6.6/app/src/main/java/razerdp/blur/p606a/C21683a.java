package razerdp.blur.p606a;

import android.os.AsyncTask;
import android.os.Build;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: razerdp.blur.a.a */
/* loaded from: classes.dex */
public class C21683a {

    /* renamed from: a */
    private static ExecutorService f67345a;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f67345a = new ThreadPoolExecutor(availableProcessors, (availableProcessors * 2) + 1, 20L, TimeUnit.SECONDS, new SynchronousQueue());
    }

    /* renamed from: a */
    public static void m509a(Runnable runnable) {
        try {
            f67345a.execute(runnable);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static <Params, Progress, Result> void m510a(AsyncTask<Params, Progress, Result> asyncTask, Params... paramsArr) {
        if (Build.VERSION.SDK_INT >= 11) {
            asyncTask.executeOnExecutor(f67345a, paramsArr);
        } else {
            asyncTask.execute(paramsArr);
        }
    }
}
