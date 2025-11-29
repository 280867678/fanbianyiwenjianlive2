package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.ic;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
public final class s extends ic.a {
    private final /* synthetic */ Bundle s0;
    private final /* synthetic */ x8 t0;
    private final /* synthetic */ ic u0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ic icVar, Bundle bundle, x8 x8Var) {
        super(icVar);
        this.u0 = icVar;
        this.s0 = bundle;
        this.t0 = x8Var;
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    final void a() throws RemoteException {
        za zaVar;
        zaVar = this.u0.i;
        zaVar.performAction(this.s0, this.t0, this.o0);
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    protected final void b() {
        this.t0.b((Bundle) null);
    }
}
