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
public final class C1564l implements AbstractC1548ab {

    /* renamed from: b */
    private static C1564l f10937b;

    /* renamed from: i */
    private static final ThreadFactory f10938i = new ThreadFactoryC1566n();

    /* renamed from: a */
    Context f10939a;

    /* renamed from: e */
    private long f10942e;

    /* renamed from: f */
    private long f10943f;

    /* renamed from: g */
    private long f10944g;

    /* renamed from: h */
    private int f10945h;

    /* renamed from: d */
    private C1551b f10941d = C1551b.m33130a("android");

    /* renamed from: c */
    private ThreadPoolExecutor f10940c = new ThreadPoolExecutor(10, 11, 3, TimeUnit.SECONDS, new ArrayBlockingQueue(20), f10938i, new ThreadPoolExecutor.CallerRunsPolicy());

    private C1564l(Context context) {
        this.f10939a = context;
        try {
            this.f10940c.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f10939a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    /* renamed from: a */
    public static final C1564l m33107a(Context context) {
        C1564l lVar = f10937b;
        return lVar != null ? lVar : m33104b(context);
    }

    /* renamed from: b */
    private static final synchronized C1564l m33104b(Context context) {
        synchronized (C1564l.class) {
            if (f10937b != null) {
                return f10937b;
            }
            C1564l lVar = new C1564l(context);
            f10937b = lVar;
            return lVar;
        }
    }

    /* renamed from: a */
    public final C1551b m33109a() {
        return this.f10941d;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1548ab
    /* renamed from: a */
    public final Future<C1573u> mo33106a(AbstractC1572t tVar) {
        if (C1571s.m33071a(this.f10939a)) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Object[] objArr = new Object[9];
            objArr[0] = Integer.valueOf(this.f10940c.getActiveCount());
            objArr[1] = Long.valueOf(this.f10940c.getCompletedTaskCount());
            objArr[2] = Long.valueOf(this.f10940c.getTaskCount());
            long j = this.f10944g;
            long j2 = 0;
            objArr[3] = Long.valueOf(j == 0 ? 0L : ((this.f10942e * 1000) / j) >> 10);
            int i = this.f10945h;
            if (i != 0) {
                j2 = this.f10943f / i;
            }
            objArr[4] = Long.valueOf(j2);
            objArr[5] = Long.valueOf(this.f10942e);
            objArr[6] = Long.valueOf(this.f10943f);
            objArr[7] = Long.valueOf(this.f10944g);
            objArr[8] = Integer.valueOf(this.f10945h);
            String.format(str, objArr);
        }
        CallableC1569q qVar = new CallableC1569q(this, (C1567o) tVar);
        C1565m mVar = new C1565m(this, qVar, qVar);
        this.f10940c.execute(mVar);
        return mVar;
    }

    /* renamed from: a */
    public final void m33108a(long j) {
        this.f10942e += j;
    }

    /* renamed from: b */
    public final void m33105b(long j) {
        this.f10943f += j;
        this.f10945h++;
    }

    /* renamed from: c */
    public final void m33103c(long j) {
        this.f10944g += j;
    }
}
