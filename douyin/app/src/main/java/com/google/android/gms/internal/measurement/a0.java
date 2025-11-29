package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.dynamic.f;
import com.google.android.gms.internal.measurement.ic;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
public final class a0 extends ic.a {
    private final /* synthetic */ String s0;
    private final /* synthetic */ String t0;
    private final /* synthetic */ Object u0;
    private final /* synthetic */ boolean v0;
    private final /* synthetic */ ic w0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(ic icVar, String str, String str2, Object obj, boolean z) {
        super(icVar);
        this.w0 = icVar;
        this.s0 = str;
        this.t0 = str2;
        this.u0 = obj;
        this.v0 = z;
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    final void a() throws RemoteException {
        za zaVar;
        zaVar = this.w0.i;
        zaVar.setUserProperty(this.s0, this.t0, f.a(this.u0), this.v0, this.o0);
    }
}
