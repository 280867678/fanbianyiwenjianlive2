package com.google.firebase.iid;

import android.content.Intent;

/* loaded from: classes.dex */
final class e0 implements Runnable {
    private final /* synthetic */ Intent o0;
    private final /* synthetic */ Intent p0;
    private final /* synthetic */ zzc q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e0(zzc zzcVar, Intent intent, Intent intent2) {
        this.q0 = zzcVar;
        this.o0 = intent;
        this.p0 = intent2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.q0.c(this.o0);
        this.q0.d(this.p0);
    }
}
