package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gd */
/* loaded from: classes.dex */
public final class C3610gd {

    /* renamed from: a */
    private static final Class<?> f22229a = m20331d();

    /* renamed from: b */
    private static final AbstractC3626gt<?, ?> f22230b = m20344a(false);

    /* renamed from: c */
    private static final AbstractC3626gt<?, ?> f22231c = m20344a(true);

    /* renamed from: d */
    private static final AbstractC3626gt<?, ?> f22232d = new C3627gu();

    /* renamed from: a */
    public static void m20347a(Class<?> cls) {
        Class<?> cls2;
        if (!AbstractC3550ed.class.isAssignableFrom(cls) && (cls2 = f22229a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* renamed from: a */
    public static void m20352a(int i, List<Double> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20119g(i, list, z);
        }
    }

    /* renamed from: b */
    public static void m20338b(int i, List<Float> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20120f(i, list, z);
        }
    }

    /* renamed from: c */
    public static void m20334c(int i, List<Long> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20128c(i, list, z);
        }
    }

    /* renamed from: d */
    public static void m20330d(int i, List<Long> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20125d(i, list, z);
        }
    }

    /* renamed from: e */
    public static void m20326e(int i, List<Long> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20112n(i, list, z);
        }
    }

    /* renamed from: f */
    public static void m20323f(int i, List<Long> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20122e(i, list, z);
        }
    }

    /* renamed from: g */
    public static void m20320g(int i, List<Long> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20114l(i, list, z);
        }
    }

    /* renamed from: h */
    public static void m20317h(int i, List<Integer> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20139a(i, list, z);
        }
    }

    /* renamed from: i */
    public static void m20314i(int i, List<Integer> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20116j(i, list, z);
        }
    }

    /* renamed from: j */
    public static void m20311j(int i, List<Integer> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20113m(i, list, z);
        }
    }

    /* renamed from: k */
    public static void m20308k(int i, List<Integer> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20131b(i, list, z);
        }
    }

    /* renamed from: l */
    public static void m20307l(int i, List<Integer> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20115k(i, list, z);
        }
    }

    /* renamed from: m */
    public static void m20306m(int i, List<Integer> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20118h(i, list, z);
        }
    }

    /* renamed from: n */
    public static void m20305n(int i, List<Boolean> list, AbstractC3652ho hoVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20117i(i, list, z);
        }
    }

    /* renamed from: a */
    public static void m20354a(int i, List<String> list, AbstractC3652ho hoVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20141a(i, list);
        }
    }

    /* renamed from: b */
    public static void m20340b(int i, List<zzdu> list, AbstractC3652ho hoVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20133b(i, list);
        }
    }

    /* renamed from: a */
    public static void m20353a(int i, List<?> list, AbstractC3652ho hoVar, AbstractC3608gb gbVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20140a(i, list, gbVar);
        }
    }

    /* renamed from: b */
    public static void m20339b(int i, List<?> list, AbstractC3652ho hoVar, AbstractC3608gb gbVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            hoVar.mo20132b(i, list, gbVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20345a(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3580fa) {
            C3580fa faVar = (C3580fa) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m19241d(faVar.mo20508b(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m19241d(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20351a(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return m20345a(list) + (list.size() * zzen.m19240e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m20336b(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3580fa) {
            C3580fa faVar = (C3580fa) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m19238e(faVar.mo20508b(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m19238e(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m20337b(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m20336b(list) + (size * zzen.m19240e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m20332c(List<Long> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3580fa) {
            C3580fa faVar = (C3580fa) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m19234f(faVar.mo20508b(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m19234f(list.get(i2).longValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m20333c(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m20332c(list) + (size * zzen.m19240e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m20328d(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3559eg) {
            C3559eg egVar = (C3559eg) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m19220k(egVar.m20536c(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m19220k(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m20329d(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m20328d(list) + (size * zzen.m19240e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m20324e(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3559eg) {
            C3559eg egVar = (C3559eg) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m19237f(egVar.m20536c(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m19237f(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m20325e(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m20324e(list) + (size * zzen.m19240e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static int m20321f(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3559eg) {
            C3559eg egVar = (C3559eg) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m19233g(egVar.m20536c(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m19233g(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static int m20322f(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m20321f(list) + (size * zzen.m19240e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static int m20318g(List<Integer> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3559eg) {
            C3559eg egVar = (C3559eg) list;
            i = 0;
            while (i2 < size) {
                i += zzen.m19229h(egVar.m20536c(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += zzen.m19229h(list.get(i2).intValue());
                i2++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static int m20319g(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return m20318g(list) + (size * zzen.m19240e(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static int m20315h(List<?> list) {
        return list.size() << 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static int m20316h(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzen.m19224i(i, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static int m20312i(List<?> list) {
        return list.size() << 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static int m20313i(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzen.m19231g(i, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static int m20309j(List<?> list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static int m20310j(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzen.m19256b(i, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20357a(int i, List<?> list) {
        int i2;
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int e = zzen.m19240e(i) * size;
        if (list instanceof AbstractC3571es) {
            AbstractC3571es esVar = (AbstractC3571es) list;
            while (i4 < size) {
                Object b = esVar.mo20242b(i4);
                if (b instanceof zzdu) {
                    i3 = zzen.m19253b((zzdu) b);
                } else {
                    i3 = zzen.m19252b((String) b);
                }
                e += i3;
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                if (obj instanceof zzdu) {
                    i2 = zzen.m19253b((zzdu) obj);
                } else {
                    i2 = zzen.m19252b((String) obj);
                }
                e += i2;
                i4++;
            }
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20358a(int i, Object obj, AbstractC3608gb gbVar) {
        if (obj instanceof C3569eq) {
            return zzen.m19272a(i, (C3569eq) obj);
        }
        return zzen.m19258b(i, (AbstractC3591fl) obj, gbVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20355a(int i, List<?> list, AbstractC3608gb gbVar) {
        int i2;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e = zzen.m19240e(i) * size;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            if (obj instanceof C3569eq) {
                i2 = zzen.m19271a((C3569eq) obj);
            } else {
                i2 = zzen.m19270a((AbstractC3591fl) obj, gbVar);
            }
            e += i2;
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m20342b(int i, List<zzdu> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e = size * zzen.m19240e(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            e += zzen.m19253b(list.get(i2));
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m20341b(int i, List<AbstractC3591fl> list, AbstractC3608gb gbVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += zzen.m19247c(i, list.get(i3), gbVar);
        }
        return i2;
    }

    /* renamed from: a */
    public static AbstractC3626gt<?, ?> m20360a() {
        return f22230b;
    }

    /* renamed from: b */
    public static AbstractC3626gt<?, ?> m20343b() {
        return f22231c;
    }

    /* renamed from: c */
    public static AbstractC3626gt<?, ?> m20335c() {
        return f22232d;
    }

    /* renamed from: a */
    private static AbstractC3626gt<?, ?> m20344a(boolean z) {
        try {
            Class<?> e = m20327e();
            if (e == null) {
                return null;
            }
            return (AbstractC3626gt) e.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static Class<?> m20331d() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    private static Class<?> m20327e() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m20346a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> void m20349a(AbstractC3585ff ffVar, T t, T t2, long j) {
        C3632gz.m20230a(t, j, ffVar.mo20496a(C3632gz.m20207f(t, j), C3632gz.m20207f(t2, j)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T, FT extends AbstractC3543dx<FT>> void m20350a(AbstractC3538ds<FT> dsVar, T t, T t2) {
        C3542dw<FT> a = dsVar.mo20611a(t2);
        if (!a.f22116a.isEmpty()) {
            dsVar.mo20609b(t).m20606a(a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T, UT, UB> void m20348a(AbstractC3626gt<UT, UB> gtVar, T t, T t2) {
        gtVar.mo20265a(t, gtVar.mo20259c(gtVar.mo20264b(t), gtVar.mo20264b(t2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <UT, UB> UB m20356a(int i, List<Integer> list, AbstractC3563ek ekVar, UB ub, AbstractC3626gt<UT, UB> gtVar) {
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
                if (ekVar.mo20530a(intValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(intValue));
                    }
                    i2++;
                } else {
                    ub2 = (UB) m20359a(i, intValue, ub2, gtVar);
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
                if (!ekVar.mo20530a(intValue2)) {
                    Object a = m20359a(i, intValue2, ub2, gtVar);
                    it.remove();
                    ub2 = a;
                }
            }
        }
        return ub2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <UT, UB> UB m20359a(int i, int i2, UB ub, AbstractC3626gt<UT, UB> gtVar) {
        if (ub == null) {
            ub = gtVar.mo20274a();
        }
        gtVar.mo20270a((AbstractC3626gt<UT, UB>) ub, i, i2);
        return ub;
    }
}
