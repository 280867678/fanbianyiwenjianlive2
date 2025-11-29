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
public final class C2515l implements AbstractC2499ab {

    /* renamed from: b */
    public static C2515l f8650b;

    /* renamed from: i */
    public static final ThreadFactory f8651i = new ThreadFactoryC2517n();

    /* renamed from: a */
    public Context f8652a;

    /* renamed from: e */
    public long f8655e;

    /* renamed from: f */
    public long f8656f;

    /* renamed from: g */
    public long f8657g;

    /* renamed from: h */
    public int f8658h;

    /* renamed from: d */
    public C2502b f8654d = C2502b.m35893a("android");

    /* renamed from: c */
    public ThreadPoolExecutor f8653c = new ThreadPoolExecutor(10, 11, 3, TimeUnit.SECONDS, new ArrayBlockingQueue(20), f8651i, new ThreadPoolExecutor.CallerRunsPolicy());

    public C2515l(Context context) {
        this.f8652a = context;
        try {
            this.f8653c.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f8652a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    /* renamed from: a */
    public static final C2515l m35870a(Context context) {
        C2515l lVar = f8650b;
        return lVar != null ? lVar : m35867b(context);
    }

    /* renamed from: b */
    public static final synchronized C2515l m35867b(Context context) {
        synchronized (C2515l.class) {
            if (f8650b != null) {
                return f8650b;
            }
            C2515l lVar = new C2515l(context);
            f8650b = lVar;
            return lVar;
        }
    }

    /* renamed from: a */
    public final C2502b m35872a() {
        return this.f8654d;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2499ab
    /* renamed from: a */
    public final Future<C2524u> mo35869a(AbstractC2523t tVar) {
        if (C2522s.m35834a(this.f8652a)) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Object[] objArr = new Object[9];
            objArr[0] = Integer.valueOf(this.f8653c.getActiveCount());
            objArr[1] = Long.valueOf(this.f8653c.getCompletedTaskCount());
            objArr[2] = Long.valueOf(this.f8653c.getTaskCount());
            long j = this.f8657g;
            long j2 = 0;
            objArr[3] = Long.valueOf(j == 0 ? 0L : ((this.f8655e * 1000) / j) >> 10);
            int i = this.f8658h;
            if (i != 0) {
                j2 = this.f8656f / i;
            }
            objArr[4] = Long.valueOf(j2);
            objArr[5] = Long.valueOf(this.f8655e);
            objArr[6] = Long.valueOf(this.f8656f);
            objArr[7] = Long.valueOf(this.f8657g);
            objArr[8] = Integer.valueOf(this.f8658h);
            String.format(str, objArr);
        }
        CallableC2520q qVar = new CallableC2520q(this, (C2518o) tVar);
        C2516m mVar = new C2516m(this, qVar, qVar);
        this.f8653c.execute(mVar);
        return mVar;
    }

    /* renamed from: a */
    public final void m35871a(long j) {
        this.f8655e += j;
    }

    /* renamed from: b */
    public final void m35868b(long j) {
        this.f8656f += j;
        this.f8658h++;
    }

    /* renamed from: c */
    public final void m35866c(long j) {
        this.f8657g += j;
    }
}
