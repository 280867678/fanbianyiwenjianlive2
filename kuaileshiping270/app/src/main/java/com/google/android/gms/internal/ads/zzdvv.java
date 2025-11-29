package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzdvv implements zzgpr<zzbbg> {
    public final zzgqe<zzfef> zza;

    public zzdvv(zzgqe<zzfef> zzgqeVar) {
        this.zza = zzgqeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbbg zzbbgVar;
        if (((zzdei) this.zza).zza().zzo.zza == 3) {
            zzbbgVar = zzbbg.REWARDED_INTERSTITIAL;
        } else {
            zzbbgVar = zzbbg.REWARD_BASED_VIDEO_AD;
        }
        zzgpz.zzb(zzbbgVar);
        return zzbbgVar;
    }
}
