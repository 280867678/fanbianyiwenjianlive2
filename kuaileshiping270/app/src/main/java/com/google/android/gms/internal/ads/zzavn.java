package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class zzavn extends zzavr {
    public final SparseArray<Map<zzavd, zzavm>> zza = new SparseArray<>();
    public final SparseBooleanArray zzb = new SparseBooleanArray();
    public zzavl zzc;

    public abstract zzavh[] zzb(zzapm[] zzapmVarArr, zzavd[] zzavdVarArr, int[][][] iArr) throws zzaos;

    @Override // com.google.android.gms.internal.ads.zzavr
    public final zzavs zzc(zzapm[] zzapmVarArr, zzavd zzavdVar) throws zzaos {
        int[] iArr;
        int[] iArr2 = new int[3];
        zzavc[][] zzavcVarArr = new zzavc[3];
        int[][][] iArr3 = new int[3][];
        for (int i = 0; i < 3; i++) {
            int i2 = zzavdVar.zzb;
            zzavcVarArr[i] = new zzavc[i2];
            iArr3[i] = new int[i2];
        }
        int i3 = 2;
        int[] iArr4 = new int[2];
        for (int i4 = 0; i4 < 2; i4++) {
            zzapmVarArr[i4].zze();
            iArr4[i4] = 4;
        }
        int i5 = 0;
        while (i5 < zzavdVar.zzb) {
            zzavc zzb = zzavdVar.zzb(i5);
            int i6 = 0;
            int i7 = 0;
            int i8 = 2;
            while (true) {
                if (i6 >= i3) {
                    i6 = i8;
                    break;
                }
                zzapm zzapmVar = zzapmVarArr[i6];
                int i9 = 0;
                while (true) {
                    int i10 = zzb.zza;
                    if (i9 <= 0) {
                        int zzG = zzapmVar.zzG(zzb.zzb(i9)) & 3;
                        if (zzG > i7) {
                            if (zzG == 3) {
                                break;
                            }
                            i8 = i6;
                            i7 = zzG;
                        }
                        i9++;
                    }
                }
                i6++;
                i3 = 2;
            }
            if (i6 == 2) {
                int i11 = zzb.zza;
                iArr = new int[1];
            } else {
                zzapm zzapmVar2 = zzapmVarArr[i6];
                int i12 = zzb.zza;
                int[] iArr5 = new int[1];
                int i13 = 0;
                while (true) {
                    int i14 = zzb.zza;
                    if (i13 > 0) {
                        break;
                    }
                    iArr5[i13] = zzapmVar2.zzG(zzb.zzb(i13));
                    i13++;
                }
                iArr = iArr5;
            }
            int i15 = iArr2[i6];
            zzavcVarArr[i6][i15] = zzb;
            iArr3[i6][i15] = iArr;
            iArr2[i6] = i15 + 1;
            i5++;
            i3 = 2;
        }
        zzavd[] zzavdVarArr = new zzavd[2];
        int[] iArr6 = new int[2];
        int i16 = 0;
        for (int i17 = 2; i16 < i17; i17 = 2) {
            int i18 = iArr2[i16];
            zzavdVarArr[i16] = new zzavd((zzavc[]) Arrays.copyOf(zzavcVarArr[i16], i18));
            iArr3[i16] = (int[][]) Arrays.copyOf(iArr3[i16], i18);
            iArr6[i16] = zzapmVarArr[i16].zzc();
            i16++;
        }
        zzavd zzavdVar2 = new zzavd((zzavc[]) Arrays.copyOf(zzavcVarArr[2], iArr2[2]));
        zzavh[] zzb2 = zzb(zzapmVarArr, zzavdVarArr, iArr3);
        int i19 = 0;
        for (int i20 = 2; i19 < i20; i20 = 2) {
            if (this.zzb.get(i19)) {
                zzb2[i19] = null;
            } else {
                zzavd zzavdVar3 = zzavdVarArr[i19];
                Map<zzavd, zzavm> map = this.zza.get(i19);
                if ((map == null ? null : map.get(zzavdVar3)) != null) {
                    throw null;
                }
            }
            i19++;
        }
        zzavl zzavlVar = new zzavl(iArr6, zzavdVarArr, iArr4, iArr3, zzavdVar2);
        zzapn[] zzapnVarArr = new zzapn[2];
        for (int i21 = 0; i21 < 2; i21++) {
            zzapnVarArr[i21] = zzb2[i21] != null ? zzapn.zza : null;
        }
        return new zzavs(zzavdVar, new zzavp(zzb2, null), zzavlVar, zzapnVarArr);
    }

    @Override // com.google.android.gms.internal.ads.zzavr
    public final void zzd(Object obj) {
        this.zzc = (zzavl) obj;
    }

    public final void zze(int i, boolean z) {
        if (this.zzb.get(i) != z) {
            this.zzb.put(i, z);
            zzg();
        }
    }
}
