package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.bp */
/* loaded from: classes2.dex */
public class C6865bp {

    /* renamed from: a */
    public final String f27147a;

    /* renamed from: b */
    public final byte f27148b;

    /* renamed from: c */
    public final short f27149c;

    public C6865bp() {
        this("", (byte) 0, (short) 0);
    }

    public C6865bp(String str, byte b, short s) {
        this.f27147a = str;
        this.f27148b = b;
        this.f27149c = s;
    }

    /* renamed from: a */
    public boolean m3901a(C6865bp c6865bp) {
        return this.f27148b == c6865bp.f27148b && this.f27149c == c6865bp.f27149c;
    }

    public String toString() {
        return "<TField name:'" + this.f27147a + "' type:" + ((int) this.f27148b) + " field-id:" + ((int) this.f27149c) + ">";
    }
}
