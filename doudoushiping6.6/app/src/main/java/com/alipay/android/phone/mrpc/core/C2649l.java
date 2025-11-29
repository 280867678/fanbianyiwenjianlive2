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
/* loaded from: classes2.dex */
public final class C2649l implements AbstractC2633ab {

    /* renamed from: b */
    private static C2649l f5179b;

    /* renamed from: i */
    private static final ThreadFactory f5180i = new ThreadFactoryC2651n();

    /* renamed from: a */
    Context f5181a;

    /* renamed from: e */
    private long f5184e;

    /* renamed from: f */
    private long f5185f;

    /* renamed from: g */
    private long f5186g;

    /* renamed from: h */
    private int f5187h;

    /* renamed from: d */
    private C2636b f5183d = C2636b.m67176a("android");

    /* renamed from: c */
    private ThreadPoolExecutor f5182c = new ThreadPoolExecutor(10, 11, 3, TimeUnit.SECONDS, new ArrayBlockingQueue(20), f5180i, new ThreadPoolExecutor.CallerRunsPolicy());

    private C2649l(Context context) {
        this.f5181a = context;
        try {
            this.f5182c.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f5181a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    /* renamed from: a */
    public static final C2649l m67153a(Context context) {
        C2649l lVar = f5179b;
        return lVar != null ? lVar : m67150b(context);
    }

    /* renamed from: b */
    private static final synchronized C2649l m67150b(Context context) {
        synchronized (C2649l.class) {
            if (f5179b != null) {
                return f5179b;
            }
            C2649l lVar = new C2649l(context);
            f5179b = lVar;
            return lVar;
        }
    }

    /* renamed from: a */
    public final C2636b m67155a() {
        return this.f5183d;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2633ab
    /* renamed from: a */
    public final Future<C2658u> mo67152a(AbstractC2657t tVar) {
        if (C2656s.m67117a(this.f5181a)) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Object[] objArr = new Object[9];
            objArr[0] = Integer.valueOf(this.f5182c.getActiveCount());
            objArr[1] = Long.valueOf(this.f5182c.getCompletedTaskCount());
            objArr[2] = Long.valueOf(this.f5182c.getTaskCount());
            long j = this.f5186g;
            long j2 = 0;
            objArr[3] = Long.valueOf(j == 0 ? 0L : ((this.f5184e * 1000) / j) >> 10);
            int i = this.f5187h;
            if (i != 0) {
                j2 = this.f5185f / i;
            }
            objArr[4] = Long.valueOf(j2);
            objArr[5] = Long.valueOf(this.f5184e);
            objArr[6] = Long.valueOf(this.f5185f);
            objArr[7] = Long.valueOf(this.f5186g);
            objArr[8] = Integer.valueOf(this.f5187h);
            String.format(str, objArr);
        }
        CallableC2654q qVar = new CallableC2654q(this, (C2652o) tVar);
        C2650m mVar = new C2650m(this, qVar, qVar);
        this.f5182c.execute(mVar);
        return mVar;
    }

    /* renamed from: a */
    public final void m67154a(long j) {
        this.f5184e += j;
    }

    /* renamed from: b */
    public final void m67151b(long j) {
        this.f5185f += j;
        this.f5187h++;
    }

    /* renamed from: c */
    public final void m67149c(long j) {
        this.f5186g += j;
    }
}
