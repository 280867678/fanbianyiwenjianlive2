package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzai extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ Bundle f20196e;

    /* renamed from: f */
    public final /* synthetic */ zzag f20197f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzai(zzag zzagVar, Bundle bundle) {
        super(zzagVar);
        this.f20197f = zzagVar;
        this.f20196e = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20197f.f20188l;
        zzvVar.setConditionalUserProperty(this.f20196e, this.f20190a);
    }
}
