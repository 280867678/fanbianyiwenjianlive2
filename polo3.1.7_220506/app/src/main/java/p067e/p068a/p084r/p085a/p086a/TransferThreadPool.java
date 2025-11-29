package p067e.p068a.p084r.p085a.p086a;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferService;
import com.amazonaws.mobileconnectors.p009s3.transferutility.TransferUtilityOptions;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p067e.p068a.p075o.Log;

/* renamed from: e.a.r.a.a.j */
/* loaded from: classes.dex */
public class TransferThreadPool {

    /* renamed from: a */
    public static final Log f11938a = LogFactory.m21444a(TransferService.class);

    /* renamed from: b */
    public static ExecutorService f11939b;

    /* renamed from: c */
    public static ExecutorService f11940c;

    /* renamed from: a */
    public static <T> Future<T> m10703a(Callable<T> callable) {
        m10702b(TransferUtilityOptions.getDefaultThreadPoolSize());
        if (callable instanceof UploadPartTask) {
            return f11940c.submit(callable);
        }
        return f11939b.submit(callable);
    }

    /* renamed from: b */
    public static synchronized void m10702b(int i) {
        synchronized (TransferThreadPool.class) {
            f11938a.mo10792a("Initializing the thread pool of size: " + i);
            double d = i;
            Double.isNaN(d);
            int max = Math.max((int) Math.ceil(d / 2.0d), 1);
            if (f11939b == null) {
                f11939b = m10704a(max);
            }
            if (f11940c == null) {
                f11940c = m10704a(max);
            }
        }
    }

    /* renamed from: a */
    public static ExecutorService m10704a(int i) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
