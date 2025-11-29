package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public final class zzwh {
    public static void zza(long j, zzfd zzfdVar, zzxt[] zzxtVarArr) {
        int i;
        while (true) {
            boolean z = true;
            if (zzfdVar.zza() > 1) {
                int zzc = zzc(zzfdVar);
                int zzc2 = zzc(zzfdVar);
                int zzc3 = zzfdVar.zzc() + zzc2;
                if (zzc2 == -1 || zzc2 > zzfdVar.zza()) {
                    zzc3 = zzfdVar.zzd();
                } else if (zzc == 4 && zzc2 >= 8) {
                    int zzk = zzfdVar.zzk();
                    int zzo = zzfdVar.zzo();
                    if (zzo == 49) {
                        i = zzfdVar.zze();
                        zzo = 49;
                    } else {
                        i = 0;
                    }
                    int zzk2 = zzfdVar.zzk();
                    if (zzo == 47) {
                        zzfdVar.zzG(1);
                        zzo = 47;
                    }
                    boolean z2 = zzk == 181 && (zzo == 49 || zzo == 47) && zzk2 == 3;
                    if (zzo == 49) {
                        if (i != 1195456820) {
                            z = false;
                        }
                        z2 &= z;
                    }
                    if (z2) {
                        zzb(j, zzfdVar, zzxtVarArr);
                    }
                }
                zzfdVar.zzF(zzc3);
            } else {
                return;
            }
        }
    }

    public static void zzb(long j, zzfd zzfdVar, zzxt[] zzxtVarArr) {
        int zzk = zzfdVar.zzk();
        if ((zzk & 64) != 0) {
            zzfdVar.zzG(1);
            int i = (zzk & 31) * 3;
            int zzc = zzfdVar.zzc();
            for (zzxt zzxtVar : zzxtVarArr) {
                zzfdVar.zzF(zzc);
                zzxtVar.zzq(zzfdVar, i);
                if (j != C1080C.TIME_UNSET) {
                    zzxtVar.zzs(j, 1, i, 0, null);
                }
            }
        }
    }

    public static int zzc(zzfd zzfdVar) {
        int i = 0;
        while (zzfdVar.zza() != 0) {
            int zzk = zzfdVar.zzk();
            i += zzk;
            if (zzk != 255) {
                return i;
            }
        }
        return -1;
    }
}
