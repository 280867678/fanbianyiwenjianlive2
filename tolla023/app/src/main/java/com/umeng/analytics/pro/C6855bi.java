package com.umeng.analytics.pro;

import java.io.Serializable;

/* renamed from: com.umeng.analytics.pro.bi */
/* loaded from: classes2.dex */
public class C6855bi implements Serializable {

    /* renamed from: a */
    private final boolean f27090a;

    /* renamed from: b */
    public final byte f27091b;

    /* renamed from: c */
    private final String f27092c;

    /* renamed from: d */
    private final boolean f27093d;

    public C6855bi(byte b) {
        this(b, false);
    }

    public C6855bi(byte b, String str) {
        this.f27091b = b;
        this.f27090a = true;
        this.f27092c = str;
        this.f27093d = false;
    }

    public C6855bi(byte b, boolean z) {
        this.f27091b = b;
        this.f27090a = false;
        this.f27092c = null;
        this.f27093d = z;
    }

    /* renamed from: a */
    public boolean m3930a() {
        return this.f27090a;
    }

    /* renamed from: b */
    public String m3929b() {
        return this.f27092c;
    }

    /* renamed from: c */
    public boolean m3928c() {
        return this.f27091b == 12;
    }

    /* renamed from: d */
    public boolean m3927d() {
        byte b = this.f27091b;
        return b == 15 || b == 13 || b == 14;
    }

    /* renamed from: e */
    public boolean m3926e() {
        return this.f27093d;
    }
}
