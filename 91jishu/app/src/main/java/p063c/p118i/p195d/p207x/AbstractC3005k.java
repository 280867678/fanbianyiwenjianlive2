package p063c.p118i.p195d.p207x;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2943m;
import p063c.p118i.p195d.AbstractC2944n;
import p063c.p118i.p195d.C2933c;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.EnumC2946p;
import p063c.p118i.p195d.p199u.C2957a;

/* renamed from: c.i.d.x.k */
/* loaded from: classes.dex */
public abstract class AbstractC3005k implements AbstractC2943m {
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d A[Catch: n -> 0x00c6, TryCatch #2 {n -> 0x00c6, blocks: (B:34:0x0077, B:36:0x007d, B:38:0x008e), top: B:33:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c5 A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C2945o m15497c(C2933c c2933c, Map<EnumC2935e, ?> map) {
        AbstractC3005k abstractC3005k;
        Map<EnumC2935e, ?> map2;
        int i;
        EnumMap enumMap = map;
        int m15762d = c2933c.m15762d();
        int m15763c = c2933c.m15763c();
        C2957a c2957a = new C2957a(m15762d);
        char c = 0;
        int i2 = 1;
        boolean z = enumMap != null && enumMap.containsKey(EnumC2935e.TRY_HARDER);
        int max = Math.max(1, m15763c >> (z ? 8 : 5));
        int i3 = z ? m15763c : 15;
        int i4 = m15763c / 2;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = i5 + 1;
            int i7 = i6 / 2;
            if (!((i5 & 1) == 0)) {
                i7 = -i7;
            }
            int i8 = (i7 * max) + i4;
            if (i8 < 0 || i8 >= m15763c) {
                break;
            }
            try {
                c2957a = c2933c.m15764b(i8, c2957a);
                int i9 = 0;
                while (i9 < 2) {
                    try {
                        if (i9 == i2) {
                            c2957a.m15683p();
                            if (enumMap != null) {
                                EnumC2935e enumC2935e = EnumC2935e.NEED_RESULT_POINT_CALLBACK;
                                if (enumMap.containsKey(enumC2935e)) {
                                    EnumMap enumMap2 = new EnumMap(EnumC2935e.class);
                                    enumMap2.putAll(enumMap);
                                    enumMap2.remove(enumC2935e);
                                    abstractC3005k = this;
                                    enumMap = enumMap2;
                                    C2945o mo15424b = abstractC3005k.mo15424b(i8, c2957a, enumMap);
                                    if (i9 != i2) {
                                        mo15424b.m15738h(EnumC2946p.ORIENTATION, 180);
                                        C2947q[] m15741e = mo15424b.m15741e();
                                        if (m15741e != null) {
                                            map2 = enumMap;
                                            float f = m15762d;
                                            try {
                                                i = m15762d;
                                            } catch (AbstractC2944n unused) {
                                                i = m15762d;
                                                i9++;
                                                enumMap = map2;
                                                m15762d = i;
                                                c = 0;
                                                i2 = 1;
                                            }
                                            try {
                                                m15741e[0] = new C2947q((f - m15741e[c].m15735c()) - 1.0f, m15741e[c].m15734d());
                                            } catch (AbstractC2944n unused2) {
                                                i9++;
                                                enumMap = map2;
                                                m15762d = i;
                                                c = 0;
                                                i2 = 1;
                                            }
                                            try {
                                                m15741e[1] = new C2947q((f - m15741e[1].m15735c()) - 1.0f, m15741e[1].m15734d());
                                            } catch (AbstractC2944n unused3) {
                                                continue;
                                                i9++;
                                                enumMap = map2;
                                                m15762d = i;
                                                c = 0;
                                                i2 = 1;
                                            }
                                        }
                                    }
                                    return mo15424b;
                                }
                            }
                        }
                        C2945o mo15424b2 = abstractC3005k.mo15424b(i8, c2957a, enumMap);
                        if (i9 != i2) {
                        }
                        return mo15424b2;
                    } catch (AbstractC2944n unused4) {
                        map2 = enumMap;
                    }
                    abstractC3005k = this;
                }
                continue;
            } catch (C2940j unused5) {
            }
            i5 = i6;
            m15762d = m15762d;
            c = 0;
            i2 = 1;
        }
        throw C2940j.m15749a();
    }

    /* renamed from: d */
    public static float m15496d(int[] iArr, int[] iArr2, float f) {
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
    public static void m15495e(C2957a c2957a, int i, int[] iArr) {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int m15687k = c2957a.m15687k();
        if (i < m15687k) {
            boolean z = !c2957a.m15691g(i);
            while (i < m15687k) {
                if (c2957a.m15691g(i) == z) {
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
            if (i2 != length - 1 || i != m15687k) {
                throw C2940j.m15749a();
            }
            return;
        }
        throw C2940j.m15749a();
    }

    /* renamed from: f */
    public static void m15494f(C2957a c2957a, int i, int[] iArr) {
        int length = iArr.length;
        boolean m15691g = c2957a.m15691g(i);
        while (i > 0 && length >= 0) {
            i--;
            if (c2957a.m15691g(i) != m15691g) {
                length--;
                m15691g = !m15691g;
            }
        }
        if (length < 0) {
            m15495e(c2957a, i + 1, iArr);
            return;
        }
        throw C2940j.m15749a();
    }

    @Override // p063c.p118i.p195d.AbstractC2943m
    /* renamed from: a */
    public C2945o mo15218a(C2933c c2933c, Map<EnumC2935e, ?> map) {
        try {
            return m15497c(c2933c, map);
        } catch (C2940j e) {
            if (!(map != null && map.containsKey(EnumC2935e.TRY_HARDER)) || !c2933c.m15761e()) {
                throw e;
            }
            C2933c m15760f = c2933c.m15760f();
            C2945o m15497c = m15497c(m15760f, map);
            Map<EnumC2946p, Object> m15742d = m15497c.m15742d();
            int i = SubsamplingScaleImageView.ORIENTATION_270;
            if (m15742d != null) {
                EnumC2946p enumC2946p = EnumC2946p.ORIENTATION;
                if (m15742d.containsKey(enumC2946p)) {
                    i = (((Integer) m15742d.get(enumC2946p)).intValue() + SubsamplingScaleImageView.ORIENTATION_270) % 360;
                }
            }
            m15497c.m15738h(EnumC2946p.ORIENTATION, Integer.valueOf(i));
            C2947q[] m15741e = m15497c.m15741e();
            if (m15741e != null) {
                int m15763c = m15760f.m15763c();
                for (int i2 = 0; i2 < m15741e.length; i2++) {
                    m15741e[i2] = new C2947q((m15763c - m15741e[i2].m15734d()) - 1.0f, m15741e[i2].m15735c());
                }
            }
            return m15497c;
        }
    }

    /* renamed from: b */
    public abstract C2945o mo15424b(int i, C2957a c2957a, Map<EnumC2935e, ?> map);

    @Override // p063c.p118i.p195d.AbstractC2943m
    public void reset() {
    }
}
