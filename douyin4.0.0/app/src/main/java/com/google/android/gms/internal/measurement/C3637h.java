package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.h */
/* loaded from: classes.dex */
public final class C3637h extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ C3781mi f22290c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3637h(C3781mi miVar) {
        super(miVar);
        this.f22290c = miVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22290c.f22503r;
        kzVar.resetAnalyticsData(this.f22504a);
    }
}
