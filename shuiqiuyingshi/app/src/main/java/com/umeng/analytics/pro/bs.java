package com.umeng.analytics.pro;

/* compiled from: TMessage.java */
/* loaded from: classes6.dex */
public final class bs {

    /* renamed from: a  reason: collision with root package name */
    public final String f5019a;

    /* renamed from: b  reason: collision with root package name */
    public final byte f5020b;
    public final int c;

    public bs() {
        this("", (byte) 0, 0);
    }

    public bs(String str, byte b2, int i) {
        this.f5019a = str;
        this.f5020b = b2;
        this.c = i;
    }

    public String toString() {
        return "<TMessage name:'" + this.f5019a + "' type: " + ((int) this.f5020b) + " seqid:" + this.c + ">";
    }

    public boolean equals(Object obj) {
        if (obj instanceof bs) {
            return a((bs) obj);
        }
        return false;
    }

    public boolean a(bs bsVar) {
        return this.f5019a.equals(bsVar.f5019a) && this.f5020b == bsVar.f5020b && this.c == bsVar.c;
    }
}
