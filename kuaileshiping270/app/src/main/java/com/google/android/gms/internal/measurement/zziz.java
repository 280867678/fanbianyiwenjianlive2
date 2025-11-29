package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* loaded from: classes6.dex */
public final class zziz<T> implements zzjh<T> {
    public static final int[] zza = new int[0];
    public static final Unsafe zzb = zzkf.zzq();
    public final int[] zzc;
    public final Object[] zzd;
    public final int zze;
    public final int zzf;
    public final zziw zzg;
    public final boolean zzh;
    public final boolean zzi;
    public final int[] zzj;
    public final int zzk;
    public final int zzl;
    public final zzik zzm;
    public final zzjv<?, ?> zzn;
    public final zzhe<?> zzo;
    public final zzjb zzp;
    public final zzir zzq;

    /* JADX WARN: Multi-variable type inference failed */
    public zziz(int[] iArr, int[] iArr2, Object[] objArr, int i, int i2, zziw zziwVar, boolean z, boolean z2, int[] iArr3, int i3, int i4, zzjb zzjbVar, zzik zzikVar, zzjv<?, ?> zzjvVar, zzhe<?> zzheVar, zzir zzirVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zze = objArr;
        this.zzf = i;
        this.zzi = zziwVar;
        boolean z3 = false;
        if (zzjvVar != 0 && zzjvVar.zza(i2)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzj = z2;
        this.zzk = iArr3;
        this.zzl = i3;
        this.zzp = i4;
        this.zzm = zzjbVar;
        this.zzn = zzikVar;
        this.zzo = zzjvVar;
        this.zzg = i2;
        this.zzq = zzheVar;
    }

    private final int zzA(int i) {
        return this.zzc[i + 1];
    }

    private final int zzB(int i) {
        return this.zzc[i + 2];
    }

    public static int zzC(int i) {
        return (i >>> 20) & 255;
    }

    public static <T> double zzD(T t, long j) {
        return ((Double) zzkf.zzn(t, j)).doubleValue();
    }

    public static <T> float zzE(T t, long j) {
        return ((Float) zzkf.zzn(t, j)).floatValue();
    }

    public static <T> int zzF(T t, long j) {
        return ((Integer) zzkf.zzn(t, j)).intValue();
    }

    public static <T> long zzG(T t, long j) {
        return ((Long) zzkf.zzn(t, j)).longValue();
    }

    public static <T> boolean zzH(T t, long j) {
        return ((Boolean) zzkf.zzn(t, j)).booleanValue();
    }

    private final boolean zzI(T t, T t2, int i) {
        return zzK(t, i) == zzK(t2, i);
    }

    private final boolean zzJ(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzK(t, i);
        }
        return (i3 & i4) != 0;
    }

