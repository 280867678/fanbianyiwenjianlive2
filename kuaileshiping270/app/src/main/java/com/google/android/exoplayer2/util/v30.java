package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1831rs;

/* loaded from: classes5.dex */
public final class v30 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <R, T> void OooO00o(AbstractC1227aw<? super R, ? super AbstractC1476hu<? super T>, ? extends Object> awVar, R r, AbstractC1476hu<? super T> huVar) {
        C2014wu.OooO00o(huVar);
        try {
            AbstractC1582ku context = huVar.getContext();
            Object OooO0OO = q30.OooO0OO(context, null);
            if (awVar != null) {
                C2126zw.OooO00o(awVar, 2);
                Object invoke = awVar.invoke(r, huVar);
                q30.OooO00o(context, OooO0OO);
                if (invoke != C1726ou.OooO0OO()) {
                    C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                    C1831rs.OooO00o(invoke);
                    huVar.resumeWith(invoke);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
        } catch (Throwable th) {
            C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
            Object OooO00o = C1868ss.OooO00o(th);
            C1831rs.OooO00o(OooO00o);
            huVar.resumeWith(OooO00o);
        }
    }

    public static final <T, R> Object OooO0O0(k30<? super T> k30Var, R r, AbstractC1227aw<? super R, ? super AbstractC1476hu<? super T>, ? extends Object> awVar) {
        Object obj;
        Object Oooo0oO;
        k30Var.ooOO();
        try {
        } catch (Throwable th) {
            obj = new C1622lz(th, false, 2, null);
        }
        if (awVar != null) {
            C2126zw.OooO00o(awVar, 2);
            obj = awVar.invoke(r, k30Var);
            if (!(obj == C1726ou.OooO0OO() || (Oooo0oO = k30Var.Oooo0oO(obj)) == k10.OooO0O0)) {
                if (!(Oooo0oO instanceof C1622lz)) {
                    return k10.OooO0oo(Oooo0oO);
                }
                Throwable th2 = ((C1622lz) Oooo0oO).OooO00o;
                AbstractC1476hu<? super T> huVar = k30Var.OooO0oO;
                if (!c00.OooO0Oo() || !(huVar instanceof AbstractC1905tu)) {
                    throw th2;
                }
                throw l30.OooO00o(th2, (AbstractC1905tu) huVar);
            }
            return C1726ou.OooO0OO();
        }
        throw new NullPointerException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
    }
}
