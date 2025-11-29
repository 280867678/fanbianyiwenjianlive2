package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.ads.internal.zzt;

/* loaded from: classes6.dex */
public final class zzddj implements zzdhm {
    public final Context zza;
    public final zzfef zzb;
    public final zzcjf zzc;
    public final zzg zzd;
    public final zzebb zze;

    public zzddj(Context context, zzfef zzfefVar, zzcjf zzcjfVar, zzg zzgVar, zzebb zzebbVar) {
        this.zza = context;
        this.zzb = zzfefVar;
        this.zzc = zzcjfVar;
        this.zzd = zzgVar;
        this.zze = zzebbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdhm
    public final void zzd(zzcdq zzcdqVar) {
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzcA)).booleanValue()) {
            zzt.zza().zzc(this.zza, this.zzc, this.zzb.zzf, this.zzd.zzg());
        }
        this.zze.zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzdhm
    public final void zze(zzfdz zzfdzVar) {
    }
}
