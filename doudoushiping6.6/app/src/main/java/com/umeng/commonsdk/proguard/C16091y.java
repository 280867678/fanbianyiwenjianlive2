package com.umeng.commonsdk.proguard;

import java.io.Serializable;

/* renamed from: com.umeng.commonsdk.proguard.y */
/* loaded from: classes3.dex */
public class C16091y implements Serializable {

    /* renamed from: a */
    private final boolean f50022a;

    /* renamed from: b */
    public final byte f50023b;

    /* renamed from: c */
    private final String f50024c;

    /* renamed from: d */
    private final boolean f50025d;

    public C16091y(byte b, boolean z) {
        this.f50023b = b;
        this.f50022a = false;
        this.f50024c = null;
        this.f50025d = z;
    }

    public C16091y(byte b) {
        this(b, false);
    }

    public C16091y(byte b, String str) {
        this.f50023b = b;
        this.f50022a = true;
        this.f50024c = str;
        this.f50025d = false;
    }

    /* renamed from: a */
    public boolean m24168a() {
        return this.f50022a;
    }

    /* renamed from: b */
    public String m24167b() {
        return this.f50024c;
    }

    /* renamed from: c */
    public boolean m24166c() {
        return this.f50023b == 12;
    }

    /* renamed from: d */
    public boolean m24165d() {
        byte b = this.f50023b;
        return b == 15 || b == 13 || b == 14;
    }

    /* renamed from: e */
    public boolean m24164e() {
        return this.f50025d;
    }
}
