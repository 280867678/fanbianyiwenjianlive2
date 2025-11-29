package com.umeng.commonsdk.statistics.p409c;

import android.content.Context;
import android.content.SharedPreferences;
import com.blankj.utilcode.p116a.C3550e;
import com.umeng.commonsdk.statistics.p407a.C16115d;

/* renamed from: com.umeng.commonsdk.statistics.c.b */
/* loaded from: classes3.dex */
public class C16166b implements AbstractC16173e {

    /* renamed from: h */
    private static final String f50292h = "successful_request";

    /* renamed from: i */
    private static final String f50293i = "failed_requests ";

    /* renamed from: j */
    private static final String f50294j = "last_request_spent_ms";

    /* renamed from: k */
    private static final String f50295k = "last_request_time";

    /* renamed from: l */
    private static final String f50296l = "first_activate_time";

    /* renamed from: m */
    private static final String f50297m = "last_req";

    /* renamed from: n */
    private static Context f50298n;

    /* renamed from: a */
    public int f50299a;

    /* renamed from: b */
    public int f50300b;

    /* renamed from: c */
    public long f50301c;

    /* renamed from: d */
    private final int f50302d;

    /* renamed from: e */
    private int f50303e;

    /* renamed from: f */
    private long f50304f;

    /* renamed from: g */
    private long f50305g;

    private C16166b() {
        this.f50302d = C3550e.f10644d;
        this.f50304f = 0L;
        this.f50305g = 0L;
        m23785l();
    }

    /* renamed from: com.umeng.commonsdk.statistics.c.b$a */
    /* loaded from: classes3.dex */
    private static class C16168a {

        /* renamed from: a */
        public static final C16166b f50306a = new C16166b();

        private C16168a() {
        }
    }

    /* renamed from: a */
    public static C16166b m23794a(Context context) {
        if (f50298n == null) {
            if (context != null) {
                f50298n = context.getApplicationContext();
            } else {
                C16115d.m23949e("inside StatTracer. please check context. context must not be null!");
            }
        }
        return C16168a.f50306a;
    }

    /* renamed from: l */
    private void m23785l() {
        SharedPreferences a = C16165a.m23797a(f50298n);
        this.f50299a = a.getInt(f50292h, 0);
        this.f50300b = a.getInt(f50293i, 0);
        this.f50303e = a.getInt(f50294j, 0);
        this.f50301c = a.getLong(f50295k, 0L);
        this.f50304f = a.getLong(f50297m, 0L);
    }

    /* renamed from: a */
    public int m23795a() {
        int i = this.f50303e;
        return i > 3600000 ? C3550e.f10644d : i;
    }

    /* renamed from: b */
    public boolean m23792b() {
        return this.f50301c == 0;
    }

    /* renamed from: a */
    public void m23793a(boolean z) {
        this.f50299a++;
        if (z) {
            this.f50301c = this.f50304f;
        }
    }

    /* renamed from: c */
    public void m23791c() {
        this.f50300b++;
    }

    /* renamed from: d */
    public void m23790d() {
        this.f50304f = System.currentTimeMillis();
    }

    /* renamed from: e */
    public void m23789e() {
        this.f50303e = (int) (System.currentTimeMillis() - this.f50304f);
    }

    /* renamed from: f */
    public void m23788f() {
        C16165a.m23797a(f50298n).edit().putInt(f50292h, this.f50299a).putInt(f50293i, this.f50300b).putInt(f50294j, this.f50303e).putLong(f50297m, this.f50304f).putLong(f50295k, this.f50301c).commit();
    }

    /* renamed from: g */
    public long m23787g() {
        SharedPreferences a = C16165a.m23797a(f50298n);
        this.f50305g = C16165a.m23797a(f50298n).getLong(f50296l, 0L);
        if (this.f50305g == 0) {
            this.f50305g = System.currentTimeMillis();
            a.edit().putLong(f50296l, this.f50305g).commit();
        }
        return this.f50305g;
    }

    /* renamed from: h */
    public long m23786h() {
        return this.f50304f;
    }

    @Override // com.umeng.commonsdk.statistics.p409c.AbstractC16173e
    /* renamed from: i */
    public void mo23774i() {
        m23790d();
    }

    @Override // com.umeng.commonsdk.statistics.p409c.AbstractC16173e
    /* renamed from: j */
    public void mo23773j() {
        m23789e();
    }

    @Override // com.umeng.commonsdk.statistics.p409c.AbstractC16173e
    /* renamed from: b */
    public void mo23775b(boolean z) {
        m23793a(z);
    }

    @Override // com.umeng.commonsdk.statistics.p409c.AbstractC16173e
    /* renamed from: k */
    public void mo23772k() {
        m23791c();
    }
}
