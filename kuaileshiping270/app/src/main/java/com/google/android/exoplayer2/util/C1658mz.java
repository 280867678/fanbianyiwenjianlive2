package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.mz */
/* loaded from: classes5.dex */
public final class C1658mz {
    public final Object OooO00o;
    public final AbstractC2015wv<Throwable, C2122zs> OooO0O0;

    /* JADX WARN: Multi-variable type inference failed */
    public C1658mz(Object obj, AbstractC2015wv<? super Throwable, C2122zs> wvVar) {
        this.OooO00o = obj;
        this.OooO0O0 = wvVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1658mz)) {
            return false;
        }
        C1658mz mzVar = (C1658mz) obj;
        return C1907tw.OooO00o(this.OooO00o, mzVar.OooO00o) && C1907tw.OooO00o(this.OooO0O0, mzVar.OooO0O0);
    }

    public int hashCode() {
        Object obj = this.OooO00o;
        int i = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        AbstractC2015wv<Throwable, C2122zs> wvVar = this.OooO0O0;
        if (wvVar != null) {
            i = wvVar.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.OooO00o + ", onCancellation=" + this.OooO0O0 + ")";
    }
}
