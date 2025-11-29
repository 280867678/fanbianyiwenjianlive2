package com.tencent.liteav.c;

import android.text.TextUtils;

/* compiled from: BgmConfig.java */
/* loaded from: classes3.dex */
public class b {
    private static b m;

    /* renamed from: a  reason: collision with root package name */
    public String f960a;

    /* renamed from: b  reason: collision with root package name */
    public long f961b;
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

    public static b a() {
        if (m == null) {
            m = new b();
        }
        return m;
    }

    private b() {
        b();
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            b();
            return;
        }
        String str2 = this.f960a;
        if (str2 == null || !str2.equals(str)) {
            b(str);
        }
    }

    private void b(String str) {
        this.f960a = str;
    }

    public void b() {
        this.f960a = null;
        this.f961b = -1L;
        this.c = -1L;
        this.h = false;
        this.f = 1.0f;
        this.e = false;
        this.j = false;
        this.k = 0L;
        this.l = 0L;
        this.i = 0L;
    }
}
