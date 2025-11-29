package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.ic;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
public final class kc extends ic.a {
    private final /* synthetic */ String s0;
    private final /* synthetic */ String t0;
    private final /* synthetic */ Bundle u0;
    private final /* synthetic */ ic v0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc(ic icVar, String str, String str2, Bundle bundle) {
        super(icVar);
        this.v0 = icVar;
        this.s0 = str;
        this.t0 = str2;
        this.u0 = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    final void a() throws RemoteException {
        za zaVar;
        zaVar = this.v0.i;
        zaVar.clearConditionalUserProperty(this.s0, this.t0, this.u0);
    }
}
