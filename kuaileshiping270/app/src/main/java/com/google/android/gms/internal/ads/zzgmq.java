package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes6.dex */
public final class zzgmq {
    public static final Class<?> zza;
    public static final zzgnf<?, ?> zzb;
    public static final zzgnf<?, ?> zzc;
    public static final zzgnf<?, ?> zzd;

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
        zzd = new zzgnh();
    }

    public static zzgnf<?, ?> zzA() {
        return zzc;
    }

    public static zzgnf<?, ?> zzB() {
        return zzd;
    }

    public static <UT, UB> UB zzC(int i, List<Integer> list, zzgkp zzgkpVar, UB ub, zzgnf<UT, UB> zzgnfVar) {
        if (zzgkpVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int intValue = list.get(i3).intValue();
                if (zzgkpVar.zza(intValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(intValue));
                    }
                    i2++;
                } else {
                    ub = (UB) zzD(i, intValue, ub, zzgnfVar);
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
                if (!zzgkpVar.zza(intValue2)) {
                    ub = (UB) zzD(i, intValue2, ub, zzgnfVar);
                    it.remove();
                }
            }
        }
        return ub;
    }

    public static <UT, UB> UB zzD(int i, int i2, UB ub, zzgnf<UT, UB> zzgnfVar) {
        if (ub == null) {
            ub = zzgnfVar.zzf();
        }
        zzgnfVar.zzl(ub, i, i2);
        return ub;
    }

    public static <T, FT extends zzgkb<FT>> void zzE(zzgjy<FT> zzgjyVar, T t, T t2) {
        zzgjyVar.zza(t2);
        throw null;
    }

    public static <T, UT, UB> void zzF(zzgnf<UT, UB> zzgnfVar, T t, T t2) {
        zzgnfVar.zzo(t, zzgnfVar.zze(zzgnfVar.zzd(t), zzgnfVar.zzd(t2)));
    }

    public static void zzG(Class<?> cls) {
        Class<?> cls2;
        if (!zzgkl.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static boolean zzH(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static <T> void zzI(zzglq zzglqVar, T t, T t2, long j) {
        zzgnp.zzv(t, j, zzglq.zzc(zzgnp.zzh(t, j), zzgnp.zzh(t2, j)));
    }

    public static void zzJ(int i, List<Boolean> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzc(i, list, z);
        }
    }

    public static void zzK(int i, List<zzgjf> list, zzgjt zzgjtVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zze(i, list);
        }
    }

    public static void zzL(int i, List<Double> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzg(i, list, z);
        }
    }

    public static void zzM(int i, List<Integer> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzj(i, list, z);
        }
    }

    public static void zzN(int i, List<Integer> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzl(i, list, z);
        }
    }

    public static void zzO(int i, List<Long> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzn(i, list, z);
        }
    }

    public static void zzP(int i, List<Float> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzp(i, list, z);
        }
    }

    public static void zzQ(int i, List<?> list, zzgjt zzgjtVar, zzgmo zzgmoVar) throws IOException {
        if (!(list == null || list.isEmpty())) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                zzgjtVar.zzq(i, list.get(i2), zzgmoVar);
            }
        }
    }

    public static void zzR(int i, List<Integer> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzs(i, list, z);
        }
    }

    public static void zzS(int i, List<Long> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzu(i, list, z);
        }
    }

    public static void zzT(int i, List<?> list, zzgjt zzgjtVar, zzgmo zzgmoVar) throws IOException {
        if (!(list == null || list.isEmpty())) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                zzgjtVar.zzv(i, list.get(i2), zzgmoVar);
            }
        }
    }

    public static void zzU(int i, List<Integer> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzx(i, list, z);
        }
    }

    public static void zzV(int i, List<Long> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzz(i, list, z);
        }
    }

    public static void zzW(int i, List<Integer> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzB(i, list, z);
        }
    }

    public static void zzX(int i, List<Long> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzD(i, list, z);
        }
    }

    public static void zzY(int i, List<String> list, zzgjt zzgjtVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzG(i, list);
        }
    }

    public static void zzZ(int i, List<Integer> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzI(i, list, z);
        }
    }

    public static int zza(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgjs.zzA(i << 3) + 1);
    }

    public static void zzaa(int i, List<Long> list, zzgjt zzgjtVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzgjtVar.zzK(i, list, z);
        }
    }

    public static zzgnf<?, ?> zzab(boolean z) {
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
            return (zzgnf) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static int zzb(List<?> list) {
        return list.size();
    }

    public static int zzc(int i, List<zzgjf> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzz = size * zzgjs.zzz(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzz += zzgjs.zzt(list.get(i2));
        }
        return zzz;
    }

    public static int zzd(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzgjs.zzz(i));
    }

    public static int zze(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgkm) {
            zzgkm zzgkmVar = (zzgkm) list;
            i = 0;
            while (i2 < size) {
                i += zzgjs.zzv(zzgkmVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzgjs.zzv(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int zzf(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgjs.zzA(i << 3) + 4);
    }

    public static int zzg(List<?> list) {
        return list.size() * 4;
    }

    public static int zzh(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgjs.zzA(i << 3) + 8);
    }

    public static int zzi(List<?> list) {
        return list.size() * 8;
    }

    public static int zzj(int i, List<zzglv> list, zzgmo zzgmoVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += zzgjs.zzu(i, list.get(i3), zzgmoVar);
        }
        return i2;
    }

    public static int zzk(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzl(list) + (size * zzgjs.zzz(i));
    }

    public static int zzl(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgkm) {
            zzgkm zzgkmVar = (zzgkm) list;
            i = 0;
            while (i2 < size) {
                i += zzgjs.zzv(zzgkmVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzgjs.zzv(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int zzm(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzn(list) + (list.size() * zzgjs.zzz(i));
    }

    public static int zzn(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzglk) {
            zzglk zzglkVar = (zzglk) list;
            i = 0;
            while (i2 < size) {
                i += zzgjs.zzB(zzglkVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzgjs.zzB(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static int zzo(int i, Object obj, zzgmo zzgmoVar) {
        if (!(obj instanceof zzglb)) {
            return zzgjs.zzA(i << 3) + zzgjs.zzx((zzglv) obj, zzgmoVar);
        }
        int zzA = zzgjs.zzA(i << 3);
        int zza2 = ((zzglb) obj).zza();
        return zzA + zzgjs.zzA(zza2) + zza2;
    }

    public static int zzp(int i, List<?> list, zzgmo zzgmoVar) {
        int i2;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzz = zzgjs.zzz(i) * size;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (obj instanceof zzglb) {
                i2 = zzgjs.zzw((zzglb) obj);
            } else {
                i2 = zzgjs.zzx((zzglv) obj, zzgmoVar);
            }
            zzz += i2;
        }
        return zzz;
    }

    public static int zzq(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzr(list) + (size * zzgjs.zzz(i));
    }

    public static int zzr(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgkm) {
            zzgkm zzgkmVar = (zzgkm) list;
            i = 0;
            while (i2 < size) {
                int zze = zzgkmVar.zze(i2);
                i += zzgjs.zzA((zze >> 31) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                int intValue = list.get(i2).intValue();
                i += zzgjs.zzA((intValue >> 31) ^ (intValue + intValue));
                i2++;
            }
        }
        return i;
    }

    public static int zzs(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzt(list) + (size * zzgjs.zzz(i));
    }

    public static int zzt(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzglk) {
            zzglk zzglkVar = (zzglk) list;
            i = 0;
            while (i2 < size) {
                long zze = zzglkVar.zze(i2);
                i += zzgjs.zzB((zze >> 63) ^ (zze + zze));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                long longValue = list.get(i2).longValue();
                i += zzgjs.zzB((longValue >> 63) ^ (longValue + longValue));
                i2++;
            }
        }
        return i;
    }

    public static int zzu(int i, List<?> list) {
        int i2;
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int zzz = zzgjs.zzz(i) * size;
        if (list instanceof zzgld) {
            zzgld zzgldVar = (zzgld) list;
            while (i4 < size) {
                Object zzf = zzgldVar.zzf(i4);
                if (zzf instanceof zzgjf) {
                    i3 = zzgjs.zzt((zzgjf) zzf);
                } else {
                    i3 = zzgjs.zzy((String) zzf);
                }
                zzz += i3;
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                if (obj instanceof zzgjf) {
                    i2 = zzgjs.zzt((zzgjf) obj);
                } else {
                    i2 = zzgjs.zzy((String) obj);
                }
                zzz += i2;
                i4++;
            }
        }
        return zzz;
    }

    public static int zzv(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzw(list) + (size * zzgjs.zzz(i));
    }

    public static int zzw(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgkm) {
            zzgkm zzgkmVar = (zzgkm) list;
            i = 0;
            while (i2 < size) {
                i += zzgjs.zzA(zzgkmVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzgjs.zzA(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int zzx(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzy(list) + (size * zzgjs.zzz(i));
    }

    public static int zzy(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzglk) {
            zzglk zzglkVar = (zzglk) list;
            i = 0;
            while (i2 < size) {
                i += zzgjs.zzB(zzglkVar.zze(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzgjs.zzB(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static zzgnf<?, ?> zzz() {
        return zzb;
    }
}
