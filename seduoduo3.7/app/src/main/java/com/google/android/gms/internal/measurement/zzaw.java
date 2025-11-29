package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzaw extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ zzt f20231e;

    /* renamed from: f */
    public final /* synthetic */ zzag f20232f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaw(zzag zzagVar, zzt zztVar) {
        super(zzagVar);
        this.f20232f = zzagVar;
        this.f20231e = zztVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20232f.f20188l;
        zzvVar.getCachedAppInstanceId(this.f20231e);
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: b */
    public final void mo24571b() {
        this.f20231e.mo22864a((Bundle) null);
    }
}
