package e.a.r.a.a;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferService;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtilityOptions;
import e.a.o.c;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: TransferThreadPool.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public static final c f7696a = LogFactory.a(TransferService.class);

    /* renamed from: b  reason: collision with root package name */
    public static ExecutorService f7697b;

    /* renamed from: c  reason: collision with root package name */
    public static ExecutorService f7698c;

    public static <T> Future<T> a(Callable<T> callable) {
        b(TransferUtilityOptions.getDefaultThreadPoolSize());
        if (callable instanceof l) {
            return f7698c.submit(callable);
        }
        return f7697b.submit(callable);
    }

    public static synchronized void b(int i2) {
        synchronized (j.class) {
            f7696a.a("Initializing the thread pool of size: " + i2);
            double d2 = i2;
            Double.isNaN(d2);
            int max = Math.max((int) Math.ceil(d2 / 2.0d), 1);
            if (f7697b == null) {
                f7697b = a(max);
            }
            if (f7698c == null) {
                f7698c = a(max);
            }
        }
    }

    public static ExecutorService a(int i2) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i2, i2, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
