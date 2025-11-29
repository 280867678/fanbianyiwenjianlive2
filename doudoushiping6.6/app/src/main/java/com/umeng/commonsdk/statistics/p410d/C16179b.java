package com.umeng.commonsdk.statistics.p410d;

import android.content.Context;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.statistics.p408b.C16141b;
import com.umeng.commonsdk.statistics.p409c.AbstractC16176g;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: com.umeng.commonsdk.statistics.d.b */
/* loaded from: classes3.dex */
public class C16179b implements AbstractC16176g {

    /* renamed from: a */
    private static final int f50330a = 0;

    /* renamed from: b */
    private static final int f50331b = 1;

    /* renamed from: c */
    private static final int f50332c = 2;

    /* renamed from: d */
    private static final int f50333d = 3;

    /* renamed from: e */
    private static final long f50334e = 14400000;

    /* renamed from: f */
    private static final long f50335f = 28800000;

    /* renamed from: g */
    private static final long f50336g = 86400000;

    /* renamed from: i */
    private static C16179b f50337i;

    /* renamed from: h */
    private int f50338h = 0;

    /* renamed from: a */
    public static synchronized C16179b m23751a(Context context) {
        C16179b bVar;
        synchronized (C16179b.class) {
            if (f50337i == null) {
                f50337i = new C16179b();
                f50337i.m23752a(Integer.valueOf(C15970a.m24685a(context, "defcon", "0")).intValue());
            }
            bVar = f50337i;
        }
        return bVar;
    }

    private C16179b() {
    }

    /* renamed from: a */
    public int m23753a() {
        return this.f50338h;
    }

    /* renamed from: b */
    public long m23750b() {
        int i = this.f50338h;
        return i != 1 ? i != 2 ? i != 3 ? 0L : 86400000L : f50335f : f50334e;
    }

    /* renamed from: c */
    public long m23749c() {
        if (this.f50338h == 0) {
            return 0L;
        }
        return C16737c.f52584N;
    }

    /* renamed from: a */
    public void m23752a(int i) {
        if (i >= 0 && i <= 3) {
            this.f50338h = i;
        }
    }

    /* renamed from: d */
    public boolean m23748d() {
        return this.f50338h != 0;
    }

    @Override // com.umeng.commonsdk.statistics.p409c.AbstractC16176g
    /* renamed from: a */
    public void mo23725a(C16141b.C16142a aVar) {
        m23752a(Integer.valueOf(aVar.m23839a("defcon", String.valueOf(0))).intValue());
    }
}
