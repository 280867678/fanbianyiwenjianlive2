package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzaem {
    public boolean zzc;
    public boolean zzd;
    public boolean zze;
    public final zzfk zza = new zzfk(0);
    public long zzf = C1080C.TIME_UNSET;
    public long zzg = C1080C.TIME_UNSET;
    public long zzh = C1080C.TIME_UNSET;
    public final zzfd zzb = new zzfd();

    public static long zzc(zzfd zzfdVar) {
        int zzc = zzfdVar.zzc();
        if (zzfdVar.zza() < 9) {
            return C1080C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        zzfdVar.zzB(bArr, 0, 9);
        zzfdVar.zzF(zzc);
        if ((bArr[0] & 196) != 68 || (bArr[2] & 4) != 4 || (bArr[4] & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return C1080C.TIME_UNSET;
        }
        long j = bArr[0];
        byte b = bArr[1];
        long j2 = bArr[2];
        return ((bArr[3] & 255) << 5) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | ((b & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((j2 & 3) << 13) | ((bArr[4] & 248) >> 3);
    }

    private final int zzf(zzwq zzwqVar) {
        zzfd zzfdVar = this.zzb;
        byte[] bArr = zzfn.zzf;
        int length = bArr.length;
        zzfdVar.zzD(bArr, 0);
        this.zzc = true;
        zzwqVar.zzj();
        return 0;
    }

    public static final int zzg(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public final int zza(zzwq zzwqVar, zzxm zzxmVar) throws IOException {
        boolean z = this.zze;
        long j = C1080C.TIME_UNSET;
        if (!z) {
            long zzc = zzwqVar.zzc();
            int min = (int) Math.min((long) SilenceSkippingAudioProcessor.PADDING_SILENCE_US, zzc);
            long j2 = zzc - min;
            if (zzwqVar.zze() != j2) {
                zzxmVar.zza = j2;
                return 1;
            }
            this.zzb.zzC(min);
            zzwqVar.zzj();
            ((zzwk) zzwqVar).zzm(this.zzb.zzH(), 0, min, false);
            zzfd zzfdVar = this.zzb;
            int zzc2 = zzfdVar.zzc();
            int zzd = zzfdVar.zzd() - 4;
            while (true) {
                if (zzd < zzc2) {
                    break;
                }
                if (zzg(zzfdVar.zzH(), zzd) == 442) {
                    zzfdVar.zzF(zzd + 4);
                    long zzc3 = zzc(zzfdVar);
                    if (zzc3 != C1080C.TIME_UNSET) {
                        j = zzc3;
                        break;
                    }
                }
                zzd--;
            }
            this.zzg = j;
            this.zze = true;
            return 0;
        } else if (this.zzg == C1080C.TIME_UNSET) {
            zzf(zzwqVar);
            return 0;
        } else if (!this.zzd) {
            int min2 = (int) Math.min((long) SilenceSkippingAudioProcessor.PADDING_SILENCE_US, zzwqVar.zzc());
            if (zzwqVar.zze() != 0) {
                zzxmVar.zza = 0L;
                return 1;
            }
            this.zzb.zzC(min2);
            zzwqVar.zzj();
            ((zzwk) zzwqVar).zzm(this.zzb.zzH(), 0, min2, false);
            zzfd zzfdVar2 = this.zzb;
            int zzc4 = zzfdVar2.zzc();
            int zzd2 = zzfdVar2.zzd();
            while (true) {
                if (zzc4 >= zzd2 - 3) {
                    break;
                }
                if (zzg(zzfdVar2.zzH(), zzc4) == 442) {
                    zzfdVar2.zzF(zzc4 + 4);
                    long zzc5 = zzc(zzfdVar2);
                    if (zzc5 != C1080C.TIME_UNSET) {
                        j = zzc5;
                        break;
                    }
                }
                zzc4++;
            }
            this.zzf = j;
            this.zzd = true;
            return 0;
        } else {
            long j3 = this.zzf;
            if (j3 == C1080C.TIME_UNSET) {
                zzf(zzwqVar);
                return 0;
            }
            long zzb = this.zza.zzb(this.zzg) - this.zza.zzb(j3);
            this.zzh = zzb;
            if (zzb < 0) {
                StringBuilder sb = new StringBuilder(65);
                sb.append("Invalid duration: ");
                sb.append(zzb);
                sb.append(". Using TIME_UNSET instead.");
                sb.toString();
                this.zzh = C1080C.TIME_UNSET;
            }
            zzf(zzwqVar);
            return 0;
        }
    }

    public final long zzb() {
        return this.zzh;
    }

    public final zzfk zzd() {
        return this.zza;
    }

    public final boolean zze() {
        return this.zzc;
    }
}
