package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.alipay.android.phone.mrpc.core.l */
/* loaded from: classes.dex */
public final class C1352l implements AbstractC1336ab {

    /* renamed from: b */
    private static C1352l f9407b;

    /* renamed from: i */
    private static final ThreadFactory f9408i = new ThreadFactoryC1354n();

    /* renamed from: a */
    Context f9409a;

    /* renamed from: e */
    private long f9412e;

    /* renamed from: f */
    private long f9413f;

    /* renamed from: g */
    private long f9414g;

    /* renamed from: h */
    private int f9415h;

    /* renamed from: d */
    private C1339b f9411d = C1339b.m29286a("android");

    /* renamed from: c */
    private ThreadPoolExecutor f9410c = new ThreadPoolExecutor(10, 11, 3, TimeUnit.SECONDS, new ArrayBlockingQueue(20), f9408i, new ThreadPoolExecutor.CallerRunsPolicy());

    private C1352l(Context context) {
        this.f9409a = context;
        try {
            this.f9410c.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f9409a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    /* renamed from: a */
    public static final C1352l m29263a(Context context) {
        C1352l lVar = f9407b;
        return lVar != null ? lVar : m29260b(context);
    }

    /* renamed from: b */
    private static final synchronized C1352l m29260b(Context context) {
        synchronized (C1352l.class) {
            if (f9407b != null) {
                return f9407b;
            }
            C1352l lVar = new C1352l(context);
            f9407b = lVar;
            return lVar;
        }
    }

    /* renamed from: a */
    public final C1339b m29265a() {
        return this.f9411d;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1336ab
    /* renamed from: a */
    public final Future<C1361u> mo29262a(AbstractC1360t tVar) {
        if (C1359s.m29227a(this.f9409a)) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Object[] objArr = new Object[9];
            objArr[0] = Integer.valueOf(this.f9410c.getActiveCount());
            objArr[1] = Long.valueOf(this.f9410c.getCompletedTaskCount());
            objArr[2] = Long.valueOf(this.f9410c.getTaskCount());
            long j = this.f9414g;
            long j2 = 0;
            objArr[3] = Long.valueOf(j == 0 ? 0L : ((this.f9412e * 1000) / j) >> 10);
            int i = this.f9415h;
            if (i != 0) {
                j2 = this.f9413f / i;
            }
            objArr[4] = Long.valueOf(j2);
            objArr[5] = Long.valueOf(this.f9412e);
            objArr[6] = Long.valueOf(this.f9413f);
            objArr[7] = Long.valueOf(this.f9414g);
            objArr[8] = Integer.valueOf(this.f9415h);
            String.format(str, objArr);
        }
        CallableC1357q qVar = new CallableC1357q(this, (C1355o) tVar);
        C1353m mVar = new C1353m(this, qVar, qVar);
        this.f9410c.execute(mVar);
        return mVar;
    }

    /* renamed from: a */
    public final void m29264a(long j) {
        this.f9412e += j;
    }

    /* renamed from: b */
    public final void m29261b(long j) {
        this.f9413f += j;
        this.f9415h++;
    }

    /* renamed from: c */
    public final void m29259c(long j) {
        this.f9414g += j;
    }
}
