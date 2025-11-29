package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzctg implements zzeai {
    public final Context zza;
    public final zzbso zzb;
    public final zzcui zzc;
    public final zzctg zzd = this;
    public final zzgqe<zzeai> zze = zzgps.zza(this);
    public final zzgqe<zzbso> zzf;
    public final zzgqe<zzead> zzg;
    public final zzgqe<zzeaf> zzh;

    public /* synthetic */ zzctg(zzcui zzcuiVar, Context context, zzbso zzbsoVar, zzctf zzctfVar) {
        this.zzc = zzcuiVar;
        this.zza = context;
        this.zzb = zzbsoVar;
        zzgpr zza = zzgps.zza(zzbsoVar);
        this.zzf = zza;
        zzeae zzeaeVar = new zzeae(zza);
        this.zzg = zzeaeVar;
        this.zzh = zzgpq.zzc(new zzeag(this.zze, zzeaeVar));
    }

    @Override // com.google.android.gms.internal.ads.zzeai
    public final zzdzz zzb() {
        return new zzcta(this.zzc, this.zzd, null);
    }

    @Override // com.google.android.gms.internal.ads.zzeai
    public final zzeaf zzd() {
        return this.zzh.zzb();
    }
}
