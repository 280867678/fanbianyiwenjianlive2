package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdError;

/* loaded from: classes6.dex */
public final class zzems implements zzdga {
    public boolean zza = false;
    public final /* synthetic */ zzehw zzb;
    public final /* synthetic */ zzcjr zzc;
    public final /* synthetic */ zzemt zzd;

    public zzems(zzemt zzemtVar, zzehw zzehwVar, zzcjr zzcjrVar) {
        this.zzd = zzemtVar;
        this.zzb = zzehwVar;
        this.zzc = zzcjrVar;
    }

    private final void zze(zzbew zzbewVar) {
        int i = 1;
        if (true == ((Boolean) zzbgq.zzc().zzb(zzblj.zzdT)).booleanValue()) {
            i = 3;
        }
        this.zzc.zze(new zzehx(i, zzbewVar));
    }

    @Override // com.google.android.gms.internal.ads.zzdga
    public final void zza(int i) {
        if (!this.zza) {
            zze(new zzbew(i, zzemt.zze(this.zzb.zza, i), AdError.UNDEFINED_DOMAIN, null, null));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdga
    public final synchronized void zzb(zzbew zzbewVar) {
        this.zza = true;
        zze(zzbewVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdga
    public final synchronized void zzc(int i, @Nullable String str) {
        if (!this.zza) {
            this.zza = true;
            if (str == null) {
                str = zzemt.zze(this.zzb.zza, i);
            }
            zze(new zzbew(i, str, AdError.UNDEFINED_DOMAIN, null, null));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdga
    public final synchronized void zzd() {
        this.zzc.zzd(null);
    }
}
