package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.a0;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class g5 implements Runnable {
    private final /* synthetic */ zzm o0;
    private final /* synthetic */ h5 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g5(h5 h5Var, zzm zzmVar) {
        this.p0 = h5Var;
        this.o0 = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l9 l9Var;
        l9 l9Var2;
        l9Var = this.p0.f6501d;
        l9Var.r();
        l9Var2 = this.p0.f6501d;
        zzm zzmVar = this.o0;
        l9Var2.a().g();
        l9Var2.o();
        a0.b(zzmVar.o0);
        l9Var2.c(zzmVar);
    }
}
