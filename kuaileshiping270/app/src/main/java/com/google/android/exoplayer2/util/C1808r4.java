package com.google.android.exoplayer2.util;

import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.r4 */
/* loaded from: classes4.dex */
public final class C1808r4 {
    public final String OooO00o;
    public final List<C1311d5> OooO0O0;

    public final String OooO00o() {
        return this.OooO00o;
    }

    public final List<C1311d5> OooO0O0() {
        return this.OooO0O0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1808r4)) {
            return false;
        }
        C1808r4 r4Var = (C1808r4) obj;
        return C1907tw.OooO00o(this.OooO00o, r4Var.OooO00o) && C1907tw.OooO00o(this.OooO0O0, r4Var.OooO0O0);
    }

    public int hashCode() {
        String str = this.OooO00o;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<C1311d5> list = this.OooO0O0;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "AvChildEntity(cursor=" + this.OooO00o + ", items=" + this.OooO0O0 + ")";
    }
}
