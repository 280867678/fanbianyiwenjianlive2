package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.z */
/* loaded from: classes.dex */
public final class C3437z extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ boolean f20523c;

    /* renamed from: d */
    private final /* synthetic */ C3418mi f20524d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3437z(C3418mi miVar, boolean z) {
        super(miVar);
        this.f20524d = miVar;
        this.f20523c = z;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20524d.f20477r;
        kzVar.setDataCollectionEnabled(this.f20523c);
    }
}
