package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzt;

/* loaded from: classes6.dex */
public final class zzfbe {
    public static zzfbc<zzcyk, zzcyp> zza(Context context, zzffj zzffjVar, zzfgb zzfgbVar) {
        return zzc(context, zzffjVar, zzfgbVar);
    }

    public static zzfbc<zzcxz, zzcyf> zzb(Context context, zzffj zzffjVar, zzfgb zzfgbVar) {
        return zzc(context, zzffjVar, zzfgbVar);
    }

    public static <AppOpenAdRequestComponent extends zzdea<AppOpenAd>, AppOpenAd extends zzdav> zzfbc<AppOpenAdRequestComponent, AppOpenAd> zzc(Context context, zzffj zzffjVar, zzfgb zzfgbVar) {
        zzcif zzcifVar;
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzeM)).booleanValue()) {
            zzcifVar = zzt.zzo().zzh().zzg();
        } else {
            zzcifVar = zzt.zzo().zzh().zzh();
        }
        boolean z = false;
        if (zzcifVar != null && zzcifVar.zzh()) {
            z = true;
        }
        if (((Integer) zzbgq.zzc().zzb(zzblj.zzfc)).intValue() > 0) {
            if (!((Boolean) zzbgq.zzc().zzb(zzblj.zzeL)).booleanValue() || z) {
                zzfga zza = zzfgbVar.zza(zzffr.AppOpen, context, zzffjVar, new zzfag(new zzfad()));
                return new zzfai(new zzfas(new zzfar()), new zzfao(zza.zza, zzcjm.zza), zza.zzb, zza.zza.zza().zzf, zzcjm.zza);
            }
        }
        return new zzfar();
    }
}
