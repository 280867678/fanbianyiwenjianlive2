package com.tencent.liteav.p372c;

import android.text.TextUtils;

/* renamed from: com.tencent.liteav.c.b */
/* loaded from: classes5.dex */
public class C12566b {

    /* renamed from: m */
    private static C12566b f43314m;

    /* renamed from: a */
    public String f43315a;

    /* renamed from: b */
    public long f43316b;

    /* renamed from: c */
    public long f43317c;

    /* renamed from: d */
    public long f43318d;

    /* renamed from: e */
    public boolean f43319e;

    /* renamed from: f */
    public float f43320f;

    /* renamed from: g */
    public float f43321g;

    /* renamed from: h */
    public boolean f43322h;

    /* renamed from: i */
    public long f43323i;

    /* renamed from: j */
    public boolean f43324j;

    /* renamed from: k */
    public long f43325k;

    /* renamed from: l */
    public long f43326l;

    /* renamed from: a */
    public static C12566b m29507a() {
        if (f43314m == null) {
            f43314m = new C12566b();
        }
        return f43314m;
    }

    private C12566b() {
        m29505b();
    }

    /* renamed from: a */
    public void m29506a(String str) {
        if (TextUtils.isEmpty(str)) {
            m29505b();
            return;
        }
        String str2 = this.f43315a;
        if (str2 == null || !str2.equals(str)) {
            m29504b(str);
        }
    }

    /* renamed from: b */
    private void m29504b(String str) {
        this.f43315a = str;
    }

    /* renamed from: b */
    public void m29505b() {
        this.f43315a = null;
        this.f43316b = -1L;
        this.f43317c = -1L;
        this.f43322h = false;
        this.f43320f = 1.0f;
        this.f43319e = false;
        this.f43324j = false;
        this.f43325k = 0L;
        this.f43326l = 0L;
        this.f43323i = 0L;
    }
}
