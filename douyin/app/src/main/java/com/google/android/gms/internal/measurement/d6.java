package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class d6 {

    /* renamed from: a  reason: collision with root package name */
    private static final Class<?> f6193a = d();

    /* renamed from: b  reason: collision with root package name */
    private static final t6<?, ?> f6194b = a(false);

    /* renamed from: c  reason: collision with root package name */
    private static final t6<?, ?> f6195c = a(true);

    /* renamed from: d  reason: collision with root package name */
    private static final t6<?, ?> f6196d = new u6();

    public static void a(Class<?> cls) {
        Class<?> cls2;
        if (!d4.class.isAssignableFrom(cls) && (cls2 = f6193a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void b(int i, List<Float> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.n(i, list, z);
        }
    }

    public static void c(int i, List<Long> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.d(i, list, z);
        }
    }

    public static void d(int i, List<Long> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.k(i, list, z);
        }
    }

    public static void e(int i, List<Long> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.j(i, list, z);
        }
    }

    public static void f(int i, List<Long> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.i(i, list, z);
        }
    }

    public static void g(int i, List<Long> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.e(i, list, z);
        }
    }

    public static void h(int i, List<Integer> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.b(i, list, z);
        }
    }

    public static void i(int i, List<Integer> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.g(i, list, z);
        }
    }

    public static void j(int i, List<Integer> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.l(i, list, z);
        }
    }

    public static void k(int i, List<Integer> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.f(i, list, z);
        }
    }

    public static void l(int i, List<Integer> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.h(i, list, z);
        }
    }

    public static void m(int i, List<Integer> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.c(i, list, z);
        }
    }

    public static void n(int i, List<Boolean> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.a(i, list, z);
        }
    }

    public static void b(int i, List<zzdu> list, o7 o7Var) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.a(i, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof a5) {
            a5 a5Var = (a5) list;
            i = 0;
            while (i2 < size) {
                i += zzen.f(a5Var.h(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.f(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int d(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g4) {
            g4 g4Var = (g4) list;
            i = 0;
            while (i2 < size) {
                i += zzen.k(g4Var.i(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.k(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int e(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g4) {
            g4 g4Var = (g4) list;
            i = 0;
            while (i2 < size) {
                i += zzen.f(g4Var.i(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.f(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int f(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g4) {
            g4 g4Var = (g4) list;
            i = 0;
            while (i2 < size) {
                i += zzen.g(g4Var.i(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.g(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int g(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g4) {
            g4 g4Var = (g4) list;
            i = 0;
            while (i2 < size) {
                i += zzen.h(g4Var.i(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.h(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int h(List<?> list) {
        return list.size() << 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int i(List<?> list) {
        return list.size() << 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int j(List<?> list) {
        return list.size();
    }

    public static void a(int i, List<Double> list, o7 o7Var, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.m(i, list, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int h(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzen.i(i, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int i(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzen.g(i, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int j(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzen.b(i, true);
    }

    public static void b(int i, List<?> list, o7 o7Var, b6 b6Var) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.a(i, list, b6Var);
        }
    }

    public static void a(int i, List<String> list, o7 o7Var) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.b(i, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof a5) {
            a5 a5Var = (a5) list;
            i = 0;
            while (i2 < size) {
                i += zzen.e(a5Var.h(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.e(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static void a(int i, List<?> list, o7 o7Var, b6 b6Var) throws IOException {
        if (list != null && !list.isEmpty()) {
            o7Var.b(i, list, b6Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return c(list) + (size * zzen.e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int d(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return d(list) + (size * zzen.e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int e(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return e(list) + (size * zzen.e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int f(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return f(list) + (size * zzen.e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int g(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return g(list) + (size * zzen.e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof a5) {
            a5 a5Var = (a5) list;
            i = 0;
            while (i2 < size) {
                i += zzen.d(a5Var.h(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.d(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    public static t6<?, ?> c() {
        return f6196d;
    }

    private static Class<?> d() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> e() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return b(list) + (size * zzen.e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return a(list) + (list.size() * zzen.e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(int i, List<zzdu> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e = size * zzen.e(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            e += zzen.b(list.get(i2));
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i, List<?> list) {
        int i2;
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int e = zzen.e(i) * size;
        if (list instanceof s4) {
            s4 s4Var = (s4) list;
            while (i4 < size) {
                Object h = s4Var.h(i4);
                if (h instanceof zzdu) {
                    i3 = zzen.b((zzdu) h);
                } else {
                    i3 = zzen.b((String) h);
                }
                e += i3;
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                if (obj instanceof zzdu) {
                    i2 = zzen.b((zzdu) obj);
                } else {
                    i2 = zzen.b((String) obj);
                }
                e += i2;
                i4++;
            }
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(int i, List<l5> list, b6 b6Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += zzen.c(i, list.get(i3), b6Var);
        }
        return i2;
    }

    public static t6<?, ?> b() {
        return f6195c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i, Object obj, b6 b6Var) {
        if (obj instanceof q4) {
            return zzen.a(i, (q4) obj);
        }
        return zzen.b(i, (l5) obj, b6Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i, List<?> list, b6 b6Var) {
        int i2;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e = zzen.e(i) * size;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (obj instanceof q4) {
                i2 = zzen.a((q4) obj);
            } else {
                i2 = zzen.a((l5) obj, b6Var);
            }
            e += i2;
        }
        return e;
    }

    public static t6<?, ?> a() {
        return f6194b;
    }

    private static t6<?, ?> a(boolean z) {
        try {
            Class<?> e = e();
            if (e == null) {
                return null;
            }
            return (t6) e.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> void a(f5 f5Var, T t, T t2, long j) {
        z6.a(t, j, f5Var.a(z6.f(t, j), z6.f(t2, j)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T, FT extends x3<FT>> void a(s3<FT> s3Var, T t, T t2) {
        w3<FT> a2 = s3Var.a(t2);
        if (!a2.f6357a.isEmpty()) {
            s3Var.b(t).a(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T, UT, UB> void a(t6<UT, UB> t6Var, T t, T t2) {
        t6Var.a(t, t6Var.c(t6Var.b(t), t6Var.b(t2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <UT, UB> UB a(int i, List<Integer> list, k4 k4Var, UB ub, t6<UT, UB> t6Var) {
        int intValue;
        if (k4Var == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            ub = ub;
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int intValue2 = list.get(i3).intValue();
                if (k4Var.zza(intValue2)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(intValue2));
                    }
                    i2++;
                } else {
                    ub = (UB) a(i, intValue2, ub, t6Var);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            loop1: while (true) {
                while (it.hasNext()) {
                    intValue = it.next().intValue();
                    if (!k4Var.zza(intValue)) {
                        break;
                    }
                }
                ub = (UB) a(i, intValue, ub, t6Var);
                it.remove();
            }
        }
        return ub;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <UT, UB> UB a(int i, int i2, UB ub, t6<UT, UB> t6Var) {
        if (ub == null) {
            ub = t6Var.a();
        }
        t6Var.a((t6<UT, UB>) ub, i, i2);
        return ub;
    }
}
