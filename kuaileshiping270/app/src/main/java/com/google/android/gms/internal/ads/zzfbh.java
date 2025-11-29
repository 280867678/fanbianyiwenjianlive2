package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzt;

/* loaded from: classes6.dex */
public final class zzfbh implements zzgpr<zzfbc<zzdvs, zzdvn>> {
    public final zzgqe<Context> zza;
    public final zzgqe<zzffj> zzb;
    public final zzgqe<zzfgb> zzc;

    public zzfbh(zzgqe<Context> zzgqeVar, zzgqe<zzffj> zzgqeVar2, zzgqe<zzfgb> zzgqeVar3) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
    }

    /* renamed from: zza */
    public final zzfbc<zzdvs, zzdvn> zzb() {
        zzcif zzcifVar;
        Context zzb = this.zza.zzb();
        zzffj zzb2 = this.zzb.zzb();
        zzfgb zzb3 = this.zzc.zzb();
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzeM)).booleanValue()) {
            zzcifVar = zzt.zzo().zzh().zzg();
        } else {
            zzcifVar = zzt.zzo().zzh().zzh();
        }
        boolean z = false;
        if (zzcifVar != null && zzcifVar.zzh()) {
            z = true;
        }
        if (((Integer) zzbgq.zzc().zzb(zzblj.zzeO)).intValue() > 0) {
            if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzeL)).booleanValue() || z) {
                zzfga zza = zzb3.zza(zzffr.Rewarded, zzb, zzb2, new zzfag(new zzfad()));
                return new zzfai(new zzfas(new zzfar()), new zzfao(zza.zza, zzcjm.zza), zza.zzb, zza.zza.zza().zzf, zzcjm.zza);
            }
        }
        return new zzfar();
    }
}
