package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.ic;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
public final class q extends ic.a {
    private final /* synthetic */ String s0;
    private final /* synthetic */ String t0;
    private final /* synthetic */ boolean u0;
    private final /* synthetic */ x8 v0;
    private final /* synthetic */ ic w0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ic icVar, String str, String str2, boolean z, x8 x8Var) {
        super(icVar);
        this.w0 = icVar;
        this.s0 = str;
        this.t0 = str2;
        this.u0 = z;
        this.v0 = x8Var;
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    final void a() throws RemoteException {
        za zaVar;
        zaVar = this.w0.i;
        zaVar.getUserProperties(this.s0, this.t0, this.u0, this.v0);
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    protected final void b() {
        this.v0.b((Bundle) null);
    }
}
