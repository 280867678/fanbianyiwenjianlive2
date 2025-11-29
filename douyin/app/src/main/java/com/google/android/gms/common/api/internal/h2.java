package com.google.android.gms.common.api.internal;

import com.google.android.gms.signin.internal.zaj;

/* loaded from: classes.dex */
final class h2 implements Runnable {
    private final /* synthetic */ zaj o0;
    private final /* synthetic */ f2 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h2(f2 f2Var, zaj zajVar) {
        this.p0 = f2Var;
        this.o0 = zajVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p0.b(this.o0);
    }
}
