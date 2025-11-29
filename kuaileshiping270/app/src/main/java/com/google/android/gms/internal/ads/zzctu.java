package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzctu implements zzfdh {
    public final zzcui zza;
    public final zzgqe<Context> zzc;
    public final zzgqe<zzfbc<zzdvs, zzdvn>> zzd;
    public final zzgqe<zzfcq> zze;
    public final zzgqe<zzfda> zzg;
    public final zzgqe<zzfdk> zzh;
    public final zzgqe<String> zzi;
    public final zzgqe<zzfde> zzj;
    public final zzctu zzb = this;
    public final zzgqe<zzfea> zzf = zzgpq.zzc(zzfec.zza());

    public /* synthetic */ zzctu(zzcui zzcuiVar, Context context, String str, zzctt zzcttVar) {
        zzgqe zzgqeVar;
        zzgqe zzgqeVar2;
        zzgqe zzgqeVar3;
        zzgqe zzgqeVar4;
        zzgqe zzgqeVar5;
        this.zza = zzcuiVar;
        zzgpr zza = zzgps.zza(context);
        this.zzc = zza;
        zzgqeVar = this.zza.zzau;
        zzgqeVar2 = this.zza.zzav;
        this.zzd = new zzfbh(zza, zzgqeVar, zzgqeVar2);
        zzgqeVar3 = this.zza.zzau;
        this.zze = zzgpq.zzc(new zzfcr(zzgqeVar3));
        zzgqe<Context> zzgqeVar6 = this.zzc;
        zzgqeVar4 = this.zza.zzp;
        zzgqeVar5 = this.zza.zzO;
        zzgqe<zzfda> zzc = zzgpq.zzc(new zzfdb(zzgqeVar6, zzgqeVar4, zzgqeVar5, this.zzd, this.zze, zzfeh.zza(), this.zzf));
        this.zzg = zzc;
        this.zzh = zzgpq.zzc(new zzfdl(zzc, this.zze, this.zzf));
        zzgpr zzc2 = zzgps.zzc(str);
        this.zzi = zzc2;
        this.zzj = zzgpq.zzc(new zzfdf(zzc2, this.zzg, this.zzc, this.zze, this.zzf));
    }

    @Override // com.google.android.gms.internal.ads.zzfdh
    public final zzfde zza() {
        return this.zzj.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzfdh
    public final zzfdk zzb() {
        return this.zzh.zzb();
    }
}
