package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.ic;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
public final class f extends ic.a {
    private final /* synthetic */ Activity s0;
    private final /* synthetic */ String t0;
    private final /* synthetic */ String u0;
    private final /* synthetic */ ic v0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ic icVar, Activity activity, String str, String str2) {
        super(icVar);
        this.v0 = icVar;
        this.s0 = activity;
        this.t0 = str;
        this.u0 = str2;
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    final void a() throws RemoteException {
        za zaVar;
        zaVar = this.v0.i;
        zaVar.setCurrentScreen(com.google.android.gms.dynamic.f.a(this.s0), this.t0, this.u0, this.o0);
    }
}
