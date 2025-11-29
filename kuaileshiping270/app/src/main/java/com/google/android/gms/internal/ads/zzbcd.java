package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzbcd extends zzgkh<zzbce, zzbcd> implements zzglw {
    public zzbcd() {
        super(zzbce.zza());
    }

    public final zzbcd zza(String str) {
        if (this.zzb) {
            zzal();
            this.zzb = false;
        }
        zzbce.zzd((zzbce) this.zza, str);
        return this;
    }

    public final zzbcd zzb(zzbdw zzbdwVar) {
        if (this.zzb) {
            zzal();
            this.zzb = false;
        }
        zzbce.zze((zzbce) this.zza, zzbdwVar);
        return this;
    }

    public /* synthetic */ zzbcd(zzbbd zzbbdVar) {
        super(zzbce.zza());
    }
}
