package p063c.p120j.p197d.p209x;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import p063c.p120j.p197d.AbstractC2967m;
import p063c.p120j.p197d.AbstractC2968n;
import p063c.p120j.p197d.C2957c;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.EnumC2970p;
import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.k */
/* loaded from: classes.dex */
public abstract class AbstractC3029k implements AbstractC2967m {
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d A[Catch: n -> 0x00c6, TryCatch #1 {n -> 0x00c6, blocks: (B:34:0x0077, B:36:0x007d, B:38:0x008e), top: B:33:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c5 A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C2969o m16504c(C2957c c2957c, Map<EnumC2959e, ?> map) {
        AbstractC3029k abstractC3029k;
        Map<EnumC2959e, ?> map2;
        int i;
        EnumMap enumMap = map;
        int m16769d = c2957c.m16769d();
        int m16770c = c2957c.m16770c();
        C2981a c2981a = new C2981a(m16769d);
        char c = 0;
        int i2 = 1;
        boolean z = enumMap != null && enumMap.containsKey(EnumC2959e.TRY_HARDER);
        int max = Math.max(1, m16770c >> (z ? 8 : 5));
        int i3 = z ? m16770c : 15;
        int i4 = m16770c / 2;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = i5 + 1;
            int i7 = i6 / 2;
            if (!((i5 & 1) == 0)) {
                i7 = -i7;
            }
            int i8 = (i7 * max) + i4;
            if (i8 < 0 || i8 >= m16770c) {
                break;
            }
            try {
                c2981a = c2957c.m16771b(i8, c2981a);
                int i9 = 0;
                while (i9 < 2) {
                    try {
                        if (i9 == i2) {
                            c2981a.m16690p();
                            if (enumMap != null) {
                                EnumC2959e enumC2959e = EnumC2959e.NEED_RESULT_POINT_CALLBACK;
                                if (enumMap.containsKey(enumC2959e)) {
                                    EnumMap enumMap2 = new EnumMap(EnumC2959e.class);
                                    enumMap2.putAll(enumMap);
                                    enumMap2.remove(enumC2959e);
                                    abstractC3029k = this;
                                    enumMap = enumMap2;
                                    C2969o mo16431b = abstractC3029k.mo16431b(i8, c2981a, enumMap);
                                    if (i9 != i2) {
                                        mo16431b.m16745h(EnumC2970p.ORIENTATION, 180);
                                        C2971q[] m16748e = mo16431b.m16748e();
                                        if (m16748e != null) {
                                            map2 = enumMap;
                                            float f = m16769d;
                                            try {
                                                i = m16769d;
                                                try {
                                                    m16748e[0] = new C2971q((f - m16748e[c].m16742c()) - 1.0f, m16748e[c].m16741d());
                                                    try {
                                                        m16748e[1] = new C2971q((f - m16748e[1].m16742c()) - 1.0f, m16748e[1].m16741d());
                                                    } catch (AbstractC2968n unused) {
                                                        continue;
                                                        i9++;
                                                        enumMap = map2;
                                                        m16769d = i;
                                                        c = 0;
                                                        i2 = 1;
                                                    }
                                                } catch (AbstractC2968n unused2) {
                                                    i9++;
                                                    enumMap = map2;
                                                    m16769d = i;
                                                    c = 0;
                                                    i2 = 1;
                                                }
                                            } catch (AbstractC2968n unused3) {
                                                i = m16769d;
                                                i9++;
                                                enumMap = map2;
                                                m16769d = i;
                                                c = 0;
                                                i2 = 1;
                                            }
                                        }
                                    }
                                    return mo16431b;
                                }
                            }
                        }
                        C2969o mo16431b2 = abstractC3029k.mo16431b(i8, c2981a, enumMap);
                        if (i9 != i2) {
                        }
                        return mo16431b2;
                    } catch (AbstractC2968n unused4) {
                        map2 = enumMap;
                    }
                    abstractC3029k = this;
                }
                continue;
            } catch (C2964j unused5) {
            }
            i5 = i6;
            m16769d = m16769d;
            c = 0;
            i2 = 1;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: d */
    public static float m16503d(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }

    /* renamed from: e */
    public static void m16502e(C2981a c2981a, int i, int[] iArr) {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int m16694k = c2981a.m16694k();
        if (i < m16694k) {
            boolean z = !c2981a.m16698g(i);
            while (i < m16694k) {
                if (c2981a.m16698g(i) == z) {
                    i2++;
                    if (i2 == length) {
                        break;
                    }
                    iArr[i2] = 1;
                    z = !z;
                } else {
                    iArr[i2] = iArr[i2] + 1;
                }
                i++;
            }
            if (i2 == length) {
                return;
            }
            if (i2 != length - 1 || i != m16694k) {
                throw C2964j.m16756a();
            }
            return;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: f */
    public static void m16501f(C2981a c2981a, int i, int[] iArr) {
        int length = iArr.length;
        boolean m16698g = c2981a.m16698g(i);
        while (i > 0 && length >= 0) {
            i--;
            if (c2981a.m16698g(i) != m16698g) {
                length--;
                m16698g = !m16698g;
            }
        }
        if (length < 0) {
            m16502e(c2981a, i + 1, iArr);
            return;
        }
        throw C2964j.m16756a();
    }

    @Override // p063c.p120j.p197d.AbstractC2967m
    /* renamed from: a */
    public C2969o mo16225a(C2957c c2957c, Map<EnumC2959e, ?> map) {
        try {
            return m16504c(c2957c, map);
        } catch (C2964j e) {
            if (!(map != null && map.containsKey(EnumC2959e.TRY_HARDER)) || !c2957c.m16768e()) {
                throw e;
            }
            C2957c m16767f = c2957c.m16767f();
            C2969o m16504c = m16504c(m16767f, map);
            Map<EnumC2970p, Object> m16749d = m16504c.m16749d();
            int i = SubsamplingScaleImageView.ORIENTATION_270;
            if (m16749d != null) {
                EnumC2970p enumC2970p = EnumC2970p.ORIENTATION;
                if (m16749d.containsKey(enumC2970p)) {
                    i = (((Integer) m16749d.get(enumC2970p)).intValue() + SubsamplingScaleImageView.ORIENTATION_270) % 360;
                }
            }
            m16504c.m16745h(EnumC2970p.ORIENTATION, Integer.valueOf(i));
            C2971q[] m16748e = m16504c.m16748e();
            if (m16748e != null) {
                int m16770c = m16767f.m16770c();
                for (int i2 = 0; i2 < m16748e.length; i2++) {
                    m16748e[i2] = new C2971q((m16770c - m16748e[i2].m16741d()) - 1.0f, m16748e[i2].m16742c());
                }
            }
            return m16504c;
        }
    }

    /* renamed from: b */
    public abstract C2969o mo16431b(int i, C2981a c2981a, Map<EnumC2959e, ?> map);

    @Override // p063c.p120j.p197d.AbstractC2967m
    public void reset() {
    }
}
