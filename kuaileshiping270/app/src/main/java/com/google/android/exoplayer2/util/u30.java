package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1831rs;

/* loaded from: classes5.dex */
public final class u30 {
    public static final void OooO00o(AbstractC1476hu<? super C2122zs> huVar, AbstractC1476hu<?> huVar2) {
        try {
            AbstractC1476hu OooO0O0 = C1689nu.OooO0O0(huVar);
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            C2122zs zsVar = C2122zs.OooO00o;
            C1831rs.OooO00o(zsVar);
            w20.OooO0OO(OooO0O0, zsVar, null, 2, null);
        } catch (Throwable th) {
            C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
            Object OooO00o = C1868ss.OooO00o(th);
            C1831rs.OooO00o(OooO00o);
            huVar2.resumeWith(OooO00o);
        }
    }

    public static final <R, T> void OooO0O0(AbstractC1227aw<? super R, ? super AbstractC1476hu<? super T>, ? extends Object> awVar, R r, AbstractC1476hu<? super T> huVar, AbstractC2015wv<? super Throwable, C2122zs> wvVar) {
        try {
            AbstractC1476hu OooO0O0 = C1689nu.OooO0O0(C1689nu.OooO00o(awVar, r, huVar));
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            C2122zs zsVar = C2122zs.OooO00o;
            C1831rs.OooO00o(zsVar);
            w20.OooO0O0(OooO0O0, zsVar, wvVar);
        } catch (Throwable th) {
            C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
            Object OooO00o = C1868ss.OooO00o(th);
            C1831rs.OooO00o(OooO00o);
            huVar.resumeWith(OooO00o);
        }
    }

    public static /* synthetic */ void OooO0OO(AbstractC1227aw awVar, Object obj, AbstractC1476hu huVar, AbstractC2015wv wvVar, int i, Object obj2) {
        if ((i & 4) != 0) {
            wvVar = null;
        }
        OooO0O0(awVar, obj, huVar, wvVar);
    }
}
