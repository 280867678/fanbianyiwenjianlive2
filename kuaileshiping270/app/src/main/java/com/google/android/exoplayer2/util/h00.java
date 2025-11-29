package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;

/* loaded from: classes5.dex */
public final class h00 {
    public static final Object OooO00o(long j, AbstractC1476hu<? super C2122zs> huVar) {
        if (j <= 0) {
            return C2122zs.OooO00o;
        }
        C1267bz bzVar = new C1267bz(C1689nu.OooO0O0(huVar), 1);
        bzVar.OooOo0o();
        if (j < Long.MAX_VALUE) {
            OooO0O0(bzVar.getContext()).OooO00o(j, bzVar);
        }
        Object OooOo0 = bzVar.OooOo0();
        if (OooOo0 == C1726ou.OooO0OO()) {
            C2014wu.OooO0OO(huVar);
        }
        return OooOo0;
    }

    public static final g00 OooO0O0(AbstractC1582ku kuVar) {
        AbstractC1582ku.OooO0O0 oooO0O0 = kuVar.get(AbstractC1511iu.OooO00o);
        if (!(oooO0O0 instanceof g00)) {
            oooO0O0 = null;
        }
        g00 g00Var = (g00) oooO0O0;
        return g00Var != null ? g00Var : f00.OooO00o();
    }
}
