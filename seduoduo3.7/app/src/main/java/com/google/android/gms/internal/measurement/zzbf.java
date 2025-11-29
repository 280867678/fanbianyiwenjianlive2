package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzag;
import com.google.android.gms.measurement.internal.zzhd;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzbf extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ zzhd f20259e;

    /* renamed from: f */
    public final /* synthetic */ zzag f20260f;

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        zzv zzvVar;
        zzvVar = this.f20260f.f20188l;
        zzvVar.setEventInterceptor(new zzag.zza(this.f20259e));
    }
}
