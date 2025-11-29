package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzrz extends zzsb {
    public final zzte zzd;
    public final zzfss<zzrx> zze;
    public final zzdz zzf;

    public zzrz(zzcf zzcfVar, int[] iArr, int i, zzte zzteVar, long j, long j2, long j3, int i2, int i3, float f, float f2, List<zzrx> list, zzdz zzdzVar) {
        super(zzcfVar, iArr, 0);
        this.zzd = zzteVar;
        this.zze = zzfss.zzm(list);
        this.zzf = zzdzVar;
    }

    public static /* bridge */ /* synthetic */ zzfss zza(zzsq[] zzsqVarArr) {
        int i;
        int i2;
        int[] iArr;
        ArrayList arrayList = new ArrayList();
        char c = 0;
        int i3 = 0;
        while (true) {
            i = 2;
            i2 = 1;
            if (i3 >= 2) {
                break;
            }
            zzsq zzsqVar = zzsqVarArr[i3];
            if (zzsqVar == null || zzsqVar.zzb.length <= 1) {
                arrayList.add(null);
            } else {
                zzfsp zzi = zzfss.zzi();
                zzi.zze((zzfsp) new zzrx(0L, 0L));
                arrayList.add(zzi);
            }
            i3++;
        }
        long[][] jArr = new long[2];
        for (int i4 = 0; i4 < 2; i4++) {
            zzsq zzsqVar2 = zzsqVarArr[i4];
            if (zzsqVar2 == null) {
                jArr[i4] = new long[0];
            } else {
                jArr[i4] = new long[zzsqVar2.zzb.length];
                int i5 = 0;
                while (true) {
                    if (i5 >= zzsqVar2.zzb.length) {
                        break;
                    }
                    jArr[i4][i5] = zzsqVar2.zza.zzb(iArr[i5]).zzi;
                    i5++;
                }
                Arrays.sort(jArr[i4]);
            }
        }
        int[] iArr2 = new int[2];
        long[] jArr2 = new long[2];
        for (int i6 = 0; i6 < 2; i6++) {
            long[] jArr3 = jArr[i6];
            jArr2[i6] = jArr3.length == 0 ? 0L : jArr3[0];
        }
        zzf(arrayList, jArr2);
        zzfth zza = zzfua.zzc(zzfuf.zzc()).zzb(2).zza();
        int i7 = 0;
        while (i7 < i) {
            int length = jArr[i7].length;
            if (length > i2) {
                double[] dArr = new double[length];
                int i8 = 0;
                while (true) {
                    long[] jArr4 = jArr[i7];
                    double d = 0.0d;
                    if (i8 >= jArr4.length) {
                        break;
                    }
                    long j = jArr4[i8];
                    if (j != -1) {
                        d = Math.log(j);
                    }
                    dArr[i8] = d;
                    i8++;
                }
                int i9 = length - 1;
                double d2 = dArr[i9] - dArr[c];
                int i10 = 0;
                while (i10 < i9) {
                    int i11 = i10 + 1;
                    zza.zzq(Double.valueOf(d2 == 0.0d ? 1.0d : (((dArr[i10] + dArr[i11]) * 0.5d) - dArr[c]) / d2), Integer.valueOf(i7));
                    i10 = i11;
                    c = 0;
                }
            }
            i7++;
            c = 0;
            i = 2;
            i2 = 1;
        }
        zzfss zzm = zzfss.zzm(zza.zzr());
        for (int i12 = 0; i12 < zzm.size(); i12++) {
            int intValue = ((Integer) zzm.get(i12)).intValue();
            int i13 = iArr2[intValue] + 1;
            iArr2[intValue] = i13;
            jArr2[intValue] = jArr[intValue][i13];
            zzf(arrayList, jArr2);
        }
        for (int i14 = 0; i14 < 2; i14++) {
            if (arrayList.get(i14) != null) {
                long j2 = jArr2[i14];
                jArr2[i14] = j2 + j2;
            }
        }
        zzf(arrayList, jArr2);
        zzfsp zzi2 = zzfss.zzi();
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            zzfsp zzfspVar = (zzfsp) arrayList.get(i15);
            zzi2.zze((zzfsp) (zzfspVar == null ? zzfss.zzo() : zzfspVar.zzf()));
        }
        return zzi2.zzf();
    }

    public static void zzf(List<zzfsp<zzrx>> list, long[] jArr) {
        long j = 0;
        for (int i = 0; i < 2; i++) {
            j += jArr[i];
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzfsp<zzrx> zzfspVar = list.get(i2);
            if (zzfspVar != null) {
                zzfspVar.zze((zzfsp<zzrx>) new zzrx(j, jArr[i2]));
            }
        }
    }
}