    private final boolean zzK(T t, int i) {
        int zzB = zzB(i);
        long j = zzB & 1048575;
        if (j != 1048575) {
            return (zzkf.zzd(t, j) & (1 << (zzB >>> 20))) != 0;
        }
        int zzA = zzA(i);
        long j2 = zzA & 1048575;
        switch (zzC(zzA)) {
            case 0:
                return zzkf.zzl(t, j2) != 0.0d;
            case 1:
                return zzkf.zzj(t, j2) != 0.0f;
            case 2:
                return zzkf.zzf(t, j2) != 0;
            case 3:
                return zzkf.zzf(t, j2) != 0;
            case 4:
                return zzkf.zzd(t, j2) != 0;
            case 5:
                return zzkf.zzf(t, j2) != 0;
            case 6:
                return zzkf.zzd(t, j2) != 0;
            case 7:
                return zzkf.zzh(t, j2);
            case 8:
                Object zzn = zzkf.zzn(t, j2);
                if (zzn instanceof String) {
                    return !((String) zzn).isEmpty();
                }
                if (zzn instanceof zzgr) {
                    return !zzgr.zzb.equals(zzn);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzkf.zzn(t, j2) != null;
            case 10:
                return !zzgr.zzb.equals(zzkf.zzn(t, j2));
            case 11:
                return zzkf.zzd(t, j2) != 0;
            case 12:
                return zzkf.zzd(t, j2) != 0;
            case 13:
                return zzkf.zzd(t, j2) != 0;
            case 14:
                return zzkf.zzf(t, j2) != 0;
            case 15:
                return zzkf.zzd(t, j2) != 0;
            case 16:
                return zzkf.zzf(t, j2) != 0;
            case 17:
                return zzkf.zzn(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzL(T t, int i) {
        int zzB = zzB(i);
        long j = 1048575 & zzB;
        if (j != 1048575) {
            zzkf.zze(t, j, (1 << (zzB >>> 20)) | zzkf.zzd(t, j));
        }
    }

    private final boolean zzM(T t, int i, int i2) {
        return zzkf.zzd(t, (long) (zzB(i2) & 1048575)) == i;
    }

    private final void zzN(T t, int i, int i2) {
        zzkf.zze(t, zzB(i2) & 1048575, i);
    }

    private final int zzO(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzQ(i, 0);
    }

    private final int zzP(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzQ(i, i2);
    }

    private final int zzQ(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private final void zzR(T t, zzgz zzgzVar) throws IOException {
        int i;
        if (!this.zzh) {
            int length = this.zzc.length;
            Unsafe unsafe = zzb;
            int i2 = 1048575;
            int i3 = 0;
            int i4 = 0;
            int i5 = 1048575;
            while (i3 < length) {
                int zzA = zzA(i3);
                int i6 = this.zzc[i3];
                int zzC = zzC(zzA);
                if (zzC <= 17) {
                    int i7 = this.zzc[i3 + 2];
                    int i8 = i7 & i2;
                    if (i8 != i5) {
                        i4 = unsafe.getInt(t, i8);
                        i5 = i8;
                    }
                    i = 1 << (i7 >>> 20);
                } else {
                    i = 0;
                }
                long j = zzA & i2;
                switch (zzC) {
                    case 0:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzf(i6, zzkf.zzl(t, j));
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 1:
                        if ((i4 & i) != 0) {
                            zzgzVar.zze(i6, zzkf.zzj(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 2:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzc(i6, unsafe.getLong(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 3:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzh(i6, unsafe.getLong(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 4:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzi(i6, unsafe.getInt(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 5:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzj(i6, unsafe.getLong(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 6:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzk(i6, unsafe.getInt(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 7:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzl(i6, zzkf.zzh(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 8:
                        if ((i4 & i) != 0) {
                            zzT(i6, unsafe.getObject(t, j), zzgzVar);
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 9:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzr(i6, unsafe.getObject(t, j), zzv(i3));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 10:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzn(i6, (zzgr) unsafe.getObject(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 11:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzo(i6, unsafe.getInt(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 12:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzg(i6, unsafe.getInt(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 13:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzb(i6, unsafe.getInt(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 14:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzd(i6, unsafe.getLong(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 15:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzp(i6, unsafe.getInt(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 16:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzq(i6, unsafe.getLong(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 17:
                        if ((i4 & i) != 0) {
                            zzgzVar.zzs(i6, unsafe.getObject(t, j), zzv(i3));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 18:
                        zzjj.zzJ(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 19:
                        zzjj.zzK(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 20:
                        zzjj.zzL(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 21:
                        zzjj.zzM(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 22:
                        zzjj.zzQ(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 23:
                        zzjj.zzO(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 24:
                        zzjj.zzT(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 25:
                        zzjj.zzW(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 26:
                        zzjj.zzX(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar);
                        break;
                    case 27:
                        zzjj.zzZ(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, zzv(i3));
                        break;
                    case 28:
                        zzjj.zzY(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar);
                        break;
                    case 29:
                        zzjj.zzR(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        break;
                    case 30:
                        zzjj.zzV(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        break;
                    case 31:
                        zzjj.zzU(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        break;
                    case 32:
                        zzjj.zzP(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        break;
                    case 33:
                        zzjj.zzS(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        break;
                    case 34:
                        zzjj.zzN(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, false);
                        break;
                    case 35:
                        zzjj.zzJ(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 36:
                        zzjj.zzK(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 37:
                        zzjj.zzL(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 38:
                        zzjj.zzM(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 39:
                        zzjj.zzQ(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 40:
                        zzjj.zzO(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 41:
                        zzjj.zzT(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 42:
                        zzjj.zzW(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 43:
                        zzjj.zzR(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 44:
                        zzjj.zzV(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 45:
                        zzjj.zzU(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 46:
                        zzjj.zzP(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 47:
                        zzjj.zzS(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 48:
                        zzjj.zzN(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, true);
                        break;
                    case 49:
                        zzjj.zzaa(this.zzc[i3], (List) unsafe.getObject(t, j), zzgzVar, zzv(i3));
                        break;
                    case 50:
                        zzS(zzgzVar, i6, unsafe.getObject(t, j), i3);
                        break;
                    case 51:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzf(i6, zzD(t, j));
                            break;
                        }
                        break;
                    case 52:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zze(i6, zzE(t, j));
                            break;
                        }
                        break;
                    case 53:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzc(i6, zzG(t, j));
                            break;
                        }
                        break;
                    case 54:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzh(i6, zzG(t, j));
                            break;
                        }
                        break;
                    case 55:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzi(i6, zzF(t, j));
                            break;
                        }
                        break;
                    case 56:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzj(i6, zzG(t, j));
                            break;
                        }
                        break;
                    case 57:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzk(i6, zzF(t, j));
                            break;
                        }
                        break;
                    case 58:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzl(i6, zzH(t, j));
                            break;
                        }
                        break;
                    case 59:
                        if (zzM(t, i6, i3)) {
                            zzT(i6, unsafe.getObject(t, j), zzgzVar);
                            break;
                        }
                        break;
                    case 60:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzr(i6, unsafe.getObject(t, j), zzv(i3));
                            break;
                        }
                        break;
                    case 61:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzn(i6, (zzgr) unsafe.getObject(t, j));
                            break;
                        }
                        break;
                    case 62:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzo(i6, zzF(t, j));
                            break;
                        }
                        break;
                    case 63:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzg(i6, zzF(t, j));
                            break;
                        }
                        break;
                    case 64:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzb(i6, zzF(t, j));
                            break;
                        }
                        break;
                    case 65:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzd(i6, zzG(t, j));
                            break;
                        }
                        break;
                    case 66:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzp(i6, zzF(t, j));
                            break;
                        }
                        break;
                    case 67:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzq(i6, zzG(t, j));
                            break;
                        }
                        break;
                    case 68:
                        if (zzM(t, i6, i3)) {
                            zzgzVar.zzs(i6, unsafe.getObject(t, j), zzv(i3));
                            break;
                        }
                        break;
                }
                i3 += 3;
                i2 = 1048575;
            }
            zzjv<?, ?> zzjvVar = this.zzn;
            zzjvVar.zzi(zzjvVar.zzd(t), zzgzVar);
            return;
        }
        this.zzo.zzb(t);
        throw null;
    }

    private final <K, V> void zzS(zzgz zzgzVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzip zzipVar = (zzip) zzw(i2);
            throw null;
        }
    }

    public static final void zzT(int i, Object obj, zzgz zzgzVar) throws IOException {
        if (obj instanceof String) {
            zzgzVar.zzm(i, (String) obj);
        } else {
            zzgzVar.zzn(i, (zzgr) obj);
        }
    }

    public static zzjw zzf(Object obj) {
        zzhr zzhrVar = (zzhr) obj;
        zzjw zzjwVar = zzhrVar.zzc;
        if (zzjwVar != zzjw.zza()) {
            return zzjwVar;
        }
        zzjw zzb2 = zzjw.zzb();
        zzhrVar.zzc = zzb2;
        return zzb2;
    }

    public static <T> zziz<T> zzk(Class<T> cls, zzit zzitVar, zzjb zzjbVar, zzik zzikVar, zzjv<?, ?> zzjvVar, zzhe<?> zzheVar, zzir zzirVar) {
        if (zzitVar instanceof zzjg) {
            return zzl((zzjg) zzitVar, zzjbVar, zzikVar, zzjvVar, zzheVar, zzirVar);
        }
        zzjs zzjsVar = (zzjs) zzitVar;
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0385  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> com.google.android.gms.internal.measurement.zziz<T> zzl(com.google.android.gms.internal.measurement.zzjg r34, com.google.android.gms.internal.measurement.zzjb r35, com.google.android.gms.internal.measurement.zzik r36, com.google.android.gms.internal.measurement.zzjv<?, ?> r37, com.google.android.gms.internal.measurement.zzhe<?> r38, com.google.android.gms.internal.measurement.zzir r39) {
        /*
            Method dump skipped, instructions count: 1016
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zziz.zzl(com.google.android.gms.internal.measurement.zzjg, com.google.android.gms.internal.measurement.zzjb, com.google.android.gms.internal.measurement.zzik, com.google.android.gms.internal.measurement.zzjv, com.google.android.gms.internal.measurement.zzhe, com.google.android.gms.internal.measurement.zzir):com.google.android.gms.internal.measurement.zziz");
    }

    public static Field zzn(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(arrays).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(arrays);
            throw new RuntimeException(sb.toString());
        }
    }

    private final void zzo(T t, T t2, int i) {
        long zzA = zzA(i) & 1048575;
        if (zzK(t2, i)) {
            Object zzn = zzkf.zzn(t, zzA);
            Object zzn2 = zzkf.zzn(t2, zzA);
            if (zzn != null && zzn2 != null) {
                zzkf.zzo(t, zzA, zzhz.zzi(zzn, zzn2));
                zzL(t, i);
            } else if (zzn2 != null) {
                zzkf.zzo(t, zzA, zzn2);
                zzL(t, i);
            }
        }
    }

    private final void zzp(T t, T t2, int i) {
        int zzA = zzA(i);
        int i2 = this.zzc[i];
        long j = zzA & 1048575;
        if (zzM(t2, i2, i)) {
            Object zzn = zzM(t, i2, i) ? zzkf.zzn(t, j) : null;
            Object zzn2 = zzkf.zzn(t2, j);
            if (zzn != null && zzn2 != null) {
                zzkf.zzo(t, j, zzhz.zzi(zzn, zzn2));
                zzN(t, i2, i);
            } else if (zzn2 != null) {
                zzkf.zzo(t, j, zzn2);
                zzN(t, i2, i);
            }
        }
    }

    private final int zzq(T t) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int zzw;
        int zzc;
        int zzw2;
        int i11;
        int i12;
        Unsafe unsafe = zzb;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        for (int i16 = 0; i16 < this.zzc.length; i16 += 3) {
            int zzA = zzA(i16);
            int i17 = this.zzc[i16];
            int zzC = zzC(zzA);
            if (zzC <= 17) {
                int i18 = this.zzc[i16 + 2];
                int i19 = i18 & 1048575;
                i = 1 << (i18 >>> 20);
                if (i19 != i15) {
                    i14 = unsafe.getInt(t, i19);
                    i15 = i19;
                }
            } else {
                i = 0;
            }
            long j = zzA & 1048575;
            switch (zzC) {
                case 0:
                    if ((i14 & i) != 0) {
                        i2 = zzgy.zzw(i17 << 3);
                        i3 = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 1:
                    if ((i14 & i) != 0) {
                        i4 = zzgy.zzw(i17 << 3);
                        i3 = i4 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    if ((i14 & i) != 0) {
                        long j2 = unsafe.getLong(t, j);
                        i6 = zzgy.zzw(i17 << 3);
                        i5 = zzgy.zzx(j2);
                        i3 = i6 + i5;
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    if ((i14 & i) != 0) {
                        long j3 = unsafe.getLong(t, j);
                        i6 = zzgy.zzw(i17 << 3);
                        i5 = zzgy.zzx(j3);
                        i3 = i6 + i5;
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    if ((i14 & i) != 0) {
                        int i20 = unsafe.getInt(t, j);
                        i8 = zzgy.zzw(i17 << 3);
                        i9 = zzgy.zzv(i20);
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 5:
                    if ((i14 & i) != 0) {
                        i2 = zzgy.zzw(i17 << 3);
                        i3 = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    if ((i14 & i) != 0) {
                        i4 = zzgy.zzw(i17 << 3);
                        i3 = i4 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    if ((i14 & i) != 0) {
                        i10 = zzgy.zzw(i17 << 3);
                        i3 = i10 + 1;
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    if ((i14 & i) != 0) {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof zzgr) {
                            zzw = zzgy.zzw(i17 << 3);
                            zzc = ((zzgr) object).zzc();
                            zzw2 = zzgy.zzw(zzc);
                            i7 = zzw + zzw2 + zzc;
                            i13 += i7;
                        } else {
                            i8 = zzgy.zzw(i17 << 3);
                            i9 = zzgy.zzy((String) object);
                            i7 = i8 + i9;
                            i13 += i7;
                        }
                    } else {
                        continue;
                    }
                case 9:
                    if ((i14 & i) != 0) {
                        i3 = zzjj.zzw(i17, unsafe.getObject(t, j), zzv(i16));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if ((i14 & i) != 0) {
                        zzw = zzgy.zzw(i17 << 3);
                        zzc = ((zzgr) unsafe.getObject(t, j)).zzc();
                        zzw2 = zzgy.zzw(zzc);
                        i7 = zzw + zzw2 + zzc;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 11:
                    if ((i14 & i) != 0) {
                        int i21 = unsafe.getInt(t, j);
                        i8 = zzgy.zzw(i17 << 3);
                        i9 = zzgy.zzw(i21);
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 12:
                    if ((i14 & i) != 0) {
                        int i22 = unsafe.getInt(t, j);
                        i8 = zzgy.zzw(i17 << 3);
                        i9 = zzgy.zzv(i22);
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 13:
                    if ((i14 & i) != 0) {
                        i4 = zzgy.zzw(i17 << 3);
                        i3 = i4 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    if ((i14 & i) != 0) {
                        i2 = zzgy.zzw(i17 << 3);
                        i3 = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    if ((i14 & i) != 0) {
                        int i23 = unsafe.getInt(t, j);
                        i8 = zzgy.zzw(i17 << 3);
                        i9 = zzgy.zzw((i23 >> 31) ^ (i23 + i23));
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 16:
                    if ((i14 & i) != 0) {
                        long j4 = unsafe.getLong(t, j);
                        i8 = zzgy.zzw(i17 << 3);
                        i9 = zzgy.zzx((j4 >> 63) ^ (j4 + j4));
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 17:
                    if ((i14 & i) != 0) {
                        i3 = zzgy.zzE(i17, (zziw) unsafe.getObject(t, j), zzv(i16));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    i3 = zzjj.zzs(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 19:
                    i3 = zzjj.zzq(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 20:
                    i3 = zzjj.zzc(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 21:
                    i3 = zzjj.zze(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 22:
                    i3 = zzjj.zzk(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 23:
                    i3 = zzjj.zzs(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 24:
                    i3 = zzjj.zzq(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 25:
                    i3 = zzjj.zzu(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 26:
                    i3 = zzjj.zzv(i17, (List) unsafe.getObject(t, j));
                    break;
                case 27:
                    i3 = zzjj.zzx(i17, (List) unsafe.getObject(t, j), zzv(i16));
                    break;
                case 28:
                    i3 = zzjj.zzy(i17, (List) unsafe.getObject(t, j));
                    break;
                case 29:
                    i3 = zzjj.zzm(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 30:
                    i3 = zzjj.zzi(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 31:
                    i3 = zzjj.zzq(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 32:
                    i3 = zzjj.zzs(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 33:
                    i3 = zzjj.zzo(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 34:
                    i3 = zzjj.zzg(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 35:
                    i9 = zzjj.zzr((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 36:
                    i9 = zzjj.zzp((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 37:
                    i9 = zzjj.zzb((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 38:
                    i9 = zzjj.zzd((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 39:
                    i9 = zzjj.zzj((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 40:
                    i9 = zzjj.zzr((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 41:
                    i9 = zzjj.zzp((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 42:
                    i9 = zzjj.zzt((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 43:
                    i9 = zzjj.zzl((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 44:
                    i9 = zzjj.zzh((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 45:
                    i9 = zzjj.zzp((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 46:
                    i9 = zzjj.zzr((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 47:
                    i9 = zzjj.zzn((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 48:
                    i9 = zzjj.zzf((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgy.zzu(i17);
                        i11 = zzgy.zzw(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 49:
                    i3 = zzjj.zzz(i17, (List) unsafe.getObject(t, j), zzv(i16));
                    break;
                case 50:
                    zzir.zza(i17, unsafe.getObject(t, j), zzw(i16));
                    continue;
                case 51:
                    if (zzM(t, i17, i16)) {
                        i2 = zzgy.zzw(i17 << 3);
                        i3 = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 52:
                    if (zzM(t, i17, i16)) {
                        i4 = zzgy.zzw(i17 << 3);
                        i3 = i4 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 53:
                    if (zzM(t, i17, i16)) {
                        long zzG = zzG(t, j);
                        i6 = zzgy.zzw(i17 << 3);
                        i5 = zzgy.zzx(zzG);
                        i3 = i6 + i5;
                        break;
                    } else {
                        continue;
                    }
                case 54:
                    if (zzM(t, i17, i16)) {
                        long zzG2 = zzG(t, j);
                        i6 = zzgy.zzw(i17 << 3);
                        i5 = zzgy.zzx(zzG2);
                        i3 = i6 + i5;
                        break;
                    } else {
                        continue;
                    }
                case 55:
                    if (zzM(t, i17, i16)) {
                        int zzF = zzF(t, j);
                        i8 = zzgy.zzw(i17 << 3);
                        i9 = zzgy.zzv(zzF);
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 56:
                    if (zzM(t, i17, i16)) {
                        i2 = zzgy.zzw(i17 << 3);
                        i3 = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 57:
                    if (zzM(t, i17, i16)) {
                        i4 = zzgy.zzw(i17 << 3);
                        i3 = i4 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 58:
                    if (zzM(t, i17, i16)) {
                        i10 = zzgy.zzw(i17 << 3);
                        i3 = i10 + 1;
                        break;
                    } else {
                        continue;
                    }
                case 59:
                    if (zzM(t, i17, i16)) {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zzgr) {
                            zzw = zzgy.zzw(i17 << 3);
                            zzc = ((zzgr) object2).zzc();
                            zzw2 = zzgy.zzw(zzc);
                            i7 = zzw + zzw2 + zzc;
                            i13 += i7;
                        } else {
                            i8 = zzgy.zzw(i17 << 3);
                            i9 = zzgy.zzy((String) object2);
                            i7 = i8 + i9;
                            i13 += i7;
                        }
                    } else {
                        continue;
                    }
                case 60:
                    if (zzM(t, i17, i16)) {
                        i3 = zzjj.zzw(i17, unsafe.getObject(t, j), zzv(i16));
                        break;
                    } else {
                        continue;
                    }
                case 61:
                    if (zzM(t, i17, i16)) {
                        zzw = zzgy.zzw(i17 << 3);
                        zzc = ((zzgr) unsafe.getObject(t, j)).zzc();
                        zzw2 = zzgy.zzw(zzc);
                        i7 = zzw + zzw2 + zzc;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 62:
                    if (zzM(t, i17, i16)) {
                        int zzF2 = zzF(t, j);
                        i8 = zzgy.zzw(i17 << 3);
                        i9 = zzgy.zzw(zzF2);
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 63:
                    if (zzM(t, i17, i16)) {
                        int zzF3 = zzF(t, j);
                        i8 = zzgy.zzw(i17 << 3);
                        i9 = zzgy.zzv(zzF3);
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 64:
                    if (zzM(t, i17, i16)) {
                        i4 = zzgy.zzw(i17 << 3);
                        i3 = i4 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 65:
                    if (zzM(t, i17, i16)) {
                        i2 = zzgy.zzw(i17 << 3);
                        i3 = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 66:
                    if (zzM(t, i17, i16)) {
                        int zzF4 = zzF(t, j);
                        i8 = zzgy.zzw(i17 << 3);
                        i9 = zzgy.zzw((zzF4 >> 31) ^ (zzF4 + zzF4));
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 67:
                    if (zzM(t, i17, i16)) {
                        long zzG3 = zzG(t, j);
                        i8 = zzgy.zzw(i17 << 3);
                        i9 = zzgy.zzx((zzG3 >> 63) ^ (zzG3 + zzG3));
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 68:
                    if (zzM(t, i17, i16)) {
                        i3 = zzgy.zzE(i17, (zziw) unsafe.getObject(t, j), zzv(i16));
                        break;
                    } else {
                        continue;
                    }
                default:
            }
            i13 += i3;
        }
        zzjv<?, ?> zzjvVar = this.zzn;
        int zzh = i13 + zzjvVar.zzh(zzjvVar.zzd(t));
        if (!this.zzh) {
            return zzh;
        }
        this.zzo.zzb(t);
        throw null;
    }

    private final int zzr(T t) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int zzw;
        int zzc;
        int zzw2;
        int i10;
        int i11;
        Unsafe unsafe = zzb;
        int i12 = 0;
        for (int i13 = 0; i13 < this.zzc.length; i13 += 3) {
            int zzA = zzA(i13);
            int zzC = zzC(zzA);
            int i14 = this.zzc[i13];
            long j = zzA & 1048575;
            if (zzC >= zzhj.DOUBLE_LIST_PACKED.zza() && zzC <= zzhj.SINT64_LIST_PACKED.zza()) {
                int i15 = this.zzc[i13 + 2];
            }
            switch (zzC) {
                case 0:
                    if (zzK(t, i13)) {
                        i = zzgy.zzw(i14 << 3);
                        i2 = i + 8;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzK(t, i13)) {
                        i3 = zzgy.zzw(i14 << 3);
                        i2 = i3 + 4;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzK(t, i13)) {
                        long zzf = zzkf.zzf(t, j);
                        i4 = zzgy.zzw(i14 << 3);
                        i5 = zzgy.zzx(zzf);
                        i12 += i4 + i5;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzK(t, i13)) {
                        long zzf2 = zzkf.zzf(t, j);
                        i4 = zzgy.zzw(i14 << 3);
                        i5 = zzgy.zzx(zzf2);
                        i12 += i4 + i5;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzK(t, i13)) {
                        int zzd = zzkf.zzd(t, j);
                        i7 = zzgy.zzw(i14 << 3);
                        i8 = zzgy.zzv(zzd);
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzK(t, i13)) {
                        i = zzgy.zzw(i14 << 3);
                        i2 = i + 8;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzK(t, i13)) {
                        i3 = zzgy.zzw(i14 << 3);
                        i2 = i3 + 4;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzK(t, i13)) {
                        i9 = zzgy.zzw(i14 << 3);
                        i2 = i9 + 1;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzK(t, i13)) {
                        break;
                    } else {
                        Object zzn = zzkf.zzn(t, j);
                        if (zzn instanceof zzgr) {
                            zzw = zzgy.zzw(i14 << 3);
                            zzc = ((zzgr) zzn).zzc();
                            zzw2 = zzgy.zzw(zzc);
                            i6 = zzw + zzw2 + zzc;
                            i12 += i6;
                            break;
                        } else {
                            i7 = zzgy.zzw(i14 << 3);
                            i8 = zzgy.zzy((String) zzn);
                            i6 = i7 + i8;
                            i12 += i6;
                        }
                    }
                case 9:
                    if (zzK(t, i13)) {
                        i2 = zzjj.zzw(i14, zzkf.zzn(t, j), zzv(i13));
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzK(t, i13)) {
                        zzw = zzgy.zzw(i14 << 3);
                        zzc = ((zzgr) zzkf.zzn(t, j)).zzc();
                        zzw2 = zzgy.zzw(zzc);
                        i6 = zzw + zzw2 + zzc;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzK(t, i13)) {
                        int zzd2 = zzkf.zzd(t, j);
                        i7 = zzgy.zzw(i14 << 3);
                        i8 = zzgy.zzw(zzd2);
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzK(t, i13)) {
                        int zzd3 = zzkf.zzd(t, j);
                        i7 = zzgy.zzw(i14 << 3);
                        i8 = zzgy.zzv(zzd3);
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzK(t, i13)) {
                        i3 = zzgy.zzw(i14 << 3);
                        i2 = i3 + 4;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzK(t, i13)) {
                        i = zzgy.zzw(i14 << 3);
                        i2 = i + 8;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzK(t, i13)) {
                        int zzd4 = zzkf.zzd(t, j);
                        i7 = zzgy.zzw(i14 << 3);
                        i8 = zzgy.zzw((zzd4 >> 31) ^ (zzd4 + zzd4));
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzK(t, i13)) {
                        long zzf3 = zzkf.zzf(t, j);
                        i7 = zzgy.zzw(i14 << 3);
                        i8 = zzgy.zzx((zzf3 >> 63) ^ (zzf3 + zzf3));
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzK(t, i13)) {
                        i2 = zzgy.zzE(i14, (zziw) zzkf.zzn(t, j), zzv(i13));
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i2 = zzjj.zzs(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 19:
                    i2 = zzjj.zzq(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 20:
                    i2 = zzjj.zzc(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 21:
                    i2 = zzjj.zze(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 22:
                    i2 = zzjj.zzk(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 23:
                    i2 = zzjj.zzs(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 24:
                    i2 = zzjj.zzq(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 25:
                    i2 = zzjj.zzu(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 26:
                    i2 = zzjj.zzv(i14, (List) zzkf.zzn(t, j));
                    i12 += i2;
                    break;
                case 27:
                    i2 = zzjj.zzx(i14, (List) zzkf.zzn(t, j), zzv(i13));
                    i12 += i2;
                    break;
                case 28:
                    i2 = zzjj.zzy(i14, (List) zzkf.zzn(t, j));
                    i12 += i2;
                    break;
                case 29:
                    i2 = zzjj.zzm(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 30:
                    i2 = zzjj.zzi(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 31:
                    i2 = zzjj.zzq(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 32:
                    i2 = zzjj.zzs(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 33:
                    i2 = zzjj.zzo(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 34:
                    i2 = zzjj.zzg(i14, (List) zzkf.zzn(t, j), false);
                    i12 += i2;
                    break;
                case 35:
                    i8 = zzjj.zzr((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    i8 = zzjj.zzp((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    i8 = zzjj.zzb((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    i8 = zzjj.zzd((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    i8 = zzjj.zzj((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    i8 = zzjj.zzr((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    i8 = zzjj.zzp((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    i8 = zzjj.zzt((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    i8 = zzjj.zzl((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    i8 = zzjj.zzh((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    i8 = zzjj.zzp((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    i8 = zzjj.zzr((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    i8 = zzjj.zzn((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    i8 = zzjj.zzf((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgy.zzu(i14);
                        i10 = zzgy.zzw(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    i2 = zzjj.zzz(i14, (List) zzkf.zzn(t, j), zzv(i13));
                    i12 += i2;
                    break;
                case 50:
                    zzir.zza(i14, zzkf.zzn(t, j), zzw(i13));
                    break;
                case 51:
                    if (zzM(t, i14, i13)) {
                        i = zzgy.zzw(i14 << 3);
                        i2 = i + 8;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzM(t, i14, i13)) {
                        i3 = zzgy.zzw(i14 << 3);
                        i2 = i3 + 4;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzM(t, i14, i13)) {
                        long zzG = zzG(t, j);
                        i4 = zzgy.zzw(i14 << 3);
                        i5 = zzgy.zzx(zzG);
                        i12 += i4 + i5;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzM(t, i14, i13)) {
                        long zzG2 = zzG(t, j);
                        i4 = zzgy.zzw(i14 << 3);
                        i5 = zzgy.zzx(zzG2);
                        i12 += i4 + i5;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzM(t, i14, i13)) {
                        int zzF = zzF(t, j);
                        i7 = zzgy.zzw(i14 << 3);
                        i8 = zzgy.zzv(zzF);
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzM(t, i14, i13)) {
                        i = zzgy.zzw(i14 << 3);
                        i2 = i + 8;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzM(t, i14, i13)) {
                        i3 = zzgy.zzw(i14 << 3);
                        i2 = i3 + 4;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzM(t, i14, i13)) {
                        i9 = zzgy.zzw(i14 << 3);
                        i2 = i9 + 1;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzM(t, i14, i13)) {
                        break;
                    } else {
                        Object zzn2 = zzkf.zzn(t, j);
                        if (zzn2 instanceof zzgr) {
                            zzw = zzgy.zzw(i14 << 3);
                            zzc = ((zzgr) zzn2).zzc();
                            zzw2 = zzgy.zzw(zzc);
                            i6 = zzw + zzw2 + zzc;
                            i12 += i6;
                            break;
                        } else {
                            i7 = zzgy.zzw(i14 << 3);
                            i8 = zzgy.zzy((String) zzn2);
                            i6 = i7 + i8;
                            i12 += i6;
                        }
                    }
                case 60:
                    if (zzM(t, i14, i13)) {
                        i2 = zzjj.zzw(i14, zzkf.zzn(t, j), zzv(i13));
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzM(t, i14, i13)) {
                        zzw = zzgy.zzw(i14 << 3);
                        zzc = ((zzgr) zzkf.zzn(t, j)).zzc();
                        zzw2 = zzgy.zzw(zzc);
                        i6 = zzw + zzw2 + zzc;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzM(t, i14, i13)) {
                        int zzF2 = zzF(t, j);
                        i7 = zzgy.zzw(i14 << 3);
                        i8 = zzgy.zzw(zzF2);
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzM(t, i14, i13)) {
                        int zzF3 = zzF(t, j);
                        i7 = zzgy.zzw(i14 << 3);
                        i8 = zzgy.zzv(zzF3);
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzM(t, i14, i13)) {
                        i3 = zzgy.zzw(i14 << 3);
                        i2 = i3 + 4;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzM(t, i14, i13)) {
                        i = zzgy.zzw(i14 << 3);
                        i2 = i + 8;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzM(t, i14, i13)) {
                        int zzF4 = zzF(t, j);
                        i7 = zzgy.zzw(i14 << 3);
                        i8 = zzgy.zzw((zzF4 >> 31) ^ (zzF4 + zzF4));
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzM(t, i14, i13)) {
                        long zzG3 = zzG(t, j);
                        i7 = zzgy.zzw(i14 << 3);
                        i8 = zzgy.zzx((zzG3 >> 63) ^ (zzG3 + zzG3));
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzM(t, i14, i13)) {
                        i2 = zzgy.zzE(i14, (zziw) zzkf.zzn(t, j), zzv(i13));
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzjv<?, ?> zzjvVar = this.zzn;
        return i12 + zzjvVar.zzh(zzjvVar.zzd(t));
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x021c -> B:113:0x021d). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0151 -> B:62:0x0152). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x01ce -> B:93:0x01cf). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zzs(T r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, com.google.android.gms.internal.measurement.zzgf r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1174
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zziz.zzs(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.measurement.zzgf):int");
    }

    private final <K, V> int zzt(T t, byte[] bArr, int i, int i2, int i3, long j, zzgf zzgfVar) throws IOException {
        Unsafe unsafe = zzb;
        Object zzw = zzw(i3);
        Object object = unsafe.getObject(t, j);
        if (!((zziq) object).zze()) {
            zziq<K, V> zzc = zziq.zza().zzc();
            zzir.zzb(zzc, object);
            unsafe.putObject(t, j, zzc);
        }
        zzip zzipVar = (zzip) zzw;
        throw null;
    }

    private final int zzu(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzgf zzgfVar) throws IOException {
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(zzgg.zze(bArr, i))));
                    unsafe.putInt(t, j2, i4);
                    return i + 8;
                }
                break;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(zzgg.zzd(bArr, i))));
                    unsafe.putInt(t, j2, i4);
                    return i + 4;
                }
                break;
            case 53:
            case 54:
                if (i5 == 0) {
                    int zzc = zzgg.zzc(bArr, i, zzgfVar);
                    unsafe.putObject(t, j, Long.valueOf(zzgfVar.zzb));
                    unsafe.putInt(t, j2, i4);
                    return zzc;
                }
                break;
            case 55:
            case 62:
                if (i5 == 0) {
                    int zza2 = zzgg.zza(bArr, i, zzgfVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzgfVar.zza));
                    unsafe.putInt(t, j2, i4);
                    return zza2;
                }
                break;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Long.valueOf(zzgg.zze(bArr, i)));
                    unsafe.putInt(t, j2, i4);
                    return i + 8;
                }
                break;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Integer.valueOf(zzgg.zzd(bArr, i)));
                    unsafe.putInt(t, j2, i4);
                    return i + 4;
                }
                break;
            case 58:
                if (i5 == 0) {
                    int zzc2 = zzgg.zzc(bArr, i, zzgfVar);
                    unsafe.putObject(t, j, Boolean.valueOf(zzgfVar.zzb != 0));
                    unsafe.putInt(t, j2, i4);
                    return zzc2;
                }
                break;
            case 59:
                if (i5 == 2) {
                    int zza3 = zzgg.zza(bArr, i, zzgfVar);
                    int i9 = zzgfVar.zza;
                    if (i9 == 0) {
                        unsafe.putObject(t, j, "");
                    } else if ((i6 & 536870912) == 0 || zzkk.zzb(bArr, zza3, zza3 + i9)) {
                        unsafe.putObject(t, j, new String(bArr, zza3, i9, zzhz.zza));
                        zza3 += i9;
                    } else {
                        throw zzib.zzf();
                    }
                    unsafe.putInt(t, j2, i4);
                    return zza3;
                }
                break;
            case 60:
                if (i5 == 2) {
                    int zzi = zzgg.zzi(zzv(i8), bArr, i, i2, zzgfVar);
                    Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzgfVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzhz.zzi(object, zzgfVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzi;
                }
                break;
            case 61:
                if (i5 == 2) {
                    int zzh = zzgg.zzh(bArr, i, zzgfVar);
                    unsafe.putObject(t, j, zzgfVar.zzc);
                    unsafe.putInt(t, j2, i4);
                    return zzh;
                }
                break;
            case 63:
                if (i5 == 0) {
                    int zza4 = zzgg.zza(bArr, i, zzgfVar);
                    int i10 = zzgfVar.zza;
                    zzhv zzx = zzx(i8);
                    if (zzx == null || zzx.zza(i10)) {
                        unsafe.putObject(t, j, Integer.valueOf(i10));
                        unsafe.putInt(t, j2, i4);
                    } else {
                        zzf(t).zzh(i3, Long.valueOf(i10));
                    }
                    return zza4;
                }
                break;
            case 66:
                if (i5 == 0) {
                    int zza5 = zzgg.zza(bArr, i, zzgfVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzgu.zzb(zzgfVar.zza)));
                    unsafe.putInt(t, j2, i4);
                    return zza5;
                }
                break;
            case 67:
                if (i5 == 0) {
                    int zzc3 = zzgg.zzc(bArr, i, zzgfVar);
                    unsafe.putObject(t, j, Long.valueOf(zzgu.zzc(zzgfVar.zzb)));
                    unsafe.putInt(t, j2, i4);
                    return zzc3;
                }
                break;
            case 68:
                if (i5 == 3) {
                    int zzj = zzgg.zzj(zzv(i8), bArr, i, i2, (i3 & (-8)) | 4, zzgfVar);
                    Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(t, j, zzgfVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzhz.zzi(object2, zzgfVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzj;
                }
                break;
        }
        return i;
    }

    private final zzjh zzv(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzjh zzjhVar = (zzjh) this.zzd[i3];
        if (zzjhVar != null) {
            return zzjhVar;
        }
        zzjh<T> zzb2 = zzje.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final Object zzw(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final zzhv zzx(int i) {
        int i2 = i / 3;
        return (zzhv) this.zzd[i2 + i2 + 1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x02a8, code lost:
        if (r0 != r15) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02aa, code lost:
        r15 = r30;
        r14 = r31;
        r12 = r32;
        r13 = r34;
        r11 = r35;
        r2 = r19;
        r1 = r20;
        r6 = r24;
        r7 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x02be, code lost:
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x02f1, code lost:
        if (r0 != r15) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0314, code lost:
        if (r0 != r15) goto L104;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zzy(T r31, byte[] r32, int r33, int r34, com.google.android.gms.internal.measurement.zzgf r35) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zziz.zzy(java.lang.Object, byte[], int, int, com.google.android.gms.internal.measurement.zzgf):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean zzz(Object obj, int i, zzjh zzjhVar) {
        return zzjhVar.zzj(zzkf.zzn(obj, i & 1048575));
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final T zza() {
        return (T) ((zzhr) this.zzg).zzl(4, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final boolean zzb(T t, T t2) {
        boolean z;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int zzA = zzA(i);
            long j = zzA & 1048575;
            switch (zzC(zzA)) {
                case 0:
                    if (zzI(t, t2, i) && Double.doubleToLongBits(zzkf.zzl(t, j)) == Double.doubleToLongBits(zzkf.zzl(t2, j))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zzI(t, t2, i) && Float.floatToIntBits(zzkf.zzj(t, j)) == Float.floatToIntBits(zzkf.zzj(t2, j))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zzI(t, t2, i) && zzkf.zzf(t, j) == zzkf.zzf(t2, j)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzI(t, t2, i) && zzkf.zzf(t, j) == zzkf.zzf(t2, j)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzI(t, t2, i) && zzkf.zzd(t, j) == zzkf.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zzI(t, t2, i) && zzkf.zzf(t, j) == zzkf.zzf(t2, j)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zzI(t, t2, i) && zzkf.zzd(t, j) == zzkf.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzI(t, t2, i) && zzkf.zzh(t, j) == zzkf.zzh(t2, j)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zzI(t, t2, i) && zzjj.zzD(zzkf.zzn(t, j), zzkf.zzn(t2, j))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (zzI(t, t2, i) && zzjj.zzD(zzkf.zzn(t, j), zzkf.zzn(t2, j))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (zzI(t, t2, i) && zzjj.zzD(zzkf.zzn(t, j), zzkf.zzn(t2, j))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (zzI(t, t2, i) && zzkf.zzd(t, j) == zzkf.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (zzI(t, t2, i) && zzkf.zzd(t, j) == zzkf.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzI(t, t2, i) && zzkf.zzd(t, j) == zzkf.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzI(t, t2, i) && zzkf.zzf(t, j) == zzkf.zzf(t2, j)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zzI(t, t2, i) && zzkf.zzd(t, j) == zzkf.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzI(t, t2, i) && zzkf.zzf(t, j) == zzkf.zzf(t2, j)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (zzI(t, t2, i) && zzjj.zzD(zzkf.zzn(t, j), zzkf.zzn(t2, j))) {
                        continue;
                    }
                    return false;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    z = zzjj.zzD(zzkf.zzn(t, j), zzkf.zzn(t2, j));
                    break;
                case 50:
                    z = zzjj.zzD(zzkf.zzn(t, j), zzkf.zzn(t2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long zzB = zzB(i) & 1048575;
                    if (zzkf.zzd(t, zzB) == zzkf.zzd(t2, zzB) && zzjj.zzD(zzkf.zzn(t, j), zzkf.zzn(t2, j))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!z) {
                return false;
            }
        }
        if (!this.zzn.zzd(t).equals(this.zzn.zzd(t2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zzb(t);
        this.zzo.zzb(t2);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final int zzc(T t) {
        int i;
        int i2;
        int length = this.zzc.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int zzA = zzA(i4);
            int i5 = this.zzc[i4];
            long j = 1048575 & zzA;
            int i6 = 37;
            switch (zzC(zzA)) {
                case 0:
                    i2 = i3 * 53;
                    i = zzhz.zze(Double.doubleToLongBits(zzkf.zzl(t, j)));
                    i3 = i2 + i;
                    break;
                case 1:
                    i2 = i3 * 53;
                    i = Float.floatToIntBits(zzkf.zzj(t, j));
                    i3 = i2 + i;
                    break;
                case 2:
                    i2 = i3 * 53;
                    i = zzhz.zze(zzkf.zzf(t, j));
                    i3 = i2 + i;
                    break;
                case 3:
                    i2 = i3 * 53;
                    i = zzhz.zze(zzkf.zzf(t, j));
                    i3 = i2 + i;
                    break;
                case 4:
                    i2 = i3 * 53;
                    i = zzkf.zzd(t, j);
                    i3 = i2 + i;
                    break;
                case 5:
                    i2 = i3 * 53;
                    i = zzhz.zze(zzkf.zzf(t, j));
                    i3 = i2 + i;
                    break;
                case 6:
                    i2 = i3 * 53;
                    i = zzkf.zzd(t, j);
                    i3 = i2 + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    i = zzhz.zzf(zzkf.zzh(t, j));
                    i3 = i2 + i;
                    break;
                case 8:
                    i2 = i3 * 53;
                    i = ((String) zzkf.zzn(t, j)).hashCode();
                    i3 = i2 + i;
                    break;
                case 9:
                    Object zzn = zzkf.zzn(t, j);
                    if (zzn != null) {
                        i6 = zzn.hashCode();
                    }
                    i3 = (i3 * 53) + i6;
                    break;
                case 10:
                    i2 = i3 * 53;
                    i = zzkf.zzn(t, j).hashCode();
                    i3 = i2 + i;
                    break;
                case 11:
                    i2 = i3 * 53;
                    i = zzkf.zzd(t, j);
                    i3 = i2 + i;
                    break;
                case 12:
                    i2 = i3 * 53;
                    i = zzkf.zzd(t, j);
                    i3 = i2 + i;
                    break;
                case 13:
                    i2 = i3 * 53;
                    i = zzkf.zzd(t, j);
                    i3 = i2 + i;
                    break;
                case 14:
                    i2 = i3 * 53;
                    i = zzhz.zze(zzkf.zzf(t, j));
                    i3 = i2 + i;
                    break;
                case 15:
                    i2 = i3 * 53;
                    i = zzkf.zzd(t, j);
                    i3 = i2 + i;
                    break;
                case 16:
                    i2 = i3 * 53;
                    i = zzhz.zze(zzkf.zzf(t, j));
                    i3 = i2 + i;
                    break;
                case 17:
                    Object zzn2 = zzkf.zzn(t, j);
                    if (zzn2 != null) {
                        i6 = zzn2.hashCode();
                    }
                    i3 = (i3 * 53) + i6;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i3 * 53;
                    i = zzkf.zzn(t, j).hashCode();
                    i3 = i2 + i;
                    break;
                case 50:
                    i2 = i3 * 53;
                    i = zzkf.zzn(t, j).hashCode();
                    i3 = i2 + i;
                    break;
                case 51:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhz.zze(Double.doubleToLongBits(zzD(t, j)));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = Float.floatToIntBits(zzE(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhz.zze(zzG(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhz.zze(zzG(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzF(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhz.zze(zzG(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzF(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhz.zzf(zzH(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = ((String) zzkf.zzn(t, j)).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzkf.zzn(t, j).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzkf.zzn(t, j).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzF(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzF(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzF(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhz.zze(zzG(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzF(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhz.zze(zzG(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzM(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzkf.zzn(t, j).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i3 * 53) + this.zzn.zzd(t).hashCode();
        if (!this.zzh) {
            return hashCode;
        }
        this.zzo.zzb(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzd(T t, T t2) {
        if (t2 != null) {
            for (int i = 0; i < this.zzc.length; i += 3) {
                int zzA = zzA(i);
                long j = 1048575 & zzA;
                int i2 = this.zzc[i];
                switch (zzC(zzA)) {
                    case 0:
                        if (zzK(t2, i)) {
                            zzkf.zzm(t, j, zzkf.zzl(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (zzK(t2, i)) {
                            zzkf.zzk(t, j, zzkf.zzj(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (zzK(t2, i)) {
                            zzkf.zzg(t, j, zzkf.zzf(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (zzK(t2, i)) {
                            zzkf.zzg(t, j, zzkf.zzf(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (zzK(t2, i)) {
                            zzkf.zze(t, j, zzkf.zzd(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (zzK(t2, i)) {
                            zzkf.zzg(t, j, zzkf.zzf(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (zzK(t2, i)) {
                            zzkf.zze(t, j, zzkf.zzd(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (zzK(t2, i)) {
                            zzkf.zzi(t, j, zzkf.zzh(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (zzK(t2, i)) {
                            zzkf.zzo(t, j, zzkf.zzn(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        zzo(t, t2, i);
                        break;
                    case 10:
                        if (zzK(t2, i)) {
                            zzkf.zzo(t, j, zzkf.zzn(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (zzK(t2, i)) {
                            zzkf.zze(t, j, zzkf.zzd(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (zzK(t2, i)) {
                            zzkf.zze(t, j, zzkf.zzd(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (zzK(t2, i)) {
                            zzkf.zze(t, j, zzkf.zzd(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (zzK(t2, i)) {
                            zzkf.zzg(t, j, zzkf.zzf(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (zzK(t2, i)) {
                            zzkf.zze(t, j, zzkf.zzd(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (zzK(t2, i)) {
                            zzkf.zzg(t, j, zzkf.zzf(t2, j));
                            zzL(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        zzo(t, t2, i);
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        this.zzm.zzb(t, t2, j);
                        break;
                    case 50:
                        zzjj.zzI(this.zzq, t, t2, j);
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        if (zzM(t2, i2, i)) {
                            zzkf.zzo(t, j, zzkf.zzn(t2, j));
                            zzN(t, i2, i);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        zzp(t, t2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (zzM(t2, i2, i)) {
                            zzkf.zzo(t, j, zzkf.zzn(t2, j));
                            zzN(t, i2, i);
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        zzp(t, t2, i);
                        break;
                }
            }
            zzjj.zzF(this.zzn, t, t2);
            if (this.zzh) {
                zzjj.zzE(this.zzo, t, t2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final int zze(T t) {
        return this.zzi ? zzr(t) : zzq(t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x0417, code lost:
        if (r6 == 1048575) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0419, code lost:
        r26.putInt(r12, r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x041f, code lost:
        r3 = r9.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0423, code lost:
        if (r3 >= r9.zzl) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0425, code lost:
        r4 = r9.zzj[r3];
        r5 = r9.zzc[r4];
        r5 = com.google.android.gms.internal.measurement.zzkf.zzn(r12, r9.zzA(r4) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0437, code lost:
        if (r5 != null) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x043e, code lost:
        if (r9.zzx(r4) != null) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0440, code lost:
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0443, code lost:
        r5 = (com.google.android.gms.internal.measurement.zziq) r5;
        r0 = (com.google.android.gms.internal.measurement.zzip) r9.zzw(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x044b, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x044c, code lost:
        if (r7 != 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0450, code lost:
        if (r0 != r32) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0457, code lost:
        throw com.google.android.gms.internal.measurement.zzib.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x045a, code lost:
        if (r0 > r32) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x045c, code lost:
        if (r1 != r7) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x045e, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0463, code lost:
        throw com.google.android.gms.internal.measurement.zzib.zze();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzg(T r29, byte[] r30, int r31, int r32, int r33, com.google.android.gms.internal.measurement.zzgf r34) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1162
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zziz.zzg(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzgf):int");
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzh(T t, byte[] bArr, int i, int i2, zzgf zzgfVar) throws IOException {
        if (this.zzi) {
            zzy(t, bArr, i, i2, zzgfVar);
        } else {
            zzg(t, bArr, i, i2, 0, zzgfVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzi(T t) {
        int i;
        int i2 = this.zzk;
        while (true) {
            i = this.zzl;
            if (i2 >= i) {
                break;
            }
            long zzA = zzA(this.zzj[i2]) & 1048575;
            Object zzn = zzkf.zzn(t, zzA);
            if (zzn != null) {
                ((zziq) zzn).zzd();
                zzkf.zzo(t, zzA, zzn);
            }
            i2++;
        }
        int length = this.zzj.length;
        while (i < length) {
            this.zzm.zza(t, this.zzj[i]);
            i++;
        }
        this.zzn.zze(t);
        if (this.zzh) {
            this.zzo.zzc(t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzjh
    public final boolean zzj(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.zzk) {
            int i6 = this.zzj[i5];
            int i7 = this.zzc[i6];
            int zzA = zzA(i6);
            int i8 = this.zzc[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = zzb.getInt(t, i9);
                }
                i = i4;
                i2 = i9;
            } else {
                i2 = i3;
                i = i4;
            }
            if (!((268435456 & zzA) == 0 || zzJ(t, i6, i2, i, i10))) {
                return false;
            }
            int zzC = zzC(zzA);
            if (zzC != 9 && zzC != 17) {
                if (zzC != 27) {
                    if (zzC == 60 || zzC == 68) {
                        if (zzM(t, i7, i6) && !zzz(t, zzA, zzv(i6))) {
                            return false;
                        }
                    } else if (zzC != 49) {
                        if (zzC == 50 && !((zziq) zzkf.zzn(t, zzA & 1048575)).isEmpty()) {
                            zzip zzipVar = (zzip) zzw(i6);
                            throw null;
                        }
                    }
                }
                List list = (List) zzkf.zzn(t, zzA & 1048575);
                if (!list.isEmpty()) {
                    zzjh zzv = zzv(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzv.zzj(list.get(i11))) {
                            return false;
                        }
                    }
                    continue;
                } else {
                    continue;
                }
            } else if (zzJ(t, i6, i2, i, i10) && !zzz(t, zzA, zzv(i6))) {
                return false;
            }
            i5++;
            i3 = i2;
            i4 = i;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zzb(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzm(T t, zzgz zzgzVar) throws IOException {
        if (!this.zzi) {
            zzR(t, zzgzVar);
        } else if (!this.zzh) {
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int zzA = zzA(i);
                int i2 = this.zzc[i];
                switch (zzC(zzA)) {
                    case 0:
                        if (zzK(t, i)) {
                            zzgzVar.zzf(i2, zzkf.zzl(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (zzK(t, i)) {
                            zzgzVar.zze(i2, zzkf.zzj(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (zzK(t, i)) {
                            zzgzVar.zzc(i2, zzkf.zzf(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (zzK(t, i)) {
                            zzgzVar.zzh(i2, zzkf.zzf(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (zzK(t, i)) {
                            zzgzVar.zzi(i2, zzkf.zzd(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (zzK(t, i)) {
                            zzgzVar.zzj(i2, zzkf.zzf(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (zzK(t, i)) {
                            zzgzVar.zzk(i2, zzkf.zzd(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (zzK(t, i)) {
                            zzgzVar.zzl(i2, zzkf.zzh(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (zzK(t, i)) {
                            zzT(i2, zzkf.zzn(t, zzA & 1048575), zzgzVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (zzK(t, i)) {
                            zzgzVar.zzr(i2, zzkf.zzn(t, zzA & 1048575), zzv(i));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (zzK(t, i)) {
                            zzgzVar.zzn(i2, (zzgr) zzkf.zzn(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (zzK(t, i)) {
                            zzgzVar.zzo(i2, zzkf.zzd(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (zzK(t, i)) {
                            zzgzVar.zzg(i2, zzkf.zzd(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (zzK(t, i)) {
                            zzgzVar.zzb(i2, zzkf.zzd(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (zzK(t, i)) {
                            zzgzVar.zzd(i2, zzkf.zzf(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (zzK(t, i)) {
                            zzgzVar.zzp(i2, zzkf.zzd(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (zzK(t, i)) {
                            zzgzVar.zzq(i2, zzkf.zzf(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (zzK(t, i)) {
                            zzgzVar.zzs(i2, zzkf.zzn(t, zzA & 1048575), zzv(i));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        zzjj.zzJ(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 19:
                        zzjj.zzK(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 20:
                        zzjj.zzL(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 21:
                        zzjj.zzM(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 22:
                        zzjj.zzQ(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 23:
                        zzjj.zzO(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 24:
                        zzjj.zzT(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 25:
                        zzjj.zzW(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 26:
                        zzjj.zzX(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar);
                        break;
                    case 27:
                        zzjj.zzZ(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, zzv(i));
                        break;
                    case 28:
                        zzjj.zzY(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar);
                        break;
                    case 29:
                        zzjj.zzR(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 30:
                        zzjj.zzV(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 31:
                        zzjj.zzU(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 32:
                        zzjj.zzP(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 33:
                        zzjj.zzS(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 34:
                        zzjj.zzN(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, false);
                        break;
                    case 35:
                        zzjj.zzJ(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 36:
                        zzjj.zzK(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 37:
                        zzjj.zzL(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 38:
                        zzjj.zzM(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 39:
                        zzjj.zzQ(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 40:
                        zzjj.zzO(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 41:
                        zzjj.zzT(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 42:
                        zzjj.zzW(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 43:
                        zzjj.zzR(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 44:
                        zzjj.zzV(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 45:
                        zzjj.zzU(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 46:
                        zzjj.zzP(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 47:
                        zzjj.zzS(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 48:
                        zzjj.zzN(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, true);
                        break;
                    case 49:
                        zzjj.zzaa(this.zzc[i], (List) zzkf.zzn(t, zzA & 1048575), zzgzVar, zzv(i));
                        break;
                    case 50:
                        zzS(zzgzVar, i2, zzkf.zzn(t, zzA & 1048575), i);
                        break;
                    case 51:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzf(i2, zzD(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zze(i2, zzE(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzc(i2, zzG(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzh(i2, zzG(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzi(i2, zzF(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzj(i2, zzG(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzk(i2, zzF(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzl(i2, zzH(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (zzM(t, i2, i)) {
                            zzT(i2, zzkf.zzn(t, zzA & 1048575), zzgzVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzr(i2, zzkf.zzn(t, zzA & 1048575), zzv(i));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzn(i2, (zzgr) zzkf.zzn(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzo(i2, zzF(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzg(i2, zzF(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzb(i2, zzF(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzd(i2, zzG(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzp(i2, zzF(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzq(i2, zzG(t, zzA & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (zzM(t, i2, i)) {
                            zzgzVar.zzs(i2, zzkf.zzn(t, zzA & 1048575), zzv(i));
                            break;
                        } else {
                            break;
                        }
                }
            }
            zzjv<?, ?> zzjvVar = this.zzn;
            zzjvVar.zzi(zzjvVar.zzd(t), zzgzVar);
        } else {
            this.zzo.zzb(t);
            throw null;
        }
    }
}
