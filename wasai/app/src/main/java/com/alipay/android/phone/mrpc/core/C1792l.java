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
public final class C1792l implements AbstractC1776ab {

    /* renamed from: b */
    private static C1792l f8001b;

    /* renamed from: i */
    private static final ThreadFactory f8002i = new ThreadFactoryC1794n();

    /* renamed from: a */
    Context f8003a;

    /* renamed from: e */
    private long f8006e;

    /* renamed from: f */
    private long f8007f;

    /* renamed from: g */
    private long f8008g;

    /* renamed from: h */
    private int f8009h;

    /* renamed from: d */
    private C1779b f8005d = C1779b.m16801a("android");

    /* renamed from: c */
    private ThreadPoolExecutor f8004c = new ThreadPoolExecutor(10, 11, 3, TimeUnit.SECONDS, new ArrayBlockingQueue(20), f8002i, new ThreadPoolExecutor.CallerRunsPolicy());

    private C1792l(Context context) {
        this.f8003a = context;
        try {
            this.f8004c.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f8003a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    /* renamed from: a */
    public static final C1792l m16778a(Context context) {
        C1792l lVar = f8001b;
        return lVar != null ? lVar : m16775b(context);
    }

    /* renamed from: b */
    private static final synchronized C1792l m16775b(Context context) {
        synchronized (C1792l.class) {
            if (f8001b != null) {
                return f8001b;
            }
            C1792l lVar = new C1792l(context);
            f8001b = lVar;
            return lVar;
        }
    }

    /* renamed from: a */
    public final C1779b m16780a() {
        return this.f8005d;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1776ab
    /* renamed from: a */
    public final Future<C1801u> mo16777a(AbstractC1800t tVar) {
        if (C1799s.m16742a(this.f8003a)) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Object[] objArr = new Object[9];
            objArr[0] = Integer.valueOf(this.f8004c.getActiveCount());
            objArr[1] = Long.valueOf(this.f8004c.getCompletedTaskCount());
            objArr[2] = Long.valueOf(this.f8004c.getTaskCount());
            long j = this.f8008g;
            long j2 = 0;
            objArr[3] = Long.valueOf(j == 0 ? 0L : ((this.f8006e * 1000) / j) >> 10);
            int i = this.f8009h;
            if (i != 0) {
                j2 = this.f8007f / i;
            }
            objArr[4] = Long.valueOf(j2);
            objArr[5] = Long.valueOf(this.f8006e);
            objArr[6] = Long.valueOf(this.f8007f);
            objArr[7] = Long.valueOf(this.f8008g);
            objArr[8] = Integer.valueOf(this.f8009h);
            String.format(str, objArr);
        }
        CallableC1797q qVar = new CallableC1797q(this, (C1795o) tVar);
        C1793m mVar = new C1793m(this, qVar, qVar);
        this.f8004c.execute(mVar);
        return mVar;
    }

    /* renamed from: a */
    public final void m16779a(long j) {
        this.f8006e += j;
    }

    /* renamed from: b */
    public final void m16776b(long j) {
        this.f8007f += j;
        this.f8009h++;
    }

    /* renamed from: c */
    public final void m16774c(long j) {
        this.f8008g += j;
    }
}
