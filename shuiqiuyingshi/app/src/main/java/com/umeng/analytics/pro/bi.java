package com.umeng.analytics.pro;

import java.io.Serializable;

/* compiled from: FieldValueMetaData.java */
/* loaded from: classes6.dex */
public class bi implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f4998a;

    /* renamed from: b  reason: collision with root package name */
    public final byte f4999b;
    private final String c;
    private final boolean d;

    public bi(byte b2, boolean z) {
        this.f4999b = b2;
        this.f4998a = false;
        this.c = null;
        this.d = z;
    }

    public bi(byte b2) {
        this(b2, false);
    }

    public bi(byte b2, String str) {
        this.f4999b = b2;
        this.f4998a = true;
        this.c = str;
        this.d = false;
    }

    public boolean a() {
        return this.f4998a;
    }

    public String b() {
        return this.c;
    }

    public boolean c() {
        return this.f4999b == 12;
    }

    public boolean d() {
        byte b2 = this.f4999b;
        return b2 == 15 || b2 == 13 || b2 == 14;
    }

    public boolean e() {
        return this.d;
    }
}
