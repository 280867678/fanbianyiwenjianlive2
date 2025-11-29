package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.ic;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
public final class m extends ic.a {
    private final /* synthetic */ x8 s0;
    private final /* synthetic */ ic t0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ic icVar, x8 x8Var) {
        super(icVar);
        this.t0 = icVar;
        this.s0 = x8Var;
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    final void a() throws RemoteException {
        za zaVar;
        zaVar = this.t0.i;
        zaVar.getCachedAppInstanceId(this.s0);
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    protected final void b() {
        this.s0.b((Bundle) null);
    }
}
