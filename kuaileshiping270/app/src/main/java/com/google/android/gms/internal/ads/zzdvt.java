package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzdvt implements zzgpr<zzeht<zzdvn>> {
    public final zzgqe<zzemt<zzdvn, zzfev, zzejq>> zza;
    public final zzgqe<zzemt<zzdvn, zzfev, zzejp>> zzb;
    public final zzgqe<zzfef> zzc;

    public zzdvt(zzgqe<zzemt<zzdvn, zzfev, zzejq>> zzgqeVar, zzgqe<zzemt<zzdvn, zzfev, zzejp>> zzgqeVar2, zzgqe<zzfef> zzgqeVar3) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* synthetic */ Object zzb() {
        zzgqe<zzemt<zzdvn, zzfev, zzejq>> zzgqeVar = this.zza;
        zzgqe<zzemt<zzdvn, zzfev, zzejp>> zzgqeVar2 = this.zzb;
        int i = ((zzdei) this.zzc).zza().zzo.zza;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        } else if (i2 != 0) {
            return ((zzemu) zzgqeVar2).zzb();
        } else {
            return ((zzemu) zzgqeVar).zzb();
        }
    }
}
