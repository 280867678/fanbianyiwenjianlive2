package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.extractor.p029ts.TsExtractor;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzaev {
    public boolean zzc;
    public boolean zzd;
    public boolean zze;
    public final zzfk zza = new zzfk(0);
    public long zzf = C1080C.TIME_UNSET;
    public long zzg = C1080C.TIME_UNSET;
    public long zzh = C1080C.TIME_UNSET;
    public final zzfd zzb = new zzfd();

    public zzaev(int i) {
    }

    private final int zze(zzwq zzwqVar) {
        zzfd zzfdVar = this.zzb;
        byte[] bArr = zzfn.zzf;
        int length = bArr.length;
        zzfdVar.zzD(bArr, 0);
        this.zzc = true;
        zzwqVar.zzj();
        return 0;
    }

    public final int zza(zzwq zzwqVar, zzxm zzxmVar, int i) throws IOException {
        if (i <= 0) {
            zze(zzwqVar);
            return 0;
        }
        boolean z = this.zze;
        long j = C1080C.TIME_UNSET;
        if (!z) {
            long zzc = zzwqVar.zzc();
            int min = (int) Math.min(112800L, zzc);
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
            int zzd = zzfdVar.zzd();
            int i2 = zzd - 188;
            while (true) {
                if (i2 < zzc2) {
                    break;
                }
                byte[] zzH = zzfdVar.zzH();
                int i3 = -4;
                int i4 = 0;
                while (true) {
                    if (i3 > 4) {
                        break;
                    }
                    int i5 = (i3 * TsExtractor.TS_PACKET_SIZE) + i2;
                    if (i5 < zzc2 || i5 >= zzd || zzH[i5] != 71) {
                        i4 = 0;
                    } else {
                        i4++;
                        if (i4 == 5) {
                            long zzb = zzaff.zzb(zzfdVar, i2, i);
                            if (zzb != C1080C.TIME_UNSET) {
                                j = zzb;
                                break;
                            }
                        }
                    }
                    i3++;
                }
                i2--;
            }
            this.zzg = j;
            this.zze = true;
            return 0;
        } else if (this.zzg == C1080C.TIME_UNSET) {
            zze(zzwqVar);
            return 0;
        } else if (!this.zzd) {
            int min2 = (int) Math.min(112800L, zzwqVar.zzc());
            if (zzwqVar.zze() != 0) {
                zzxmVar.zza = 0L;
                return 1;
            }
            this.zzb.zzC(min2);
            zzwqVar.zzj();
            ((zzwk) zzwqVar).zzm(this.zzb.zzH(), 0, min2, false);
            zzfd zzfdVar2 = this.zzb;
            int zzc3 = zzfdVar2.zzc();
            int zzd2 = zzfdVar2.zzd();
            while (true) {
                if (zzc3 >= zzd2) {
                    break;
                }
                if (zzfdVar2.zzH()[zzc3] == 71) {
                    long zzb2 = zzaff.zzb(zzfdVar2, zzc3, i);
                    if (zzb2 != C1080C.TIME_UNSET) {
                        j = zzb2;
                        break;
                    }
                }
                zzc3++;
            }
            this.zzf = j;
            this.zzd = true;
            return 0;
        } else {
            long j3 = this.zzf;
            if (j3 == C1080C.TIME_UNSET) {
                zze(zzwqVar);
                return 0;
            }
            long zzb3 = this.zza.zzb(this.zzg) - this.zza.zzb(j3);
            this.zzh = zzb3;
            if (zzb3 < 0) {
                StringBuilder sb = new StringBuilder(65);
                sb.append("Invalid duration: ");
                sb.append(zzb3);
                sb.append(". Using TIME_UNSET instead.");
                sb.toString();
                this.zzh = C1080C.TIME_UNSET;
            }
            zze(zzwqVar);
            return 0;
        }
    }

    public final long zzb() {
        return this.zzh;
    }

    public final zzfk zzc() {
        return this.zza;
    }

    public final boolean zzd() {
        return this.zzc;
    }
}
