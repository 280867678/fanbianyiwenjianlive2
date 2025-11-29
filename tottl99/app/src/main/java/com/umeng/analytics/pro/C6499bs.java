package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.bs */
/* loaded from: classes.dex */
public final class C6499bs {

    /* renamed from: a */
    public final String f24236a;

    /* renamed from: b */
    public final byte f24237b;

    /* renamed from: c */
    public final int f24238c;

    public C6499bs() {
        this("", (byte) 0, 0);
    }

    public C6499bs(String str, byte b, int i) {
        this.f24236a = str;
        this.f24237b = b;
        this.f24238c = i;
    }

    /* renamed from: a */
    public boolean mo23728a(C6499bs c6499bs) {
        return this.f24236a.equals(c6499bs.f24236a) && this.f24237b == c6499bs.f24237b && this.f24238c == c6499bs.f24238c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6499bs) {
            return mo23728a((C6499bs) obj);
        }
        return false;
    }

    public String toString() {
        return "<TMessage name:'" + this.f24236a + "' type: " + ((int) this.f24237b) + " seqid:" + this.f24238c + ">";
    }
}
