package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.eclipsesource.p029v8.Platform;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.alipay.android.phone.mrpc.core.l */
/* loaded from: classes.dex */
public final class C0938l implements AbstractC0922ab {

    /* renamed from: b */
    private static C0938l f132b;

    /* renamed from: i */
    private static final ThreadFactory f133i = new ThreadFactoryC0940n();

    /* renamed from: a */
    Context f134a;

    /* renamed from: e */
    private long f137e;

    /* renamed from: f */
    private long f138f;

    /* renamed from: g */
    private long f139g;

    /* renamed from: h */
    private int f140h;

    /* renamed from: d */
    private C0925b f136d = C0925b.m2609a(Platform.ANDROID);

    /* renamed from: c */
    private ThreadPoolExecutor f135c = new ThreadPoolExecutor(10, 11, 3, TimeUnit.SECONDS, new ArrayBlockingQueue(20), f133i, new ThreadPoolExecutor.CallerRunsPolicy());

    private C0938l(Context context) {
        this.f134a = context;
        try {
            this.f135c.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f134a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    /* renamed from: a */
    public static final C0938l m2586a(Context context) {
        C0938l lVar = f132b;
        return lVar != null ? lVar : m2583b(context);
    }

    /* renamed from: b */
    private static final synchronized C0938l m2583b(Context context) {
        synchronized (C0938l.class) {
            if (f132b != null) {
                return f132b;
            }
            C0938l lVar = new C0938l(context);
            f132b = lVar;
            return lVar;
        }
    }

    /* renamed from: a */
    public final C0925b m2588a() {
        return this.f136d;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0922ab
    /* renamed from: a */
    public final Future<C0947u> mo2585a(AbstractC0946t tVar) {
        if (C0945s.m2550a(this.f134a)) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Object[] objArr = new Object[9];
            objArr[0] = Integer.valueOf(this.f135c.getActiveCount());
            objArr[1] = Long.valueOf(this.f135c.getCompletedTaskCount());
            objArr[2] = Long.valueOf(this.f135c.getTaskCount());
            long j = this.f139g;
            long j2 = 0;
            objArr[3] = Long.valueOf(j == 0 ? 0L : ((this.f137e * 1000) / j) >> 10);
            int i = this.f140h;
            if (i != 0) {
                j2 = this.f138f / i;
            }
            objArr[4] = Long.valueOf(j2);
            objArr[5] = Long.valueOf(this.f137e);
            objArr[6] = Long.valueOf(this.f138f);
            objArr[7] = Long.valueOf(this.f139g);
            objArr[8] = Integer.valueOf(this.f140h);
            String.format(str, objArr);
        }
        CallableC0943q qVar = new CallableC0943q(this, (C0941o) tVar);
        C0939m mVar = new C0939m(this, qVar, qVar);
        this.f135c.execute(mVar);
        return mVar;
    }

    /* renamed from: a */
    public final void m2587a(long j) {
        this.f137e += j;
    }

    /* renamed from: b */
    public final void m2584b(long j) {
        this.f138f += j;
        this.f140h++;
    }

    /* renamed from: c */
    public final void m2582c(long j) {
        this.f139g += j;
    }
}
