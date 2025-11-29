package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.eclipsesource.p057v8.Platform;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.alipay.android.phone.mrpc.core.l */
public final class C0892l implements AbstractC0876ab {

    /* renamed from: b */
    private static C0892l f799b;

    /* renamed from: i */
    private static final ThreadFactory f800i = new ThreadFactoryC0894n();

    /* renamed from: a */
    Context f801a;

    /* renamed from: c */
    private ThreadPoolExecutor f802c = new ThreadPoolExecutor(10, 11, 3, TimeUnit.SECONDS, new ArrayBlockingQueue(20), f800i, new ThreadPoolExecutor.CallerRunsPolicy());

    /* renamed from: d */
    private C0879b f803d = C0879b.m863a(Platform.ANDROID);

    /* renamed from: e */
    private long f804e;

    /* renamed from: f */
    private long f805f;

    /* renamed from: g */
    private long f806g;

    /* renamed from: h */
    private int f807h;

    private C0892l(Context context) {
        this.f801a = context;
        try {
            this.f802c.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f801a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    /* renamed from: a */
    public static final C0892l m891a(Context context) {
        C0892l lVar = f799b;
        return lVar != null ? lVar : m892b(context);
    }

    /* renamed from: b */
    private static final synchronized C0892l m892b(Context context) {
        synchronized (C0892l.class) {
            if (f799b != null) {
                return f799b;
            }
            C0892l lVar = new C0892l(context);
            f799b = lVar;
            return lVar;
        }
    }

    /* renamed from: a */
    public final C0879b mo12554a() {
        return this.f803d;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0876ab
    /* renamed from: a */
    public final Future<C0901u> mo12527a(AbstractC0900t tVar) {
        if (C0899s.m929a(this.f801a)) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Object[] objArr = new Object[9];
            objArr[0] = Integer.valueOf(this.f802c.getActiveCount());
            objArr[1] = Long.valueOf(this.f802c.getCompletedTaskCount());
            objArr[2] = Long.valueOf(this.f802c.getTaskCount());
            long j = this.f806g;
            long j2 = 0;
            objArr[3] = Long.valueOf(j == 0 ? 0 : ((this.f804e * 1000) / j) >> 10);
            int i = this.f807h;
            if (i != 0) {
                j2 = this.f805f / ((long) i);
            }
            objArr[4] = Long.valueOf(j2);
            objArr[5] = Long.valueOf(this.f804e);
            objArr[6] = Long.valueOf(this.f805f);
            objArr[7] = Long.valueOf(this.f806g);
            objArr[8] = Integer.valueOf(this.f807h);
            String.format(str, objArr);
        }
        CallableC0897q qVar = new CallableC0897q(this, (C0895o) tVar);
        C0893m mVar = new C0893m(this, qVar, qVar);
        this.f802c.execute(mVar);
        return mVar;
    }

    /* renamed from: a */
    public final void mo12555a(long j) {
        this.f804e += j;
    }

    /* renamed from: b */
    public final void mo12556b(long j) {
        this.f805f += j;
        this.f807h++;
    }

    /* renamed from: c */
    public final void mo12557c(long j) {
        this.f806g += j;
    }
}
