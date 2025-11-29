package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.audio.DtsUtil;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzgir {
    public static int zza(byte[] bArr, int i, zzgiq zzgiqVar) throws zzgkx {
        int zzj = zzj(bArr, i, zzgiqVar);
        int i2 = zzgiqVar.zza;
        if (i2 < 0) {
            throw zzgkx.zzf();
        } else if (i2 > bArr.length - zzj) {
            throw zzgkx.zzj();
        } else if (i2 == 0) {
            zzgiqVar.zzc = zzgjf.zzb;
            return zzj;
        } else {
            zzgiqVar.zzc = zzgjf.zzw(bArr, zzj, i2);
            return zzj + i2;
        }
    }

    public static int zzb(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static int zzc(zzgmo zzgmoVar, byte[] bArr, int i, int i2, int i3, zzgiq zzgiqVar) throws IOException {
        zzgly zzglyVar = (zzgly) zzgmoVar;
        Object zze = zzglyVar.zze();
        int zzc = zzglyVar.zzc(zze, bArr, i, i2, i3, zzgiqVar);
        zzglyVar.zzf(zze);
        zzgiqVar.zzc = zze;
        return zzc;
    }

    public static int zzd(zzgmo zzgmoVar, byte[] bArr, int i, int i2, zzgiq zzgiqVar) throws IOException {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = zzk(i4, bArr, i3, zzgiqVar);
            i4 = zzgiqVar.zza;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw zzgkx.zzj();
        }
        Object zze = zzgmoVar.zze();
        int i6 = i4 + i5;
        zzgmoVar.zzi(zze, bArr, i5, i6, zzgiqVar);
        zzgmoVar.zzf(zze);
        zzgiqVar.zzc = zze;
        return i6;
    }

    public static int zze(zzgmo<?> zzgmoVar, int i, byte[] bArr, int i2, int i3, zzgku<?> zzgkuVar, zzgiq zzgiqVar) throws IOException {
        int zzd = zzd(zzgmoVar, bArr, i2, i3, zzgiqVar);
        zzgkuVar.add(zzgiqVar.zzc);
        while (zzd < i3) {
            int zzj = zzj(bArr, zzd, zzgiqVar);
            if (i != zzgiqVar.zza) {
                break;
            }
            zzd = zzd(zzgmoVar, bArr, zzj, i3, zzgiqVar);
            zzgkuVar.add(zzgiqVar.zzc);
        }
        return zzd;
    }

    public static int zzf(byte[] bArr, int i, zzgku<?> zzgkuVar, zzgiq zzgiqVar) throws IOException {
        zzgkm zzgkmVar = (zzgkm) zzgkuVar;
        int zzj = zzj(bArr, i, zzgiqVar);
        int i2 = zzgiqVar.zza + zzj;
        while (zzj < i2) {
            zzj = zzj(bArr, zzj, zzgiqVar);
            zzgkmVar.zzh(zzgiqVar.zza);
        }
        if (zzj == i2) {
            return zzj;
        }
        throw zzgkx.zzj();
    }

    public static int zzg(byte[] bArr, int i, zzgiq zzgiqVar) throws zzgkx {
        int zzj = zzj(bArr, i, zzgiqVar);
        int i2 = zzgiqVar.zza;
        if (i2 < 0) {
            throw zzgkx.zzf();
        } else if (i2 == 0) {
            zzgiqVar.zzc = "";
            return zzj;
        } else {
            zzgiqVar.zzc = new String(bArr, zzj, i2, zzgkv.zzb);
            return zzj + i2;
        }
    }

    public static int zzh(byte[] bArr, int i, zzgiq zzgiqVar) throws zzgkx {
        int zzj = zzj(bArr, i, zzgiqVar);
        int i2 = zzgiqVar.zza;
        if (i2 < 0) {
            throw zzgkx.zzf();
        } else if (i2 == 0) {
            zzgiqVar.zzc = "";
            return zzj;
        } else {
            zzgiqVar.zzc = zzgnu.zzh(bArr, zzj, i2);
            return zzj + i2;
        }
    }

    public static int zzi(int i, byte[] bArr, int i2, int i3, zzgng zzgngVar, zzgiq zzgiqVar) throws zzgkx {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                int zzm = zzm(bArr, i2, zzgiqVar);
                zzgngVar.zzh(i, Long.valueOf(zzgiqVar.zzb));
                return zzm;
            } else if (i4 == 1) {
                zzgngVar.zzh(i, Long.valueOf(zzn(bArr, i2)));
                return i2 + 8;
            } else if (i4 == 2) {
                int zzj = zzj(bArr, i2, zzgiqVar);
                int i5 = zzgiqVar.zza;
                if (i5 < 0) {
                    throw zzgkx.zzf();
                } else if (i5 <= bArr.length - zzj) {
                    if (i5 == 0) {
                        zzgngVar.zzh(i, zzgjf.zzb);
                    } else {
                        zzgngVar.zzh(i, zzgjf.zzw(bArr, zzj, i5));
                    }
                    return zzj + i5;
                } else {
                    throw zzgkx.zzj();
                }
            } else if (i4 == 3) {
                int i6 = (i & (-8)) | 4;
                zzgng zze = zzgng.zze();
                int i7 = 0;
                while (true) {
                    if (i2 >= i3) {
                        break;
                    }
                    int zzj2 = zzj(bArr, i2, zzgiqVar);
                    int i8 = zzgiqVar.zza;
                    if (i8 == i6) {
                        i7 = i8;
                        i2 = zzj2;
                        break;
                    }
                    i7 = i8;
                    i2 = zzi(i8, bArr, zzj2, i3, zze, zzgiqVar);
                }
                if (i2 > i3 || i7 != i6) {
                    throw zzgkx.zzg();
                }
                zzgngVar.zzh(i, zze);
                return i2;
            } else if (i4 == 5) {
                zzgngVar.zzh(i, Integer.valueOf(zzb(bArr, i2)));
                return i2 + 4;
            } else {
                throw zzgkx.zzc();
            }
        } else {
            throw zzgkx.zzc();
        }
    }

    public static int zzj(byte[] bArr, int i, zzgiq zzgiqVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzk(b, bArr, i2, zzgiqVar);
        }
        zzgiqVar.zza = b;
        return i2;
    }

    public static int zzk(int i, byte[] bArr, int i2, zzgiq zzgiqVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzgiqVar.zza = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & DtsUtil.FIRST_BYTE_BE) << 7);
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzgiqVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & DtsUtil.FIRST_BYTE_BE) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzgiqVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & DtsUtil.FIRST_BYTE_BE) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzgiqVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & DtsUtil.FIRST_BYTE_BE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] < 0) {
                i10 = i12;
            } else {
                zzgiqVar.zza = i11;
                return i12;
            }
        }
    }

    public static int zzl(int i, byte[] bArr, int i2, int i3, zzgku<?> zzgkuVar, zzgiq zzgiqVar) {
        zzgkm zzgkmVar = (zzgkm) zzgkuVar;
        int zzj = zzj(bArr, i2, zzgiqVar);
        zzgkmVar.zzh(zzgiqVar.zza);
        while (zzj < i3) {
            int zzj2 = zzj(bArr, zzj, zzgiqVar);
            if (i != zzgiqVar.zza) {
                break;
            }
            zzj = zzj(bArr, zzj2, zzgiqVar);
            zzgkmVar.zzh(zzgiqVar.zza);
        }
        return zzj;
    }

    public static int zzm(byte[] bArr, int i, zzgiq zzgiqVar) {
        byte b;
        int i2 = i + 1;
        long j = bArr[i];
        if (j < 0) {
            int i3 = i2 + 1;
            byte b2 = bArr[i2];
            long j2 = (j & 127) | ((b2 & DtsUtil.FIRST_BYTE_BE) << 7);
            int i4 = 7;
            while (b2 < 0) {
                i3++;
                i4 += 7;
                j2 |= (b & DtsUtil.FIRST_BYTE_BE) << i4;
                b2 = bArr[i3];
            }
            zzgiqVar.zzb = j2;
            return i3;
        }
        zzgiqVar.zzb = j;
        return i2;
    }

    public static long zzn(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }
}
