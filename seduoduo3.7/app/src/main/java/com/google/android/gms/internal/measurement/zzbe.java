package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzbe extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ String f20256e;

    /* renamed from: f */
    public final /* synthetic */ zzt f20257f;

    /* renamed from: g */
    public final /* synthetic */ zzag f20258g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbe(zzag zzagVar, String str, zzt zztVar) {
        super(zzagVar);
        this.f20258g = zzagVar;
        this.f20256e = str;
        this.f20257f = zztVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20258g.f20188l;
        zzvVar.getMaxUserProperties(this.f20256e, this.f20257f);
    }

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: b */
    public final void mo24571b() {
        this.f20257f.mo22864a((Bundle) null);
    }
}
