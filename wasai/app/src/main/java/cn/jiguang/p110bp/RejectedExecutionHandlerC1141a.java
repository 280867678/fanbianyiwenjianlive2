package cn.jiguang.p110bp;

import cn.jiguang.p097bc.C1037c;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.jiguang.bp.a */
/* loaded from: classes.dex */
public class RejectedExecutionHandlerC1141a implements RejectedExecutionHandler {

    /* renamed from: a */
    private int f5975a;

    /* renamed from: b */
    private String f5976b;

    /* renamed from: c */
    private ThreadPoolExecutor f5977c;

    /* renamed from: d */
    private LinkedBlockingQueue<Runnable> f5978d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RejectedExecutionHandlerC1141a(String str, int i) {
        this.f5976b = str;
        if (i <= 0) {
            this.f5975a = 3;
        }
        this.f5975a = i;
    }

    @Override // java.util.concurrent.RejectedExecutionHandler
    public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        C1037c.m20344c("JRejectedExecutionHandler", "poolName: " + this.f5976b + ", Exceeded ThreadPoolExecutor pool size");
        if (this.f5977c == null) {
            synchronized (this) {
                if (this.f5977c == null) {
                    this.f5978d = new LinkedBlockingQueue<>();
                    int i = this.f5975a;
                    int i2 = this.f5975a;
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    LinkedBlockingQueue<Runnable> linkedBlockingQueue = this.f5978d;
                    this.f5977c = new ThreadPoolExecutor(i, i2, 3L, timeUnit, linkedBlockingQueue, new ThreadFactoryC1145c(this.f5976b + "_rjt"));
                    this.f5977c.allowCoreThreadTimeOut(true);
                }
            }
        }
        this.f5977c.execute(runnable);
    }
}
