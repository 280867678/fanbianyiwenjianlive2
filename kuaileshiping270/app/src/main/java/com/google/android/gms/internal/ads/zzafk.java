package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzafk implements zzafj {
    public final zzws zza;
    public final zzxt zzb;
    public final zzafm zzc;
    public final zzab zzd;
    public final int zze;
    public long zzf;
    public int zzg;
    public long zzh;

    public zzafk(zzws zzwsVar, zzxt zzxtVar, zzafm zzafmVar, String str, int i) throws zzbj {
        this.zza = zzwsVar;
        this.zzb = zzxtVar;
        this.zzc = zzafmVar;
        int i2 = (zzafmVar.zzb * zzafmVar.zze) / 8;
        int i3 = zzafmVar.zzd;
        if (i3 == i2) {
            int i4 = zzafmVar.zzc * i2;
            int i5 = i4 * 8;
            this.zze = Math.max(i2, i4 / 10);
            zzz zzzVar = new zzz();
            zzzVar.zzS(str);
            zzzVar.zzv(i5);
            zzzVar.zzO(i5);
            zzzVar.zzL(this.zze);
            zzzVar.zzw(zzafmVar.zzb);
            zzzVar.zzT(zzafmVar.zzc);
            zzzVar.zzN(i);
            this.zzd = zzzVar.zzY();
            return;
        }
        StringBuilder sb = new StringBuilder(50);
        sb.append("Expected block size: ");
        sb.append(i2);
        sb.append("; got: ");
        sb.append(i3);
        throw zzbj.zza(sb.toString(), null);
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final void zza(int i, long j) {
        this.zza.zzL(new zzafp(this.zzc, 1, i, j));
        this.zzb.zzk(this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final void zzb(long j) {
        this.zzf = j;
        this.zzg = 0;
        this.zzh = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final boolean zzc(zzwq zzwqVar, long j) throws IOException {
        int i;
        zzafm zzafmVar;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i <= 0 || (i2 = this.zzg) >= (i3 = this.zze)) {
                break;
            }
            int zza = zzxr.zza(this.zzb, zzwqVar, (int) Math.min(i3 - i2, j2), true);
            if (zza == -1) {
                j2 = 0;
            } else {
                this.zzg += zza;
                j2 -= zza;
            }
        }
        int i4 = this.zzc.zzd;
        int i5 = this.zzg / i4;
        if (i5 > 0) {
            long j3 = this.zzf;
            long zzt = zzfn.zzt(this.zzh, 1000000L, zzafmVar.zzc);
            int i6 = i5 * i4;
            int i7 = this.zzg - i6;
            this.zzb.zzs(j3 + zzt, 1, i6, i7, null);
            this.zzh += i5;
            this.zzg = i7;
        }
        return i <= 0;
    }
}
