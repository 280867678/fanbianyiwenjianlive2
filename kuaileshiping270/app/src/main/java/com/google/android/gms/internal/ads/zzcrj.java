package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzt;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzcrj implements zzgpr<zzceb> {
    public final zzgqe<Context> zza;

    public zzcrj(zzgqe<Context> zzgqeVar) {
        this.zza = zzgqeVar;
    }

    /* renamed from: zza */
    public final zzceb zzb() {
        Context zza = ((zzcqr) this.zza).zza();
        zzbwh zzb = zzt.zzf().zzb(zza, zzcjf.zza());
        zzbwb<JSONObject> zzbwbVar = zzbwe.zza;
        zzb.zza("google.afma.request.getAdDictionary", zzbwbVar, zzbwbVar);
        zzbwh zzb2 = zzt.zzf().zzb(zza, zzcjf.zza());
        zzbwb<JSONObject> zzbwbVar2 = zzbwe.zza;
        return new zzcea(zza, zzb2.zza("google.afma.sdkConstants.getSdkConstants", zzbwbVar2, zzbwbVar2));
    }
}
