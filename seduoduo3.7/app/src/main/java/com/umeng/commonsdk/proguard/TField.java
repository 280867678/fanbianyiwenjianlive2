package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.ac */
/* loaded from: classes2.dex */
public class TField {

    /* renamed from: a */
    public final String f34531a;

    /* renamed from: b */
    public final byte f34532b;

    /* renamed from: c */
    public final short f34533c;

    public TField() {
        this("", (byte) 0, (short) 0);
    }

    public String toString() {
        return "<TField name:'" + this.f34531a + "' type:" + ((int) this.f34532b) + " field-id:" + ((int) this.f34533c) + ">";
    }

    public TField(String str, byte b, short s) {
        this.f34531a = str;
        this.f34532b = b;
        this.f34533c = s;
    }
}
