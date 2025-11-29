package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.MpegAudioHeader;

/* loaded from: classes6.dex */
public final class zzabj implements zzabi {
    public final long[] zza;
    public final long[] zzb;
    public final long zzc;
    public final long zzd;

    public zzabj(long[] jArr, long[] jArr2, long j, long j2) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j;
        this.zzd = j2;
    }

    @Nullable
    public static zzabj zza(long j, long j2, zzxj zzxjVar, zzfd zzfdVar) {
        int i;
        zzfdVar.zzG(10);
        int zze = zzfdVar.zze();
        if (zze <= 0) {
            return null;
        }
        int i2 = zzxjVar.zzd;
        long zzt = zzfn.zzt(zze, (i2 >= 32000 ? 1152 : MpegAudioHeader.SAMPLES_PER_FRAME_L3_V2) * 1000000, i2);
        int zzo = zzfdVar.zzo();
        int zzo2 = zzfdVar.zzo();
        int zzo3 = zzfdVar.zzo();
        zzfdVar.zzG(2);
        long j3 = j2 + zzxjVar.zzc;
        long[] jArr = new long[zzo];
        long[] jArr2 = new long[zzo];
        int i3 = 0;
        long j4 = j2;
        while (i3 < zzo) {
            int i4 = zzo2;
            long j5 = j3;
            jArr[i3] = (i3 * zzt) / zzo;
            jArr2[i3] = Math.max(j4, j5);
            if (zzo3 == 1) {
                i = zzfdVar.zzk();
            } else if (zzo3 == 2) {
                i = zzfdVar.zzo();
            } else if (zzo3 == 3) {
                i = zzfdVar.zzm();
            } else if (zzo3 != 4) {
                return null;
            } else {
                i = zzfdVar.zzn();
            }
            j4 += i * i4;
            i3++;
            j3 = j5;
            zzo2 = i4;
        }
        if (!(j == -1 || j == j4)) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("VBRI data size mismatch: ");
            sb.append(j);
            sb.append(", ");
            sb.append(j4);
            sb.toString();
        }
        return new zzabj(jArr, jArr2, zzt, j4);
    }

    @Override // com.google.android.gms.internal.ads.zzabi
    public final long zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzabi
    public final long zzc(long j) {
        return this.zza[zzfn.zzd(this.zzb, j, true, true)];
    }

    @Override // com.google.android.gms.internal.ads.zzxp
    public final long zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzxp
    public final zzxn zzg(long j) {
        int zzd = zzfn.zzd(this.zza, j, true, true);
        zzxq zzxqVar = new zzxq(this.zza[zzd], this.zzb[zzd]);
        if (zzxqVar.zzb < j) {
            long[] jArr = this.zza;
            if (zzd != jArr.length - 1) {
                int i = zzd + 1;
                return new zzxn(zzxqVar, new zzxq(jArr[i], this.zzb[i]));
            }
        }
        return new zzxn(zzxqVar, zzxqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxp
    public final boolean zzh() {
        return true;
    }
}
