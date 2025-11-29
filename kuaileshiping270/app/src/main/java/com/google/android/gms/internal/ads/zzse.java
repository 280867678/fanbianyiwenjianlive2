package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzse implements Comparable<zzse> {
    public final boolean zza;
    @Nullable
    public final String zzb;
    public final zzsi zzc;
    public final boolean zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final boolean zzj;
    public final int zzk;
    public final int zzl;
    public final int zzm;
    public final int zzn;

    public zzse(zzab zzabVar, zzsi zzsiVar, int i) {
        int i2;
        int i3;
        int i4;
        this.zzc = zzsiVar;
        this.zzb = zzsp.zzf(zzabVar.zzd);
        int i5 = 0;
        this.zzd = zzsp.zzh(i, false);
        int i6 = 0;
        while (true) {
            i2 = Integer.MAX_VALUE;
            if (i6 >= zzsiVar.zzp.size()) {
                i6 = Integer.MAX_VALUE;
                i3 = 0;
                break;
            }
            i3 = zzsp.zza(zzabVar, zzsiVar.zzp.get(i6), false);
            if (i3 > 0) {
                break;
            }
            i6++;
        }
        this.zzf = i6;
        this.zze = i3;
        int i7 = zzabVar.zzf;
        int i8 = zzsiVar.zzq;
        this.zzg = Integer.bitCount(0);
        this.zzj = 1 == (zzabVar.zze & 1);
        this.zzk = zzabVar.zzz;
        this.zzl = zzabVar.zzA;
        int i9 = zzabVar.zzi;
        this.zzm = i9;
        if (i9 != -1) {
            int i10 = zzsiVar.zzs;
        }
        if (zzabVar.zzz != -1) {
            int i11 = zzsiVar.zzr;
        }
        this.zza = true;
        String[] zzab = zzfn.zzab();
        int i12 = 0;
        while (true) {
            if (i12 >= zzab.length) {
                i12 = Integer.MAX_VALUE;
                i4 = 0;
                break;
            }
            i4 = zzsp.zza(zzabVar, zzab[i12], false);
            if (i4 > 0) {
                break;
            }
            i12++;
        }
        this.zzh = i12;
        this.zzi = i4;
        while (true) {
            if (i5 < zzsiVar.zzt.size()) {
                String str = zzabVar.zzm;
                if (str != null && str.equals(zzsiVar.zzt.get(i5))) {
                    i2 = i5;
                    break;
                }
                i5++;
            } else {
                break;
            }
        }
        this.zzn = i2;
    }

    /* renamed from: zza */
    public final int compareTo(zzse zzseVar) {
        zzfuf zzfufVar;
        zzfuf zzfufVar2;
        zzfuf zzfufVar3;
        if (this.zzd) {
            zzfufVar = zzsp.zzb;
        } else {
            zzfufVar3 = zzsp.zzb;
            zzfufVar = zzfufVar3.zza();
        }
        zzfsh zzb = zzfsh.zzj().zzd(this.zzd, zzseVar.zzd).zzc(Integer.valueOf(this.zzf), Integer.valueOf(zzseVar.zzf), zzfuf.zzc().zza()).zzb(this.zze, zzseVar.zze).zzb(this.zzg, zzseVar.zzg);
        boolean z = zzseVar.zza;
        zzfsh zzc = zzb.zzd(true, true).zzc(Integer.valueOf(this.zzn), Integer.valueOf(zzseVar.zzn), zzfuf.zzc().zza());
        Integer valueOf = Integer.valueOf(this.zzm);
        Integer valueOf2 = Integer.valueOf(zzseVar.zzm);
        boolean z2 = this.zzc.zzx;
        zzfufVar2 = zzsp.zzc;
        zzfsh zzc2 = zzc.zzc(valueOf, valueOf2, zzfufVar2).zzd(this.zzj, zzseVar.zzj).zzc(Integer.valueOf(this.zzh), Integer.valueOf(zzseVar.zzh), zzfuf.zzc().zza()).zzb(this.zzi, zzseVar.zzi).zzc(Integer.valueOf(this.zzk), Integer.valueOf(zzseVar.zzk), zzfufVar).zzc(Integer.valueOf(this.zzl), Integer.valueOf(zzseVar.zzl), zzfufVar);
        Integer valueOf3 = Integer.valueOf(this.zzm);
        Integer valueOf4 = Integer.valueOf(zzseVar.zzm);
        if (!zzfn.zzP(this.zzb, zzseVar.zzb)) {
            zzfufVar = zzsp.zzc;
        }
        return zzc2.zzc(valueOf3, valueOf4, zzfufVar).zza();
    }
}
