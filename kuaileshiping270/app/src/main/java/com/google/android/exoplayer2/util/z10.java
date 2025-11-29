package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class z10<T> extends k30<T> {
    public z10(AbstractC1582ku kuVar, AbstractC1476hu<? super T> huVar) {
        super(kuVar, huVar);
    }

    @Override // com.google.android.exoplayer2.util.k30, com.google.android.exoplayer2.util.AbstractC1909ty
    public void o0OoOo0(Object obj) {
        Object OooO00o = C1767pz.OooO00o(obj, this.OooO0oO);
        AbstractC1582ku context = this.OooO0oO.getContext();
        Object OooO0OO = q30.OooO0OO(context, null);
        try {
            this.OooO0oO.resumeWith(OooO00o);
            C2122zs zsVar = C2122zs.OooO00o;
        } finally {
            q30.OooO00o(context, OooO0OO);
        }
    }
}
