package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import com.google.android.gms.ads.internal.util.zzg;

/* loaded from: classes6.dex */
public final class zzetr implements zzgpr<zzetp> {
    public final zzgqe<zzfxb> zza;
    public final zzgqe<zzfef> zzb;
    public final zzgqe<PackageInfo> zzc;
    public final zzgqe<zzg> zzd;

    public zzetr(zzgqe<zzfxb> zzgqeVar, zzgqe<zzfef> zzgqeVar2, zzgqe<PackageInfo> zzgqeVar3, zzgqe<zzg> zzgqeVar4) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfxb zzfxbVar = zzcjm.zza;
        zzgpz.zzb(zzfxbVar);
        return new zzetp(zzfxbVar, ((zzdei) this.zzb).zza(), this.zzc.zzb(), ((zzffg) this.zzd).zzb());
    }
}
