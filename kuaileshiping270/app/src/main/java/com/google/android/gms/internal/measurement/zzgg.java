package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.audio.DtsUtil;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzgg {
    public static int zza(byte[] bArr, int i, zzgf zzgfVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzb(b, bArr, i2, zzgfVar);
        }
        zzgfVar.zza = b;
        return i2;
    }

    public static int zzb(int i, byte[] bArr, int i2, zzgf zzgfVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzgfVar.zza = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & DtsUtil.FIRST_BYTE_BE) << 7);
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzgfVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & DtsUtil.FIRST_BYTE_BE) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzgfVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & DtsUtil.FIRST_BYTE_BE) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzgfVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & DtsUtil.FIRST_BYTE_BE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] < 0) {
                i10 = i12;
            } else {
                zzgfVar.zza = i11;
                return i12;
            }
        }
    }

    public static int zzc(byte[] bArr, int i, zzgf zzgfVar) {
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
            zzgfVar.zzb = j2;
            return i3;
        }
        zzgfVar.zzb = j;
        return i2;
    }

    public static int zzd(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static long zze(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    public static int zzf(byte[] bArr, int i, zzgf zzgfVar) throws zzib {
        int zza = zza(bArr, i, zzgfVar);
        int i2 = zzgfVar.zza;
        if (i2 < 0) {
            throw zzib.zzb();
        } else if (i2 == 0) {
            zzgfVar.zzc = "";
            return zza;
        } else {
            zzgfVar.zzc = new String(bArr, zza, i2, zzhz.zza);
            return zza + i2;
        }
    }

    public static int zzg(byte[] bArr, int i, zzgf zzgfVar) throws zzib {
        int zza = zza(bArr, i, zzgfVar);
        int i2 = zzgfVar.zza;
        if (i2 < 0) {
            throw zzib.zzb();
        } else if (i2 == 0) {
            zzgfVar.zzc = "";
            return zza;
        } else {
            zzgfVar.zzc = zzkk.zze(bArr, zza, i2);
            return zza + i2;
        }
    }

    public static int zzh(byte[] bArr, int i, zzgf zzgfVar) throws zzib {
        int zza = zza(bArr, i, zzgfVar);
        int i2 = zzgfVar.zza;
        if (i2 < 0) {
            throw zzib.zzb();
        } else if (i2 > bArr.length - zza) {
            throw zzib.zza();
        } else if (i2 == 0) {
            zzgfVar.zzc = zzgr.zzb;
            return zza;
        } else {
            zzgfVar.zzc = zzgr.zzj(bArr, zza, i2);
            return zza + i2;
        }
    }

    public static int zzi(zzjh zzjhVar, byte[] bArr, int i, int i2, zzgf zzgfVar) throws IOException {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = zzb(i4, bArr, i3, zzgfVar);
            i4 = zzgfVar.zza;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw zzib.zza();
        }
        Object zza = zzjhVar.zza();
        int i6 = i4 + i5;
        zzjhVar.zzh(zza, bArr, i5, i6, zzgfVar);
        zzjhVar.zzi(zza);
        zzgfVar.zzc = zza;
        return i6;
    }

    public static int zzj(zzjh zzjhVar, byte[] bArr, int i, int i2, int i3, zzgf zzgfVar) throws IOException {
        zziz zzizVar = (zziz) zzjhVar;
        Object zza = zzizVar.zza();
        int zzg = zzizVar.zzg(zza, bArr, i, i2, i3, zzgfVar);
        zzizVar.zzi(zza);
        zzgfVar.zzc = zza;
        return zzg;
    }

    public static int zzk(int i, byte[] bArr, int i2, int i3, zzhy<?> zzhyVar, zzgf zzgfVar) {
        zzhs zzhsVar = (zzhs) zzhyVar;
        int zza = zza(bArr, i2, zzgfVar);
        zzhsVar.zzh(zzgfVar.zza);
        while (zza < i3) {
            int zza2 = zza(bArr, zza, zzgfVar);
            if (i != zzgfVar.zza) {
                break;
            }
            zza = zza(bArr, zza2, zzgfVar);
            zzhsVar.zzh(zzgfVar.zza);
        }
        return zza;
    }

    public static int zzl(byte[] bArr, int i, zzhy<?> zzhyVar, zzgf zzgfVar) throws IOException {
        zzhs zzhsVar = (zzhs) zzhyVar;
        int zza = zza(bArr, i, zzgfVar);
        int i2 = zzgfVar.zza + zza;
        while (zza < i2) {
            zza = zza(bArr, zza, zzgfVar);
            zzhsVar.zzh(zzgfVar.zza);
        }
        if (zza == i2) {
            return zza;
        }
        throw zzib.zza();
    }

    public static int zzm(zzjh<?> zzjhVar, int i, byte[] bArr, int i2, int i3, zzhy<?> zzhyVar, zzgf zzgfVar) throws IOException {
        int zzi = zzi(zzjhVar, bArr, i2, i3, zzgfVar);
        zzhyVar.add(zzgfVar.zzc);
        while (zzi < i3) {
            int zza = zza(bArr, zzi, zzgfVar);
            if (i != zzgfVar.zza) {
                break;
            }
            zzi = zzi(zzjhVar, bArr, zza, i3, zzgfVar);
            zzhyVar.add(zzgfVar.zzc);
        }
        return zzi;
    }

    public static int zzn(int i, byte[] bArr, int i2, int i3, zzjw zzjwVar, zzgf zzgfVar) throws zzib {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                int zzc = zzc(bArr, i2, zzgfVar);
                zzjwVar.zzh(i, Long.valueOf(zzgfVar.zzb));
                return zzc;
            } else if (i4 == 1) {
                zzjwVar.zzh(i, Long.valueOf(zze(bArr, i2)));
                return i2 + 8;
            } else if (i4 == 2) {
                int zza = zza(bArr, i2, zzgfVar);
                int i5 = zzgfVar.zza;
                if (i5 < 0) {
                    throw zzib.zzb();
                } else if (i5 <= bArr.length - zza) {
                    if (i5 == 0) {
                        zzjwVar.zzh(i, zzgr.zzb);
                    } else {
                        zzjwVar.zzh(i, zzgr.zzj(bArr, zza, i5));
                    }
                    return zza + i5;
                } else {
                    throw zzib.zza();
                }
            } else if (i4 == 3) {
                int i6 = (i & (-8)) | 4;
                zzjw zzb = zzjw.zzb();
                int i7 = 0;
                while (true) {
                    if (i2 >= i3) {
                        break;
                    }
                    int zza2 = zza(bArr, i2, zzgfVar);
                    int i8 = zzgfVar.zza;
                    if (i8 == i6) {
                        i7 = i8;
                        i2 = zza2;
                        break;
                    }
                    i7 = i8;
                    i2 = zzn(i8, bArr, zza2, i3, zzb, zzgfVar);
                }
                if (i2 > i3 || i7 != i6) {
                    throw zzib.zze();
                }
                zzjwVar.zzh(i, zzb);
                return i2;
            } else if (i4 == 5) {
                zzjwVar.zzh(i, Integer.valueOf(zzd(bArr, i2)));
                return i2 + 4;
            } else {
                throw zzib.zzc();
            }
        } else {
            throw zzib.zzc();
        }
    }
}
