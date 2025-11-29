package p063c.p120j.p197d.p209x.p210r;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p063c.p120j.p197d.AbstractC2972r;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2981a;
import p063c.p120j.p197d.p201u.p202m.C2993a;
import p063c.p120j.p197d.p209x.AbstractC3029k;

/* renamed from: c.j.d.x.r.e */
/* loaded from: classes.dex */
public final class C3040e extends AbstractC3036a {

    /* renamed from: g */
    private static final int[] f12698g = {1, 10, 34, 70, 126};

    /* renamed from: h */
    private static final int[] f12699h = {4, 20, 48, 81};

    /* renamed from: i */
    private static final int[] f12700i = {0, 161, 961, 2015, 2715};

    /* renamed from: j */
    private static final int[] f12701j = {0, 336, 1036, 1516};

    /* renamed from: k */
    private static final int[] f12702k = {8, 6, 4, 3, 1};

    /* renamed from: l */
    private static final int[] f12703l = {2, 4, 6, 8};

    /* renamed from: m */
    private static final int[][] f12704m = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: n */
    private final List<C3039d> f12705n = new ArrayList();

    /* renamed from: o */
    private final List<C3039d> f12706o = new ArrayList();

    /* renamed from: q */
    private static void m16458q(Collection<C3039d> collection, C3039d c3039d) {
        if (c3039d == null) {
            return;
        }
        boolean z = false;
        Iterator<C3039d> it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C3039d next = it.next();
            if (next.m16465b() == c3039d.m16465b()) {
                next.m16459e();
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        collection.add(c3039d);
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
    private void m16457r(boolean z, int i) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int m16628d = C2993a.m16628d(m16471l());
        int m16628d2 = C2993a.m16628d(m16473j());
        boolean z6 = false;
        boolean z7 = true;
        if (z) {
            if (m16628d > 12) {
                z2 = false;
                z3 = true;
            } else {
                z2 = m16628d < 4;
                z3 = false;
            }
            if (m16628d2 <= 12) {
            }
            z4 = false;
            z5 = true;
        } else {
            if (m16628d > 11) {
                z2 = false;
                z3 = true;
            } else {
                z2 = m16628d < 5;
                z3 = false;
            }
            if (m16628d2 <= 10) {
            }
            z4 = false;
            z5 = true;
        }
        int i2 = (m16628d + m16628d2) - i;
        boolean z8 = (m16628d & 1) == z;
        if ((m16628d2 & 1) == 1) {
            z6 = true;
        }
        if (i2 == 1) {
            if (z8) {
                if (z6) {
                    throw C2964j.m16756a();
                }
                z7 = z2;
                z3 = true;
            } else if (!z6) {
                throw C2964j.m16756a();
            } else {
                z7 = z2;
                z5 = true;
            }
        } else if (i2 == -1) {
            if (z8) {
                if (z6) {
                    throw C2964j.m16756a();
                }
            } else if (!z6) {
                throw C2964j.m16756a();
            } else {
                z7 = z2;
                z4 = true;
            }
        } else if (i2 != 0) {
            throw C2964j.m16756a();
        } else {
            if (z8) {
                if (!z6) {
                    throw C2964j.m16756a();
                }
                if (m16628d >= m16628d2) {
                    z7 = z2;
                    z4 = true;
                    z3 = true;
                }
                z5 = true;
            } else if (z6) {
                throw C2964j.m16756a();
            } else {
                z7 = z2;
            }
        }
        if (z7) {
            if (z3) {
                throw C2964j.m16756a();
            }
            AbstractC3036a.m16469n(m16471l(), m16470m());
        }
        if (z3) {
            AbstractC3036a.m16476g(m16471l(), m16470m());
        }
        if (z4) {
            if (z5) {
                throw C2964j.m16756a();
            }
            AbstractC3036a.m16469n(m16473j(), m16470m());
        }
        if (z5) {
            AbstractC3036a.m16476g(m16473j(), m16472k());
        }
    }

    /* renamed from: s */
    private static boolean m16456s(C3039d c3039d, C3039d c3039d2) {
        int m16466a = (c3039d.m16466a() + (c3039d2.m16466a() * 16)) % 79;
        int m16462c = (c3039d.m16460d().m16462c() * 9) + c3039d2.m16460d().m16462c();
        if (m16462c > 72) {
            m16462c--;
        }
        if (m16462c > 8) {
            m16462c--;
        }
        return m16466a == m16462c;
    }

    /* renamed from: t */
    private static C2969o m16455t(C3039d c3039d, C3039d c3039d2) {
        String valueOf = String.valueOf((c3039d.m16465b() * 4537077) + c3039d2.m16465b());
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
        C2971q[] m16464a = c3039d.m16460d().m16464a();
        C2971q[] m16464a2 = c3039d2.m16460d().m16464a();
        return new C2969o(sb.toString(), null, new C2971q[]{m16464a[0], m16464a[1], m16464a2[0], m16464a2[1]}, EnumC2955a.RSS_14);
    }

    /* renamed from: u */
    private C3037b m16454u(C2981a c2981a, C3038c c3038c, boolean z) {
        int[] m16475h = m16475h();
        for (int i = 0; i < m16475h.length; i++) {
            m16475h[i] = 0;
        }
        int[] m16463b = c3038c.m16463b();
        if (z) {
            AbstractC3029k.m16501f(c2981a, m16463b[0], m16475h);
        } else {
            AbstractC3029k.m16502e(c2981a, m16463b[1] + 1, m16475h);
            int i2 = 0;
            for (int length = m16475h.length - 1; i2 < length; length--) {
                int i3 = m16475h[i2];
                m16475h[i2] = m16475h[length];
                m16475h[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float m16628d = C2993a.m16628d(m16475h) / i4;
        int[] m16471l = m16471l();
        int[] m16473j = m16473j();
        float[] m16470m = m16470m();
        float[] m16472k = m16472k();
        for (int i5 = 0; i5 < m16475h.length; i5++) {
            float f = m16475h[i5] / m16628d;
            int i6 = (int) (0.5f + f);
            if (i6 <= 0) {
                i6 = 1;
            } else if (i6 > 8) {
                i6 = 8;
            }
            int i7 = i5 / 2;
            if ((i5 & 1) == 0) {
                m16471l[i7] = i6;
                m16470m[i7] = f - i6;
            } else {
                m16473j[i7] = i6;
                m16472k[i7] = f - i6;
            }
        }
        m16457r(z, i4);
        int i8 = 0;
        int i9 = 0;
        for (int length2 = m16471l.length - 1; length2 >= 0; length2--) {
            i8 = (i8 * 9) + m16471l[length2];
            i9 += m16471l[length2];
        }
        int i10 = 0;
        int i11 = 0;
        for (int length3 = m16473j.length - 1; length3 >= 0; length3--) {
            i10 = (i10 * 9) + m16473j[length3];
            i11 += m16473j[length3];
        }
        int i12 = i8 + (i10 * 3);
        if (!z) {
            if ((i11 & 1) != 0 || i11 > 10 || i11 < 4) {
                throw C2964j.m16756a();
            }
            int i13 = (10 - i11) / 2;
            int i14 = f12703l[i13];
            return new C3037b((C3041f.m16449b(m16473j, 9 - i14, false) * f12699h[i13]) + C3041f.m16449b(m16471l, i14, true) + f12701j[i13], i12);
        } else if ((i9 & 1) != 0 || i9 > 12 || i9 < 4) {
            throw C2964j.m16756a();
        } else {
            int i15 = (12 - i9) / 2;
            int i16 = f12702k[i15];
            return new C3037b((C3041f.m16449b(m16471l, i16, false) * f12698g[i15]) + C3041f.m16449b(m16473j, 9 - i16, true) + f12700i[i15], i12);
        }
    }

    /* renamed from: v */
    private C3039d m16453v(C2981a c2981a, boolean z, int i, Map<EnumC2959e, ?> map) {
        try {
            int[] m16452w = m16452w(c2981a, z);
            C3038c m16451x = m16451x(c2981a, i, z, m16452w);
            AbstractC2972r abstractC2972r = map == null ? null : (AbstractC2972r) map.get(EnumC2959e.NEED_RESULT_POINT_CALLBACK);
            if (abstractC2972r != null) {
                float f = (m16452w[0] + m16452w[1]) / 2.0f;
                if (z) {
                    f = (c2981a.m16694k() - 1) - f;
                }
                abstractC2972r.m16739a(new C2971q(f, i));
            }
            C3037b m16454u = m16454u(c2981a, m16451x, true);
            C3037b m16454u2 = m16454u(c2981a, m16451x, false);
            return new C3039d((m16454u.m16465b() * 1597) + m16454u2.m16465b(), m16454u.m16466a() + (m16454u2.m16466a() * 4), m16451x);
        } catch (C2964j unused) {
            return null;
        }
    }

    /* renamed from: w */
    private int[] m16452w(C2981a c2981a, boolean z) {
        int[] m16474i = m16474i();
        m16474i[0] = 0;
        m16474i[1] = 0;
        m16474i[2] = 0;
        m16474i[3] = 0;
        int m16694k = c2981a.m16694k();
        int i = 0;
        boolean z2 = false;
        while (i < m16694k) {
            z2 = !c2981a.m16698g(i);
            if (z == z2) {
                break;
            }
            i++;
        }
        int i2 = i;
        int i3 = 0;
        while (i < m16694k) {
            if (c2981a.m16698g(i) != z2) {
                m16474i[i3] = m16474i[i3] + 1;
            } else {
                if (i3 != 3) {
                    i3++;
                } else if (AbstractC3036a.m16468o(m16474i)) {
                    return new int[]{i2, i};
                } else {
                    i2 += m16474i[0] + m16474i[1];
                    m16474i[0] = m16474i[2];
                    m16474i[1] = m16474i[3];
                    m16474i[2] = 0;
                    m16474i[3] = 0;
                    i3--;
                }
                m16474i[i3] = 1;
                z2 = !z2;
            }
            i++;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: x */
    private C3038c m16451x(C2981a c2981a, int i, boolean z, int[] iArr) {
        int i2;
        int i3;
        boolean m16698g = c2981a.m16698g(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && m16698g != c2981a.m16698g(i4)) {
            i4--;
        }
        int i5 = i4 + 1;
        int[] m16474i = m16474i();
        System.arraycopy(m16474i, 0, m16474i, 1, m16474i.length - 1);
        m16474i[0] = iArr[0] - i5;
        int m16467p = AbstractC3036a.m16467p(m16474i, f12704m);
        int i6 = iArr[1];
        if (z) {
            i2 = (c2981a.m16694k() - 1) - i6;
            i3 = (c2981a.m16694k() - 1) - i5;
        } else {
            i2 = i6;
            i3 = i5;
        }
        return new C3038c(m16467p, new int[]{i5, iArr[1]}, i3, i2, i);
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k
    /* renamed from: b */
    public C2969o mo16431b(int i, C2981a c2981a, Map<EnumC2959e, ?> map) {
        m16458q(this.f12705n, m16453v(c2981a, false, i, map));
        c2981a.m16690p();
        m16458q(this.f12706o, m16453v(c2981a, true, i, map));
        c2981a.m16690p();
        for (C3039d c3039d : this.f12705n) {
            if (c3039d.m16461c() > 1) {
                for (C3039d c3039d2 : this.f12706o) {
                    if (c3039d2.m16461c() > 1 && m16456s(c3039d, c3039d2)) {
                        return m16455t(c3039d, c3039d2);
                    }
                }
                continue;
            }
        }
        throw C2964j.m16756a();
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k, p063c.p120j.p197d.AbstractC2967m
    public void reset() {
        this.f12705n.clear();
        this.f12706o.clear();
    }
}
