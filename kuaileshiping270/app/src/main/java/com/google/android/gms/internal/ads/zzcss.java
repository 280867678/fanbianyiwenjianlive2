package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzcss implements zzfaa {
    public final Context zza;
    public final zzbfi zzb;
    public final String zzc;
    public final zzcui zzd;
    public final zzgqe<Context> zzf;
    public final zzgqe<zzbfi> zzg;
    public final zzgqe<zzeox> zzh;
    public final zzgqe<zzezx> zzj;
    public final zzcss zze = this;
    public final zzgqe<zzepb> zzi = zzgpq.zzc(zzepd.zza());

    public /* synthetic */ zzcss(zzcui zzcuiVar, Context context, String str, zzbfi zzbfiVar, zzcsr zzcsrVar) {
        zzgqe zzgqeVar;
        zzgqe zzgqeVar2;
        zzgqe zzgqeVar3;
        this.zzd = zzcuiVar;
        this.zza = context;
        this.zzb = zzbfiVar;
        this.zzc = str;
        this.zzf = zzgps.zza(context);
        this.zzg = zzgps.zza(zzbfiVar);
        zzgqeVar = this.zzd.zzo;
        this.zzh = zzgpq.zzc(new zzeoy(zzgqeVar));
        zzgqe<Context> zzgqeVar4 = this.zzf;
        zzgqeVar2 = this.zzd.zzp;
        zzgqe<zzbfi> zzgqeVar5 = this.zzg;
        zzgqeVar3 = this.zzd.zzO;
        this.zzj = zzgpq.zzc(new zzezy(zzgqeVar4, zzgqeVar2, zzgqeVar5, zzgqeVar3, this.zzh, this.zzi, zzfeh.zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzfaa
    public final zzeoe zza() {
        return new zzeoe(this.zza, this.zzb, this.zzc, this.zzj.zzb(), this.zzh.zzb());
    }
}
