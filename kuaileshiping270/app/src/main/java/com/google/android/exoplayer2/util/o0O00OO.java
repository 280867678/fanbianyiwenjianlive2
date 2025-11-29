package com.google.android.exoplayer2.util;

import androidx.annotation.RestrictTo;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes3.dex */
public class o0O00OO {
    public final List<o0OOO0> OooO00o;
    public final char OooO0O0;
    public final double OooO0OO;
    public final String OooO0Oo;
    public final String OooO0o0;

    public o0O00OO(List<o0OOO0> list, char c, double d, double d2, String str, String str2) {
        this.OooO00o = list;
        this.OooO0O0 = c;
        this.OooO0OO = d2;
        this.OooO0Oo = str;
        this.OooO0o0 = str2;
    }

    public static int OooO0OO(char c, String str, String str2) {
        return ((((0 + c) * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List<o0OOO0> OooO00o() {
        return this.OooO00o;
    }

    public double OooO0O0() {
        return this.OooO0OO;
    }

    public int hashCode() {
        return OooO0OO(this.OooO0O0, this.OooO0o0, this.OooO0Oo);
    }
}
