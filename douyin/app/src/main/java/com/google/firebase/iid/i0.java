package com.google.firebase.iid;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class i0 implements Runnable {
    private final /* synthetic */ h0 o0;
    private final /* synthetic */ j0 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0(j0 j0Var, h0 h0Var) {
        this.p0 = j0Var;
        this.o0 = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzc zzcVar;
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "bg processing of the intent starting now");
        }
        zzcVar = this.p0.f7120c;
        zzcVar.c(this.o0.f7116a);
        this.o0.a();
    }
}
