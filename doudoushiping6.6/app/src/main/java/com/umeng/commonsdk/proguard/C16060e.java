package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.e */
/* loaded from: classes3.dex */
public final class C16060e {

    /* renamed from: a */
    public final String f49925a;

    /* renamed from: b */
    public final byte f49926b;

    /* renamed from: c */
    public final int f49927c;

    public C16060e() {
        this("", (byte) 0, 0);
    }

    public C16060e(String str, byte b, int i) {
        this.f49925a = str;
        this.f49926b = b;
        this.f49927c = i;
    }

    public String toString() {
        return "<TMessage name:'" + this.f49925a + "' type: " + ((int) this.f49926b) + " seqid:" + this.f49927c + ">";
    }

    public boolean equals(Object obj) {
        if (obj instanceof C16060e) {
            return m24339a((C16060e) obj);
        }
        return false;
    }

    /* renamed from: a */
    public boolean m24339a(C16060e eVar) {
        return this.f49925a.equals(eVar.f49925a) && this.f49926b == eVar.f49926b && this.f49927c == eVar.f49927c;
    }
}
