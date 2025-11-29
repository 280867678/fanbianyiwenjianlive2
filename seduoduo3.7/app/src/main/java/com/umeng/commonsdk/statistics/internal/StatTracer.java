package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.statistics.common.MLog;

/* loaded from: classes2.dex */
public class StatTracer implements IRequestStat {

    /* renamed from: a */
    public static Context f34855a;

    /* renamed from: b */
    public final int f34856b;

    /* renamed from: c */
    public int f34857c;

    /* renamed from: d */
    public int f34858d;

    /* renamed from: e */
    public int f34859e;

    /* renamed from: f */
    public long f34860f;

    /* renamed from: g */
    public long f34861g;

    /* renamed from: h */
    public long f34862h;

    /* renamed from: com.umeng.commonsdk.statistics.internal.StatTracer$a */
    /* loaded from: classes2.dex */
    private static class C5069a {

        /* renamed from: a */
        public static final StatTracer f34863a = new StatTracer();
    }

    /* renamed from: a */
    public static StatTracer m6518a(Context context) {
        if (f34855a == null) {
            if (context != null) {
                f34855a = context.getApplicationContext();
            } else {
                MLog.m6627b("inside StatTracer. please check context. context must not be null!");
            }
        }
        return C5069a.f34863a;
    }

    /* renamed from: b */
    public void m6517b(boolean z) {
        this.f34857c++;
        if (z) {
            this.f34860f = this.f34861g;
        }
    }

    @Override // com.umeng.commonsdk.statistics.internal.IRequestStat
    /* renamed from: c */
    public void mo6497c() {
        m6515e();
    }

    /* renamed from: d */
    public final void m6516d() {
        SharedPreferences a = PreferenceWrapper.m6519a(f34855a);
        this.f34857c = a.getInt("successful_request", 0);
        this.f34858d = a.getInt("failed_requests ", 0);
        this.f34859e = a.getInt("last_request_spent_ms", 0);
        this.f34860f = a.getLong("last_request_time", 0L);
        this.f34861g = a.getLong("last_req", 0L);
    }

    /* renamed from: e */
    public void m6515e() {
        this.f34858d++;
    }

    /* renamed from: f */
    public void m6514f() {
        this.f34859e = (int) (System.currentTimeMillis() - this.f34861g);
    }

    /* renamed from: g */
    public void m6513g() {
        this.f34861g = System.currentTimeMillis();
    }

    /* renamed from: h */
    public void m6512h() {
        PreferenceWrapper.m6519a(f34855a).edit().putInt("successful_request", this.f34857c).putInt("failed_requests ", this.f34858d).putInt("last_request_spent_ms", this.f34859e).putLong("last_req", this.f34861g).putLong("last_request_time", this.f34860f).commit();
    }

    public StatTracer() {
        this.f34856b = 3600000;
        this.f34861g = 0L;
        this.f34862h = 0L;
        m6516d();
    }

    @Override // com.umeng.commonsdk.statistics.internal.IRequestStat
    /* renamed from: b */
    public void mo6498b() {
        m6513g();
    }

    @Override // com.umeng.commonsdk.statistics.internal.IRequestStat
    /* renamed from: a */
    public void mo6500a() {
        m6514f();
    }

    @Override // com.umeng.commonsdk.statistics.internal.IRequestStat
    /* renamed from: a */
    public void mo6499a(boolean z) {
        m6517b(z);
    }
}
