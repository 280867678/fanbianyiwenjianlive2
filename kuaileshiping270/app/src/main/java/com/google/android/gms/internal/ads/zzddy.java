package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import com.google.android.gms.ads.internal.util.zzg;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzddy implements zzgpr<zzddx> {
    public final zzgqe<zzfie> zza;
    public final zzgqe<zzcjf> zzb;
    public final zzgqe<ApplicationInfo> zzc;
    public final zzgqe<String> zzd;
    public final zzgqe<List<String>> zze;
    public final zzgqe<PackageInfo> zzf;
    public final zzgqe<zzfxa<String>> zzg;
    public final zzgqe<zzg> zzh;
    public final zzgqe<String> zzi;
    public final zzgqe<zzevq<Bundle>> zzj;

    public zzddy(zzgqe<zzfie> zzgqeVar, zzgqe<zzcjf> zzgqeVar2, zzgqe<ApplicationInfo> zzgqeVar3, zzgqe<String> zzgqeVar4, zzgqe<List<String>> zzgqeVar5, zzgqe<PackageInfo> zzgqeVar6, zzgqe<zzfxa<String>> zzgqeVar7, zzgqe<zzg> zzgqeVar8, zzgqe<String> zzgqeVar9, zzgqe<zzevq<Bundle>> zzgqeVar10) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
        this.zze = zzgqeVar5;
        this.zzf = zzgqeVar6;
        this.zzg = zzgqeVar7;
        this.zzh = zzgqeVar8;
        this.zzi = zzgqeVar9;
        this.zzj = zzgqeVar10;
    }

    /* renamed from: zza */
    public final zzddx zzb() {
        return new zzddx(this.zza.zzb(), ((zzcrb) this.zzb).zza(), ((zzecp) this.zzc).zzb(), ((zzecv) this.zzd).zzb(), zzblj.zza(), this.zzf.zzb(), zzgpq.zza(this.zzg), ((zzffg) this.zzh).zzb(), this.zzi.zzb(), ((zzevr) this.zzj).zzb());
    }
}
