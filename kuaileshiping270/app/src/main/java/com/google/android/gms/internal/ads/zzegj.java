package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzg;

/* loaded from: classes6.dex */
public final class zzegj implements zzdgf, zzdeu {
    public static final Object zza = new Object();
    public static int zzb;
    public final zzg zzc;
    public final zzegs zzd;

    public zzegj(zzegs zzegsVar, zzg zzgVar) {
        this.zzd = zzegsVar;
        this.zzc = zzgVar;
    }

    private final void zzb(boolean z) {
        int i;
        int intValue;
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzeE)).booleanValue() && !this.zzc.zzL()) {
            synchronized (zza) {
                i = zzb;
                intValue = ((Integer) zzbgq.zzc().zzb(zzblj.zzeF)).intValue();
            }
            if (i < intValue) {
                this.zzd.zze(z);
                synchronized (zza) {
                    zzb++;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdeu
    public final void zza(zzbew zzbewVar) {
        zzb(false);
    }

    @Override // com.google.android.gms.internal.ads.zzdgf
    public final void zzn() {
        zzb(true);
    }
}
