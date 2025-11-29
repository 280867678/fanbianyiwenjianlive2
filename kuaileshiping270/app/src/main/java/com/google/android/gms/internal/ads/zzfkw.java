package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;

/* loaded from: classes6.dex */
public final class zzfkw {
    public static zzfkw zza;
    public float zzb = 0.0f;
    public final zzfko zzc;
    public final zzfkm zzd;
    public zzfkn zze;
    public zzfkp zzf;

    public zzfkw(zzfko zzfkoVar, zzfkm zzfkmVar) {
        this.zzc = zzfkoVar;
        this.zzd = zzfkmVar;
    }

    public static zzfkw zzb() {
        if (zza == null) {
            zza = new zzfkw(new zzfko(), new zzfkm());
        }
        return zza;
    }

    public final float zza() {
        return this.zzb;
    }

    public final void zzc(Context context) {
        this.zze = new zzfkn(new Handler(), context, new zzfkl(), this, null);
    }

    public final void zzd(float f) {
        this.zzb = f;
        if (this.zzf == null) {
            this.zzf = zzfkp.zza();
        }
        for (zzfke zzfkeVar : this.zzf.zzb()) {
            zzfkeVar.zzg().zzh(f);
        }
    }

    public final void zze() {
        zzfkr.zza().zzg(this);
        zzfkr.zza().zzd();
        if (zzfkr.zza().zzf()) {
            zzfls.zzd().zzi();
        }
        this.zze.zza();
    }

    public final void zzf() {
        zzfls.zzd().zzj();
        zzfkr.zza().zze();
        this.zze.zzb();
    }
}
