package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzxj {
    public int zza;
    @Nullable
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;

    public final boolean zza(int i) {
        boolean zzm;
        int i2;
        int i3;
        int i4;
        int i5;
        String[] strArr;
        int[] iArr;
        int zzl;
        int[] iArr2;
        int i6;
        int[] iArr3;
        int[] iArr4;
        int i7;
        int[] iArr5;
        int[] iArr6;
        zzm = zzxk.zzm(i);
        if (!zzm || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return false;
        }
        this.zza = i2;
        strArr = zzxk.zza;
        this.zzb = strArr[3 - i3];
        iArr = zzxk.zzb;
        int i8 = iArr[i5];
        this.zzd = i8;
        int i9 = 2;
        if (i2 == 2) {
            this.zzd = i8 / 2;
        } else if (i2 == 0) {
            this.zzd = i8 / 4;
        }
        int i10 = (i >>> 9) & 1;
        zzl = zzxk.zzl(i2, i3);
        this.zzg = zzl;
        if (i3 == 3) {
            if (i2 == 3) {
                iArr6 = zzxk.zzc;
                i7 = iArr6[i4 - 1];
            } else {
                iArr5 = zzxk.zzd;
                i7 = iArr5[i4 - 1];
            }
            this.zzf = i7;
            this.zzc = (((i7 * 12) / this.zzd) + i10) * 4;
        } else {
            int i11 = 144;
            if (i2 == 3) {
                if (i3 == 2) {
                    iArr4 = zzxk.zze;
                    i6 = iArr4[i4 - 1];
                } else {
                    iArr3 = zzxk.zzf;
                    i6 = iArr3[i4 - 1];
                }
                this.zzf = i6;
                this.zzc = ((i6 * 144) / this.zzd) + i10;
            } else {
                iArr2 = zzxk.zzg;
                int i12 = iArr2[i4 - 1];
                this.zzf = i12;
                if (i3 == 1) {
                    i11 = 72;
                }
                this.zzc = ((i11 * i12) / this.zzd) + i10;
            }
        }
        if (((i >> 6) & 3) == 3) {
            i9 = 1;
        }
        this.zze = i9;
        return true;
    }
}
