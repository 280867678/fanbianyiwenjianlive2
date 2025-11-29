package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.d5 */
/* loaded from: classes4.dex */
public final class C1311d5 {
    public final boolean OooO;
    public final String OooO00o;
    public final String OooO0O0;
    public final String OooO0OO;
    public final long OooO0Oo;
    public final String OooO0o;
    public final String OooO0o0;
    public final boolean OooO0oO;
    public final boolean OooO0oo;
    public final boolean OooOO0;
    public final boolean OooOO0O;
    public final boolean OooOO0o;
    public final int OooOOO;
    public final int OooOOO0;
    public final String OooOOOO;
    public final long OooOOOo;
    public final int OooOOo;
    public final String OooOOo0;

    public final String OooO00o() {
        return this.OooO0OO;
    }

    public final String OooO0O0() {
        return this.OooO0o;
    }

    public final String OooO0OO() {
        return this.OooOOOO;
    }

    public final String OooO0Oo() {
        return this.OooOOo0;
    }

    public final boolean OooO0o0() {
        return this.OooOO0O;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1311d5)) {
            return false;
        }
        C1311d5 d5Var = (C1311d5) obj;
        return C1907tw.OooO00o(this.OooO00o, d5Var.OooO00o) && C1907tw.OooO00o(this.OooO0O0, d5Var.OooO0O0) && C1907tw.OooO00o(this.OooO0OO, d5Var.OooO0OO) && this.OooO0Oo == d5Var.OooO0Oo && C1907tw.OooO00o(this.OooO0o0, d5Var.OooO0o0) && C1907tw.OooO00o(this.OooO0o, d5Var.OooO0o) && this.OooO0oO == d5Var.OooO0oO && this.OooO0oo == d5Var.OooO0oo && this.OooO == d5Var.OooO && this.OooOO0 == d5Var.OooOO0 && this.OooOO0O == d5Var.OooOO0O && this.OooOO0o == d5Var.OooOO0o && this.OooOOO0 == d5Var.OooOOO0 && this.OooOOO == d5Var.OooOOO && C1907tw.OooO00o(this.OooOOOO, d5Var.OooOOOO) && this.OooOOOo == d5Var.OooOOOo && C1907tw.OooO00o(this.OooOOo0, d5Var.OooOOo0) && this.OooOOo == d5Var.OooOOo;
    }

    public int hashCode() {
        String str = this.OooO00o;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.OooO0O0;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.OooO0OO;
        int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + OooO0OO.OooO00o(this.OooO0Oo)) * 31;
        String str4 = this.OooO0o0;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.OooO0o;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        boolean z = this.OooO0oO;
        int i2 = 1;
        if (z) {
            z = true;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = (hashCode5 + i3) * 31;
        boolean z2 = this.OooO0oo;
        if (z2) {
            z2 = true;
        }
        int i6 = z2 ? 1 : 0;
        int i7 = z2 ? 1 : 0;
        int i8 = (i5 + i6) * 31;
        boolean z3 = this.OooO;
        if (z3) {
            z3 = true;
        }
        int i9 = z3 ? 1 : 0;
        int i10 = z3 ? 1 : 0;
        int i11 = (i8 + i9) * 31;
        boolean z4 = this.OooOO0;
        if (z4) {
            z4 = true;
        }
        int i12 = z4 ? 1 : 0;
        int i13 = z4 ? 1 : 0;
        int i14 = (i11 + i12) * 31;
        boolean z5 = this.OooOO0O;
        if (z5) {
            z5 = true;
        }
        int i15 = z5 ? 1 : 0;
        int i16 = z5 ? 1 : 0;
        int i17 = (i14 + i15) * 31;
        boolean z6 = this.OooOO0o;
        if (!z6) {
            i2 = z6 ? 1 : 0;
        }
        int i18 = (((((i17 + i2) * 31) + this.OooOOO0) * 31) + this.OooOOO) * 31;
        String str6 = this.OooOOOO;
        int hashCode6 = (((i18 + (str6 != null ? str6.hashCode() : 0)) * 31) + OooO0OO.OooO00o(this.OooOOOo)) * 31;
        String str7 = this.OooOOo0;
        if (str7 != null) {
            i = str7.hashCode();
        }
        return ((hashCode6 + i) * 31) + this.OooOOo;
    }

    public String toString() {
        return "VideosEntity(audit_status=" + this.OooO00o + ", content=" + this.OooO0O0 + ", cover=" + this.OooO0OO + ", created_time=" + this.OooO0Oo + ", film_number=" + this.OooO0o0 + ", id=" + this.OooO0o + ", is_chinese_subtitle=" + this.OooO0oO + ", is_coded=" + this.OooO0oo + ", is_deleted=" + this.OooO + ", is_hd=" + this.OooOO0 + ", is_vertical=" + this.OooOO0O + ", is_vip_video=" + this.OooOO0o + ", play_duration=" + this.OooOOO0 + ", recommend_weight=" + this.OooOOO + ", title=" + this.OooOOOO + ", updated_time=" + this.OooOOOo + ", vertical_cover=" + this.OooOOo0 + ", virtual_duration=" + this.OooOOo + ")";
    }
}
