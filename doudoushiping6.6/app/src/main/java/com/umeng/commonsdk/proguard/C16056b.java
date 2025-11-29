package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.b */
/* loaded from: classes3.dex */
public class C16056b {

    /* renamed from: a */
    public final String f49914a;

    /* renamed from: b */
    public final byte f49915b;

    /* renamed from: c */
    public final short f49916c;

    public C16056b() {
        this("", (byte) 0, (short) 0);
    }

    public C16056b(String str, byte b, short s) {
        this.f49914a = str;
        this.f49915b = b;
        this.f49916c = s;
    }

    public String toString() {
        return "<TField name:'" + this.f49914a + "' type:" + ((int) this.f49915b) + " field-id:" + ((int) this.f49916c) + ">";
    }

    /* renamed from: a */
    public boolean m24343a(C16056b bVar) {
        return this.f49915b == bVar.f49915b && this.f49916c == bVar.f49916c;
    }
}
