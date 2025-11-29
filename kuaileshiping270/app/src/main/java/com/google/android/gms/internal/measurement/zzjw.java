package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class zzjw {
    public static final zzjw zza = new zzjw(0, new int[0], new Object[0], false);
    public int zzb;
    public int[] zzc;
    public Object[] zzd;
    public int zze;
    public boolean zzf;

    public zzjw() {
        this(0, new int[8], new Object[8], true);
    }

    public zzjw(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzjw zza() {
        return zza;
    }

    public static zzjw zzb() {
        return new zzjw(0, new int[8], new Object[8], true);
    }

    public static zzjw zzc(zzjw zzjwVar, zzjw zzjwVar2) {
        int i = zzjwVar.zzb + zzjwVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzjwVar.zzc, i);
        System.arraycopy(zzjwVar2.zzc, 0, copyOf, zzjwVar.zzb, zzjwVar2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzjwVar.zzd, i);
        System.arraycopy(zzjwVar2.zzd, 0, copyOf2, zzjwVar.zzb, zzjwVar2.zzb);
        return new zzjw(i, copyOf, copyOf2, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzjw)) {
            return false;
        }
        zzjw zzjwVar = (zzjw) obj;
        int i = this.zzb;
        if (i == zzjwVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzjwVar.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzjwVar.zzd;
                    int i3 = this.zzb;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                } else if (iArr[i2] != iArr2[i2]) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = (i + 527) * 31;
        int[] iArr = this.zzc;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.zzd;
        int i7 = this.zzb;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    public final void zzd() {
        this.zzf = false;
    }

    public final int zze() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int zzw = zzgy.zzw(8);
            int zzc = ((zzgr) this.zzd[i3]).zzc();
            i2 += zzw + zzw + zzgy.zzw(16) + zzgy.zzw(i4 >>> 3) + zzgy.zzw(24) + zzgy.zzw(zzc) + zzc;
        }
        this.zze = i2;
        return i2;
    }

    public final int zzf() {
        int i;
        int i2;
        int i3;
        int i4 = this.zze;
        if (i4 != -1) {
            return i4;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.zzb; i6++) {
            int i7 = this.zzc[i6];
            int i8 = i7 >>> 3;
            int i9 = i7 & 7;
            if (i9 != 0) {
                if (i9 == 1) {
                    ((Long) this.zzd[i6]).longValue();
                    i = zzgy.zzw(i8 << 3) + 8;
                } else if (i9 == 2) {
                    int zzw = zzgy.zzw(i8 << 3);
                    int zzc = ((zzgr) this.zzd[i6]).zzc();
                    i5 += zzw + zzgy.zzw(zzc) + zzc;
                } else if (i9 == 3) {
                    int zzu = zzgy.zzu(i8);
                    i3 = zzu + zzu;
                    i2 = ((zzjw) this.zzd[i6]).zzf();
                } else if (i9 == 5) {
                    ((Integer) this.zzd[i6]).intValue();
                    i = zzgy.zzw(i8 << 3) + 4;
                } else {
                    throw new IllegalStateException(zzib.zzd());
                }
                i5 += i;
            } else {
                long longValue = ((Long) this.zzd[i6]).longValue();
                i3 = zzgy.zzw(i8 << 3);
                i2 = zzgy.zzx(longValue);
            }
            i = i3 + i2;
            i5 += i;
        }
        this.zze = i5;
        return i5;
    }

    public final void zzg(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zziy.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    public final void zzh(int i, Object obj) {
        if (this.zzf) {
            int i2 = this.zzb;
            int[] iArr = this.zzc;
            if (i2 == iArr.length) {
                int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
                this.zzc = Arrays.copyOf(iArr, i3);
                this.zzd = Arrays.copyOf(this.zzd, i3);
            }
            int[] iArr2 = this.zzc;
            int i4 = this.zzb;
            iArr2[i4] = i;
            this.zzd[i4] = obj;
            this.zzb = i4 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void zzi(zzgz zzgzVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    zzgzVar.zzc(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    zzgzVar.zzj(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    zzgzVar.zzn(i3, (zzgr) obj);
                } else if (i4 == 3) {
                    zzgzVar.zzt(i3);
                    ((zzjw) obj).zzi(zzgzVar);
                    zzgzVar.zzu(i3);
                } else if (i4 == 5) {
                    zzgzVar.zzk(i3, ((Integer) obj).intValue());
                } else {
                    throw new RuntimeException(zzib.zzd());
                }
            }
        }
    }
}
