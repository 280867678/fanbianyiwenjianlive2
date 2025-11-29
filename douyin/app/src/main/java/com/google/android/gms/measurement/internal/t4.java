package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzv;
import kotlinx.coroutines.s0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
final class t4 implements Runnable {
    private final /* synthetic */ b5 o0;
    private final /* synthetic */ long p0;
    private final /* synthetic */ Bundle q0;
    private final /* synthetic */ Context r0;
    private final /* synthetic */ w3 s0;
    private final /* synthetic */ BroadcastReceiver.PendingResult t0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t4(r4 r4Var, b5 b5Var, long j, Bundle bundle, Context context, w3 w3Var, BroadcastReceiver.PendingResult pendingResult) {
        this.o0 = b5Var;
        this.p0 = j;
        this.q0 = bundle;
        this.r0 = context;
        this.s0 = w3Var;
        this.t0 = pendingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long a2 = this.o0.o().j.a();
        long j = this.p0;
        if (a2 > 0 && (j >= a2 || j <= 0)) {
            j = a2 - 1;
        }
        if (j > 0) {
            this.q0.putLong("click_timestamp", j);
        }
        this.q0.putString("_cis", "referrer broadcast");
        b5.a(this.r0, (zzv) null).u().a(s0.f10237c, "_cmp", this.q0);
        this.s0.C().a("Install campaign recorded");
        BroadcastReceiver.PendingResult pendingResult = this.t0;
        if (pendingResult != null) {
            pendingResult.finish();
        }
    }
}
