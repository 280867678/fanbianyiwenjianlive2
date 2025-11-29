package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.google.android.gms.ads.internal.overlay.zzo;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes6.dex */
public final class zzdoc implements zzdgf, zzo {
    @Nullable
    @VisibleForTesting
    public IObjectWrapper zza;
    public final Context zzb;
    @Nullable
    public final zzcop zzc;
    public final zzfdn zzd;
    public final zzcjf zze;
    public final zzbbg zzf;

    public zzdoc(Context context, @Nullable zzcop zzcopVar, zzfdn zzfdnVar, zzcjf zzcjfVar, zzbbg zzbbgVar) {
        this.zzb = context;
        this.zzc = zzcopVar;
        this.zzd = zzfdnVar;
        this.zze = zzcjfVar;
        this.zzf = zzbbgVar;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zzb() {
        zzcop zzcopVar;
        if (this.zza != null && (zzcopVar = this.zzc) != null) {
            zzcopVar.zzd("onSdkImpression", new ArrayMap());
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zzbK() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zzbS() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zzbz() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zze() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final void zzf(int i) {
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzdgf
    public final void zzn() {
        zzcbn zzcbnVar;
        zzcbo zzcboVar;
        zzcbo zzcboVar2;
        zzbbg zzbbgVar = this.zzf;
        if ((zzbbgVar == zzbbg.REWARD_BASED_VIDEO_AD || zzbbgVar == zzbbg.INTERSTITIAL || zzbbgVar == zzbbg.APP_OPEN) && this.zzd.zzQ && this.zzc != null && zzt.zzh().zzi(this.zzb)) {
            zzcjf zzcjfVar = this.zze;
            int i = zzcjfVar.zzb;
            int i2 = zzcjfVar.zzc;
            StringBuilder sb = new StringBuilder(23);
            sb.append(i);
            sb.append(".");
            sb.append(i2);
            String sb2 = sb.toString();
            String zza = this.zzd.zzS.zza();
            if (this.zzd.zzS.zzb() == 1) {
                zzcbnVar = zzcbn.VIDEO;
                zzcboVar = zzcbo.DEFINED_BY_JAVASCRIPT;
            } else {
                if (this.zzd.zzV == 2) {
                    zzcboVar2 = zzcbo.UNSPECIFIED;
                } else {
                    zzcboVar2 = zzcbo.BEGIN_TO_RENDER;
                }
                zzcboVar = zzcboVar2;
                zzcbnVar = zzcbn.HTML_DISPLAY;
            }
            IObjectWrapper zza2 = zzt.zzh().zza(sb2, this.zzc.zzI(), "", "javascript", zza, zzcboVar, zzcbnVar, this.zzd.zzaj);
            this.zza = zza2;
            if (zza2 != null) {
                zzt.zzh().zzg(this.zza, (View) this.zzc);
                this.zzc.zzar(this.zza);
                zzt.zzh().zzh(this.zza);
                this.zzc.zzd("onSdkLoaded", new ArrayMap());
            }
        }
    }
}
