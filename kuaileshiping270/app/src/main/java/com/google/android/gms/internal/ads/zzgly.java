package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* loaded from: classes6.dex */
public final class zzgly<T> implements zzgmo<T> {
    public static final int[] zza = new int[0];
    public static final Unsafe zzb = zzgnp.zzi();
    public final int[] zzc;
    public final Object[] zzd;
    public final int zze;
    public final int zzf;
    public final zzglv zzg;
    public final boolean zzh;
    public final boolean zzi;
    public final boolean zzj;
    public final int[] zzk;
    public final int zzl;
    public final int zzm;
    public final zzglj zzn;
    public final zzgnf<?, ?> zzo;
    public final zzgjy<?> zzp;
    public final zzgma zzq;
    public final zzglq zzr;

    /* JADX WARN: Multi-variable type inference failed */
    public zzgly(int[] iArr, int[] iArr2, Object[] objArr, int i, int i2, zzglv zzglvVar, boolean z, boolean z2, int[] iArr3, int i3, int i4, zzgma zzgmaVar, zzglj zzgljVar, zzgnf<?, ?> zzgnfVar, zzgjy<?> zzgjyVar, zzglq zzglqVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zze = objArr;
        this.zzf = i;
        this.zzi = i2 instanceof zzgkl;
        this.zzj = zzglvVar;
        boolean z3 = false;
        if (zzgnfVar != 0 && zzgnfVar.zzh(i2)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzk = z2;
        this.zzl = iArr3;
        this.zzm = i3;
        this.zzq = i4;
        this.zzn = zzgmaVar;
        this.zzo = zzgljVar;
        this.zzp = zzgnfVar;
        this.zzg = i2;
        this.zzr = zzgjyVar;
    }

    private final int zzA(int i, int i2) {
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

    public static int zzB(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzC(int i) {
        return this.zzc[i + 1];
    }

    public static <T> long zzD(T t, long j) {
        return ((Long) zzgnp.zzh(t, j)).longValue();
    }

    private final zzgkp zzE(int i) {
        int i2 = i / 3;
        return (zzgkp) this.zzd[i2 + i2 + 1];
    }

    private final zzgmo zzF(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzgmo zzgmoVar = (zzgmo) this.zzd[i3];
        if (zzgmoVar != null) {
            return zzgmoVar;
        }
        zzgmo<T> zzb2 = zzgmd.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final <UT, UB> UB zzG(Object obj, int i, UB ub, zzgnf<UT, UB> zzgnfVar) {
        int i2 = this.zzc[i];
        Object zzh = zzgnp.zzh(obj, zzC(i) & 1048575);
        if (zzh == null || zzE(i) == null) {
            return ub;
        }
        zzglp zzglpVar = (zzglp) zzh;
        zzglo zzgloVar = (zzglo) zzH(i);
        throw null;
    }

    private final Object zzH(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    public static Field zzI(Class<?> cls, String str) {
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

    private final void zzJ(T t, T t2, int i) {
        long zzC = zzC(i) & 1048575;
        if (zzQ(t2, i)) {
            Object zzh = zzgnp.zzh(t, zzC);
            Object zzh2 = zzgnp.zzh(t2, zzC);
            if (zzh != null && zzh2 != null) {
                zzgnp.zzv(t, zzC, zzgkv.zzg(zzh, zzh2));
                zzM(t, i);
            } else if (zzh2 != null) {
                zzgnp.zzv(t, zzC, zzh2);
                zzM(t, i);
            }
        }
    }

    private final void zzK(T t, T t2, int i) {
        int zzC = zzC(i);
        int i2 = this.zzc[i];
        long j = zzC & 1048575;
        if (zzT(t2, i2, i)) {
            Object zzh = zzT(t, i2, i) ? zzgnp.zzh(t, j) : null;
            Object zzh2 = zzgnp.zzh(t2, j);
            if (zzh != null && zzh2 != null) {
                zzgnp.zzv(t, j, zzgkv.zzg(zzh, zzh2));
                zzN(t, i2, i);
            } else if (zzh2 != null) {
                zzgnp.zzv(t, j, zzh2);
                zzN(t, i2, i);
            }
        }
    }

    private final void zzL(Object obj, int i, zzgmg zzgmgVar) throws IOException {
        if (zzP(i)) {
            zzgnp.zzv(obj, i & 1048575, zzgmgVar.zzu());
        } else if (this.zzi) {
            zzgnp.zzv(obj, i & 1048575, zzgmgVar.zzt());
        } else {
            zzgnp.zzv(obj, i & 1048575, zzgmgVar.zzp());
        }
    }

    private final void zzM(T t, int i) {
        int zzz = zzz(i);
        long j = 1048575 & zzz;
        if (j != 1048575) {
            zzgnp.zzt(t, j, (1 << (zzz >>> 20)) | zzgnp.zzd(t, j));
        }
    }

    private final void zzN(T t, int i, int i2) {
        zzgnp.zzt(t, zzz(i2) & 1048575, i);
    }

    private final boolean zzO(T t, T t2, int i) {
        return zzQ(t, i) == zzQ(t2, i);
    }

    public static boolean zzP(int i) {
        return (i & 536870912) != 0;
    }

    private final boolean zzQ(T t, int i) {
        int zzz = zzz(i);
        long j = zzz & 1048575;
        if (j != 1048575) {
            return (zzgnp.zzd(t, j) & (1 << (zzz >>> 20))) != 0;
        }
        int zzC = zzC(i);
        long j2 = zzC & 1048575;
        switch (zzB(zzC)) {
            case 0:
                return Double.doubleToRawLongBits(zzgnp.zzb(t, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzgnp.zzc(t, j2)) != 0;
            case 2:
                return zzgnp.zzf(t, j2) != 0;
            case 3:
                return zzgnp.zzf(t, j2) != 0;
            case 4:
                return zzgnp.zzd(t, j2) != 0;
            case 5:
                return zzgnp.zzf(t, j2) != 0;
            case 6:
                return zzgnp.zzd(t, j2) != 0;
            case 7:
                return zzgnp.zzz(t, j2);
            case 8:
                Object zzh = zzgnp.zzh(t, j2);
                if (zzh instanceof String) {
                    return !((String) zzh).isEmpty();
                }
                if (zzh instanceof zzgjf) {
                    return !zzgjf.zzb.equals(zzh);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzgnp.zzh(t, j2) != null;
            case 10:
                return !zzgjf.zzb.equals(zzgnp.zzh(t, j2));
            case 11:
                return zzgnp.zzd(t, j2) != 0;
            case 12:
                return zzgnp.zzd(t, j2) != 0;
            case 13:
                return zzgnp.zzd(t, j2) != 0;
            case 14:
                return zzgnp.zzf(t, j2) != 0;
            case 15:
                return zzgnp.zzd(t, j2) != 0;
            case 16:
                return zzgnp.zzf(t, j2) != 0;
            case 17:
                return zzgnp.zzh(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzR(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzQ(t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean zzS(Object obj, int i, zzgmo zzgmoVar) {
        return zzgmoVar.zzk(zzgnp.zzh(obj, i & 1048575));
    }

    private final boolean zzT(T t, int i, int i2) {
        return zzgnp.zzd(t, (long) (zzz(i2) & 1048575)) == i;
    }

    public static <T> boolean zzU(T t, long j) {
        return ((Boolean) zzgnp.zzh(t, j)).booleanValue();
    }

    private final void zzV(T t, zzgjt zzgjtVar) throws IOException {
        int i;
        if (!this.zzh) {
            int length = this.zzc.length;
            Unsafe unsafe = zzb;
            int i2 = 1048575;
            int i3 = 0;
            int i4 = 0;
            int i5 = 1048575;
            while (i3 < length) {
                int zzC = zzC(i3);
                int i6 = this.zzc[i3];
                int zzB = zzB(zzC);
                if (zzB <= 17) {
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
                long j = zzC & i2;
                switch (zzB) {
                    case 0:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzf(i6, zzgnp.zzb(t, j));
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 1:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzo(i6, zzgnp.zzc(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 2:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzt(i6, unsafe.getLong(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 3:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzJ(i6, unsafe.getLong(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 4:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzr(i6, unsafe.getInt(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 5:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzm(i6, unsafe.getLong(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 6:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzk(i6, unsafe.getInt(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 7:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzb(i6, zzgnp.zzz(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 8:
                        if ((i4 & i) != 0) {
                            zzX(i6, unsafe.getObject(t, j), zzgjtVar);
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 9:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzv(i6, unsafe.getObject(t, j), zzF(i3));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 10:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzd(i6, (zzgjf) unsafe.getObject(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 11:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzH(i6, unsafe.getInt(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 12:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzi(i6, unsafe.getInt(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 13:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzw(i6, unsafe.getInt(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 14:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzy(i6, unsafe.getLong(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 15:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzA(i6, unsafe.getInt(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 16:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzC(i6, unsafe.getLong(t, j));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 17:
                        if ((i4 & i) != 0) {
                            zzgjtVar.zzq(i6, unsafe.getObject(t, j), zzF(i3));
                        } else {
                            continue;
                        }
                        i3 += 3;
                        i2 = 1048575;
                    case 18:
                        zzgmq.zzL(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 19:
                        zzgmq.zzP(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 20:
                        zzgmq.zzS(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 21:
                        zzgmq.zzaa(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 22:
                        zzgmq.zzR(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 23:
                        zzgmq.zzO(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 24:
                        zzgmq.zzN(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 25:
                        zzgmq.zzJ(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        continue;
                        i3 += 3;
                        i2 = 1048575;
                    case 26:
                        zzgmq.zzY(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar);
                        break;
                    case 27:
                        zzgmq.zzT(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, zzF(i3));
                        break;
                    case 28:
                        zzgmq.zzK(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar);
                        break;
                    case 29:
                        zzgmq.zzZ(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        break;
                    case 30:
                        zzgmq.zzM(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        break;
                    case 31:
                        zzgmq.zzU(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        break;
                    case 32:
                        zzgmq.zzV(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        break;
                    case 33:
                        zzgmq.zzW(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        break;
                    case 34:
                        zzgmq.zzX(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, false);
                        break;
                    case 35:
                        zzgmq.zzL(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 36:
                        zzgmq.zzP(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 37:
                        zzgmq.zzS(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 38:
                        zzgmq.zzaa(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 39:
                        zzgmq.zzR(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 40:
                        zzgmq.zzO(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 41:
                        zzgmq.zzN(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 42:
                        zzgmq.zzJ(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 43:
                        zzgmq.zzZ(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 44:
                        zzgmq.zzM(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 45:
                        zzgmq.zzU(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 46:
                        zzgmq.zzV(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 47:
                        zzgmq.zzW(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 48:
                        zzgmq.zzX(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, true);
                        break;
                    case 49:
                        zzgmq.zzQ(this.zzc[i3], (List) unsafe.getObject(t, j), zzgjtVar, zzF(i3));
                        break;
                    case 50:
                        zzW(zzgjtVar, i6, unsafe.getObject(t, j), i3);
                        break;
                    case 51:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzf(i6, zzo(t, j));
                            break;
                        }
                        break;
                    case 52:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzo(i6, zzp(t, j));
                            break;
                        }
                        break;
                    case 53:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzt(i6, zzD(t, j));
                            break;
                        }
                        break;
                    case 54:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzJ(i6, zzD(t, j));
                            break;
                        }
                        break;
                    case 55:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzr(i6, zzs(t, j));
                            break;
                        }
                        break;
                    case 56:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzm(i6, zzD(t, j));
                            break;
                        }
                        break;
                    case 57:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzk(i6, zzs(t, j));
                            break;
                        }
                        break;
                    case 58:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzb(i6, zzU(t, j));
                            break;
                        }
                        break;
                    case 59:
                        if (zzT(t, i6, i3)) {
                            zzX(i6, unsafe.getObject(t, j), zzgjtVar);
                            break;
                        }
                        break;
                    case 60:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzv(i6, unsafe.getObject(t, j), zzF(i3));
                            break;
                        }
                        break;
                    case 61:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzd(i6, (zzgjf) unsafe.getObject(t, j));
                            break;
                        }
                        break;
                    case 62:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzH(i6, zzs(t, j));
                            break;
                        }
                        break;
                    case 63:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzi(i6, zzs(t, j));
                            break;
                        }
                        break;
                    case 64:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzw(i6, zzs(t, j));
                            break;
                        }
                        break;
                    case 65:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzy(i6, zzD(t, j));
                            break;
                        }
                        break;
                    case 66:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzA(i6, zzs(t, j));
                            break;
                        }
                        break;
                    case 67:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzC(i6, zzD(t, j));
                            break;
                        }
                        break;
                    case 68:
                        if (zzT(t, i6, i3)) {
                            zzgjtVar.zzq(i6, unsafe.getObject(t, j), zzF(i3));
                            break;
                        }
                        break;
                }
                i3 += 3;
                i2 = 1048575;
            }
            zzgnf<?, ?> zzgnfVar = this.zzo;
            zzgnfVar.zzr(zzgnfVar.zzd(t), zzgjtVar);
            return;
        }
        this.zzp.zza(t);
        throw null;
    }

    private final <K, V> void zzW(zzgjt zzgjtVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzglo zzgloVar = (zzglo) zzH(i2);
            throw null;
        }
    }

    public static final void zzX(int i, Object obj, zzgjt zzgjtVar) throws IOException {
        if (obj instanceof String) {
            zzgjtVar.zzF(i, (String) obj);
        } else {
            zzgjtVar.zzd(i, (zzgjf) obj);
        }
    }

    public static zzgng zzd(Object obj) {
        zzgkl zzgklVar = (zzgkl) obj;
        zzgng zzgngVar = zzgklVar.zzc;
        if (zzgngVar != zzgng.zzc()) {
            return zzgngVar;
        }
        zzgng zze = zzgng.zze();
        zzgklVar.zzc = zze;
        return zze;
    }

    public static <T> zzgly<T> zzl(Class<T> cls, zzgls zzglsVar, zzgma zzgmaVar, zzglj zzgljVar, zzgnf<?, ?> zzgnfVar, zzgjy<?> zzgjyVar, zzglq zzglqVar) {
        if (zzglsVar instanceof zzgmf) {
            return zzm((zzgmf) zzglsVar, zzgmaVar, zzgljVar, zzgnfVar, zzgjyVar, zzglqVar);
        }
        zzgnc zzgncVar = (zzgnc) zzglsVar;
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
    public static <T> com.google.android.gms.internal.ads.zzgly<T> zzm(com.google.android.gms.internal.ads.zzgmf r34, com.google.android.gms.internal.ads.zzgma r35, com.google.android.gms.internal.ads.zzglj r36, com.google.android.gms.internal.ads.zzgnf<?, ?> r37, com.google.android.gms.internal.ads.zzgjy<?> r38, com.google.android.gms.internal.ads.zzglq r39) {
        /*
            Method dump skipped, instructions count: 1016
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgly.zzm(com.google.android.gms.internal.ads.zzgmf, com.google.android.gms.internal.ads.zzgma, com.google.android.gms.internal.ads.zzglj, com.google.android.gms.internal.ads.zzgnf, com.google.android.gms.internal.ads.zzgjy, com.google.android.gms.internal.ads.zzglq):com.google.android.gms.internal.ads.zzgly");
    }

    public static <T> double zzo(T t, long j) {
        return ((Double) zzgnp.zzh(t, j)).doubleValue();
    }

    public static <T> float zzp(T t, long j) {
        return ((Float) zzgnp.zzh(t, j)).floatValue();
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
        int zzA;
        int zzd;
        int zzA2;
        int i11;
        int i12;
        Unsafe unsafe = zzb;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        for (int i16 = 0; i16 < this.zzc.length; i16 += 3) {
            int zzC = zzC(i16);
            int i17 = this.zzc[i16];
            int zzB = zzB(zzC);
            if (zzB <= 17) {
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
            long j = zzC & 1048575;
            switch (zzB) {
                case 0:
                    if ((i14 & i) != 0) {
                        i2 = zzgjs.zzA(i17 << 3);
                        i3 = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 1:
                    if ((i14 & i) != 0) {
                        i4 = zzgjs.zzA(i17 << 3);
                        i3 = i4 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    if ((i14 & i) != 0) {
                        long j2 = unsafe.getLong(t, j);
                        i6 = zzgjs.zzA(i17 << 3);
                        i5 = zzgjs.zzB(j2);
                        i3 = i6 + i5;
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    if ((i14 & i) != 0) {
                        long j3 = unsafe.getLong(t, j);
                        i6 = zzgjs.zzA(i17 << 3);
                        i5 = zzgjs.zzB(j3);
                        i3 = i6 + i5;
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    if ((i14 & i) != 0) {
                        int i20 = unsafe.getInt(t, j);
                        i8 = zzgjs.zzA(i17 << 3);
                        i9 = zzgjs.zzv(i20);
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 5:
                    if ((i14 & i) != 0) {
                        i2 = zzgjs.zzA(i17 << 3);
                        i3 = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    if ((i14 & i) != 0) {
                        i4 = zzgjs.zzA(i17 << 3);
                        i3 = i4 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    if ((i14 & i) != 0) {
                        i10 = zzgjs.zzA(i17 << 3);
                        i3 = i10 + 1;
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    if ((i14 & i) != 0) {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof zzgjf) {
                            zzA = zzgjs.zzA(i17 << 3);
                            zzd = ((zzgjf) object).zzd();
                            zzA2 = zzgjs.zzA(zzd);
                            i7 = zzA + zzA2 + zzd;
                            i13 += i7;
                        } else {
                            i8 = zzgjs.zzA(i17 << 3);
                            i9 = zzgjs.zzy((String) object);
                            i7 = i8 + i9;
                            i13 += i7;
                        }
                    } else {
                        continue;
                    }
                case 9:
                    if ((i14 & i) != 0) {
                        i3 = zzgmq.zzo(i17, unsafe.getObject(t, j), zzF(i16));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if ((i14 & i) != 0) {
                        zzA = zzgjs.zzA(i17 << 3);
                        zzd = ((zzgjf) unsafe.getObject(t, j)).zzd();
                        zzA2 = zzgjs.zzA(zzd);
                        i7 = zzA + zzA2 + zzd;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 11:
                    if ((i14 & i) != 0) {
                        int i21 = unsafe.getInt(t, j);
                        i8 = zzgjs.zzA(i17 << 3);
                        i9 = zzgjs.zzA(i21);
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 12:
                    if ((i14 & i) != 0) {
                        int i22 = unsafe.getInt(t, j);
                        i8 = zzgjs.zzA(i17 << 3);
                        i9 = zzgjs.zzv(i22);
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 13:
                    if ((i14 & i) != 0) {
                        i4 = zzgjs.zzA(i17 << 3);
                        i3 = i4 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    if ((i14 & i) != 0) {
                        i2 = zzgjs.zzA(i17 << 3);
                        i3 = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    if ((i14 & i) != 0) {
                        int i23 = unsafe.getInt(t, j);
                        i8 = zzgjs.zzA(i17 << 3);
                        i9 = zzgjs.zzA((i23 >> 31) ^ (i23 + i23));
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 16:
                    if ((i14 & i) != 0) {
                        long j4 = unsafe.getLong(t, j);
                        i8 = zzgjs.zzA(i17 << 3);
                        i9 = zzgjs.zzB((j4 >> 63) ^ (j4 + j4));
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 17:
                    if ((i14 & i) != 0) {
                        i3 = zzgjs.zzu(i17, (zzglv) unsafe.getObject(t, j), zzF(i16));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    i3 = zzgmq.zzh(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 19:
                    i3 = zzgmq.zzf(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 20:
                    i3 = zzgmq.zzm(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 21:
                    i3 = zzgmq.zzx(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 22:
                    i3 = zzgmq.zzk(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 23:
                    i3 = zzgmq.zzh(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 24:
                    i3 = zzgmq.zzf(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 25:
                    i3 = zzgmq.zza(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 26:
                    i3 = zzgmq.zzu(i17, (List) unsafe.getObject(t, j));
                    break;
                case 27:
                    i3 = zzgmq.zzp(i17, (List) unsafe.getObject(t, j), zzF(i16));
                    break;
                case 28:
                    i3 = zzgmq.zzc(i17, (List) unsafe.getObject(t, j));
                    break;
                case 29:
                    i3 = zzgmq.zzv(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 30:
                    i3 = zzgmq.zzd(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 31:
                    i3 = zzgmq.zzf(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 32:
                    i3 = zzgmq.zzh(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 33:
                    i3 = zzgmq.zzq(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 34:
                    i3 = zzgmq.zzs(i17, (List) unsafe.getObject(t, j), false);
                    break;
                case 35:
                    i9 = zzgmq.zzi((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 36:
                    i9 = zzgmq.zzg((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 37:
                    i9 = zzgmq.zzn((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 38:
                    i9 = zzgmq.zzy((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 39:
                    i9 = zzgmq.zzl((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 40:
                    i9 = zzgmq.zzi((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 41:
                    i9 = zzgmq.zzg((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 42:
                    i9 = zzgmq.zzb((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 43:
                    i9 = zzgmq.zzw((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 44:
                    i9 = zzgmq.zze((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 45:
                    i9 = zzgmq.zzg((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 46:
                    i9 = zzgmq.zzi((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 47:
                    i9 = zzgmq.zzr((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 48:
                    i9 = zzgmq.zzt((List) unsafe.getObject(t, j));
                    if (i9 > 0) {
                        i12 = zzgjs.zzz(i17);
                        i11 = zzgjs.zzA(i9);
                        i8 = i12 + i11;
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 49:
                    i3 = zzgmq.zzj(i17, (List) unsafe.getObject(t, j), zzF(i16));
                    break;
                case 50:
                    zzglq.zza(i17, unsafe.getObject(t, j), zzH(i16));
                    continue;
                case 51:
                    if (zzT(t, i17, i16)) {
                        i2 = zzgjs.zzA(i17 << 3);
                        i3 = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 52:
                    if (zzT(t, i17, i16)) {
                        i4 = zzgjs.zzA(i17 << 3);
                        i3 = i4 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 53:
                    if (zzT(t, i17, i16)) {
                        long zzD = zzD(t, j);
                        i6 = zzgjs.zzA(i17 << 3);
                        i5 = zzgjs.zzB(zzD);
                        i3 = i6 + i5;
                        break;
                    } else {
                        continue;
                    }
                case 54:
                    if (zzT(t, i17, i16)) {
                        long zzD2 = zzD(t, j);
                        i6 = zzgjs.zzA(i17 << 3);
                        i5 = zzgjs.zzB(zzD2);
                        i3 = i6 + i5;
                        break;
                    } else {
                        continue;
                    }
                case 55:
                    if (zzT(t, i17, i16)) {
                        int zzs = zzs(t, j);
                        i8 = zzgjs.zzA(i17 << 3);
                        i9 = zzgjs.zzv(zzs);
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 56:
                    if (zzT(t, i17, i16)) {
                        i2 = zzgjs.zzA(i17 << 3);
                        i3 = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 57:
                    if (zzT(t, i17, i16)) {
                        i4 = zzgjs.zzA(i17 << 3);
                        i3 = i4 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 58:
                    if (zzT(t, i17, i16)) {
                        i10 = zzgjs.zzA(i17 << 3);
                        i3 = i10 + 1;
                        break;
                    } else {
                        continue;
                    }
                case 59:
                    if (zzT(t, i17, i16)) {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zzgjf) {
                            zzA = zzgjs.zzA(i17 << 3);
                            zzd = ((zzgjf) object2).zzd();
                            zzA2 = zzgjs.zzA(zzd);
                            i7 = zzA + zzA2 + zzd;
                            i13 += i7;
                        } else {
                            i8 = zzgjs.zzA(i17 << 3);
                            i9 = zzgjs.zzy((String) object2);
                            i7 = i8 + i9;
                            i13 += i7;
                        }
                    } else {
                        continue;
                    }
                case 60:
                    if (zzT(t, i17, i16)) {
                        i3 = zzgmq.zzo(i17, unsafe.getObject(t, j), zzF(i16));
                        break;
                    } else {
                        continue;
                    }
                case 61:
                    if (zzT(t, i17, i16)) {
                        zzA = zzgjs.zzA(i17 << 3);
                        zzd = ((zzgjf) unsafe.getObject(t, j)).zzd();
                        zzA2 = zzgjs.zzA(zzd);
                        i7 = zzA + zzA2 + zzd;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 62:
                    if (zzT(t, i17, i16)) {
                        int zzs2 = zzs(t, j);
                        i8 = zzgjs.zzA(i17 << 3);
                        i9 = zzgjs.zzA(zzs2);
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 63:
                    if (zzT(t, i17, i16)) {
                        int zzs3 = zzs(t, j);
                        i8 = zzgjs.zzA(i17 << 3);
                        i9 = zzgjs.zzv(zzs3);
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 64:
                    if (zzT(t, i17, i16)) {
                        i4 = zzgjs.zzA(i17 << 3);
                        i3 = i4 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 65:
                    if (zzT(t, i17, i16)) {
                        i2 = zzgjs.zzA(i17 << 3);
                        i3 = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 66:
                    if (zzT(t, i17, i16)) {
                        int zzs4 = zzs(t, j);
                        i8 = zzgjs.zzA(i17 << 3);
                        i9 = zzgjs.zzA((zzs4 >> 31) ^ (zzs4 + zzs4));
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 67:
                    if (zzT(t, i17, i16)) {
                        long zzD3 = zzD(t, j);
                        i8 = zzgjs.zzA(i17 << 3);
                        i9 = zzgjs.zzB((zzD3 >> 63) ^ (zzD3 + zzD3));
                        i7 = i8 + i9;
                        i13 += i7;
                    } else {
                        continue;
                    }
                case 68:
                    if (zzT(t, i17, i16)) {
                        i3 = zzgjs.zzu(i17, (zzglv) unsafe.getObject(t, j), zzF(i16));
                        break;
                    } else {
                        continue;
                    }
                default:
            }
            i13 += i3;
        }
        zzgnf<?, ?> zzgnfVar = this.zzo;
        int zza2 = i13 + zzgnfVar.zza(zzgnfVar.zzd(t));
        if (!this.zzh) {
            return zza2;
        }
        this.zzp.zza(t);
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
        int zzA;
        int zzd;
        int zzA2;
        int i10;
        int i11;
        Unsafe unsafe = zzb;
        int i12 = 0;
        for (int i13 = 0; i13 < this.zzc.length; i13 += 3) {
            int zzC = zzC(i13);
            int zzB = zzB(zzC);
            int i14 = this.zzc[i13];
            long j = zzC & 1048575;
            if (zzB >= zzgkd.DOUBLE_LIST_PACKED.zza() && zzB <= zzgkd.SINT64_LIST_PACKED.zza()) {
                int i15 = this.zzc[i13 + 2];
            }
            switch (zzB) {
                case 0:
                    if (zzQ(t, i13)) {
                        i = zzgjs.zzA(i14 << 3);
                        i2 = i + 8;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzQ(t, i13)) {
                        i3 = zzgjs.zzA(i14 << 3);
                        i2 = i3 + 4;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzQ(t, i13)) {
                        long zzf = zzgnp.zzf(t, j);
                        i4 = zzgjs.zzA(i14 << 3);
                        i5 = zzgjs.zzB(zzf);
                        i12 += i4 + i5;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzQ(t, i13)) {
                        long zzf2 = zzgnp.zzf(t, j);
                        i4 = zzgjs.zzA(i14 << 3);
                        i5 = zzgjs.zzB(zzf2);
                        i12 += i4 + i5;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzQ(t, i13)) {
                        int zzd2 = zzgnp.zzd(t, j);
                        i7 = zzgjs.zzA(i14 << 3);
                        i8 = zzgjs.zzv(zzd2);
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzQ(t, i13)) {
                        i = zzgjs.zzA(i14 << 3);
                        i2 = i + 8;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzQ(t, i13)) {
                        i3 = zzgjs.zzA(i14 << 3);
                        i2 = i3 + 4;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzQ(t, i13)) {
                        i9 = zzgjs.zzA(i14 << 3);
                        i2 = i9 + 1;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzQ(t, i13)) {
                        break;
                    } else {
                        Object zzh = zzgnp.zzh(t, j);
                        if (zzh instanceof zzgjf) {
                            zzA = zzgjs.zzA(i14 << 3);
                            zzd = ((zzgjf) zzh).zzd();
                            zzA2 = zzgjs.zzA(zzd);
                            i6 = zzA + zzA2 + zzd;
                            i12 += i6;
                            break;
                        } else {
                            i7 = zzgjs.zzA(i14 << 3);
                            i8 = zzgjs.zzy((String) zzh);
                            i6 = i7 + i8;
                            i12 += i6;
                        }
                    }
                case 9:
                    if (zzQ(t, i13)) {
                        i2 = zzgmq.zzo(i14, zzgnp.zzh(t, j), zzF(i13));
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzQ(t, i13)) {
                        zzA = zzgjs.zzA(i14 << 3);
                        zzd = ((zzgjf) zzgnp.zzh(t, j)).zzd();
                        zzA2 = zzgjs.zzA(zzd);
                        i6 = zzA + zzA2 + zzd;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzQ(t, i13)) {
                        int zzd3 = zzgnp.zzd(t, j);
                        i7 = zzgjs.zzA(i14 << 3);
                        i8 = zzgjs.zzA(zzd3);
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzQ(t, i13)) {
                        int zzd4 = zzgnp.zzd(t, j);
                        i7 = zzgjs.zzA(i14 << 3);
                        i8 = zzgjs.zzv(zzd4);
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzQ(t, i13)) {
                        i3 = zzgjs.zzA(i14 << 3);
                        i2 = i3 + 4;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzQ(t, i13)) {
                        i = zzgjs.zzA(i14 << 3);
                        i2 = i + 8;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzQ(t, i13)) {
                        int zzd5 = zzgnp.zzd(t, j);
                        i7 = zzgjs.zzA(i14 << 3);
                        i8 = zzgjs.zzA((zzd5 >> 31) ^ (zzd5 + zzd5));
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzQ(t, i13)) {
                        long zzf3 = zzgnp.zzf(t, j);
                        i7 = zzgjs.zzA(i14 << 3);
                        i8 = zzgjs.zzB((zzf3 >> 63) ^ (zzf3 + zzf3));
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzQ(t, i13)) {
                        i2 = zzgjs.zzu(i14, (zzglv) zzgnp.zzh(t, j), zzF(i13));
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i2 = zzgmq.zzh(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 19:
                    i2 = zzgmq.zzf(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 20:
                    i2 = zzgmq.zzm(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 21:
                    i2 = zzgmq.zzx(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 22:
                    i2 = zzgmq.zzk(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 23:
                    i2 = zzgmq.zzh(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 24:
                    i2 = zzgmq.zzf(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 25:
                    i2 = zzgmq.zza(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 26:
                    i2 = zzgmq.zzu(i14, (List) zzgnp.zzh(t, j));
                    i12 += i2;
                    break;
                case 27:
                    i2 = zzgmq.zzp(i14, (List) zzgnp.zzh(t, j), zzF(i13));
                    i12 += i2;
                    break;
                case 28:
                    i2 = zzgmq.zzc(i14, (List) zzgnp.zzh(t, j));
                    i12 += i2;
                    break;
                case 29:
                    i2 = zzgmq.zzv(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 30:
                    i2 = zzgmq.zzd(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 31:
                    i2 = zzgmq.zzf(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 32:
                    i2 = zzgmq.zzh(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 33:
                    i2 = zzgmq.zzq(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 34:
                    i2 = zzgmq.zzs(i14, (List) zzgnp.zzh(t, j), false);
                    i12 += i2;
                    break;
                case 35:
                    i8 = zzgmq.zzi((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    i8 = zzgmq.zzg((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    i8 = zzgmq.zzn((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    i8 = zzgmq.zzy((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    i8 = zzgmq.zzl((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    i8 = zzgmq.zzi((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    i8 = zzgmq.zzg((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    i8 = zzgmq.zzb((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    i8 = zzgmq.zzw((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    i8 = zzgmq.zze((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    i8 = zzgmq.zzg((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    i8 = zzgmq.zzi((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    i8 = zzgmq.zzr((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    i8 = zzgmq.zzt((List) unsafe.getObject(t, j));
                    if (i8 > 0) {
                        i11 = zzgjs.zzz(i14);
                        i10 = zzgjs.zzA(i8);
                        i7 = i11 + i10;
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    i2 = zzgmq.zzj(i14, (List) zzgnp.zzh(t, j), zzF(i13));
                    i12 += i2;
                    break;
                case 50:
                    zzglq.zza(i14, zzgnp.zzh(t, j), zzH(i13));
                    break;
                case 51:
                    if (zzT(t, i14, i13)) {
                        i = zzgjs.zzA(i14 << 3);
                        i2 = i + 8;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzT(t, i14, i13)) {
                        i3 = zzgjs.zzA(i14 << 3);
                        i2 = i3 + 4;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzT(t, i14, i13)) {
                        long zzD = zzD(t, j);
                        i4 = zzgjs.zzA(i14 << 3);
                        i5 = zzgjs.zzB(zzD);
                        i12 += i4 + i5;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzT(t, i14, i13)) {
                        long zzD2 = zzD(t, j);
                        i4 = zzgjs.zzA(i14 << 3);
                        i5 = zzgjs.zzB(zzD2);
                        i12 += i4 + i5;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzT(t, i14, i13)) {
                        int zzs = zzs(t, j);
                        i7 = zzgjs.zzA(i14 << 3);
                        i8 = zzgjs.zzv(zzs);
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzT(t, i14, i13)) {
                        i = zzgjs.zzA(i14 << 3);
                        i2 = i + 8;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzT(t, i14, i13)) {
                        i3 = zzgjs.zzA(i14 << 3);
                        i2 = i3 + 4;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzT(t, i14, i13)) {
                        i9 = zzgjs.zzA(i14 << 3);
                        i2 = i9 + 1;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzT(t, i14, i13)) {
                        break;
                    } else {
                        Object zzh2 = zzgnp.zzh(t, j);
                        if (zzh2 instanceof zzgjf) {
                            zzA = zzgjs.zzA(i14 << 3);
                            zzd = ((zzgjf) zzh2).zzd();
                            zzA2 = zzgjs.zzA(zzd);
                            i6 = zzA + zzA2 + zzd;
                            i12 += i6;
                            break;
                        } else {
                            i7 = zzgjs.zzA(i14 << 3);
                            i8 = zzgjs.zzy((String) zzh2);
                            i6 = i7 + i8;
                            i12 += i6;
                        }
                    }
                case 60:
                    if (zzT(t, i14, i13)) {
                        i2 = zzgmq.zzo(i14, zzgnp.zzh(t, j), zzF(i13));
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzT(t, i14, i13)) {
                        zzA = zzgjs.zzA(i14 << 3);
                        zzd = ((zzgjf) zzgnp.zzh(t, j)).zzd();
                        zzA2 = zzgjs.zzA(zzd);
                        i6 = zzA + zzA2 + zzd;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzT(t, i14, i13)) {
                        int zzs2 = zzs(t, j);
                        i7 = zzgjs.zzA(i14 << 3);
                        i8 = zzgjs.zzA(zzs2);
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzT(t, i14, i13)) {
                        int zzs3 = zzs(t, j);
                        i7 = zzgjs.zzA(i14 << 3);
                        i8 = zzgjs.zzv(zzs3);
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzT(t, i14, i13)) {
                        i3 = zzgjs.zzA(i14 << 3);
                        i2 = i3 + 4;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzT(t, i14, i13)) {
                        i = zzgjs.zzA(i14 << 3);
                        i2 = i + 8;
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzT(t, i14, i13)) {
                        int zzs4 = zzs(t, j);
                        i7 = zzgjs.zzA(i14 << 3);
                        i8 = zzgjs.zzA((zzs4 >> 31) ^ (zzs4 + zzs4));
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzT(t, i14, i13)) {
                        long zzD3 = zzD(t, j);
                        i7 = zzgjs.zzA(i14 << 3);
                        i8 = zzgjs.zzB((zzD3 >> 63) ^ (zzD3 + zzD3));
                        i6 = i7 + i8;
                        i12 += i6;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzT(t, i14, i13)) {
                        i2 = zzgjs.zzu(i14, (zzglv) zzgnp.zzh(t, j), zzF(i13));
                        i12 += i2;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzgnf<?, ?> zzgnfVar = this.zzo;
        return i12 + zzgnfVar.zza(zzgnfVar.zzd(t));
    }

    public static <T> int zzs(T t, long j) {
        return ((Integer) zzgnp.zzh(t, j)).intValue();
    }

    private final <K, V> int zzt(T t, byte[] bArr, int i, int i2, int i3, long j, zzgiq zzgiqVar) throws IOException {
        Unsafe unsafe = zzb;
        Object zzH = zzH(i3);
        Object object = unsafe.getObject(t, j);
        if (zzglq.zzb(object)) {
            zzglp<K, V> zzb2 = zzglp.zza().zzb();
            zzglq.zzc(zzb2, object);
            unsafe.putObject(t, j, zzb2);
        }
        zzglo zzgloVar = (zzglo) zzH;
        throw null;
    }

    private final int zzu(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzgiq zzgiqVar) throws IOException {
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(zzgir.zzn(bArr, i))));
                    unsafe.putInt(t, j2, i4);
                    return i + 8;
                }
                break;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(zzgir.zzb(bArr, i))));
                    unsafe.putInt(t, j2, i4);
                    return i + 4;
                }
                break;
            case 53:
            case 54:
                if (i5 == 0) {
                    int zzm = zzgir.zzm(bArr, i, zzgiqVar);
                    unsafe.putObject(t, j, Long.valueOf(zzgiqVar.zzb));
                    unsafe.putInt(t, j2, i4);
                    return zzm;
                }
                break;
            case 55:
            case 62:
                if (i5 == 0) {
                    int zzj = zzgir.zzj(bArr, i, zzgiqVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzgiqVar.zza));
                    unsafe.putInt(t, j2, i4);
                    return zzj;
                }
                break;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Long.valueOf(zzgir.zzn(bArr, i)));
                    unsafe.putInt(t, j2, i4);
                    return i + 8;
                }
                break;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Integer.valueOf(zzgir.zzb(bArr, i)));
                    unsafe.putInt(t, j2, i4);
                    return i + 4;
                }
                break;
            case 58:
                if (i5 == 0) {
                    int zzm2 = zzgir.zzm(bArr, i, zzgiqVar);
                    unsafe.putObject(t, j, Boolean.valueOf(zzgiqVar.zzb != 0));
                    unsafe.putInt(t, j2, i4);
                    return zzm2;
                }
                break;
            case 59:
                if (i5 == 2) {
                    int zzj2 = zzgir.zzj(bArr, i, zzgiqVar);
                    int i9 = zzgiqVar.zza;
                    if (i9 == 0) {
                        unsafe.putObject(t, j, "");
                    } else if ((i6 & 536870912) == 0 || zzgnu.zzj(bArr, zzj2, zzj2 + i9)) {
                        unsafe.putObject(t, j, new String(bArr, zzj2, i9, zzgkv.zzb));
                        zzj2 += i9;
                    } else {
                        throw zzgkx.zzd();
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzj2;
                }
                break;
            case 60:
                if (i5 == 2) {
                    int zzd = zzgir.zzd(zzF(i8), bArr, i, i2, zzgiqVar);
                    Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzgiqVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzgkv.zzg(object, zzgiqVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzd;
                }
                break;
            case 61:
                if (i5 == 2) {
                    int zza2 = zzgir.zza(bArr, i, zzgiqVar);
                    unsafe.putObject(t, j, zzgiqVar.zzc);
                    unsafe.putInt(t, j2, i4);
                    return zza2;
                }
                break;
            case 63:
                if (i5 == 0) {
                    int zzj3 = zzgir.zzj(bArr, i, zzgiqVar);
                    int i10 = zzgiqVar.zza;
                    zzgkp zzE = zzE(i8);
                    if (zzE == null || zzE.zza(i10)) {
                        unsafe.putObject(t, j, Integer.valueOf(i10));
                        unsafe.putInt(t, j2, i4);
                    } else {
                        zzd(t).zzh(i3, Long.valueOf(i10));
                    }
                    return zzj3;
                }
                break;
            case 66:
                if (i5 == 0) {
                    int zzj4 = zzgir.zzj(bArr, i, zzgiqVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzgjn.zzF(zzgiqVar.zza)));
                    unsafe.putInt(t, j2, i4);
                    return zzj4;
                }
                break;
            case 67:
                if (i5 == 0) {
                    int zzm3 = zzgir.zzm(bArr, i, zzgiqVar);
                    unsafe.putObject(t, j, Long.valueOf(zzgjn.zzG(zzgiqVar.zzb)));
                    unsafe.putInt(t, j2, i4);
                    return zzm3;
                }
                break;
            case 68:
                if (i5 == 3) {
                    int zzc = zzgir.zzc(zzF(i8), bArr, i, i2, (i3 & (-8)) | 4, zzgiqVar);
                    Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(t, j, zzgiqVar.zzc);
                    } else {
                        unsafe.putObject(t, j, zzgkv.zzg(object2, zzgiqVar.zzc));
                    }
                    unsafe.putInt(t, j2, i4);
                    return zzc;
                }
                break;
        }
        return i;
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
    private final int zzv(T r31, byte[] r32, int r33, int r34, com.google.android.gms.internal.ads.zzgiq r35) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgly.zzv(java.lang.Object, byte[], int, int, com.google.android.gms.internal.ads.zzgiq):int");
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
    private final int zzw(T r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, com.google.android.gms.internal.ads.zzgiq r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1174
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgly.zzw(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.ads.zzgiq):int");
    }

    private final int zzx(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzA(i, 0);
    }

    private final int zzy(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzA(i, i2);
    }

    private final int zzz(int i) {
        return this.zzc[i + 2];
    }

    @Override // com.google.android.gms.internal.ads.zzgmo
    public final int zza(T t) {
        return this.zzj ? zzr(t) : zzq(t);
    }

    @Override // com.google.android.gms.internal.ads.zzgmo
    public final int zzb(T t) {
        int i;
        int i2;
        int length = this.zzc.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int zzC = zzC(i4);
            int i5 = this.zzc[i4];
            long j = 1048575 & zzC;
            int i6 = 37;
            switch (zzB(zzC)) {
                case 0:
                    i2 = i3 * 53;
                    i = zzgkv.zzc(Double.doubleToLongBits(zzgnp.zzb(t, j)));
                    i3 = i2 + i;
                    break;
                case 1:
                    i2 = i3 * 53;
                    i = Float.floatToIntBits(zzgnp.zzc(t, j));
                    i3 = i2 + i;
                    break;
                case 2:
                    i2 = i3 * 53;
                    i = zzgkv.zzc(zzgnp.zzf(t, j));
                    i3 = i2 + i;
                    break;
                case 3:
                    i2 = i3 * 53;
                    i = zzgkv.zzc(zzgnp.zzf(t, j));
                    i3 = i2 + i;
                    break;
                case 4:
                    i2 = i3 * 53;
                    i = zzgnp.zzd(t, j);
                    i3 = i2 + i;
                    break;
                case 5:
                    i2 = i3 * 53;
                    i = zzgkv.zzc(zzgnp.zzf(t, j));
                    i3 = i2 + i;
                    break;
                case 6:
                    i2 = i3 * 53;
                    i = zzgnp.zzd(t, j);
                    i3 = i2 + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    i = zzgkv.zza(zzgnp.zzz(t, j));
                    i3 = i2 + i;
                    break;
                case 8:
                    i2 = i3 * 53;
                    i = ((String) zzgnp.zzh(t, j)).hashCode();
                    i3 = i2 + i;
                    break;
                case 9:
                    Object zzh = zzgnp.zzh(t, j);
                    if (zzh != null) {
                        i6 = zzh.hashCode();
                    }
                    i3 = (i3 * 53) + i6;
                    break;
                case 10:
                    i2 = i3 * 53;
                    i = zzgnp.zzh(t, j).hashCode();
                    i3 = i2 + i;
                    break;
                case 11:
                    i2 = i3 * 53;
                    i = zzgnp.zzd(t, j);
                    i3 = i2 + i;
                    break;
                case 12:
                    i2 = i3 * 53;
                    i = zzgnp.zzd(t, j);
                    i3 = i2 + i;
                    break;
                case 13:
                    i2 = i3 * 53;
                    i = zzgnp.zzd(t, j);
                    i3 = i2 + i;
                    break;
                case 14:
                    i2 = i3 * 53;
                    i = zzgkv.zzc(zzgnp.zzf(t, j));
                    i3 = i2 + i;
                    break;
                case 15:
                    i2 = i3 * 53;
                    i = zzgnp.zzd(t, j);
                    i3 = i2 + i;
                    break;
                case 16:
                    i2 = i3 * 53;
                    i = zzgkv.zzc(zzgnp.zzf(t, j));
                    i3 = i2 + i;
                    break;
                case 17:
                    Object zzh2 = zzgnp.zzh(t, j);
                    if (zzh2 != null) {
                        i6 = zzh2.hashCode();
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
                    i = zzgnp.zzh(t, j).hashCode();
                    i3 = i2 + i;
                    break;
                case 50:
                    i2 = i3 * 53;
                    i = zzgnp.zzh(t, j).hashCode();
                    i3 = i2 + i;
                    break;
                case 51:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzgkv.zzc(Double.doubleToLongBits(zzo(t, j)));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = Float.floatToIntBits(zzp(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzgkv.zzc(zzD(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzgkv.zzc(zzD(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzs(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzgkv.zzc(zzD(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzs(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzgkv.zza(zzU(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = ((String) zzgnp.zzh(t, j)).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzgnp.zzh(t, j).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzgnp.zzh(t, j).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzs(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzs(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzs(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzgkv.zzc(zzD(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzs(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzgkv.zzc(zzD(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzgnp.zzh(t, j).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i3 * 53) + this.zzo.zzd(t).hashCode();
        if (!this.zzh) {
            return hashCode;
        }
        this.zzp.zza(t);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x042b, code lost:
        if (r6 == r3) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x042d, code lost:
        r26.putInt(r12, r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0433, code lost:
        r3 = r9.zzl;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0437, code lost:
        if (r3 >= r9.zzm) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0439, code lost:
        r9.zzG(r12, r9.zzk[r3], r2, r9.zzo);
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0445, code lost:
        if (r7 != 0) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0449, code lost:
        if (r0 != r32) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0450, code lost:
        throw com.google.android.gms.internal.ads.zzgkx.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0453, code lost:
        if (r0 > r32) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0455, code lost:
        if (r1 != r7) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0457, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x045c, code lost:
        throw com.google.android.gms.internal.ads.zzgkx.zzg();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzc(T r29, byte[] r30, int r31, int r32, int r33, com.google.android.gms.internal.ads.zzgiq r34) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1156
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgly.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.zzgiq):int");
    }

    @Override // com.google.android.gms.internal.ads.zzgmo
    public final T zze() {
        return (T) ((zzgkl) this.zzg).zzb(4, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzgmo
    public final void zzf(T t) {
        int i;
        int i2 = this.zzl;
        while (true) {
            i = this.zzm;
            if (i2 >= i) {
                break;
            }
            long zzC = zzC(this.zzk[i2]) & 1048575;
            Object zzh = zzgnp.zzh(t, zzC);
            if (zzh != null) {
                ((zzglp) zzh).zzc();
                zzgnp.zzv(t, zzC, zzh);
            }
            i2++;
        }
        int length = this.zzk.length;
        while (i < length) {
            this.zzn.zzb(t, this.zzk[i]);
            i++;
        }
        this.zzo.zzm(t);
        if (this.zzh) {
            this.zzp.zze(t);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgmo
    public final void zzg(T t, T t2) {
        if (t2 != null) {
            for (int i = 0; i < this.zzc.length; i += 3) {
                int zzC = zzC(i);
                long j = 1048575 & zzC;
                int i2 = this.zzc[i];
                switch (zzB(zzC)) {
                    case 0:
                        if (zzQ(t2, i)) {
                            zzgnp.zzr(t, j, zzgnp.zzb(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (zzQ(t2, i)) {
                            zzgnp.zzs(t, j, zzgnp.zzc(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (zzQ(t2, i)) {
                            zzgnp.zzu(t, j, zzgnp.zzf(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (zzQ(t2, i)) {
                            zzgnp.zzu(t, j, zzgnp.zzf(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (zzQ(t2, i)) {
                            zzgnp.zzt(t, j, zzgnp.zzd(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (zzQ(t2, i)) {
                            zzgnp.zzu(t, j, zzgnp.zzf(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (zzQ(t2, i)) {
                            zzgnp.zzt(t, j, zzgnp.zzd(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (zzQ(t2, i)) {
                            zzgnp.zzp(t, j, zzgnp.zzz(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (zzQ(t2, i)) {
                            zzgnp.zzv(t, j, zzgnp.zzh(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        zzJ(t, t2, i);
                        break;
                    case 10:
                        if (zzQ(t2, i)) {
                            zzgnp.zzv(t, j, zzgnp.zzh(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (zzQ(t2, i)) {
                            zzgnp.zzt(t, j, zzgnp.zzd(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (zzQ(t2, i)) {
                            zzgnp.zzt(t, j, zzgnp.zzd(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (zzQ(t2, i)) {
                            zzgnp.zzt(t, j, zzgnp.zzd(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (zzQ(t2, i)) {
                            zzgnp.zzu(t, j, zzgnp.zzf(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (zzQ(t2, i)) {
                            zzgnp.zzt(t, j, zzgnp.zzd(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (zzQ(t2, i)) {
                            zzgnp.zzu(t, j, zzgnp.zzf(t2, j));
                            zzM(t, i);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        zzJ(t, t2, i);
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
                        this.zzn.zzc(t, t2, j);
                        break;
                    case 50:
                        zzgmq.zzI(this.zzr, t, t2, j);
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
                        if (zzT(t2, i2, i)) {
                            zzgnp.zzv(t, j, zzgnp.zzh(t2, j));
                            zzN(t, i2, i);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        zzK(t, t2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (zzT(t2, i2, i)) {
                            zzgnp.zzv(t, j, zzgnp.zzh(t2, j));
                            zzN(t, i2, i);
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        zzK(t, t2, i);
                        break;
                }
            }
            zzgmq.zzF(this.zzo, t, t2);
            if (this.zzh) {
                zzgmq.zzE(this.zzp, t, t2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgmo
    public final void zzh(T t, zzgmg zzgmgVar, zzgjx zzgjxVar) throws IOException {
        Object obj;
        if (zzgjxVar != null) {
            zzgnf zzgnfVar = this.zzo;
            zzgjy<?> zzgjyVar = this.zzp;
            zzgkc<?> zzgkcVar = null;
            Object obj2 = null;
            while (true) {
                try {
                    int zzc = zzgmgVar.zzc();
                    int zzx = zzx(zzc);
                    if (zzx >= 0) {
                        int zzC = zzC(zzx);
                        try {
                            switch (zzB(zzC)) {
                                case 0:
                                    zzgnp.zzr(t, zzC & 1048575, zzgmgVar.zza());
                                    zzM(t, zzx);
                                    break;
                                case 1:
                                    zzgnp.zzs(t, zzC & 1048575, zzgmgVar.zzb());
                                    zzM(t, zzx);
                                    break;
                                case 2:
                                    zzgnp.zzu(t, zzC & 1048575, zzgmgVar.zzl());
                                    zzM(t, zzx);
                                    break;
                                case 3:
                                    zzgnp.zzu(t, zzC & 1048575, zzgmgVar.zzo());
                                    zzM(t, zzx);
                                    break;
                                case 4:
                                    zzgnp.zzt(t, zzC & 1048575, zzgmgVar.zzg());
                                    zzM(t, zzx);
                                    break;
                                case 5:
                                    zzgnp.zzu(t, zzC & 1048575, zzgmgVar.zzk());
                                    zzM(t, zzx);
                                    break;
                                case 6:
                                    zzgnp.zzt(t, zzC & 1048575, zzgmgVar.zzf());
                                    zzM(t, zzx);
                                    break;
                                case 7:
                                    zzgnp.zzp(t, zzC & 1048575, zzgmgVar.zzN());
                                    zzM(t, zzx);
                                    break;
                                case 8:
                                    zzL(t, zzC, zzgmgVar);
                                    zzM(t, zzx);
                                    break;
                                case 9:
                                    if (zzQ(t, zzx)) {
                                        long j = zzC & 1048575;
                                        zzgnp.zzv(t, j, zzgkv.zzg(zzgnp.zzh(t, j), zzgmgVar.zzs(zzF(zzx), zzgjxVar)));
                                        break;
                                    } else {
                                        zzgnp.zzv(t, zzC & 1048575, zzgmgVar.zzs(zzF(zzx), zzgjxVar));
                                        zzM(t, zzx);
                                        break;
                                    }
                                case 10:
                                    zzgnp.zzv(t, zzC & 1048575, zzgmgVar.zzp());
                                    zzM(t, zzx);
                                    break;
                                case 11:
                                    zzgnp.zzt(t, zzC & 1048575, zzgmgVar.zzj());
                                    zzM(t, zzx);
                                    break;
                                case 12:
                                    int zze = zzgmgVar.zze();
                                    zzgkp zzE = zzE(zzx);
                                    if (zzE != null && !zzE.zza(zze)) {
                                        obj2 = zzgmq.zzD(zzc, zze, obj2, zzgnfVar);
                                        break;
                                    }
                                    zzgnp.zzt(t, zzC & 1048575, zze);
                                    zzM(t, zzx);
                                    break;
                                case 13:
                                    zzgnp.zzt(t, zzC & 1048575, zzgmgVar.zzh());
                                    zzM(t, zzx);
                                    break;
                                case 14:
                                    zzgnp.zzu(t, zzC & 1048575, zzgmgVar.zzm());
                                    zzM(t, zzx);
                                    break;
                                case 15:
                                    zzgnp.zzt(t, zzC & 1048575, zzgmgVar.zzi());
                                    zzM(t, zzx);
                                    break;
                                case 16:
                                    zzgnp.zzu(t, zzC & 1048575, zzgmgVar.zzn());
                                    zzM(t, zzx);
                                    break;
                                case 17:
                                    if (zzQ(t, zzx)) {
                                        long j2 = zzC & 1048575;
                                        zzgnp.zzv(t, j2, zzgkv.zzg(zzgnp.zzh(t, j2), zzgmgVar.zzr(zzF(zzx), zzgjxVar)));
                                        break;
                                    } else {
                                        zzgnp.zzv(t, zzC & 1048575, zzgmgVar.zzr(zzF(zzx), zzgjxVar));
                                        zzM(t, zzx);
                                        break;
                                    }
                                case 18:
                                    zzgmgVar.zzx(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 19:
                                    zzgmgVar.zzB(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 20:
                                    zzgmgVar.zzE(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 21:
                                    zzgmgVar.zzM(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 22:
                                    zzgmgVar.zzD(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 23:
                                    zzgmgVar.zzA(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 24:
                                    zzgmgVar.zzz(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 25:
                                    zzgmgVar.zzv(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 26:
                                    if (zzP(zzC)) {
                                        ((zzgjo) zzgmgVar).zzK(this.zzn.zza(t, zzC & 1048575), true);
                                        break;
                                    } else {
                                        ((zzgjo) zzgmgVar).zzK(this.zzn.zza(t, zzC & 1048575), false);
                                        break;
                                    }
                                case 27:
                                    zzgmgVar.zzF(this.zzn.zza(t, zzC & 1048575), zzF(zzx), zzgjxVar);
                                    break;
                                case 28:
                                    zzgmgVar.zzw(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 29:
                                    zzgmgVar.zzL(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 30:
                                    List<Integer> zza2 = this.zzn.zza(t, zzC & 1048575);
                                    zzgmgVar.zzy(zza2);
                                    obj2 = zzgmq.zzC(zzc, zza2, zzE(zzx), obj2, zzgnfVar);
                                    break;
                                case 31:
                                    zzgmgVar.zzG(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 32:
                                    zzgmgVar.zzH(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 33:
                                    zzgmgVar.zzI(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 34:
                                    zzgmgVar.zzJ(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 35:
                                    zzgmgVar.zzx(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 36:
                                    zzgmgVar.zzB(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 37:
                                    zzgmgVar.zzE(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 38:
                                    zzgmgVar.zzM(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 39:
                                    zzgmgVar.zzD(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 40:
                                    zzgmgVar.zzA(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 41:
                                    zzgmgVar.zzz(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 42:
                                    zzgmgVar.zzv(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 43:
                                    zzgmgVar.zzL(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 44:
                                    List<Integer> zza3 = this.zzn.zza(t, zzC & 1048575);
                                    zzgmgVar.zzy(zza3);
                                    obj2 = zzgmq.zzC(zzc, zza3, zzE(zzx), obj2, zzgnfVar);
                                    break;
                                case 45:
                                    zzgmgVar.zzG(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 46:
                                    zzgmgVar.zzH(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 47:
                                    zzgmgVar.zzI(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 48:
                                    zzgmgVar.zzJ(this.zzn.zza(t, zzC & 1048575));
                                    break;
                                case 49:
                                    zzgmgVar.zzC(this.zzn.zza(t, zzC & 1048575), zzF(zzx), zzgjxVar);
                                    break;
                                case 50:
                                    Object zzH = zzH(zzx);
                                    long zzC2 = zzC(zzx) & 1048575;
                                    Object zzh = zzgnp.zzh(t, zzC2);
                                    if (zzh == null) {
                                        zzh = zzglp.zza().zzb();
                                        zzgnp.zzv(t, zzC2, zzh);
                                    } else if (zzglq.zzb(zzh)) {
                                        Object zzb2 = zzglp.zza().zzb();
                                        zzglq.zzc(zzb2, zzh);
                                        zzgnp.zzv(t, zzC2, zzb2);
                                        zzh = zzb2;
                                    }
                                    zzglp zzglpVar = (zzglp) zzh;
                                    zzglo zzgloVar = (zzglo) zzH;
                                    throw null;
                                    break;
                                case 51:
                                    zzgnp.zzv(t, zzC & 1048575, Double.valueOf(zzgmgVar.zza()));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 52:
                                    zzgnp.zzv(t, zzC & 1048575, Float.valueOf(zzgmgVar.zzb()));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 53:
                                    zzgnp.zzv(t, zzC & 1048575, Long.valueOf(zzgmgVar.zzl()));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 54:
                                    zzgnp.zzv(t, zzC & 1048575, Long.valueOf(zzgmgVar.zzo()));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 55:
                                    zzgnp.zzv(t, zzC & 1048575, Integer.valueOf(zzgmgVar.zzg()));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 56:
                                    zzgnp.zzv(t, zzC & 1048575, Long.valueOf(zzgmgVar.zzk()));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 57:
                                    zzgnp.zzv(t, zzC & 1048575, Integer.valueOf(zzgmgVar.zzf()));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 58:
                                    zzgnp.zzv(t, zzC & 1048575, Boolean.valueOf(zzgmgVar.zzN()));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 59:
                                    zzL(t, zzC, zzgmgVar);
                                    zzN(t, zzc, zzx);
                                    break;
                                case 60:
                                    if (zzT(t, zzc, zzx)) {
                                        long j3 = zzC & 1048575;
                                        zzgnp.zzv(t, j3, zzgkv.zzg(zzgnp.zzh(t, j3), zzgmgVar.zzs(zzF(zzx), zzgjxVar)));
                                    } else {
                                        zzgnp.zzv(t, zzC & 1048575, zzgmgVar.zzs(zzF(zzx), zzgjxVar));
                                        zzM(t, zzx);
                                    }
                                    zzN(t, zzc, zzx);
                                    break;
                                case 61:
                                    zzgnp.zzv(t, zzC & 1048575, zzgmgVar.zzp());
                                    zzN(t, zzc, zzx);
                                    break;
                                case 62:
                                    zzgnp.zzv(t, zzC & 1048575, Integer.valueOf(zzgmgVar.zzj()));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 63:
                                    int zze2 = zzgmgVar.zze();
                                    zzgkp zzE2 = zzE(zzx);
                                    if (zzE2 != null && !zzE2.zza(zze2)) {
                                        obj2 = zzgmq.zzD(zzc, zze2, obj2, zzgnfVar);
                                        break;
                                    }
                                    zzgnp.zzv(t, zzC & 1048575, Integer.valueOf(zze2));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 64:
                                    zzgnp.zzv(t, zzC & 1048575, Integer.valueOf(zzgmgVar.zzh()));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 65:
                                    zzgnp.zzv(t, zzC & 1048575, Long.valueOf(zzgmgVar.zzm()));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 66:
                                    zzgnp.zzv(t, zzC & 1048575, Integer.valueOf(zzgmgVar.zzi()));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 67:
                                    zzgnp.zzv(t, zzC & 1048575, Long.valueOf(zzgmgVar.zzn()));
                                    zzN(t, zzc, zzx);
                                    break;
                                case 68:
                                    zzgnp.zzv(t, zzC & 1048575, zzgmgVar.zzr(zzF(zzx), zzgjxVar));
                                    zzN(t, zzc, zzx);
                                    break;
                                default:
                                    if (obj2 == null) {
                                        obj2 = zzgnfVar.zzf();
                                    }
                                    if (zzgnfVar.zzp(obj2, zzgmgVar)) {
                                        break;
                                    } else {
                                        for (int i = this.zzl; i < this.zzm; i++) {
                                            obj2 = zzG(t, this.zzk[i], obj2, zzgnfVar);
                                        }
                                        if (obj2 != null) {
                                            zzgnfVar.zzn(t, obj2);
                                            return;
                                        }
                                        return;
                                    }
                            }
                        } catch (zzgkw unused) {
                            zzgnfVar.zzq(zzgmgVar);
                            if (obj2 == null) {
                                obj2 = zzgnfVar.zzc(t);
                            }
                            if (!zzgnfVar.zzp(obj2, zzgmgVar)) {
                                for (int i2 = this.zzl; i2 < this.zzm; i2++) {
                                    obj2 = zzG(t, this.zzk[i2], obj2, zzgnfVar);
                                }
                                if (obj2 != null) {
                                    zzgnfVar.zzn(t, obj2);
                                    return;
                                }
                                return;
                            }
                        }
                    } else if (zzc == Integer.MAX_VALUE) {
                        for (int i3 = this.zzl; i3 < this.zzm; i3++) {
                            obj2 = zzG(t, this.zzk[i3], obj2, zzgnfVar);
                        }
                        if (obj2 != null) {
                            zzgnfVar.zzn(t, obj2);
                            return;
                        }
                        return;
                    } else {
                        if (!this.zzh) {
                            obj = null;
                        } else {
                            obj = zzgjyVar.zzc(zzgjxVar, this.zzg, zzc);
                        }
                        if (obj != null) {
                            if (zzgkcVar == null) {
                                zzgkcVar = zzgjyVar.zzb(t);
                            }
                            zzgkc<?> zzgkcVar2 = zzgkcVar;
                            obj2 = zzgjyVar.zzd(zzgmgVar, obj, zzgjxVar, zzgkcVar2, obj2, zzgnfVar);
                            zzgkcVar = zzgkcVar2;
                        } else {
                            zzgnfVar.zzq(zzgmgVar);
                            if (obj2 == null) {
                                obj2 = zzgnfVar.zzc(t);
                            }
                            if (!zzgnfVar.zzp(obj2, zzgmgVar)) {
                                for (int i4 = this.zzl; i4 < this.zzm; i4++) {
                                    obj2 = zzG(t, this.zzk[i4], obj2, zzgnfVar);
                                }
                                if (obj2 != null) {
                                    zzgnfVar.zzn(t, obj2);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                } catch (Throwable th) {
                    for (int i5 = this.zzl; i5 < this.zzm; i5++) {
                        obj2 = zzG(t, this.zzk[i5], obj2, zzgnfVar);
                    }
                    if (obj2 != null) {
                        zzgnfVar.zzn(t, obj2);
                    }
                    throw th;
                }
            }
        } else {
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgmo
    public final void zzi(T t, byte[] bArr, int i, int i2, zzgiq zzgiqVar) throws IOException {
        if (this.zzj) {
            zzv(t, bArr, i, i2, zzgiqVar);
        } else {
            zzc(t, bArr, i, i2, 0, zzgiqVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgmo
    public final boolean zzj(T t, T t2) {
        boolean z;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int zzC = zzC(i);
            long j = zzC & 1048575;
            switch (zzB(zzC)) {
                case 0:
                    if (zzO(t, t2, i) && Double.doubleToLongBits(zzgnp.zzb(t, j)) == Double.doubleToLongBits(zzgnp.zzb(t2, j))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zzO(t, t2, i) && Float.floatToIntBits(zzgnp.zzc(t, j)) == Float.floatToIntBits(zzgnp.zzc(t2, j))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zzO(t, t2, i) && zzgnp.zzf(t, j) == zzgnp.zzf(t2, j)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzO(t, t2, i) && zzgnp.zzf(t, j) == zzgnp.zzf(t2, j)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzO(t, t2, i) && zzgnp.zzd(t, j) == zzgnp.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zzO(t, t2, i) && zzgnp.zzf(t, j) == zzgnp.zzf(t2, j)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zzO(t, t2, i) && zzgnp.zzd(t, j) == zzgnp.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzO(t, t2, i) && zzgnp.zzz(t, j) == zzgnp.zzz(t2, j)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zzO(t, t2, i) && zzgmq.zzH(zzgnp.zzh(t, j), zzgnp.zzh(t2, j))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (zzO(t, t2, i) && zzgmq.zzH(zzgnp.zzh(t, j), zzgnp.zzh(t2, j))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (zzO(t, t2, i) && zzgmq.zzH(zzgnp.zzh(t, j), zzgnp.zzh(t2, j))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (zzO(t, t2, i) && zzgnp.zzd(t, j) == zzgnp.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (zzO(t, t2, i) && zzgnp.zzd(t, j) == zzgnp.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzO(t, t2, i) && zzgnp.zzd(t, j) == zzgnp.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzO(t, t2, i) && zzgnp.zzf(t, j) == zzgnp.zzf(t2, j)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zzO(t, t2, i) && zzgnp.zzd(t, j) == zzgnp.zzd(t2, j)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzO(t, t2, i) && zzgnp.zzf(t, j) == zzgnp.zzf(t2, j)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (zzO(t, t2, i) && zzgmq.zzH(zzgnp.zzh(t, j), zzgnp.zzh(t2, j))) {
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
                    z = zzgmq.zzH(zzgnp.zzh(t, j), zzgnp.zzh(t2, j));
                    break;
                case 50:
                    z = zzgmq.zzH(zzgnp.zzh(t, j), zzgnp.zzh(t2, j));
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
                    long zzz = zzz(i) & 1048575;
                    if (zzgnp.zzd(t, zzz) == zzgnp.zzd(t2, zzz) && zzgmq.zzH(zzgnp.zzh(t, j), zzgnp.zzh(t2, j))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!z) {
                return false;
            }
        }
        if (!this.zzo.zzd(t).equals(this.zzo.zzd(t2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzp.zza(t);
        this.zzp.zza(t2);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzgmo
    public final boolean zzk(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.zzl) {
            int i6 = this.zzk[i5];
            int i7 = this.zzc[i6];
            int zzC = zzC(i6);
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
            if (!((268435456 & zzC) == 0 || zzR(t, i6, i2, i, i10))) {
                return false;
            }
            int zzB = zzB(zzC);
            if (zzB != 9 && zzB != 17) {
                if (zzB != 27) {
                    if (zzB == 60 || zzB == 68) {
                        if (zzT(t, i7, i6) && !zzS(t, zzC, zzF(i6))) {
                            return false;
                        }
                    } else if (zzB != 49) {
                        if (zzB == 50 && !((zzglp) zzgnp.zzh(t, zzC & 1048575)).isEmpty()) {
                            zzglo zzgloVar = (zzglo) zzH(i6);
                            throw null;
                        }
                    }
                }
                List list = (List) zzgnp.zzh(t, zzC & 1048575);
                if (!list.isEmpty()) {
                    zzgmo zzF = zzF(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzF.zzk(list.get(i11))) {
                            return false;
                        }
                    }
                    continue;
                } else {
                    continue;
                }
            } else if (zzR(t, i6, i2, i, i10) && !zzS(t, zzC, zzF(i6))) {
                return false;
            }
            i5++;
            i3 = i2;
            i4 = i;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzp.zza(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgmo
    public final void zzn(T t, zzgjt zzgjtVar) throws IOException {
        if (!this.zzj) {
            zzV(t, zzgjtVar);
        } else if (!this.zzh) {
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int zzC = zzC(i);
                int i2 = this.zzc[i];
                switch (zzB(zzC)) {
                    case 0:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzf(i2, zzgnp.zzb(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzo(i2, zzgnp.zzc(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzt(i2, zzgnp.zzf(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzJ(i2, zzgnp.zzf(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzr(i2, zzgnp.zzd(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzm(i2, zzgnp.zzf(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzk(i2, zzgnp.zzd(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzb(i2, zzgnp.zzz(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (zzQ(t, i)) {
                            zzX(i2, zzgnp.zzh(t, zzC & 1048575), zzgjtVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzv(i2, zzgnp.zzh(t, zzC & 1048575), zzF(i));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzd(i2, (zzgjf) zzgnp.zzh(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzH(i2, zzgnp.zzd(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzi(i2, zzgnp.zzd(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzw(i2, zzgnp.zzd(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzy(i2, zzgnp.zzf(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzA(i2, zzgnp.zzd(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzC(i2, zzgnp.zzf(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (zzQ(t, i)) {
                            zzgjtVar.zzq(i2, zzgnp.zzh(t, zzC & 1048575), zzF(i));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        zzgmq.zzL(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 19:
                        zzgmq.zzP(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 20:
                        zzgmq.zzS(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 21:
                        zzgmq.zzaa(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 22:
                        zzgmq.zzR(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 23:
                        zzgmq.zzO(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 24:
                        zzgmq.zzN(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 25:
                        zzgmq.zzJ(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 26:
                        zzgmq.zzY(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar);
                        break;
                    case 27:
                        zzgmq.zzT(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, zzF(i));
                        break;
                    case 28:
                        zzgmq.zzK(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar);
                        break;
                    case 29:
                        zzgmq.zzZ(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 30:
                        zzgmq.zzM(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 31:
                        zzgmq.zzU(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 32:
                        zzgmq.zzV(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 33:
                        zzgmq.zzW(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 34:
                        zzgmq.zzX(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, false);
                        break;
                    case 35:
                        zzgmq.zzL(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 36:
                        zzgmq.zzP(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 37:
                        zzgmq.zzS(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 38:
                        zzgmq.zzaa(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 39:
                        zzgmq.zzR(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 40:
                        zzgmq.zzO(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 41:
                        zzgmq.zzN(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 42:
                        zzgmq.zzJ(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 43:
                        zzgmq.zzZ(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 44:
                        zzgmq.zzM(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 45:
                        zzgmq.zzU(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 46:
                        zzgmq.zzV(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 47:
                        zzgmq.zzW(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 48:
                        zzgmq.zzX(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, true);
                        break;
                    case 49:
                        zzgmq.zzQ(this.zzc[i], (List) zzgnp.zzh(t, zzC & 1048575), zzgjtVar, zzF(i));
                        break;
                    case 50:
                        zzW(zzgjtVar, i2, zzgnp.zzh(t, zzC & 1048575), i);
                        break;
                    case 51:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzf(i2, zzo(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzo(i2, zzp(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzt(i2, zzD(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzJ(i2, zzD(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzr(i2, zzs(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzm(i2, zzD(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzk(i2, zzs(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzb(i2, zzU(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (zzT(t, i2, i)) {
                            zzX(i2, zzgnp.zzh(t, zzC & 1048575), zzgjtVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzv(i2, zzgnp.zzh(t, zzC & 1048575), zzF(i));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzd(i2, (zzgjf) zzgnp.zzh(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzH(i2, zzs(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzi(i2, zzs(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzw(i2, zzs(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzy(i2, zzD(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzA(i2, zzs(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzC(i2, zzD(t, zzC & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (zzT(t, i2, i)) {
                            zzgjtVar.zzq(i2, zzgnp.zzh(t, zzC & 1048575), zzF(i));
                            break;
                        } else {
                            break;
                        }
                }
            }
            zzgnf<?, ?> zzgnfVar = this.zzo;
            zzgnfVar.zzr(zzgnfVar.zzd(t), zzgjtVar);
        } else {
            this.zzp.zza(t);
            throw null;
        }
    }
}
