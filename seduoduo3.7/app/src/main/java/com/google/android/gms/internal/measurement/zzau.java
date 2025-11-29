package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzau extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ String f20227e;

    /* renamed from: f */
    public final /* synthetic */ zzag f20228f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzau(zzag zzagVar, String str) {
        super(zzagVar);
        this.f20228f = zzagVar;
        this.f20227e = str;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20228f.f20188l;
        zzvVar.endAdUnitExposure(this.f20227e, this.f20191b);
    }
}
