package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.bp */
/* loaded from: classes.dex */
public class C6496bp {

    /* renamed from: a */
    public final String f24228a;

    /* renamed from: b */
    public final byte f24229b;

    /* renamed from: c */
    public final short f24230c;

    public C6496bp() {
        this("", (byte) 0, (short) 0);
    }

    public C6496bp(String str, byte b, short s) {
        this.f24228a = str;
        this.f24229b = b;
        this.f24230c = s;
    }

    /* renamed from: a */
    public boolean mo23726a(C6496bp c6496bp) {
        return this.f24229b == c6496bp.f24229b && this.f24230c == c6496bp.f24230c;
    }

    public String toString() {
        return "<TField name:'" + this.f24228a + "' type:" + ((int) this.f24229b) + " field-id:" + ((int) this.f24230c) + ">";
    }
}
