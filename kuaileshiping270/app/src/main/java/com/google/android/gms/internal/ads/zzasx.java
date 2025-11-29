package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import java.io.IOException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes6.dex */
public final class zzasx {
    public static final int[] zza = {zzaxb.zzg("isom"), zzaxb.zzg("iso2"), zzaxb.zzg("iso3"), zzaxb.zzg("iso4"), zzaxb.zzg("iso5"), zzaxb.zzg("iso6"), zzaxb.zzg(MediaCodecUtil.CODEC_ID_AVC1), zzaxb.zzg(MediaCodecUtil.CODEC_ID_HVC1), zzaxb.zzg(MediaCodecUtil.CODEC_ID_HEV1), zzaxb.zzg("mp41"), zzaxb.zzg("mp42"), zzaxb.zzg("3g2a"), zzaxb.zzg("3g2b"), zzaxb.zzg("3gr6"), zzaxb.zzg("3gs6"), zzaxb.zzg("3ge6"), zzaxb.zzg("3gg6"), zzaxb.zzg("M4V "), zzaxb.zzg("M4A "), zzaxb.zzg("f4v "), zzaxb.zzg("kddi"), zzaxb.zzg("M4VP"), zzaxb.zzg("qt  "), zzaxb.zzg("MSNV")};

    public static boolean zza(zzari zzariVar) throws IOException, InterruptedException {
        return zzc(zzariVar, true);
    }

    public static boolean zzb(zzari zzariVar) throws IOException, InterruptedException {
        return zzc(zzariVar, false);
    }

    public static boolean zzc(zzari zzariVar, boolean z) throws IOException, InterruptedException {
        boolean z2;
        long zzc = zzariVar.zzc();
        if (zzc == -1 || zzc > IjkMediaMeta.AV_CH_TOP_FRONT_LEFT) {
            zzc = 4096;
        }
        int i = (int) zzc;
        zzawu zzawuVar = new zzawu(64);
        int i2 = 0;
        boolean z3 = false;
        while (i2 < i) {
            zzawuVar.zzs(8);
            zzariVar.zzg(zzawuVar.zza, 0, 8, false);
            long zzm = zzawuVar.zzm();
            int zze = zzawuVar.zze();
            int i3 = 16;
            if (zzm == 1) {
                zzariVar.zzg(zzawuVar.zza, 8, 8, false);
                zzawuVar.zzu(16);
                zzm = zzawuVar.zzn();
            } else {
                i3 = 8;
            }
            long j = i3;
            if (zzm < j) {
                return false;
            }
            i2 += i3;
            if (zze != zzasg.zzE) {
                if (zze == zzasg.zzN || zze == zzasg.zzP) {
                    z2 = true;
                    break;
                } else if ((i2 + zzm) - j >= i) {
                    break;
                } else {
                    int i4 = (int) (zzm - j);
                    i2 += i4;
                    if (zze == zzasg.zzd) {
                        if (i4 < 8) {
                            return false;
                        }
                        zzawuVar.zzs(i4);
                        zzariVar.zzg(zzawuVar.zza, 0, i4, false);
                        int i5 = i4 >> 2;
                        for (int i6 = 0; i6 < i5; i6++) {
                            if (i6 != 1) {
                                int zze2 = zzawuVar.zze();
                                if ((zze2 >>> 8) != zzaxb.zzg("3gp")) {
                                    int[] iArr = zza;
                                    int length = iArr.length;
                                    for (int i7 = 0; i7 < 24; i7++) {
                                        if (iArr[i7] != zze2) {
                                        }
                                    }
                                    continue;
                                }
                                z3 = true;
                                break;
                            }
                            zzawuVar.zzw(4);
                        }
                        if (!z3) {
                            return false;
                        }
                    } else if (i4 != 0) {
                        zzariVar.zzf(i4, false);
                    }
                }
            }
        }
        z2 = false;
        return z3 && z == z2;
    }
}
