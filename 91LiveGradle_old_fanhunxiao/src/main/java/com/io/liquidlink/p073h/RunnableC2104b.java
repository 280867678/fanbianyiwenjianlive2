package com.io.liquidlink.p073h;

import android.os.Handler;
import android.os.Looper;
import com.pm.liquidlink.p088b.C2712b;
import com.pm.liquidlink.p088b.EnumC2713c;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.io.liquidlink.h.b */
public class RunnableC2104b implements Runnable {

    /* renamed from: a */
    private ThreadPoolExecutor f1533a;

    /* renamed from: b */
    private Callable f1534b;

    /* renamed from: c */
    private AbstractC2103a f1535c;

    /* renamed from: d */
    private long f1536d = 10;

    /* renamed from: e */
    private Handler f1537e = new Handler(Looper.getMainLooper());

    public RunnableC2104b(ThreadPoolExecutor threadPoolExecutor, Callable callable, AbstractC2103a aVar) {
        this.f1533a = threadPoolExecutor;
        this.f1534b = callable;
        this.f1535c = aVar;
    }

    /* renamed from: a */
    public void mo33492a(long j) {
        this.f1536d = j;
    }

    public void run() {
        C2712b bVar;
        Future submit = this.f1533a.submit(this.f1534b);
        try {
            bVar = (C2712b) submit.get(this.f1536d, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            submit.cancel(true);
            C2712b bVar2 = new C2712b(EnumC2713c.ERROR, -4);
            bVar2.mo39770b("request timeout : " + e.getMessage());
            bVar = bVar2;
        } catch (Exception e2) {
            bVar = new C2712b(EnumC2713c.ERROR, -2);
            bVar.mo39770b("request error : " + e2.getMessage());
        }
        this.f1537e.post(new RunnableC2105c(this, bVar));
    }
}
