package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjx {

    /* renamed from: a */
    public static final Class<?> f20751a = m23319d();

    /* renamed from: b */
    public static final zzkn<?, ?> f20752b = m23332a(false);

    /* renamed from: c */
    public static final zzkn<?, ?> f20753c = m23332a(true);

    /* renamed from: d */
    public static final zzkn<?, ?> f20754d = new zzkp();

    /* renamed from: a */
    public static void m23335a(Class<?> cls) {
        Class<?> cls2;
        if (!zzhv.class.isAssignableFrom(cls) && (cls2 = f20751a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* renamed from: b */
    public static void m23326b(int i, List<Float> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23093n(i, list, z);
        }
    }

    /* renamed from: c */
    public static void m23322c(int i, List<Long> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23112b(i, list, z);
        }
    }

    /* renamed from: d */
    public static void m23318d(int i, List<Long> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23095l(i, list, z);
        }
    }

    /* renamed from: e */
    public static void m23314e(int i, List<Long> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23106d(i, list, z);
        }
    }

    /* renamed from: f */
    public static void m23311f(int i, List<Long> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23096k(i, list, z);
        }
    }

    /* renamed from: g */
    public static void m23308g(int i, List<Long> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23099h(i, list, z);
        }
    }

    /* renamed from: h */
    public static void m23305h(int i, List<Integer> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23121a(i, list, z);
        }
    }

    /* renamed from: i */
    public static void m23302i(int i, List<Integer> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23098i(i, list, z);
        }
    }

    /* renamed from: j */
    public static void m23299j(int i, List<Integer> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23103e(i, list, z);
        }
    }

    /* renamed from: k */
    public static void m23296k(int i, List<Integer> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23109c(i, list, z);
        }
    }

    /* renamed from: l */
    public static void m23295l(int i, List<Integer> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23097j(i, list, z);
        }
    }

    /* renamed from: m */
    public static void m23294m(int i, List<Integer> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23100g(i, list, z);
        }
    }

    /* renamed from: n */
    public static void m23293n(int i, List<Boolean> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23101f(i, list, z);
        }
    }

    /* renamed from: b */
    public static void m23328b(int i, List<zzgm> list, zzlk zzlkVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23123a(i, list);
        }
    }

    /* renamed from: c */
    public static int m23320c(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zziu) {
            zziu zziuVar = (zziu) list;
            i = 0;
            while (i2 < size) {
                i += zzhf.m23671f(zziuVar.mo23498b(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzhf.m23671f(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    /* renamed from: d */
    public static int m23316d(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            i = 0;
            while (i2 < size) {
                i += zzhf.m23657k(zzhyVar.m23536c(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzhf.m23657k(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* renamed from: e */
    public static int m23312e(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            i = 0;
            while (i2 < size) {
                i += zzhf.m23674f(zzhyVar.m23536c(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzhf.m23674f(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* renamed from: f */
    public static int m23309f(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            i = 0;
            while (i2 < size) {
                i += zzhf.m23670g(zzhyVar.m23536c(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzhf.m23670g(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* renamed from: g */
    public static int m23306g(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhy) {
            zzhy zzhyVar = (zzhy) list;
            i = 0;
            while (i2 < size) {
                i += zzhf.m23666h(zzhyVar.m23536c(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzhf.m23666h(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* renamed from: h */
    public static int m23303h(List<?> list) {
        return list.size() << 2;
    }

    /* renamed from: i */
    public static int m23300i(List<?> list) {
        return list.size() << 3;
    }

    /* renamed from: j */
    public static int m23297j(List<?> list) {
        return list.size();
    }

    /* renamed from: a */
    public static void m23340a(int i, List<Double> list, zzlk zzlkVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23094m(i, list, z);
        }
    }

    /* renamed from: h */
    public static int m23304h(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhf.m23661i(i, 0);
    }

    /* renamed from: i */
    public static int m23301i(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhf.m23668g(i, 0L);
    }

    /* renamed from: j */
    public static int m23298j(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzhf.m23693b(i, true);
    }

    /* renamed from: b */
    public static void m23327b(int i, List<?> list, zzlk zzlkVar, zzjv zzjvVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23122a(i, list, zzjvVar);
        }
    }

    /* renamed from: a */
    public static void m23342a(int i, List<String> list, zzlk zzlkVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23114b(i, list);
        }
    }

    /* renamed from: b */
    public static int m23324b(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zziu) {
            zziu zziuVar = (zziu) list;
            i = 0;
            while (i2 < size) {
                i += zzhf.m23675e(zziuVar.mo23498b(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzhf.m23675e(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    /* renamed from: a */
    public static void m23341a(int i, List<?> list, zzlk zzlkVar, zzjv zzjvVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzlkVar.mo23113b(i, list, zzjvVar);
        }
    }

    /* renamed from: c */
    public static int m23321c(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m23320c(list) + (size * zzhf.m23677e(i));
    }

    /* renamed from: d */
    public static int m23317d(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m23316d(list) + (size * zzhf.m23677e(i));
    }

    /* renamed from: e */
    public static int m23313e(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m23312e(list) + (size * zzhf.m23677e(i));
    }

    /* renamed from: f */
    public static int m23310f(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m23309f(list) + (size * zzhf.m23677e(i));
    }

    /* renamed from: g */
    public static int m23307g(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m23306g(list) + (size * zzhf.m23677e(i));
    }

    /* renamed from: a */
    public static int m23333a(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zziu) {
            zziu zziuVar = (zziu) list;
            i = 0;
            while (i2 < size) {
                i += zzhf.m23678d(zziuVar.mo23498b(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzhf.m23678d(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    /* renamed from: c */
    public static zzkn<?, ?> m23323c() {
        return f20754d;
    }

    /* renamed from: d */
    public static Class<?> m23319d() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static Class<?> m23315e() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static int m23325b(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m23324b(list) + (size * zzhf.m23677e(i));
    }

    /* renamed from: a */
    public static int m23339a(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return m23333a(list) + (list.size() * zzhf.m23677e(i));
    }

    /* renamed from: b */
    public static int m23330b(int i, List<zzgm> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e = size * zzhf.m23677e(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            e += zzhf.m23691b(list.get(i2));
        }
        return e;
    }

    /* renamed from: a */
    public static int m23345a(int i, List<?> list) {
        int i2;
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int e = zzhf.m23677e(i) * size;
        if (list instanceof zzin) {
            zzin zzinVar = (zzin) list;
            while (i4 < size) {
                Object b = zzinVar.mo23228b(i4);
                if (b instanceof zzgm) {
                    i3 = zzhf.m23691b((zzgm) b);
                } else {
                    i3 = zzhf.m23689b((String) b);
                }
                e += i3;
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                if (obj instanceof zzgm) {
                    i2 = zzhf.m23691b((zzgm) obj);
                } else {
                    i2 = zzhf.m23689b((String) obj);
                }
                e += i2;
                i4++;
            }
        }
        return e;
    }

    /* renamed from: b */
    public static int m23329b(int i, List<zzjg> list, zzjv zzjvVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += zzhf.m23683c(i, list.get(i3), zzjvVar);
        }
        return i2;
    }

    /* renamed from: b */
    public static zzkn<?, ?> m23331b() {
        return f20753c;
    }

    /* renamed from: a */
    public static int m23346a(int i, Object obj, zzjv zzjvVar) {
        if (obj instanceof zzil) {
            return zzhf.m23709a(i, (zzil) obj);
        }
        return zzhf.m23695b(i, (zzjg) obj, zzjvVar);
    }

    /* renamed from: a */
    public static int m23343a(int i, List<?> list, zzjv zzjvVar) {
        int i2;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e = zzhf.m23677e(i) * size;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (obj instanceof zzil) {
                i2 = zzhf.m23708a((zzil) obj);
            } else {
                i2 = zzhf.m23707a((zzjg) obj, zzjvVar);
            }
            e += i2;
        }
        return e;
    }

    /* renamed from: a */
    public static zzkn<?, ?> m23348a() {
        return f20752b;
    }

    /* renamed from: a */
    public static zzkn<?, ?> m23332a(boolean z) {
        try {
            Class<?> e = m23315e();
            if (e == null) {
                return null;
            }
            return (zzkn) e.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m23334a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: a */
    public static <T> void m23337a(zziz zzizVar, T t, T t2, long j) {
        zzkt.m23216a(t, j, zzizVar.mo23479a(zzkt.m23193f(t, j), zzkt.m23193f(t2, j)));
    }

    /* renamed from: a */
    public static <T, FT extends zzhq<FT>> void m23338a(zzhk<FT> zzhkVar, T t, T t2) {
        zzho<FT> a = zzhkVar.mo23612a(t2);
        if (!a.f20570b.isEmpty()) {
            zzhkVar.mo23610b(t).m23606a(a);
        }
    }

    /* renamed from: a */
    public static <T, UT, UB> void m23336a(zzkn<UT, UB> zzknVar, T t, T t2) {
        zzknVar.mo23251a(t, zzknVar.mo23245c(zzknVar.mo23250b(t), zzknVar.mo23250b(t2)));
    }

    /* renamed from: a */
    public static <UT, UB> UB m23344a(int i, List<Integer> list, zzic zzicVar, UB ub, zzkn<UT, UB> zzknVar) {
        UB ub2;
        int intValue;
        if (zzicVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            ub2 = ub;
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int intValue2 = list.get(i3).intValue();
                if (zzicVar.mo23528a(intValue2)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(intValue2));
                    }
                    i2++;
                } else {
                    ub2 = (UB) m23347a(i, intValue2, ub2, zzknVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            loop1: while (true) {
                ub2 = ub;
                while (it.hasNext()) {
                    intValue = it.next().intValue();
                    if (!zzicVar.mo23528a(intValue)) {
                        break;
                    }
                }
                ub = (UB) m23347a(i, intValue, ub2, zzknVar);
                it.remove();
            }
        }
        return ub2;
    }

    /* renamed from: a */
    public static <UT, UB> UB m23347a(int i, int i2, UB ub, zzkn<UT, UB> zzknVar) {
        if (ub == null) {
            ub = zzknVar.mo23260a();
        }
        zzknVar.mo23256a((zzkn<UT, UB>) ub, i, i2);
        return ub;
    }
}
