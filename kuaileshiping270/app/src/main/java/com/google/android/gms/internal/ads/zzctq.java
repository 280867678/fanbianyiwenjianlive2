package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzctq implements zzfbt {
    public final zzcui zza;
    public final zzctq zzb = this;
    public final zzgqe<Context> zzc;
    public final zzgqe<zzbfi> zzd;
    public final zzgqe<String> zze;
    public final zzgqe<zzeox> zzf;
    public final zzgqe<zzfcq> zzg;
    public final zzgqe<zzfbq> zzh;
    public final zzgqe<zzepf> zzi;

    public /* synthetic */ zzctq(zzcui zzcuiVar, Context context, String str, zzbfi zzbfiVar, zzctp zzctpVar) {
        zzgqe zzgqeVar;
        zzgqe zzgqeVar2;
        zzgqe zzgqeVar3;
        zzgqe zzgqeVar4;
        this.zza = zzcuiVar;
        this.zzc = zzgps.zza(context);
        this.zzd = zzgps.zza(zzbfiVar);
        this.zze = zzgps.zza(str);
        zzgqeVar = this.zza.zzo;
        this.zzf = zzgpq.zzc(new zzeoy(zzgqeVar));
        zzgqeVar2 = this.zza.zzau;
        this.zzg = zzgpq.zzc(new zzfcr(zzgqeVar2));
        zzgqe<Context> zzgqeVar5 = this.zzc;
        zzgqeVar3 = this.zza.zzp;
        zzgqeVar4 = this.zza.zzO;
        zzgqe<zzfbq> zzc = zzgpq.zzc(new zzfbr(zzgqeVar5, zzgqeVar3, zzgqeVar4, this.zzf, this.zzg, zzfeh.zza()));
        this.zzh = zzc;
        this.zzi = zzgpq.zzc(new zzepg(this.zzc, this.zzd, this.zze, zzc, this.zzf, this.zzg));
    }

    @Override // com.google.android.gms.internal.ads.zzfbt
    public final zzepf zza() {
        return this.zzi.zzb();
    }
}
