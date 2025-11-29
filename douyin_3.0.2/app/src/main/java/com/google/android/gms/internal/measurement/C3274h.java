package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.h */
/* loaded from: classes.dex */
public final class C3274h extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ C3418mi f20264c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3274h(C3418mi miVar) {
        super(miVar);
        this.f20264c = miVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20264c.f20477r;
        kzVar.resetAnalyticsData(this.f20478a);
    }
}
