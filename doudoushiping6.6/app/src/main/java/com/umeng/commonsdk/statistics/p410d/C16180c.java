package com.umeng.commonsdk.statistics.p410d;

import android.content.Context;
import com.tomatolive.library.utils.DateUtils;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.commonsdk.statistics.C16177d;
import com.umeng.commonsdk.statistics.p407a.C16112a;
import com.umeng.commonsdk.statistics.p407a.C16134i;
import com.umeng.commonsdk.statistics.p408b.C16140a;
import com.umeng.commonsdk.statistics.p408b.C16141b;
import com.umeng.commonsdk.statistics.p409c.AbstractC16176g;
import com.umeng.commonsdk.statistics.p409c.C16166b;

/* renamed from: com.umeng.commonsdk.statistics.d.c */
/* loaded from: classes3.dex */
public class C16180c implements AbstractC16176g {

    /* renamed from: s */
    private static C16180c f50339s;

    /* renamed from: j */
    private C16134i f50349j;

    /* renamed from: k */
    private C16166b f50350k;

    /* renamed from: r */
    private Context f50357r;

    /* renamed from: a */
    private final int f50340a = 360;

    /* renamed from: b */
    private final int f50341b = 36;

    /* renamed from: c */
    private final int f50342c = 1;

    /* renamed from: d */
    private final int f50343d = 1800;

    /* renamed from: e */
    private final long f50344e = DateUtils.ONE_HOUR_MILLIONS;

    /* renamed from: f */
    private final long f50345f = 1296000000;

    /* renamed from: g */
    private final long f50346g = 129600000;

    /* renamed from: h */
    private final int f50347h = 1800000;

    /* renamed from: i */
    private final int f50348i = 10;

    /* renamed from: l */
    private long f50351l = 1296000000;

    /* renamed from: m */
    private int f50352m = 10;

    /* renamed from: n */
    private long f50353n = 0;

    /* renamed from: o */
    private long f50354o = 0;

    /* renamed from: p */
    private boolean f50355p = false;

    /* renamed from: q */
    private Object f50356q = new Object();

    /* renamed from: a */
    public static synchronized C16180c m23746a(Context context, C16166b bVar) {
        C16180c cVar;
        synchronized (C16180c.class) {
            if (f50339s == null) {
                f50339s = new C16180c(context, bVar);
                f50339s.mo23725a(C16141b.m23858a(context).m23851b());
            }
            cVar = f50339s;
        }
        return cVar;
    }

    private C16180c(Context context, C16166b bVar) {
        this.f50357r = context;
        this.f50349j = C16134i.m23920a(context);
        this.f50350k = bVar;
    }

    /* renamed from: a */
    public boolean m23747a() {
        if (this.f50349j.m23916c() || this.f50350k.m23792b()) {
            return false;
        }
        synchronized (this.f50356q) {
            if (this.f50355p) {
                return false;
            }
            long currentTimeMillis = System.currentTimeMillis() - this.f50350k.m23786h();
            if (currentTimeMillis > this.f50351l) {
                String a = C16140a.m23870a(this.f50357r);
                synchronized (this.f50356q) {
                    this.f50353n = C16112a.m24047a(this.f50352m, a);
                    this.f50354o = currentTimeMillis;
                    this.f50355p = true;
                }
                return true;
            } else if (currentTimeMillis <= 129600000) {
                return false;
            } else {
                synchronized (this.f50356q) {
                    this.f50353n = 0L;
                    this.f50354o = currentTimeMillis;
                    this.f50355p = true;
                }
                return true;
            }
        }
    }

    /* renamed from: b */
    public boolean m23745b() {
        boolean z;
        synchronized (this.f50356q) {
            z = this.f50355p;
        }
        return z;
    }

    /* renamed from: c */
    public void m23744c() {
        synchronized (this.f50356q) {
            this.f50355p = false;
        }
    }

    /* renamed from: d */
    public long m23743d() {
        long j;
        synchronized (this.f50356q) {
            j = this.f50353n;
        }
        return j;
    }

    /* renamed from: e */
    public long m23742e() {
        return this.f50354o;
    }

    @Override // com.umeng.commonsdk.statistics.p409c.AbstractC16176g
    /* renamed from: a */
    public void mo23725a(C16141b.C16142a aVar) {
        int i = 360;
        int intValue = Integer.valueOf(aVar.m23839a("latent_hours", String.valueOf(360))).intValue();
        if (intValue > 36) {
            i = intValue;
        }
        this.f50351l = i * DateUtils.ONE_HOUR_MILLIONS;
        int intValue2 = Integer.valueOf(aVar.m23839a(C16041ao.f49871ax, "0")).intValue();
        if (intValue2 < 1 || intValue2 > 1800) {
            intValue2 = 0;
        }
        if (intValue2 != 0) {
            this.f50352m = intValue2;
        } else if (C16177d.f50319c <= 0 || C16177d.f50319c > 1800000) {
            this.f50352m = 10;
        } else {
            this.f50352m = C16177d.f50319c;
        }
    }
}
