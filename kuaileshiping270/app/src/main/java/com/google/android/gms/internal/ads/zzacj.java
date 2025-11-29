package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import java.io.IOException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes6.dex */
public final class zzacj {
    public static final int[] zza = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Atom.TYPE_avc1, Atom.TYPE_hvc1, Atom.TYPE_hev1, Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, Mp4Extractor.BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};

    public static boolean zza(zzwq zzwqVar) throws IOException {
        return zzc(zzwqVar, true, false);
    }

    public static boolean zzb(zzwq zzwqVar, boolean z) throws IOException {
        return zzc(zzwqVar, false, false);
    }

    public static boolean zzc(zzwq zzwqVar, boolean z, boolean z2) throws IOException {
        boolean z3;
        long zzc = zzwqVar.zzc();
        long j = -1;
        long j2 = IjkMediaMeta.AV_CH_TOP_FRONT_LEFT;
        int i = (zzc > (-1L) ? 1 : (zzc == (-1L) ? 0 : -1));
        if (i != 0 && zzc <= IjkMediaMeta.AV_CH_TOP_FRONT_LEFT) {
            j2 = zzc;
        }
        int i2 = (int) j2;
        zzfd zzfdVar = new zzfd(64);
        boolean z4 = false;
        int i3 = 0;
        boolean z5 = false;
        while (i3 < i2) {
            zzfdVar.zzC(8);
            byte[] zzH = zzfdVar.zzH();
            int i4 = z4 ? 1 : 0;
            int i5 = z4 ? 1 : 0;
            int i6 = z4 ? 1 : 0;
            int i7 = z4 ? 1 : 0;
            if (!zzwqVar.zzm(zzH, i4, 8, true)) {
                break;
            }
            long zzs = zzfdVar.zzs();
            int zze = zzfdVar.zze();
            int i8 = 16;
            if (zzs == 1) {
                zzwqVar.zzh(zzfdVar.zzH(), 8, 8);
                zzfdVar.zzE(16);
                zzs = zzfdVar.zzr();
            } else {
                if (zzs == 0) {
                    long zzc2 = zzwqVar.zzc();
                    if (zzc2 != j) {
                        zzs = (zzc2 - zzwqVar.zzd()) + 8;
                    }
                }
                i8 = 8;
            }
            long j3 = i8;
            if (zzs < j3) {
                return z4;
            }
            i3 += i8;
            if (zze == 1836019574) {
                i2 += (int) zzs;
                if (i != 0 && i2 > zzc) {
                    i2 = (int) zzc;
                }
                j = -1;
            } else if (zze == 1836019558 || zze == 1836475768) {
                z3 = true;
                break;
            } else {
                zzc = zzc;
                if ((i3 + zzs) - j3 >= i2) {
                    break;
                }
                int i9 = (int) (zzs - j3);
                i3 += i9;
                if (zze == 1718909296) {
                    if (i9 < 8) {
                        return false;
                    }
                    zzfdVar.zzC(i9);
                    zzwqVar.zzh(zzfdVar.zzH(), 0, i9);
                    int i10 = i9 >> 2;
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (i11 != 1) {
                            int zze2 = zzfdVar.zze();
                            if ((zze2 >>> 8) != 3368816) {
                                if (zze2 == 1751476579) {
                                    zze2 = 1751476579;
                                }
                                int[] iArr = zza;
                                for (int i12 = 0; i12 < 29; i12++) {
                                    if (iArr[i12] != zze2) {
                                    }
                                }
                                continue;
                            }
                            z5 = true;
                            break;
                        }
                        zzfdVar.zzG(4);
                    }
                    if (!z5) {
                        return false;
                    }
                } else if (i9 != 0) {
                    zzwqVar.zzf(i9);
                }
                j = -1;
                z4 = false;
            }
        }
        z3 = false;
        return z5 && z == z3;
    }
}
