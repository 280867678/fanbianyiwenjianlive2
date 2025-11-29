package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.i */
/* loaded from: classes.dex */
public final class C3301i extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ String f20281c;

    /* renamed from: d */
    private final /* synthetic */ C3418mi f20282d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3301i(C3418mi miVar, String str) {
        super(miVar);
        this.f20282d = miVar;
        this.f20281c = str;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20282d.f20477r;
        kzVar.beginAdUnitExposure(this.f20281c, this.f20479b);
    }
}
