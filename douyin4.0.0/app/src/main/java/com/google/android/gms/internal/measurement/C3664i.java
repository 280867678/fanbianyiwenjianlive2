package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.i */
/* loaded from: classes.dex */
public final class C3664i extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ String f22307c;

    /* renamed from: d */
    private final /* synthetic */ C3781mi f22308d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3664i(C3781mi miVar, String str) {
        super(miVar);
        this.f22308d = miVar;
        this.f22307c = str;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22308d.f22503r;
        kzVar.beginAdUnitExposure(this.f22307c, this.f22505b);
    }
}
