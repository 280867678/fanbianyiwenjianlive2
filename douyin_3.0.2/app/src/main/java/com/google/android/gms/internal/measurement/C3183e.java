package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.e */
/* loaded from: classes.dex */
public final class C3183e extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ boolean f20098c;

    /* renamed from: d */
    private final /* synthetic */ C3418mi f20099d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3183e(C3418mi miVar, boolean z) {
        super(miVar);
        this.f20099d = miVar;
        this.f20098c = z;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20099d.f20477r;
        kzVar.setMeasurementEnabled(this.f20098c, this.f20478a);
    }
}
