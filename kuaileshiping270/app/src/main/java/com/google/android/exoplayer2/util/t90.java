package com.google.android.exoplayer2.util;

/* loaded from: classes6.dex */
public class t90 {
    public static final t90 OooO0OO = new t90(false, false);
    public static final t90 OooO0Oo = new t90(true, true);
    public final boolean OooO00o;
    public final boolean OooO0O0;

    public t90(boolean z, boolean z2) {
        this.OooO00o = z;
        this.OooO0O0 = z2;
    }

    public c90 OooO00o(c90 c90Var) {
        if (!this.OooO0O0) {
            c90Var.OooOo0o();
        }
        return c90Var;
    }

    public String OooO0O0(String str) {
        String trim = str.trim();
        return !this.OooO00o ? a90.OooO00o(trim) : trim;
    }
}
