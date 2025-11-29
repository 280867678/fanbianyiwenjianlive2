package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.ic;
import com.google.android.gms.measurement.internal.c6;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
public final class k extends ic.a {
    private final /* synthetic */ c6 s0;
    private final /* synthetic */ ic t0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ic icVar, c6 c6Var) {
        super(icVar);
        this.t0 = icVar;
        this.s0 = c6Var;
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    final void a() throws RemoteException {
        za zaVar;
        zaVar = this.t0.i;
        zaVar.setEventInterceptor(new ic.c(this.s0));
    }
}
