package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzbh extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ zzt f20264e;

    /* renamed from: f */
    public final /* synthetic */ zzag f20265f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbh(zzag zzagVar, zzt zztVar) {
        super(zzagVar);
        this.f20265f = zzagVar;
        this.f20264e = zztVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20265f.f20188l;
        zzvVar.getAppInstanceId(this.f20264e);
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: b */
    public final void mo24571b() {
        this.f20264e.mo22864a((Bundle) null);
    }
}
