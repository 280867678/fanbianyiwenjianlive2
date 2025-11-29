package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.a;

/* loaded from: classes.dex */
final class o1 implements Runnable {
    private final /* synthetic */ n1 o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o1(n1 n1Var) {
        this.o0 = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.f fVar;
        fVar = this.o0.f5855a.f5812d;
        fVar.disconnect();
    }
}
