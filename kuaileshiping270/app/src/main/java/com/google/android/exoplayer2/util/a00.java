package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public enum a00 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    public final <R, T> void OooO00o(AbstractC1227aw<? super R, ? super AbstractC1476hu<? super T>, ? extends Object> awVar, R r, AbstractC1476hu<? super T> huVar) {
        int i = C2129zz.OooO0O0[ordinal()];
        if (i == 1) {
            u30.OooO0OO(awVar, r, huVar, null, 4, null);
        } else if (i == 2) {
            C1547ju.OooO00o(awVar, r, huVar);
        } else if (i == 3) {
            v30.OooO00o(awVar, r, huVar);
        } else if (i != 4) {
            throw new C1760ps();
        }
    }

    public final boolean OooO0O0() {
        return this == LAZY;
    }
}
