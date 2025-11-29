package com.io.liquidlink.h;

import android.os.Handler;
import android.os.Looper;
import com.pm.liquidlink.b.c;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes6.dex */
public class b implements Runnable {
    private ThreadPoolExecutor a;
    private Callable b;
    private a c;
    private long d = 10;
    private Handler e = new Handler(Looper.getMainLooper());

    public b(ThreadPoolExecutor threadPoolExecutor, Callable callable, a aVar) {
        this.a = threadPoolExecutor;
        this.b = callable;
        this.c = aVar;
    }

    public void a(long j) {
        this.d = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.pm.liquidlink.b.b bVar;
        Future submit = this.a.submit(this.b);
        try {
            bVar = (com.pm.liquidlink.b.b) submit.get(this.d, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            submit.cancel(true);
            com.pm.liquidlink.b.b bVar2 = new com.pm.liquidlink.b.b(c.ERROR, -4);
            bVar2.b("request timeout : " + e.getMessage());
            bVar = bVar2;
        } catch (Exception e2) {
            bVar = new com.pm.liquidlink.b.b(c.ERROR, -2);
            bVar.b("request error : " + e2.getMessage());
        }
        this.e.post(new c(this, bVar));
    }
}
