package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzbj extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ boolean f20268e;

    /* renamed from: f */
    public final /* synthetic */ zzag f20269f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbj(zzag zzagVar, boolean z) {
        super(zzagVar);
        this.f20269f = zzagVar;
        this.f20268e = z;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20269f.f20188l;
        zzvVar.setDataCollectionEnabled(this.f20268e);
    }
}
