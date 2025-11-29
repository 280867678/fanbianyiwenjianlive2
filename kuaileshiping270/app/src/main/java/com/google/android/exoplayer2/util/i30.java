package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public abstract class i30 {
    public abstract t20<?> OooO00o();

    public final boolean OooO0O0(i30 i30Var) {
        t20<?> OooO00o;
        t20<?> OooO00o2 = OooO00o();
        return (OooO00o2 == null || (OooO00o = i30Var.OooO00o()) == null || OooO00o2.OooO0o() >= OooO00o.OooO0o()) ? false : true;
    }

    public abstract Object OooO0OO(Object obj);

    public String toString() {
        return d00.OooO00o(this) + '@' + d00.OooO0O0(this);
    }
}
