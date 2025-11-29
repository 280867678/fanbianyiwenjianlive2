package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class v10 {
    public static final v10 OooO0O0 = new v10();
    public static final ThreadLocal<q00> OooO00o = new ThreadLocal<>();

    public final q00 OooO00o() {
        q00 q00Var = OooO00o.get();
        if (q00Var != null) {
            return q00Var;
        }
        q00 OooO00o2 = t00.OooO00o();
        OooO00o.set(OooO00o2);
        return OooO00o2;
    }

    public final void OooO0O0() {
        OooO00o.set(null);
    }

    public final void OooO0OO(q00 q00Var) {
        OooO00o.set(q00Var);
    }
}
