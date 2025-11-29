package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzcsi implements zzeym {
    public final zzcui zza;
    public final zzcsi zzb = this;
    public final zzgqe<Context> zzc;
    public final zzgqe<String> zzd;
    public final zzgqe<zzfbc<zzcxz, zzcyf>> zze;
    public final zzgqe<zzezj> zzf;
    public final zzgqe<zzeyd> zzg;
    public final zzgqe<zzeyj> zzh;
    public final zzgqe<zzfbc<zzcyk, zzcyp>> zzi;
    public final zzgqe<zzezl> zzj;
    public final zzgqe<zzezr> zzk;

    public /* synthetic */ zzcsi(zzcui zzcuiVar, Context context, String str, zzcsh zzcshVar) {
        zzgqe zzgqeVar;
        zzgqe zzgqeVar2;
        zzgqe zzgqeVar3;
        zzgqe zzgqeVar4;
        zzgqe zzgqeVar5;
        zzgqe zzgqeVar6;
        zzgqe zzgqeVar7;
        zzgqe zzgqeVar8;
        zzgqe zzgqeVar9;
        zzgqe zzgqeVar10;
        zzgqe zzgqeVar11;
        zzgqe zzgqeVar12;
        this.zza = zzcuiVar;
        this.zzc = zzgps.zza(context);
        this.zzd = zzgps.zza(str);
        zzgqe<Context> zzgqeVar13 = this.zzc;
        zzgqeVar = this.zza.zzau;
        zzgqeVar2 = this.zza.zzav;
        this.zze = new zzfbg(zzgqeVar13, zzgqeVar, zzgqeVar2);
        zzgqeVar3 = this.zza.zzau;
        this.zzf = zzgpq.zzc(new zzezk(zzgqeVar3));
        zzgqe<Context> zzgqeVar14 = this.zzc;
        zzgqeVar4 = this.zza.zzp;
        zzgqeVar5 = this.zza.zzO;
        this.zzg = zzgpq.zzc(new zzeye(zzgqeVar14, zzgqeVar4, zzgqeVar5, this.zze, this.zzf, zzfeh.zza()));
        zzgqeVar6 = this.zza.zzO;
        zzgqe<Context> zzgqeVar15 = this.zzc;
        zzgqe<String> zzgqeVar16 = this.zzd;
        zzgqe<zzeyd> zzgqeVar17 = this.zzg;
        zzgqe<zzezj> zzgqeVar18 = this.zzf;
        zzgqeVar7 = this.zza.zzi;
        this.zzh = zzgpq.zzc(new zzeyk(zzgqeVar6, zzgqeVar15, zzgqeVar16, zzgqeVar17, zzgqeVar18, zzgqeVar7));
        zzgqe<Context> zzgqeVar19 = this.zzc;
        zzgqeVar8 = this.zza.zzau;
        zzgqeVar9 = this.zza.zzav;
        this.zzi = new zzfbf(zzgqeVar19, zzgqeVar8, zzgqeVar9);
        zzgqe<Context> zzgqeVar20 = this.zzc;
        zzgqeVar10 = this.zza.zzp;
        zzgqeVar11 = this.zza.zzO;
        this.zzj = zzgpq.zzc(new zzezm(zzgqeVar20, zzgqeVar10, zzgqeVar11, this.zzi, this.zzf, zzfeh.zza()));
        zzgqeVar12 = this.zza.zzO;
        this.zzk = zzgpq.zzc(new zzezs(zzgqeVar12, this.zzc, this.zzd, this.zzj, this.zzf));
    }

    @Override // com.google.android.gms.internal.ads.zzeym
    public final zzeyj zza() {
        return this.zzh.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzeym
    public final zzezr zzb() {
        return this.zzk.zzb();
    }
}
