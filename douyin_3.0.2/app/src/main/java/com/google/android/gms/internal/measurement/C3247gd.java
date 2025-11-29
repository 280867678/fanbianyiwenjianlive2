package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gd */
/* loaded from: classes.dex */
public final class C3247gd {

    /* renamed from: a */
    private static final Class<?> f20203a = m17746d();

    /* renamed from: b */
    private static final AbstractC3263gt<?, ?> f20204b = m17759a(false);

    /* renamed from: c */
    private static final AbstractC3263gt<?, ?> f20205c = m17759a(true);

    /* renamed from: d */
    private static final AbstractC3263gt<?, ?> f20206d = new C3264gu();

    /* renamed from: a */
    public static void m17762a(Class<?> cls) {
        Class<?> cls2;
        if (!AbstractC3187ed.class.isAssignableFrom(cls) && (cls2 = f20203a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* renamed from: a */
    public static void m17767a(int i, List<Double> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17534g(i, list, z);
        }
    }

    /* renamed from: b */
    public static void m17753b(int i, List<Float> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17535f(i, list, z);
        }
    }

    /* renamed from: c */
    public static void m17749c(int i, List<Long> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17543c(i, list, z);
        }
    }

    /* renamed from: d */
    public static void m17745d(int i, List<Long> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17540d(i, list, z);
        }
    }

    /* renamed from: e */
    public static void m17741e(int i, List<Long> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17527n(i, list, z);
        }
    }

    /* renamed from: f */
    public static void m17738f(int i, List<Long> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17537e(i, list, z);
        }
    }

    /* renamed from: g */
    public static void m17735g(int i, List<Long> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17529l(i, list, z);
        }
    }

    /* renamed from: h */
    public static void m17732h(int i, List<Integer> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17554a(i, list, z);
        }
    }

    /* renamed from: i */
    public static void m17729i(int i, List<Integer> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17531j(i, list, z);
        }
    }

    /* renamed from: j */
    public static void m17726j(int i, List<Integer> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17528m(i, list, z);
        }
    }

    /* renamed from: k */
    public static void m17723k(int i, List<Integer> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17546b(i, list, z);
        }
    }

    /* renamed from: l */
    public static void m17722l(int i, List<Integer> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17530k(i, list, z);
        }
    }

    /* renamed from: m */
    public static void m17721m(int i, List<Integer> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17533h(i, list, z);
        }
    }

    /* renamed from: n */
    public static void m17720n(int i, List<Boolean> list, AbstractC3289ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17532i(i, list, z);
        }
    }

    /* renamed from: a */
    public static void m17769a(int i, List<String> list, AbstractC3289ho hoVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17556a(i, list);
        }
    }

    /* renamed from: b */
    public static void m17755b(int i, List<zzdu> list, AbstractC3289ho hoVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17548b(i, list);
        }
    }

    /* renamed from: a */
    public static void m17768a(int i, List<?> list, AbstractC3289ho hoVar, AbstractC3245gb gbVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17555a(i, list, gbVar);
        }
    }

    /* renamed from: b */
    public static void m17754b(int i, List<?> list, AbstractC3289ho hoVar, AbstractC3245gb gbVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo17547b(i, list, gbVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m17760a(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3217fa) {
            C3217fa faVar = (C3217fa) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m16656d(faVar.mo17923b(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m16656d(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m17766a(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return m17760a(list) + (list.size() * zzen.m16655e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m17751b(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3217fa) {
            C3217fa faVar = (C3217fa) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m16653e(faVar.mo17923b(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m16653e(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m17752b(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m17751b(list) + (size * zzen.m16655e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m17747c(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3217fa) {
            C3217fa faVar = (C3217fa) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m16649f(faVar.mo17923b(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m16649f(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m17748c(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m17747c(list) + (size * zzen.m16655e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m17743d(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3196eg) {
            C3196eg egVar = (C3196eg) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m16635k(egVar.m17951c(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m16635k(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m17744d(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m17743d(list) + (size * zzen.m16655e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m17739e(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3196eg) {
            C3196eg egVar = (C3196eg) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m16652f(egVar.m17951c(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m16652f(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m17740e(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m17739e(list) + (size * zzen.m16655e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static int m17736f(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3196eg) {
            C3196eg egVar = (C3196eg) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m16648g(egVar.m17951c(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m16648g(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static int m17737f(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m17736f(list) + (size * zzen.m16655e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static int m17733g(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3196eg) {
            C3196eg egVar = (C3196eg) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m16644h(egVar.m17951c(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m16644h(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static int m17734g(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m17733g(list) + (size * zzen.m16655e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static int m17730h(List<?> list) {
        return list.size() << 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static int m17731h(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzen.m16639i(i, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static int m17727i(List<?> list) {
        return list.size() << 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static int m17728i(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzen.m16646g(i, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static int m17724j(List<?> list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static int m17725j(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzen.m16671b(i, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m17772a(int i, List<?> list) {
        int i2;
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int e = zzen.m16655e(i) * size;
        if (list instanceof AbstractC3208es) {
            AbstractC3208es esVar = (AbstractC3208es) list;
            while (i4 < size) {
                Object b = esVar.mo17657b(i4);
                if (b instanceof zzdu) {
                    i3 = zzen.m16668b((zzdu) b);
                } else {
                    i3 = zzen.m16667b((String) b);
                }
                e += i3;
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                if (obj instanceof zzdu) {
                    i2 = zzen.m16668b((zzdu) obj);
                } else {
                    i2 = zzen.m16667b((String) obj);
                }
                e += i2;
                i4++;
            }
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m17773a(int i, Object obj, AbstractC3245gb gbVar) {
        if (obj instanceof C3206eq) {
            return zzen.m16687a(i, (C3206eq) obj);
        }
        return zzen.m16673b(i, (AbstractC3228fl) obj, gbVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m17770a(int i, List<?> list, AbstractC3245gb gbVar) {
        int i2;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e = zzen.m16655e(i) * size;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (obj instanceof C3206eq) {
                i2 = zzen.m16686a((C3206eq) obj);
            } else {
                i2 = zzen.m16685a((AbstractC3228fl) obj, gbVar);
            }
            e += i2;
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m17757b(int i, List<zzdu> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e = size * zzen.m16655e(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            e += zzen.m16668b(list.get(i2));
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m17756b(int i, List<AbstractC3228fl> list, AbstractC3245gb gbVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += zzen.m16662c(i, list.get(i3), gbVar);
        }
        return i2;
    }

    /* renamed from: a */
    public static AbstractC3263gt<?, ?> m17775a() {
        return f20204b;
    }

    /* renamed from: b */
    public static AbstractC3263gt<?, ?> m17758b() {
        return f20205c;
    }

    /* renamed from: c */
    public static AbstractC3263gt<?, ?> m17750c() {
        return f20206d;
    }

    /* renamed from: a */
    private static AbstractC3263gt<?, ?> m17759a(boolean z) {
        try {
            Class<?> e = m17742e();
            if (e == null) {
                return null;
            }
            return (AbstractC3263gt) e.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static Class<?> m17746d() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    private static Class<?> m17742e() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m17761a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> void m17764a(AbstractC3222ff ffVar, T t, T t2, long j) {
        C3269gz.m17645a(t, j, ffVar.mo17911a(C3269gz.m17622f(t, j), C3269gz.m17622f(t2, j)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T, FT extends AbstractC3180dx<FT>> void m17765a(AbstractC3175ds<FT> dsVar, T t, T t2) {
        C3179dw<FT> a = dsVar.mo18026a(t2);
        if (!a.f20090a.isEmpty()) {
            dsVar.mo18024b(t).m18021a(a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T, UT, UB> void m17763a(AbstractC3263gt<UT, UB> gtVar, T t, T t2) {
        gtVar.mo17680a(t, gtVar.mo17674c(gtVar.mo17679b(t), gtVar.mo17679b(t2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <UT, UB> UB m17771a(int i, List<Integer> list, AbstractC3200ek ekVar, UB ub, AbstractC3263gt<UT, UB> gtVar) {
        UB ub2;
        if (ekVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            ub2 = ub;
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int intValue = list.get(i3).intValue();
                if (ekVar.mo17945a(intValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(intValue));
                    }
                    i2++;
                } else {
                    ub2 = (UB) m17774a(i, intValue, ub2, gtVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            ub2 = ub;
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (!ekVar.mo17945a(intValue2)) {
                    Object a = m17774a(i, intValue2, ub2, gtVar);
                    it.remove();
                    ub2 = a;
                }
            }
        }
        return ub2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <UT, UB> UB m17774a(int i, int i2, UB ub, AbstractC3263gt<UT, UB> gtVar) {
        if (ub == null) {
            ub = gtVar.mo17689a();
        }
        gtVar.mo17685a((AbstractC3263gt<UT, UB>) ub, i, i2);
        return ub;
    }
}
