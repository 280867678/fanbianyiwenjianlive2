package tencent.p465o7;

import java.util.List;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.i9 */
/* loaded from: classes.dex */
public final class C3796i9 {

    /* renamed from: a */
    public static final Class f15716a;

    /* renamed from: b */
    public static final AbstractC3976u9 f15717b;

    /* renamed from: c */
    public static final AbstractC3976u9 f15718c;

    /* renamed from: d */
    public static final AbstractC3976u9 f15719d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f15716a = cls;
        f15717b = m6123u(false);
        f15718c = m6123u(true);
        f15719d = new C4006w9();
    }

    /* renamed from: A */
    public static int m6161A(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC3704c7.m6319a(i << 3) + 8) * size;
    }

    /* renamed from: B */
    public static int m6160B(List list) {
        return list.size() * 8;
    }

    /* renamed from: C */
    public static int m6159C(int i, List list, AbstractC3766g9 g9Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += AbstractC3704c7.m6316s(i, (AbstractC4005w8) list.get(i3), g9Var);
        }
        return i2;
    }

    /* renamed from: D */
    public static int m6158D(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC3704c7.m6312w(i) * size) + m6157E(list);
    }

    /* renamed from: E */
    public static int m6157E(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3989v7) {
            C3989v7 v7Var = (C3989v7) list;
            i = 0;
            while (i2 < size) {
                i += AbstractC3704c7.m6315t(v7Var.m5620g(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += AbstractC3704c7.m6315t(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    /* renamed from: F */
    public static int m6156F(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (AbstractC3704c7.m6312w(i) * list.size()) + m6155G(list);
    }

    /* renamed from: G */
    public static int m6155G(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3825k8) {
            C3825k8 k8Var = (C3825k8) list;
            i = 0;
            while (i2 < size) {
                i += AbstractC3704c7.m6318b(k8Var.m6085g(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += AbstractC3704c7.m6318b(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    /* renamed from: H */
    public static int m6154H(int i, Object obj, AbstractC3766g9 g9Var) {
        if (obj instanceof C3735e8) {
            int a = AbstractC3704c7.m6319a(i << 3);
            int a2 = ((C3735e8) obj).m6273a();
            return AbstractC3704c7.m6319a(a2) + a2 + a;
        }
        return AbstractC3704c7.m6314u((AbstractC4005w8) obj, g9Var) + AbstractC3704c7.m6319a(i << 3);
    }

    /* renamed from: I */
    public static int m6153I(int i, List list, AbstractC3766g9 g9Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int w = AbstractC3704c7.m6312w(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof C3735e8) {
                int a = ((C3735e8) obj).m6273a();
                w += AbstractC3704c7.m6319a(a) + a;
            } else {
                w = AbstractC3704c7.m6314u((AbstractC4005w8) obj, g9Var) + w;
            }
        }
        return w;
    }

    /* renamed from: J */
    public static int m6152J(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC3704c7.m6312w(i) * size) + m6151K(list);
    }

    /* renamed from: K */
    public static int m6151K(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3989v7) {
            C3989v7 v7Var = (C3989v7) list;
            i = 0;
            while (i2 < size) {
                int g = v7Var.m5620g(i2);
                i += AbstractC3704c7.m6319a((g >> 31) ^ (g + g));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                int intValue = ((Integer) list.get(i2)).intValue();
                i += AbstractC3704c7.m6319a((intValue >> 31) ^ (intValue + intValue));
                i2++;
            }
        }
        return i;
    }

    /* renamed from: L */
    public static int m6150L(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC3704c7.m6312w(i) * size) + m6149M(list);
    }

    /* renamed from: M */
    public static int m6149M(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3825k8) {
            C3825k8 k8Var = (C3825k8) list;
            i = 0;
            while (i2 < size) {
                long g = k8Var.m6085g(i2);
                i += AbstractC3704c7.m6318b((g >> 63) ^ (g + g));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                long longValue = ((Long) list.get(i2)).longValue();
                i += AbstractC3704c7.m6318b((longValue >> 63) ^ (longValue + longValue));
                i2++;
            }
        }
        return i;
    }

    /* renamed from: N */
    public static int m6148N(int i, List list) {
        int i2;
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int w = AbstractC3704c7.m6312w(i) * size;
        if (list instanceof AbstractC3765g8) {
            AbstractC3765g8 g8Var = (AbstractC3765g8) list;
            while (i4 < size) {
                Object n = g8Var.mo5449n(i4);
                if (n instanceof AbstractC4018x6) {
                    i3 = AbstractC3704c7.m6317r((AbstractC4018x6) n);
                } else {
                    i3 = AbstractC3704c7.m6313v((String) n);
                }
                w = i3 + w;
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                if (obj instanceof AbstractC4018x6) {
                    i2 = AbstractC3704c7.m6317r((AbstractC4018x6) obj);
                } else {
                    i2 = AbstractC3704c7.m6313v((String) obj);
                }
                w = i2 + w;
                i4++;
            }
        }
        return w;
    }

    /* renamed from: O */
    public static int m6147O(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC3704c7.m6312w(i) * size) + m6146P(list);
    }

    /* renamed from: P */
    public static int m6146P(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3989v7) {
            C3989v7 v7Var = (C3989v7) list;
            i = 0;
            while (i2 < size) {
                i += AbstractC3704c7.m6319a(v7Var.m5620g(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += AbstractC3704c7.m6319a(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    /* renamed from: Q */
    public static int m6145Q(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC3704c7.m6312w(i) * size) + m6144R(list);
    }

    /* renamed from: R */
    public static int m6144R(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3825k8) {
            C3825k8 k8Var = (C3825k8) list;
            i = 0;
            while (i2 < size) {
                i += AbstractC3704c7.m6318b(k8Var.m6085g(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += AbstractC3704c7.m6318b(((Long) list.get(i2)).longValue());
                i2++;
            }
        }
        return i;
    }

    /* renamed from: a */
    public static void m6143a(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).booleanValue();
                    i3++;
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    d7Var.f15602a.mo5481c(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                d7Var.f15602a.mo5480d(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
        }
    }

    /* renamed from: b */
    public static void m6142b(int i, List list, AbstractC3857ma maVar) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            for (int i2 = 0; i2 < list.size(); i2++) {
                d7Var.f15602a.mo5479e(i, (AbstractC4018x6) list.get(i2));
            }
        }
    }

    /* renamed from: c */
    public static void m6141c(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).doubleValue();
                    i3 += 8;
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    d7Var.f15602a.mo5475i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                d7Var.f15602a.mo5476h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    /* renamed from: d */
    public static void m6140d(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += AbstractC3704c7.m6315t(((Integer) list.get(i4)).intValue());
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    d7Var.f15602a.mo5473k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                d7Var.f15602a.mo5474j(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    /* renamed from: e */
    public static void m6139e(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).intValue();
                    i3 += 4;
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    d7Var.f15602a.mo5477g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                d7Var.f15602a.mo5478f(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    /* renamed from: f */
    public static void m6138f(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).longValue();
                    i3 += 8;
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    d7Var.f15602a.mo5475i(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                d7Var.f15602a.mo5476h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    /* renamed from: g */
    public static void m6137g(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).floatValue();
                    i3 += 4;
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    d7Var.f15602a.mo5477g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                d7Var.f15602a.mo5478f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    /* renamed from: h */
    public static void m6136h(int i, List list, AbstractC3857ma maVar, AbstractC3766g9 g9Var) {
        if (!(list == null || list.isEmpty())) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                ((C3719d7) maVar).m6301e(i, list.get(i2), g9Var);
            }
        }
    }

    /* renamed from: i */
    public static void m6135i(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += AbstractC3704c7.m6315t(((Integer) list.get(i4)).intValue());
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    d7Var.f15602a.mo5473k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                d7Var.f15602a.mo5474j(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    /* renamed from: j */
    public static void m6134j(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += AbstractC3704c7.m6318b(((Long) list.get(i4)).longValue());
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    d7Var.f15602a.mo5467q(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                d7Var.f15602a.mo5468p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    /* renamed from: k */
    public static void m6133k(int i, List list, AbstractC3857ma maVar, AbstractC3766g9 g9Var) {
        if (!(list == null || list.isEmpty())) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                ((C3719d7) maVar).m6300f(i, list.get(i2), g9Var);
            }
        }
    }

    /* renamed from: l */
    public static void m6132l(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).intValue();
                    i3 += 4;
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    d7Var.f15602a.mo5477g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                d7Var.f15602a.mo5478f(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    /* renamed from: m */
    public static void m6131m(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).longValue();
                    i3 += 8;
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    d7Var.f15602a.mo5475i(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                d7Var.f15602a.mo5476h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    /* renamed from: n */
    public static void m6130n(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += AbstractC3704c7.m6319a((intValue >> 31) ^ (intValue + intValue));
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    AbstractC3704c7 c7Var = d7Var.f15602a;
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    c7Var.mo5469o((intValue2 >> 31) ^ (intValue2 + intValue2));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                AbstractC3704c7 c7Var2 = d7Var.f15602a;
                int intValue3 = ((Integer) list.get(i2)).intValue();
                c7Var2.mo5470n(i, (intValue3 >> 31) ^ (intValue3 + intValue3));
                i2++;
            }
        }
    }

    /* renamed from: o */
    public static void m6129o(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += AbstractC3704c7.m6318b((longValue >> 63) ^ (longValue + longValue));
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    AbstractC3704c7 c7Var = d7Var.f15602a;
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    c7Var.mo5467q((longValue2 >> 63) ^ (longValue2 + longValue2));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                AbstractC3704c7 c7Var2 = d7Var.f15602a;
                long longValue3 = ((Long) list.get(i2)).longValue();
                c7Var2.mo5468p(i, (longValue3 >> 63) ^ (longValue3 + longValue3));
                i2++;
            }
        }
    }

    /* renamed from: p */
    public static void m6128p(int i, List list, AbstractC3857ma maVar) {
        if (list != null && !list.isEmpty()) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (list instanceof AbstractC3765g8) {
                AbstractC3765g8 g8Var = (AbstractC3765g8) list;
                while (i2 < list.size()) {
                    Object n = g8Var.mo5449n(i2);
                    if (n instanceof String) {
                        d7Var.f15602a.mo5472l(i, (String) n);
                    } else {
                        d7Var.f15602a.mo5479e(i, (AbstractC4018x6) n);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                d7Var.f15602a.mo5472l(i, (String) list.get(i2));
                i2++;
            }
        }
    }

    /* renamed from: q */
    public static void m6127q(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += AbstractC3704c7.m6319a(((Integer) list.get(i4)).intValue());
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    d7Var.f15602a.mo5469o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                d7Var.f15602a.mo5470n(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    /* renamed from: r */
    public static void m6126r(int i, List list, AbstractC3857ma maVar, boolean z) {
        if (!(list == null || list.isEmpty())) {
            C3719d7 d7Var = (C3719d7) maVar;
            Objects.requireNonNull(d7Var);
            int i2 = 0;
            if (z) {
                d7Var.f15602a.mo5471m(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += AbstractC3704c7.m6318b(((Long) list.get(i4)).longValue());
                }
                d7Var.f15602a.mo5469o(i3);
                while (i2 < list.size()) {
                    d7Var.f15602a.mo5467q(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                d7Var.f15602a.mo5468p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    /* renamed from: s */
    public static boolean m6125s(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: t */
    public static int m6124t(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC3704c7.m6319a(i << 3) + 1) * size;
    }

    /* renamed from: u */
    public static AbstractC3976u9 m6123u(boolean z) {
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
            return (AbstractC3976u9) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: v */
    public static int m6122v(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int w = AbstractC3704c7.m6312w(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            w += AbstractC3704c7.m6317r((AbstractC4018x6) list.get(i2));
        }
        return w;
    }

    /* renamed from: w */
    public static int m6121w(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC3704c7.m6312w(i) * size) + m6120x(list);
    }

    /* renamed from: x */
    public static int m6120x(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C3989v7) {
            C3989v7 v7Var = (C3989v7) list;
            i = 0;
            while (i2 < size) {
                i += AbstractC3704c7.m6315t(v7Var.m5620g(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += AbstractC3704c7.m6315t(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    /* renamed from: y */
    public static int m6119y(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC3704c7.m6319a(i << 3) + 4) * size;
    }

    /* renamed from: z */
    public static int m6118z(List list) {
        return list.size() * 4;
    }
}
