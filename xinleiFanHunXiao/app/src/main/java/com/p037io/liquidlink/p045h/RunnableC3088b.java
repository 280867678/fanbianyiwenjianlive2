package com.p037io.liquidlink.p045h;

import android.os.Handler;
import android.os.Looper;
import com.p054pm.liquidlink.p056b.C3584b;
import com.p054pm.liquidlink.p056b.EnumC3585c;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.io.liquidlink.h.b */
/* loaded from: classes6.dex */
public class RunnableC3088b implements Runnable {

    /* renamed from: a */
    private ThreadPoolExecutor f1371a;

    /* renamed from: b */
    private Callable f1372b;

    /* renamed from: c */
    private AbstractC3087a f1373c;

    /* renamed from: d */
    private long f1374d = 10;

    /* renamed from: e */
    private Handler f1375e = new Handler(Looper.getMainLooper());

    public RunnableC3088b(ThreadPoolExecutor threadPoolExecutor, Callable callable, AbstractC3087a aVar) {
        this.f1371a = threadPoolExecutor;
        this.f1372b = callable;
        this.f1373c = aVar;
    }

    /* renamed from: a */
    public void m1460a(long j) {
        this.f1374d = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        C3584b bVar;
        Future submit = this.f1371a.submit(this.f1372b);
        try {
            bVar = (C3584b) submit.get(this.f1374d, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            submit.cancel(true);
            C3584b bVar2 = new C3584b(EnumC3585c.ERROR, -4);
            bVar2.m1399b("request timeout : " + e.getMessage());
            bVar = bVar2;
        } catch (Exception e2) {
            bVar = new C3584b(EnumC3585c.ERROR, -2);
            bVar.m1399b("request error : " + e2.getMessage());
        }
        this.f1375e.post(new RunnableC3089c(this, bVar));
    }
}
