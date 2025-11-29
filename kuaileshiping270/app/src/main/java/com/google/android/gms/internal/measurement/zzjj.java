package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes6.dex */
public final class zzjj {
    public static final Class<?> zza;
    public static final zzjv<?, ?> zzb;
    public static final zzjv<?, ?> zzc;
    public static final zzjv<?, ?> zzd;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zza = cls;
        zzb = zzab(false);
        zzc = zzab(true);
        zzd = new zzjx();
    }

    public static zzjv<?, ?> zzA() {
        return zzb;
    }

    public static zzjv<?, ?> zzB() {
        return zzc;
    }

    public static zzjv<?, ?> zzC() {
        return zzd;
    }

    public static boolean zzD(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static <T, FT extends zzhh<FT>> void zzE(zzhe<FT> zzheVar, T t, T t2) {
        zzheVar.zzb(t2);
        throw null;
    }

    public static <T, UT, UB> void zzF(zzjv<UT, UB> zzjvVar, T t, T t2) {
        zzjvVar.zzc(t, zzjvVar.zzf(zzjvVar.zzd(t), zzjvVar.zzd(t2)));
    }

    public static <UT, UB> UB zzG(int i, List<Integer> list, zzhv zzhvVar, UB ub, zzjv<UT, UB> zzjvVar) {
        if (zzhvVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int intValue = list.get(i3).intValue();
                if (zzhvVar.zza(intValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(intValue));
                    }
                    i2++;
                } else {
                    ub = (UB) zzH(i, intValue, ub, zzjvVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
                return ub;
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (!zzhvVar.zza(intValue2)) {
                    ub = (UB) zzH(i, intValue2, ub, zzjvVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    public static <UT, UB> UB zzH(int i, int i2, UB ub, zzjv<UT, UB> zzjvVar) {
        if (ub == null) {
            ub = zzjvVar.zzb();
        }
        zzjvVar.zza(ub, i, i2);
        return ub;
    }

    public static <T> void zzI(zzir zzirVar, T t, T t2, long j) {
        zzkf.zzo(t, j, zzir.zzb(zzkf.zzn(t, j), zzkf.zzn(t2, j)));
    }

    public static void zzJ(int i, List<Double> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzB(i, list, z);
        }
    }

    public static void zzK(int i, List<Float> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzA(i, list, z);
        }
    }

    public static void zzL(int i, List<Long> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzx(i, list, z);
        }
    }

    public static void zzM(int i, List<Long> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzy(i, list, z);
        }
    }

    public static void zzN(int i, List<Long> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzK(i, list, z);
        }
    }

    public static void zzO(int i, List<Long> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzz(i, list, z);
        }
    }

    public static void zzP(int i, List<Long> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzI(i, list, z);
        }
    }

    public static void zzQ(int i, List<Integer> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzv(i, list, z);
        }
    }

    public static void zzR(int i, List<Integer> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzG(i, list, z);
        }
    }

    public static void zzS(int i, List<Integer> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzJ(i, list, z);
        }
    }

    public static void zzT(int i, List<Integer> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzw(i, list, z);
        }
    }

    public static void zzU(int i, List<Integer> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzH(i, list, z);
        }
    }

    public static void zzV(int i, List<Integer> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzC(i, list, z);
        }
    }

    public static void zzW(int i, List<Boolean> list, zzgz zzgzVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzD(i, list, z);
        }
    }

    public static void zzX(int i, List<String> list, zzgz zzgzVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzE(i, list);
        }
    }

    public static void zzY(int i, List<zzgr> list, zzgz zzgzVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgzVar.zzF(i, list);
        }
    }

    public static void zzZ(int i, List<?> list, zzgz zzgzVar, zzjh zzjhVar) throws IOException {
        if (!(list == null || list.isEmpty())) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                zzgzVar.zzr(i, list.get(i2), zzjhVar);
            }
        }
    }

    public static void zza(Class<?> cls) {
        Class<?> cls2;
        if (!zzhr.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzaa(int i, List<?> list, zzgz zzgzVar, zzjh zzjhVar) throws IOException {
        if (!(list == null || list.isEmpty())) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                zzgzVar.zzs(i, list.get(i2), zzjhVar);
            }
        }
    }

    public static zzjv<?, ?> zzab(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (zzjv) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static int zzb(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzil) {
            zzil zzilVar = (zzil) list;
            i = 0;
            while (i2 < size) {
                i += zzgy.zzx(zzilVar.zzc(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzgy.zzx(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static int zzc(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzb(list) + (list.size() * zzgy.zzu(i));
    }

    public static int zzd(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzil) {
            zzil zzilVar = (zzil) list;
            i = 0;
            while (i2 < size) {
                i += zzgy.zzx(zzilVar.zzc(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzgy.zzx(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static int zze(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzgy.zzu(i));
    }

    public static int zzf(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzil) {
            zzil zzilVar = (zzil) list;
            i = 0;
            while (i2 < size) {
                long zzc2 = zzilVar.zzc(i2);
                i += zzgy.zzx((zzc2 >> 63) ^ (zzc2 + zzc2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                long longValue = list.get(i2).longValue();
                i += zzgy.zzx((longValue >> 63) ^ (longValue + longValue));
                i2++;
            }
        }
        return i;
    }

    public static int zzg(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzf(list) + (size * zzgy.zzu(i));
    }

    public static int zzh(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhs) {
            zzhs zzhsVar = (zzhs) list;
            i = 0;
            while (i2 < size) {
                i += zzgy.zzv(zzhsVar.zzg(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzgy.zzv(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int zzi(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzh(list) + (size * zzgy.zzu(i));
    }

    public static int zzj(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhs) {
            zzhs zzhsVar = (zzhs) list;
            i = 0;
            while (i2 < size) {
                i += zzgy.zzv(zzhsVar.zzg(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzgy.zzv(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int zzk(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzj(list) + (size * zzgy.zzu(i));
    }

    public static int zzl(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhs) {
            zzhs zzhsVar = (zzhs) list;
            i = 0;
            while (i2 < size) {
                i += zzgy.zzw(zzhsVar.zzg(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzgy.zzw(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int zzm(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzl(list) + (size * zzgy.zzu(i));
    }

    public static int zzn(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhs) {
            zzhs zzhsVar = (zzhs) list;
            i = 0;
            while (i2 < size) {
                int zzg = zzhsVar.zzg(i2);
                i += zzgy.zzw((zzg >> 31) ^ (zzg + zzg));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                int intValue = list.get(i2).intValue();
                i += zzgy.zzw((intValue >> 31) ^ (intValue + intValue));
                i2++;
            }
        }
        return i;
    }

    public static int zzo(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzn(list) + (size * zzgy.zzu(i));
    }

    public static int zzp(List<?> list) {
        return list.size() * 4;
    }

    public static int zzq(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgy.zzw(i << 3) + 4);
    }

    public static int zzr(List<?> list) {
        return list.size() * 8;
    }

    public static int zzs(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgy.zzw(i << 3) + 8);
    }

    public static int zzt(List<?> list) {
        return list.size();
    }

    public static int zzu(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgy.zzw(i << 3) + 1);
    }

    public static int zzv(int i, List<?> list) {
        int i2;
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int zzu = zzgy.zzu(i) * size;
        if (list instanceof zzig) {
            zzig zzigVar = (zzig) list;
            while (i4 < size) {
                Object zzg = zzigVar.zzg(i4);
                if (zzg instanceof zzgr) {
                    i3 = zzgy.zzA((zzgr) zzg);
                } else {
                    i3 = zzgy.zzy((String) zzg);
                }
                zzu += i3;
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                if (obj instanceof zzgr) {
                    i2 = zzgy.zzA((zzgr) obj);
                } else {
                    i2 = zzgy.zzy((String) obj);
                }
                zzu += i2;
                i4++;
            }
        }
        return zzu;
    }

    public static int zzw(int i, Object obj, zzjh zzjhVar) {
        if (!(obj instanceof zzie)) {
            return zzgy.zzw(i << 3) + zzgy.zzB((zziw) obj, zzjhVar);
        }
        int zzw = zzgy.zzw(i << 3);
        int zza2 = ((zzie) obj).zza();
        return zzw + zzgy.zzw(zza2) + zza2;
    }

    public static int zzx(int i, List<?> list, zzjh zzjhVar) {
        int i2;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzu = zzgy.zzu(i) * size;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (obj instanceof zzie) {
                i2 = zzgy.zzz((zzie) obj);
            } else {
                i2 = zzgy.zzB((zziw) obj, zzjhVar);
            }
            zzu += i2;
        }
        return zzu;
    }

    public static int zzy(int i, List<zzgr> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzu = size * zzgy.zzu(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzu += zzgy.zzA(list.get(i2));
        }
        return zzu;
    }

    public static int zzz(int i, List<zziw> list, zzjh zzjhVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += zzgy.zzE(i, list.get(i3), zzjhVar);
        }
        return i2;
    }
}
