package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzav extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ String f20229e;

    /* renamed from: f */
    public final /* synthetic */ zzag f20230f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzav(zzag zzagVar, String str) {
        super(zzagVar);
        this.f20230f = zzagVar;
        this.f20229e = str;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20230f.f20188l;
        zzvVar.beginAdUnitExposure(this.f20229e, this.f20191b);
    }
}
