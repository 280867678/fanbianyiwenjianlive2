package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.bs */
/* loaded from: classes2.dex */
public final class C6868bs {

    /* renamed from: a */
    public final String f27155a;

    /* renamed from: b */
    public final byte f27156b;

    /* renamed from: c */
    public final int f27157c;

    public C6868bs() {
        this("", (byte) 0, 0);
    }

    public C6868bs(String str, byte b, int i) {
        this.f27155a = str;
        this.f27156b = b;
        this.f27157c = i;
    }

    /* renamed from: a */
    public boolean m3900a(C6868bs c6868bs) {
        return this.f27155a.equals(c6868bs.f27155a) && this.f27156b == c6868bs.f27156b && this.f27157c == c6868bs.f27157c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6868bs) {
            return m3900a((C6868bs) obj);
        }
        return false;
    }

    public String toString() {
        return "<TMessage name:'" + this.f27155a + "' type: " + ((int) this.f27156b) + " seqid:" + this.f27157c + ">";
    }
}
