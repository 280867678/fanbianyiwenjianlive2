package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.dynamic.f;
import com.google.android.gms.internal.measurement.ic;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
final class e0 extends ic.a {
    private final /* synthetic */ Activity s0;
    private final /* synthetic */ Bundle t0;
    private final /* synthetic */ ic.d u0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(ic.d dVar, Activity activity, Bundle bundle) {
        super(ic.this);
        this.u0 = dVar;
        this.s0 = activity;
        this.t0 = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    final void a() throws RemoteException {
        za zaVar;
        zaVar = ic.this.i;
        zaVar.onActivityCreated(f.a(this.s0), this.t0, this.p0);
    }
}
