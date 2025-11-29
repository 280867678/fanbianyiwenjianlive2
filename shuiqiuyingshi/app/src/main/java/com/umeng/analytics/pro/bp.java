package com.umeng.analytics.pro;

/* compiled from: TField.java */
/* loaded from: classes6.dex */
public class bp {

    /* renamed from: a  reason: collision with root package name */
    public final String f5013a;

    /* renamed from: b  reason: collision with root package name */
    public final byte f5014b;
    public final short c;

    public bp() {
        this("", (byte) 0, (short) 0);
    }

    public bp(String str, byte b2, short s) {
        this.f5013a = str;
        this.f5014b = b2;
        this.c = s;
    }

    public String toString() {
        return "<TField name:'" + this.f5013a + "' type:" + ((int) this.f5014b) + " field-id:" + ((int) this.c) + ">";
    }

    public boolean a(bp bpVar) {
        return this.f5014b == bpVar.f5014b && this.c == bpVar.c;
    }
}
