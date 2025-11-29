package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzash {
    public final int zza;
    public int zzb;
    public int zzc;
    public long zzd;
    public final boolean zze;
    public final zzawu zzf;
    public final zzawu zzg;
    public int zzh;
    public int zzi;

    public zzash(zzawu zzawuVar, zzawu zzawuVar2, boolean z) {
        this.zzg = zzawuVar;
        this.zzf = zzawuVar2;
        this.zze = z;
        zzawuVar2.zzv(12);
        this.zza = zzawuVar2.zzi();
        zzawuVar.zzv(12);
        this.zzi = zzawuVar.zzi();
        zzawm.zzf(zzawuVar.zze() != 1 ? false : true, "first_chunk must be 1");
        this.zzb = -1;
    }

    public final boolean zza() {
        int i = this.zzb + 1;
        this.zzb = i;
        if (i == this.zza) {
            return false;
        }
        this.zzd = this.zze ? this.zzf.zzn() : this.zzf.zzm();
        if (this.zzb == this.zzh) {
            this.zzc = this.zzg.zzi();
            this.zzg.zzw(4);
            int i2 = -1;
            int i3 = this.zzi - 1;
            this.zzi = i3;
            if (i3 > 0) {
                i2 = (-1) + this.zzg.zzi();
            }
            this.zzh = i2;
        }
        return true;
    }
}
