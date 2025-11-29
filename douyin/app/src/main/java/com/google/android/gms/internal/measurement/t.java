package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.dynamic.f;
import com.google.android.gms.internal.measurement.ic;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
public final class t extends ic.a {
    private final /* synthetic */ String t0;
    private final /* synthetic */ Object u0;
    private final /* synthetic */ ic x0;
    private final /* synthetic */ int s0 = 5;
    private final /* synthetic */ Object v0 = null;
    private final /* synthetic */ Object w0 = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(ic icVar, boolean z, int i, String str, Object obj, Object obj2, Object obj3) {
        super(false);
        this.x0 = icVar;
        this.t0 = str;
        this.u0 = obj;
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    final void a() throws RemoteException {
        za zaVar;
        zaVar = this.x0.i;
        zaVar.logHealthData(this.s0, this.t0, f.a(this.u0), f.a(this.v0), f.a(this.w0));
    }
}
