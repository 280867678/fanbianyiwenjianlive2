package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzsn implements Comparable<zzsn> {
    public final boolean zza;
    public final boolean zzb;
    public final boolean zzc;
    public final boolean zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final boolean zzi;

    public zzsn(zzab zzabVar, zzsi zzsiVar, int i, @Nullable String str) {
        zzfss<String> zzfssVar;
        int i2;
        boolean z = false;
        this.zzb = zzsp.zzh(i, false);
        int i3 = zzabVar.zze;
        int i4 = zzsiVar.zzE;
        this.zzc = 1 == (i3 & 1);
        this.zzd = (i3 & 2) != 0;
        if (zzsiVar.zzu.isEmpty()) {
            zzfssVar = zzfss.zzp("");
        } else {
            zzfssVar = zzsiVar.zzu;
        }
        int i5 = 0;
        while (true) {
            if (i5 >= zzfssVar.size()) {
                i5 = Integer.MAX_VALUE;
                i2 = 0;
                break;
            }
            boolean z2 = zzsiVar.zzw;
            i2 = zzsp.zza(zzabVar, zzfssVar.get(i5), false);
            if (i2 > 0) {
                break;
            }
            i5++;
        }
        this.zze = i5;
        this.zzf = i2;
        int i6 = zzabVar.zzf;
        int i7 = zzsiVar.zzv;
        this.zzg = Integer.bitCount(0);
        int i8 = zzabVar.zzf;
        this.zzi = false;
        this.zzh = zzsp.zza(zzabVar, str, zzsp.zzf(str) == null);
        if (this.zzf > 0 || ((zzsiVar.zzu.isEmpty() && this.zzg > 0) || this.zzc || (this.zzd && this.zzh > 0))) {
            z = true;
        }
        this.zza = z;
    }

    /* renamed from: zza */
    public final int compareTo(zzsn zzsnVar) {
        zzfsh zzb = zzfsh.zzj().zzd(this.zzb, zzsnVar.zzb).zzc(Integer.valueOf(this.zze), Integer.valueOf(zzsnVar.zze), zzfuf.zzc().zza()).zzb(this.zzf, zzsnVar.zzf).zzb(this.zzg, zzsnVar.zzg).zzd(this.zzc, zzsnVar.zzc).zzc(Boolean.valueOf(this.zzd), Boolean.valueOf(zzsnVar.zzd), this.zzf == 0 ? zzfuf.zzc() : zzfuf.zzc().zza()).zzb(this.zzh, zzsnVar.zzh);
        if (this.zzg == 0) {
            boolean z = zzsnVar.zzi;
            zzb = zzb.zze(false, false);
        }
        return zzb.zza();
    }
}
