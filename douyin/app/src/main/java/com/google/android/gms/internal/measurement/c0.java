package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.ic;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
public final class c0 extends ic.a {
    private final /* synthetic */ Long s0;
    private final /* synthetic */ String t0;
    private final /* synthetic */ String u0;
    private final /* synthetic */ Bundle v0;
    private final /* synthetic */ boolean w0;
    private final /* synthetic */ boolean x0;
    private final /* synthetic */ ic y0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(ic icVar, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(icVar);
        this.y0 = icVar;
        this.s0 = l;
        this.t0 = str;
        this.u0 = str2;
        this.v0 = bundle;
        this.w0 = z;
        this.x0 = z2;
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    final void a() throws RemoteException {
        za zaVar;
        Long l = this.s0;
        long longValue = l == null ? this.o0 : l.longValue();
        zaVar = this.y0.i;
        zaVar.logEvent(this.t0, this.u0, this.v0, this.w0, this.x0, longValue);
    }
}
