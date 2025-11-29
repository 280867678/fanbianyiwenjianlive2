package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import androidx.annotation.MainThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e3 implements Runnable {
    private final d3 o0;
    final /* synthetic */ c3 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e3(c3 c3Var, d3 d3Var) {
        this.p0 = c3Var;
        this.o0 = d3Var;
    }

    @Override // java.lang.Runnable
    @MainThread
    public final void run() {
        if (this.p0.p0) {
            ConnectionResult a2 = this.o0.a();
            if (a2.a0()) {
                c3 c3Var = this.p0;
                c3Var.o0.startActivityForResult(GoogleApiActivity.a(c3Var.a(), a2.Z(), this.o0.b(), false), 1);
            } else if (this.p0.s0.c(a2.X())) {
                c3 c3Var2 = this.p0;
                c3Var2.s0.a(c3Var2.a(), this.p0.o0, a2.X(), 2, this.p0);
            } else if (a2.X() == 18) {
                Dialog a3 = d.a(this.p0.a(), this.p0);
                c3 c3Var3 = this.p0;
                c3Var3.s0.a(c3Var3.a().getApplicationContext(), new f3(this, a3));
            } else {
                this.p0.a(a2, this.o0.b());
            }
        }
    }
}
