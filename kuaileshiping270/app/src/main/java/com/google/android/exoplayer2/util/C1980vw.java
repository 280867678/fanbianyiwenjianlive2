package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.vw */
/* loaded from: classes5.dex */
public final class C1980vw implements AbstractC1619lw {
    public final Class<?> OooO0Oo;

    public C1980vw(Class<?> cls, String str) {
        C1907tw.OooO0o0(cls, "jClass");
        C1907tw.OooO0o0(str, "moduleName");
        this.OooO0Oo = cls;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1619lw
    public Class<?> OooO00o() {
        return this.OooO0Oo;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1980vw) && C1907tw.OooO00o(OooO00o(), ((C1980vw) obj).OooO00o());
    }

    public int hashCode() {
        return OooO00o().hashCode();
    }

    public String toString() {
        return OooO00o().toString() + " (Kotlin reflection is not available)";
    }
}
