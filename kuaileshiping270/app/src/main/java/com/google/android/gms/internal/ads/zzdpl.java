package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzdpl implements zzgpr<zzaxw> {
    public final zzgqe<zzcjf> zza;
    public final zzgqe<String> zzb;

    public zzdpl(zzgqe<zzcjf> zzgqeVar, zzgqe<String> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcjf zza = ((zzcrb) this.zza).zza();
        zzt.zzp();
        return new zzaxw(UUID.randomUUID().toString(), zza, "native", new JSONObject(), false, true);
    }
}
