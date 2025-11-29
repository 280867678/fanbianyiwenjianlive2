package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class y10 extends AbstractC1875sz {
    public static final y10 OooO0Oo = new y10();

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public void dispatch(AbstractC1582ku kuVar, Runnable runnable) {
        a20 a20Var = (a20) kuVar.get(a20.OooO0o0);
        if (a20Var != null) {
            a20Var.OooO0Oo = true;
            return;
        }
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public boolean isDispatchNeeded(AbstractC1582ku kuVar) {
        return false;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
