package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzask implements zzasi {
    public final int zza;
    public final int zzb;
    public final zzawu zzc;

    public zzask(zzasf zzasfVar) {
        zzawu zzawuVar = zzasfVar.zza;
        this.zzc = zzawuVar;
        zzawuVar.zzv(12);
        this.zza = this.zzc.zzi();
        this.zzb = this.zzc.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzasi
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzasi
    public final int zzb() {
        int i = this.zza;
        return i == 0 ? this.zzc.zzi() : i;
    }

    @Override // com.google.android.gms.internal.ads.zzasi
    public final boolean zzc() {
        return this.zza != 0;
    }
}
