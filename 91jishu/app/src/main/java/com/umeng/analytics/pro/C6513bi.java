package com.umeng.analytics.pro;

import java.io.Serializable;

/* renamed from: com.umeng.analytics.pro.bi */
/* loaded from: classes.dex */
public class C6513bi implements Serializable {

    /* renamed from: a */
    private final boolean f26332a;

    /* renamed from: b */
    public final byte f26333b;

    /* renamed from: c */
    private final String f26334c;

    /* renamed from: d */
    private final boolean f26335d;

    public C6513bi(byte b) {
        this(b, false);
    }

    public C6513bi(byte b, String str) {
        this.f26333b = b;
        this.f26332a = true;
        this.f26334c = str;
        this.f26335d = false;
    }

    public C6513bi(byte b, boolean z) {
        this.f26333b = b;
        this.f26332a = false;
        this.f26334c = null;
        this.f26335d = z;
    }

    /* renamed from: a */
    public boolean m3801a() {
        return this.f26332a;
    }

    /* renamed from: b */
    public String m3800b() {
        return this.f26334c;
    }

    /* renamed from: c */
    public boolean m3799c() {
        return this.f26333b == 12;
    }

    /* renamed from: d */
    public boolean m3798d() {
        byte b = this.f26333b;
        return b == 15 || b == 13 || b == 14;
    }

    /* renamed from: e */
    public boolean m3797e() {
        return this.f26335d;
    }
}
