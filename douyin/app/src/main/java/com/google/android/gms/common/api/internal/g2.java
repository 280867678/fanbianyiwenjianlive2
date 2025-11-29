package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class g2 implements Runnable {
    private final /* synthetic */ f2 o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g2(f2 f2Var) {
        this.o0 = f2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i2 i2Var;
        i2Var = this.o0.j;
        i2Var.b(new ConnectionResult(4));
    }
}
