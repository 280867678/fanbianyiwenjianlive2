package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.c5 */
/* loaded from: classes4.dex */
public final class C1274c5 {
    public final String OooO00o;
    public final boolean OooO0O0;
    public final boolean OooO0OO;
    public final String OooO0Oo;
    public final String OooO0o;
    public final int OooO0o0;
    public final String OooO0oO;

    public final String OooO00o() {
        return this.OooO0Oo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1274c5)) {
            return false;
        }
        C1274c5 c5Var = (C1274c5) obj;
        return C1907tw.OooO00o(this.OooO00o, c5Var.OooO00o) && this.OooO0O0 == c5Var.OooO0O0 && this.OooO0OO == c5Var.OooO0OO && C1907tw.OooO00o(this.OooO0Oo, c5Var.OooO0Oo) && this.OooO0o0 == c5Var.OooO0o0 && C1907tw.OooO00o(this.OooO0o, c5Var.OooO0o) && C1907tw.OooO00o(this.OooO0oO, c5Var.OooO0oO);
    }

    public int hashCode() {
        String str = this.OooO00o;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z = this.OooO0O0;
        int i2 = 1;
        if (z) {
            z = true;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = (hashCode + i3) * 31;
        boolean z2 = this.OooO0OO;
        if (!z2) {
            i2 = z2 ? 1 : 0;
        }
        int i6 = (i5 + i2) * 31;
        String str2 = this.OooO0Oo;
        int hashCode2 = (((i6 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.OooO0o0) * 31;
        String str3 = this.OooO0o;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.OooO0oO;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        return "VideoEntity(content=" + this.OooO00o + ", is_success=" + this.OooO0O0 + ", is_vip=" + this.OooO0OO + ", play_url=" + this.OooO0Oo + ", reward_days=" + this.OooO0o0 + ", title=" + this.OooO0o + ", vip_discount_tips=" + this.OooO0oO + ")";
    }
}
