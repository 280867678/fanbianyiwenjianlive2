package com.tencent.liteav.c;

import android.text.TextUtils;

/* compiled from: BgmConfig.java */
/* loaded from: classes2.dex */
public class b {
    private static b m;
    public String a;
    public long b;
    public long c;
    public long d;
    public boolean e;
    public float f;
    public float g;
    public boolean h;
    public long i;
    public boolean j;
    public long k;
    public long l;

    private b() {
        b();
    }

    public static b a() {
        if (m == null) {
            m = new b();
        }
        return m;
    }

    private void b(String str) {
        this.a = str;
    }

    public void b() {
        this.a = null;
        this.b = -1L;
        this.c = -1L;
        this.h = false;
        this.f = 1.0f;
        this.e = false;
        this.j = false;
        this.k = 0L;
        this.l = 0L;
        this.i = 0L;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            b();
            return;
        }
        String str2 = this.a;
        if (str2 == null || !str2.equals(str)) {
            b(str);
        }
    }
}
