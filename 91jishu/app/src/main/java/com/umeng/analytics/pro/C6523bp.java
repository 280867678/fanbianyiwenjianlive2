package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.bp */
/* loaded from: classes.dex */
public class C6523bp {

    /* renamed from: a */
    public final String f26389a;

    /* renamed from: b */
    public final byte f26390b;

    /* renamed from: c */
    public final short f26391c;

    public C6523bp() {
        this("", (byte) 0, (short) 0);
    }

    public C6523bp(String str, byte b, short s) {
        this.f26389a = str;
        this.f26390b = b;
        this.f26391c = s;
    }

    /* renamed from: a */
    public boolean m3772a(C6523bp c6523bp) {
        return this.f26390b == c6523bp.f26390b && this.f26391c == c6523bp.f26391c;
    }

    public String toString() {
        return "<TField name:'" + this.f26389a + "' type:" + ((int) this.f26390b) + " field-id:" + ((int) this.f26391c) + ">";
    }
}
