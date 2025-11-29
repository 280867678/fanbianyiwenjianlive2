package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.bs */
/* loaded from: classes.dex */
public final class C6526bs {

    /* renamed from: a */
    public final String f26397a;

    /* renamed from: b */
    public final byte f26398b;

    /* renamed from: c */
    public final int f26399c;

    public C6526bs() {
        this("", (byte) 0, 0);
    }

    public C6526bs(String str, byte b, int i) {
        this.f26397a = str;
        this.f26398b = b;
        this.f26399c = i;
    }

    /* renamed from: a */
    public boolean m3771a(C6526bs c6526bs) {
        return this.f26397a.equals(c6526bs.f26397a) && this.f26398b == c6526bs.f26398b && this.f26399c == c6526bs.f26399c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6526bs) {
            return m3771a((C6526bs) obj);
        }
        return false;
    }

    public String toString() {
        return "<TMessage name:'" + this.f26397a + "' type: " + ((int) this.f26398b) + " seqid:" + this.f26399c + ">";
    }
}
