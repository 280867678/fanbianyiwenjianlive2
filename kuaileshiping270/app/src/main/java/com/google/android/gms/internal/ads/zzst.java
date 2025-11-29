package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes6.dex */
public abstract class zzst extends zzsv {
    @Nullable
    public zzss zza;

    public abstract Pair<zzin[], zzsb[]> zzb(zzss zzssVar, int[][][] iArr, int[] iArr2, zzpz zzpzVar, zzcd zzcdVar) throws zzgg;

    @Override // com.google.android.gms.internal.ads.zzsv
    public final zzsw zzi(zzim[] zzimVarArr, zzch zzchVar, zzpz zzpzVar, zzcd zzcdVar) throws zzgg {
        boolean z;
        char c;
        int[] iArr;
        int[] iArr2 = new int[3];
        zzcf[][] zzcfVarArr = new zzcf[3];
        int[][][] iArr3 = new int[3][];
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            int i3 = zzchVar.zzc;
            zzcfVarArr[i2] = new zzcf[i3];
            iArr3[i2] = new int[i3];
        }
        int i4 = 2;
        int[] iArr4 = new int[2];
        for (int i5 = 0; i5 < 2; i5++) {
            iArr4[i5] = zzimVarArr[i5].zze();
        }
        int i6 = 0;
        while (i6 < zzchVar.zzc) {
            zzcf zzb = zzchVar.zzb(i6);
            int zza = zzbi.zza(zzb.zzb(i).zzm);
            int i7 = 0;
            int i8 = 2;
            int i9 = 0;
            boolean z2 = true;
            while (i7 < i4) {
                zzim zzimVar = zzimVarArr[i7];
                int i10 = 0;
                while (true) {
                    int i11 = zzb.zzb;
                    if (i > 0) {
                        break;
                    }
                    i10 = Math.max(i10, zzimVar.zzN(zzb.zzb(i)) & 7);
                    i++;
                }
                boolean z3 = iArr2[i7] == 0;
                if (i10 > i9) {
                    z2 = z3;
                    i8 = i7;
                    i9 = i10;
                } else if (i10 == i9 && zza == 5 && !z2 && z3) {
                    i8 = i7;
                    i9 = i10;
                    z2 = true;
                }
                i7++;
                i4 = 2;
                i = 0;
            }
            if (i8 == i4) {
                int i12 = zzb.zzb;
                iArr = new int[1];
            } else {
                zzim zzimVar2 = zzimVarArr[i8];
                int i13 = zzb.zzb;
                int[] iArr5 = new int[1];
                int i14 = 0;
                while (true) {
                    int i15 = zzb.zzb;
                    if (i14 > 0) {
                        break;
                    }
                    iArr5[i14] = zzimVar2.zzN(zzb.zzb(i14));
                    i14++;
                }
                iArr = iArr5;
            }
            int i16 = iArr2[i8];
            zzcfVarArr[i8][i16] = zzb;
            iArr3[i8][i16] = iArr;
            iArr2[i8] = i16 + 1;
            i6++;
            i4 = 2;
            i = 0;
        }
        zzch[] zzchVarArr = new zzch[i4];
        String[] strArr = new String[i4];
        int[] iArr6 = new int[i4];
        int i17 = 0;
        while (i17 < i4) {
            int i18 = iArr2[i17];
            zzchVarArr[i17] = new zzch((zzcf[]) zzfn.zzaa(zzcfVarArr[i17], i18));
            iArr3[i17] = (int[][]) zzfn.zzaa(iArr3[i17], i18);
            strArr[i17] = zzimVarArr[i17].zzJ();
            iArr6[i17] = zzimVarArr[i17].zzb();
            i17++;
            i4 = 2;
        }
        zzss zzssVar = new zzss(strArr, iArr6, zzchVarArr, iArr4, iArr3, new zzch((zzcf[]) zzfn.zzaa(zzcfVarArr[2], iArr2[2])));
        Pair<zzin[], zzsb[]> zzb2 = zzb(zzssVar, iArr3, iArr4, zzpzVar, zzcdVar);
        zzsb[] zzsbVarArr = (zzsb[]) zzb2.second;
        zzfsp zzfspVar = new zzfsp();
        for (int i19 = 0; i19 < 2; i19++) {
            zzch zzc = zzssVar.zzc(i19);
            zzsb zzsbVar = zzsbVarArr[i19];
            for (int i20 = 0; i20 < zzc.zzc; i20++) {
                zzcf zzb3 = zzc.zzb(i20);
                int i21 = zzb3.zzb;
                int[] iArr7 = new int[1];
                boolean[] zArr = new boolean[1];
                char c2 = 0;
                while (true) {
                    int i22 = zzb3.zzb;
                    if (c2 <= 0) {
                        iArr7[0] = zzssVar.zzb(i19, i20, 0);
                        if (zzsbVar != null && zzsbVar.zza == zzb3) {
                            int i23 = 0;
                            while (true) {
                                if (i23 >= zzsbVar.zzb) {
                                    break;
                                } else if (zzsbVar.zzc[i23] != 0) {
                                    i23++;
                                } else if (i23 != -1) {
                                    c = 0;
                                    z = true;
                                }
                            }
                            zArr[c] = z;
                            c2 = 1;
                        }
                        c = 0;
                        z = false;
                        zArr[c] = z;
                        c2 = 1;
                    }
                }
                zzfspVar.zze((zzfsp) new zzcq(zzb3, iArr7, zzssVar.zza(i19), zArr));
            }
        }
        zzch zzd = zzssVar.zzd();
        for (int i24 = 0; i24 < zzd.zzc; i24++) {
            zzcf zzb4 = zzd.zzb(i24);
            int i25 = zzb4.zzb;
            int[] iArr8 = new int[1];
            Arrays.fill(iArr8, 0);
            int zza2 = zzbi.zza(zzb4.zzb(0).zzm);
            int i26 = zzb4.zzb;
            zzfspVar.zze((zzfsp) new zzcq(zzb4, iArr8, zza2, new boolean[1]));
        }
        return new zzsw((zzin[]) zzb2.first, (zzsb[]) zzb2.second, new zzcr(zzfspVar.zzf()), zzssVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzsv
    public final void zzj(@Nullable Object obj) {
        this.zza = (zzss) obj;
    }
}
