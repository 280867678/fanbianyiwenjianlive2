package p063c.p118i.p195d.p207x.p208r;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2948r;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.p199u.C2957a;
import p063c.p118i.p195d.p199u.p200m.C2969a;
import p063c.p118i.p195d.p207x.AbstractC3005k;

/* renamed from: c.i.d.x.r.e */
/* loaded from: classes.dex */
public final class C3016e extends AbstractC3012a {

    /* renamed from: g */
    private static final int[] f12670g = {1, 10, 34, 70, 126};

    /* renamed from: h */
    private static final int[] f12671h = {4, 20, 48, 81};

    /* renamed from: i */
    private static final int[] f12672i = {0, 161, 961, 2015, 2715};

    /* renamed from: j */
    private static final int[] f12673j = {0, 336, 1036, 1516};

    /* renamed from: k */
    private static final int[] f12674k = {8, 6, 4, 3, 1};

    /* renamed from: l */
    private static final int[] f12675l = {2, 4, 6, 8};

    /* renamed from: m */
    private static final int[][] f12676m = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: n */
    private final List<C3015d> f12677n = new ArrayList();

    /* renamed from: o */
    private final List<C3015d> f12678o = new ArrayList();

    /* renamed from: q */
    private static void m15451q(Collection<C3015d> collection, C3015d c3015d) {
        if (c3015d == null) {
            return;
        }
        boolean z = false;
        Iterator<C3015d> it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C3015d next = it.next();
            if (next.m15458b() == c3015d.m15458b()) {
                next.m15452e();
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        collection.add(c3015d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x003f, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0025, code lost:
        if (r1 < 4) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x003d, code lost:
        if (r1 < 4) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0041, code lost:
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
        r5 = false;
     */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m15450r(boolean z, int i) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int m15621d = C2969a.m15621d(m15464l());
        int m15621d2 = C2969a.m15621d(m15466j());
        boolean z6 = false;
        boolean z7 = true;
        if (z) {
            if (m15621d > 12) {
                z2 = false;
                z3 = true;
            } else {
                z2 = m15621d < 4;
                z3 = false;
            }
            if (m15621d2 <= 12) {
            }
            z4 = false;
            z5 = true;
        } else {
            if (m15621d > 11) {
                z2 = false;
                z3 = true;
            } else {
                z2 = m15621d < 5;
                z3 = false;
            }
            if (m15621d2 <= 10) {
            }
            z4 = false;
            z5 = true;
        }
        int i2 = (m15621d + m15621d2) - i;
        boolean z8 = (m15621d & 1) == z;
        if ((m15621d2 & 1) == 1) {
            z6 = true;
        }
        if (i2 == 1) {
            if (z8) {
                if (z6) {
                    throw C2940j.m15749a();
                }
                z7 = z2;
                z3 = true;
            } else if (!z6) {
                throw C2940j.m15749a();
            } else {
                z7 = z2;
                z5 = true;
            }
        } else if (i2 == -1) {
            if (z8) {
                if (z6) {
                    throw C2940j.m15749a();
                }
            } else if (!z6) {
                throw C2940j.m15749a();
            } else {
                z7 = z2;
                z4 = true;
            }
        } else if (i2 != 0) {
            throw C2940j.m15749a();
        } else {
            if (z8) {
                if (!z6) {
                    throw C2940j.m15749a();
                }
                if (m15621d >= m15621d2) {
                    z7 = z2;
                    z4 = true;
                    z3 = true;
                }
                z5 = true;
            } else if (z6) {
                throw C2940j.m15749a();
            } else {
                z7 = z2;
            }
        }
        if (z7) {
            if (z3) {
                throw C2940j.m15749a();
            }
            AbstractC3012a.m15462n(m15464l(), m15463m());
        }
        if (z3) {
            AbstractC3012a.m15469g(m15464l(), m15463m());
        }
        if (z4) {
            if (z5) {
                throw C2940j.m15749a();
            }
            AbstractC3012a.m15462n(m15466j(), m15463m());
        }
        if (z5) {
            AbstractC3012a.m15469g(m15466j(), m15465k());
        }
    }

    /* renamed from: s */
    private static boolean m15449s(C3015d c3015d, C3015d c3015d2) {
        int m15459a = (c3015d.m15459a() + (c3015d2.m15459a() * 16)) % 79;
        int m15455c = (c3015d.m15453d().m15455c() * 9) + c3015d2.m15453d().m15455c();
        if (m15455c > 72) {
            m15455c--;
        }
        if (m15455c > 8) {
            m15455c--;
        }
        return m15459a == m15455c;
    }

    /* renamed from: t */
    private static C2945o m15448t(C3015d c3015d, C3015d c3015d2) {
        String valueOf = String.valueOf((c3015d.m15458b() * 4537077) + c3015d2.m15458b());
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - valueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(valueOf);
        int i = 0;
        for (int i2 = 0; i2 < 13; i2++) {
            int charAt = sb.charAt(i2) - '0';
            if ((i2 & 1) == 0) {
                charAt *= 3;
            }
            i += charAt;
        }
        int i3 = 10 - (i % 10);
        if (i3 == 10) {
            i3 = 0;
        }
        sb.append(i3);
        C2947q[] m15457a = c3015d.m15453d().m15457a();
        C2947q[] m15457a2 = c3015d2.m15453d().m15457a();
        return new C2945o(sb.toString(), null, new C2947q[]{m15457a[0], m15457a[1], m15457a2[0], m15457a2[1]}, EnumC2931a.RSS_14);
    }

    /* renamed from: u */
    private C3013b m15447u(C2957a c2957a, C3014c c3014c, boolean z) {
        int[] m15468h = m15468h();
        for (int i = 0; i < m15468h.length; i++) {
            m15468h[i] = 0;
        }
        int[] m15456b = c3014c.m15456b();
        if (z) {
            AbstractC3005k.m15494f(c2957a, m15456b[0], m15468h);
        } else {
            AbstractC3005k.m15495e(c2957a, m15456b[1] + 1, m15468h);
            int i2 = 0;
            for (int length = m15468h.length - 1; i2 < length; length--) {
                int i3 = m15468h[i2];
                m15468h[i2] = m15468h[length];
                m15468h[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float m15621d = C2969a.m15621d(m15468h) / i4;
        int[] m15464l = m15464l();
        int[] m15466j = m15466j();
        float[] m15463m = m15463m();
        float[] m15465k = m15465k();
        for (int i5 = 0; i5 < m15468h.length; i5++) {
            float f = m15468h[i5] / m15621d;
            int i6 = (int) (0.5f + f);
            if (i6 <= 0) {
                i6 = 1;
            } else if (i6 > 8) {
                i6 = 8;
            }
            int i7 = i5 / 2;
            if ((i5 & 1) == 0) {
                m15464l[i7] = i6;
                m15463m[i7] = f - i6;
            } else {
                m15466j[i7] = i6;
                m15465k[i7] = f - i6;
            }
        }
        m15450r(z, i4);
        int i8 = 0;
        int i9 = 0;
        for (int length2 = m15464l.length - 1; length2 >= 0; length2--) {
            i8 = (i8 * 9) + m15464l[length2];
            i9 += m15464l[length2];
        }
        int i10 = 0;
        int i11 = 0;
        for (int length3 = m15466j.length - 1; length3 >= 0; length3--) {
            i10 = (i10 * 9) + m15466j[length3];
            i11 += m15466j[length3];
        }
        int i12 = i8 + (i10 * 3);
        if (!z) {
            if ((i11 & 1) != 0 || i11 > 10 || i11 < 4) {
                throw C2940j.m15749a();
            }
            int i13 = (10 - i11) / 2;
            int i14 = f12675l[i13];
            return new C3013b((C3017f.m15442b(m15466j, 9 - i14, false) * f12671h[i13]) + C3017f.m15442b(m15464l, i14, true) + f12673j[i13], i12);
        } else if ((i9 & 1) != 0 || i9 > 12 || i9 < 4) {
            throw C2940j.m15749a();
        } else {
            int i15 = (12 - i9) / 2;
            int i16 = f12674k[i15];
            return new C3013b((C3017f.m15442b(m15464l, i16, false) * f12670g[i15]) + C3017f.m15442b(m15466j, 9 - i16, true) + f12672i[i15], i12);
        }
    }

    /* renamed from: v */
    private C3015d m15446v(C2957a c2957a, boolean z, int i, Map<EnumC2935e, ?> map) {
        try {
            int[] m15445w = m15445w(c2957a, z);
            C3014c m15444x = m15444x(c2957a, i, z, m15445w);
            AbstractC2948r abstractC2948r = map == null ? null : (AbstractC2948r) map.get(EnumC2935e.NEED_RESULT_POINT_CALLBACK);
            if (abstractC2948r != null) {
                float f = (m15445w[0] + m15445w[1]) / 2.0f;
                if (z) {
                    f = (c2957a.m15687k() - 1) - f;
                }
                abstractC2948r.m15732a(new C2947q(f, i));
            }
            C3013b m15447u = m15447u(c2957a, m15444x, true);
            C3013b m15447u2 = m15447u(c2957a, m15444x, false);
            return new C3015d((m15447u.m15458b() * 1597) + m15447u2.m15458b(), m15447u.m15459a() + (m15447u2.m15459a() * 4), m15444x);
        } catch (C2940j unused) {
            return null;
        }
    }

    /* renamed from: w */
    private int[] m15445w(C2957a c2957a, boolean z) {
        int[] m15467i = m15467i();
        m15467i[0] = 0;
        m15467i[1] = 0;
        m15467i[2] = 0;
        m15467i[3] = 0;
        int m15687k = c2957a.m15687k();
        int i = 0;
        boolean z2 = false;
        while (i < m15687k) {
            z2 = !c2957a.m15691g(i);
            if (z == z2) {
                break;
            }
            i++;
        }
        int i2 = i;
        int i3 = 0;
        while (i < m15687k) {
            if (c2957a.m15691g(i) != z2) {
                m15467i[i3] = m15467i[i3] + 1;
            } else {
                if (i3 != 3) {
                    i3++;
                } else if (AbstractC3012a.m15461o(m15467i)) {
                    return new int[]{i2, i};
                } else {
                    i2 += m15467i[0] + m15467i[1];
                    m15467i[0] = m15467i[2];
                    m15467i[1] = m15467i[3];
                    m15467i[2] = 0;
                    m15467i[3] = 0;
                    i3--;
                }
                m15467i[i3] = 1;
                z2 = !z2;
            }
            i++;
        }
        throw C2940j.m15749a();
    }

    /* renamed from: x */
    private C3014c m15444x(C2957a c2957a, int i, boolean z, int[] iArr) {
        int i2;
        int i3;
        boolean m15691g = c2957a.m15691g(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && m15691g != c2957a.m15691g(i4)) {
            i4--;
        }
        int i5 = i4 + 1;
        int[] m15467i = m15467i();
        System.arraycopy(m15467i, 0, m15467i, 1, m15467i.length - 1);
        m15467i[0] = iArr[0] - i5;
        int m15460p = AbstractC3012a.m15460p(m15467i, f12676m);
        int i6 = iArr[1];
        if (z) {
            i2 = (c2957a.m15687k() - 1) - i6;
            i3 = (c2957a.m15687k() - 1) - i5;
        } else {
            i2 = i6;
            i3 = i5;
        }
        return new C3014c(m15460p, new int[]{i5, iArr[1]}, i3, i2, i);
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3005k
    /* renamed from: b */
    public C2945o mo15424b(int i, C2957a c2957a, Map<EnumC2935e, ?> map) {
        m15451q(this.f12677n, m15446v(c2957a, false, i, map));
        c2957a.m15683p();
        m15451q(this.f12678o, m15446v(c2957a, true, i, map));
        c2957a.m15683p();
        for (C3015d c3015d : this.f12677n) {
            if (c3015d.m15454c() > 1) {
                for (C3015d c3015d2 : this.f12678o) {
                    if (c3015d2.m15454c() > 1 && m15449s(c3015d, c3015d2)) {
                        return m15448t(c3015d, c3015d2);
                    }
                }
                continue;
            }
        }
        throw C2940j.m15749a();
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3005k, p063c.p118i.p195d.AbstractC2943m
    public void reset() {
        this.f12677n.clear();
        this.f12678o.clear();
    }
}
