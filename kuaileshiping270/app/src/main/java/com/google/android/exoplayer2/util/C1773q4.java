package com.google.android.exoplayer2.util;

import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.q4 */
/* loaded from: classes4.dex */
public final class C1773q4 {
    public final OooO00o OooO00o;
    public final String OooO0O0;
    public final List<C1311d5> OooO0OO;

    /* renamed from: com.google.android.exoplayer2.util.q4$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
    }

    public final String OooO00o() {
        return this.OooO0O0;
    }

    public final List<C1311d5> OooO0O0() {
        return this.OooO0OO;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1773q4)) {
            return false;
        }
        C1773q4 q4Var = (C1773q4) obj;
        return C1907tw.OooO00o(this.OooO00o, q4Var.OooO00o) && C1907tw.OooO00o(this.OooO0O0, q4Var.OooO0O0) && C1907tw.OooO00o(this.OooO0OO, q4Var.OooO0OO);
    }

    public int hashCode() {
        OooO00o oooO00o = this.OooO00o;
        int i = 0;
        int hashCode = (oooO00o != null ? oooO00o.hashCode() : 0) * 31;
        String str = this.OooO0O0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<C1311d5> list = this.OooO0OO;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "ActressVideosEntity(actor_info=" + this.OooO00o + ", cursor=" + this.OooO0O0 + ", items=" + this.OooO0OO + ")";
    }
}
