package com.google.android.exoplayer2.util;

import java.util.concurrent.CancellationException;

/* loaded from: classes5.dex */
public final /* synthetic */ class h10 {
    public static final void OooO00o(AbstractC1582ku kuVar, CancellationException cancellationException) {
        c10 c10Var = (c10) kuVar.get(c10.OooO0OO);
        if (c10Var != null) {
            c10Var.OooOOO0(cancellationException);
        }
    }

    public static /* synthetic */ void OooO0O0(AbstractC1582ku kuVar, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        g10.OooO00o(kuVar, cancellationException);
    }

    public static final void OooO0OO(AbstractC1582ku kuVar) {
        c10 c10Var = (c10) kuVar.get(c10.OooO0OO);
        if (c10Var != null) {
            g10.OooO0Oo(c10Var);
        }
    }

    public static final void OooO0Oo(c10 c10Var) {
        if (!c10Var.isActive()) {
            throw c10Var.OooO0Oo();
        }
    }
}
