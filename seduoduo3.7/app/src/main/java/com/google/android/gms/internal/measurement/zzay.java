package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzay extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ zzt f20235e;

    /* renamed from: f */
    public final /* synthetic */ zzag f20236f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzay(zzag zzagVar, zzt zztVar) {
        super(zzagVar);
        this.f20236f = zzagVar;
        this.f20235e = zztVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20236f.f20188l;
        zzvVar.getCurrentScreenName(this.f20235e);
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: b */
    public final void mo24571b() {
        this.f20235e.mo22864a((Bundle) null);
    }
}
