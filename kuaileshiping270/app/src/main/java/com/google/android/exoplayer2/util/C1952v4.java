package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.oOO0O0O;

/* renamed from: com.google.android.exoplayer2.util.v4 */
/* loaded from: classes4.dex */
public final class C1952v4 implements oOO0O0O {
    public final String OooO00o;
    public final boolean OooO0O0;
    public final String OooO0OO;
    public final String OooO0Oo;
    public final String OooO0o;
    public final String OooO0o0;

    public C1952v4() {
        this(null, false, null, null, null, null, 63, null);
    }

    public C1952v4(String str, boolean z, String str2, String str3, String str4, String str5) {
        C1907tw.OooO0o0(str, "name");
        C1907tw.OooO0o0(str2, "cursor");
        C1907tw.OooO0o0(str3, "id");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "cover");
        this.OooO00o = str;
        this.OooO0O0 = z;
        this.OooO0OO = str2;
        this.OooO0Oo = str3;
        this.OooO0o0 = str4;
        this.OooO0o = str5;
    }

    public final String OooO00o() {
        return this.OooO0o;
    }

    public final String OooO0O0() {
        return this.OooO0OO;
    }

    public final String OooO0OO() {
        return this.OooO0Oo;
    }

    public final String OooO0Oo() {
        return this.OooO00o;
    }

    public final String OooO0o() {
        return this.OooO0o0;
    }

    public final boolean OooO0o0() {
        return this.OooO0O0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1952v4)) {
            return false;
        }
        C1952v4 v4Var = (C1952v4) obj;
        return C1907tw.OooO00o(this.OooO00o, v4Var.OooO00o) && this.OooO0O0 == v4Var.OooO0O0 && C1907tw.OooO00o(this.OooO0OO, v4Var.OooO0OO) && C1907tw.OooO00o(this.OooO0Oo, v4Var.OooO0Oo) && C1907tw.OooO00o(this.OooO0o0, v4Var.OooO0o0) && C1907tw.OooO00o(this.OooO0o, v4Var.OooO0o);
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public int hashCode() {
        String str = this.OooO00o;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z = this.OooO0O0;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = (hashCode + i2) * 31;
        String str2 = this.OooO0OO;
        int hashCode2 = (i4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.OooO0Oo;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.OooO0o0;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.OooO0o;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.OooO00o);
    }

    public String toString() {
        return "AvSection(name=" + this.OooO00o + ", showMore=" + this.OooO0O0 + ", cursor=" + this.OooO0OO + ", id=" + this.OooO0Oo + ", title=" + this.OooO0o0 + ", cover=" + this.OooO0o + ")";
    }

    public /* synthetic */ C1952v4(String str, boolean z, String str2, String str3, String str4, String str5, int i, C1728ow owVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? true : z, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5);
    }
}
