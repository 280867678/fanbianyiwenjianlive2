package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.ic;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
public final class j extends ic.a {
    private final /* synthetic */ long s0;
    private final /* synthetic */ ic t0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ic icVar, long j) {
        super(icVar);
        this.t0 = icVar;
        this.s0 = j;
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    final void a() throws RemoteException {
        za zaVar;
        zaVar = this.t0.i;
        zaVar.setSessionTimeoutDuration(this.s0);
    }
}
