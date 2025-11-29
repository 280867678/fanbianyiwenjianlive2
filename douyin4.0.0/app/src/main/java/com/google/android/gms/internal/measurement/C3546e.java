package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.e */
/* loaded from: classes.dex */
public final class C3546e extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ boolean f22124c;

    /* renamed from: d */
    private final /* synthetic */ C3781mi f22125d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3546e(C3781mi miVar, boolean z) {
        super(miVar);
        this.f22125d = miVar;
        this.f22124c = z;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22125d.f22503r;
        kzVar.setMeasurementEnabled(this.f22124c, this.f22504a);
    }
}
