package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzcta implements zzdzz {
    public final zzcui zza;
    public final zzctg zzb;
    public Long zzc;
    public String zzd;

    public /* synthetic */ zzcta(zzcui zzcuiVar, zzctg zzctgVar, zzcsz zzcszVar) {
        this.zza = zzcuiVar;
        this.zzb = zzctgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdzz
    public final /* synthetic */ zzdzz zza(String str) {
        if (str != null) {
            this.zzd = str;
            return this;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzdzz
    public final /* bridge */ /* synthetic */ zzdzz zzb(long j) {
        this.zzc = Long.valueOf(j);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdzz
    public final zzeaa zzc() {
        zzgpz.zzc(this.zzc, Long.class);
        zzgpz.zzc(this.zzd, String.class);
        return new zzctc(this.zza, this.zzb, this.zzc, this.zzd, null);
    }
}
