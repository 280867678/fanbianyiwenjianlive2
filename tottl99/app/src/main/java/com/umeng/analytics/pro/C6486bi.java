package com.umeng.analytics.pro;

import java.io.Serializable;

/* renamed from: com.umeng.analytics.pro.bi */
/* loaded from: classes.dex */
public class C6486bi implements Serializable {

    /* renamed from: a */
    private final boolean f24171a;

    /* renamed from: b */
    public final byte f24172b;

    /* renamed from: c */
    private final String f24173c;

    /* renamed from: d */
    private final boolean f24174d;

    public C6486bi(byte b) {
        this(b, false);
    }

    public C6486bi(byte b, String str) {
        this.f24172b = b;
        this.f24171a = true;
        this.f24173c = str;
        this.f24174d = false;
    }

    public C6486bi(byte b, boolean z) {
        this.f24172b = b;
        this.f24171a = false;
        this.f24173c = null;
        this.f24174d = z;
    }

    /* renamed from: a */
    public boolean mo23674a() {
        return this.f24171a;
    }

    /* renamed from: b */
    public String mo23675b() {
        return this.f24173c;
    }

    /* renamed from: c */
    public boolean mo23676c() {
        return this.f24172b == 12;
    }

    /* renamed from: d */
    public boolean mo23677d() {
        byte b = this.f24172b;
        return b == 15 || b == 13 || b == 14;
    }

    /* renamed from: e */
    public boolean mo23678e() {
        return this.f24174d;
    }
}
