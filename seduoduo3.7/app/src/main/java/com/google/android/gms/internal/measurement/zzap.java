package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzap extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ Boolean f20219e;

    /* renamed from: f */
    public final /* synthetic */ zzag f20220f;

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzv zzvVar2;
        if (this.f20219e != null) {
            zzvVar2 = this.f20220f.f20188l;
            zzvVar2.setMeasurementEnabled(this.f20219e.booleanValue(), this.f20190a);
            return;
        }
        zzvVar = this.f20220f.f20188l;
        zzvVar.clearMeasurementEnabled(this.f20190a);
    }
}
