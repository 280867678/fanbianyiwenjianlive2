package p063c.p120j.p197d.p213y.p214d;

import java.lang.reflect.Array;
import java.util.ArrayList;
import p063c.p120j.p197d.C2958d;
import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.p201u.C2982b;
import p063c.p120j.p197d.p201u.C2985e;
import p063c.p120j.p197d.p201u.p202m.C2993a;
import p063c.p120j.p197d.p213y.C3066a;
import p063c.p120j.p197d.p213y.p214d.p215k.C3081a;

/* renamed from: c.j.d.y.d.j */
/* loaded from: classes.dex */
public final class C3080j {

    /* renamed from: a */
    private static final C3081a f12793a = new C3081a();

    /* renamed from: a */
    private static C3071c m16281a(C3078h c3078h) {
        int[] m16290j;
        if (c3078h == null || (m16290j = c3078h.m16290j()) == null) {
            return null;
        }
        int m16266p = m16266p(m16290j);
        int i = 0;
        int i2 = 0;
        for (int i3 : m16290j) {
            i2 += m16266p - i3;
            if (i3 > 0) {
                break;
            }
        }
        C3072d[] m16296d = c3078h.m16296d();
        for (int i4 = 0; i2 > 0 && m16296d[i4] == null; i4++) {
            i2--;
        }
        for (int length = m16290j.length - 1; length >= 0; length--) {
            i += m16266p - m16290j[length];
            if (m16290j[length] > 0) {
                break;
            }
        }
        for (int length2 = m16296d.length - 1; i > 0 && m16296d[length2] == null; length2--) {
            i--;
        }
        return c3078h.m16299a().m16343a(i2, i, c3078h.m16289k());
    }

    /* renamed from: b */
    private static void m16280b(C3076f c3076f, C3070b[][] c3070bArr) {
        C3070b c3070b = c3070bArr[0][1];
        int[] m16345a = c3070b.m16345a();
        int m16307j = (c3076f.m16307j() * c3076f.m16305l()) - m16264r(c3076f.m16306k());
        if (m16345a.length != 0) {
            if (m16345a[0] == m16307j) {
                return;
            }
            c3070b.m16344b(m16307j);
        } else if (m16307j <= 0 || m16307j > 928) {
            throw C2964j.m16756a();
        } else {
            c3070b.m16344b(m16307j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0022, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0022, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0022, code lost:
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m16279c(C2982b c2982b, int i, int i2, boolean z, int i3, int i4) {
        int i5 = z ? -1 : 1;
        int i6 = i3;
        for (int i7 = 0; i7 < 2; i7++) {
            while (true) {
                if (!z) {
                    if (i6 >= i2) {
                        break;
                    }
                    if (z != c2982b.m16682d(i6, i4)) {
                        break;
                    }
                } else {
                    if (i6 < i) {
                        break;
                    }
                    if (z != c2982b.m16682d(i6, i4)) {
                        if (Math.abs(i3 - i6) > 2) {
                            return i3;
                        }
                        i6 += i5;
                    }
                }
            }
            i5 = -i5;
            z = !z;
        }
        return i6;
    }

    /* renamed from: d */
    private static boolean m16278d(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    /* renamed from: e */
    private static int m16277e(int[] iArr, int[] iArr2, int i) {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return f12793a.m16258a(iArr, i, iArr2);
        }
        throw C2958d.m16766a();
    }

    /* renamed from: f */
    private static C3070b[][] m16276f(C3076f c3076f) {
        C3077g[] m16302o;
        C3072d[] m16296d;
        int m16331c;
        C3070b[][] c3070bArr = (C3070b[][]) Array.newInstance(C3070b.class, c3076f.m16305l(), c3076f.m16307j() + 2);
        for (int i = 0; i < c3070bArr.length; i++) {
            for (int i2 = 0; i2 < c3070bArr[i].length; i2++) {
                c3070bArr[i][i2] = new C3070b();
            }
        }
        int i3 = 0;
        for (C3077g c3077g : c3076f.m16302o()) {
            if (c3077g != null) {
                for (C3072d c3072d : c3077g.m16296d()) {
                    if (c3072d != null && (m16331c = c3072d.m16331c()) >= 0 && m16331c < c3070bArr.length) {
                        c3070bArr[m16331c][i3].m16344b(c3072d.m16329e());
                    }
                }
            }
            i3++;
        }
        return c3070bArr;
    }

    /* renamed from: g */
    private static C2985e m16275g(C3076f c3076f) {
        C3070b[][] m16276f = m16276f(c3076f);
        m16280b(c3076f, m16276f);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[c3076f.m16305l() * c3076f.m16307j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < c3076f.m16305l(); i++) {
            int i2 = 0;
            while (i2 < c3076f.m16307j()) {
                int i3 = i2 + 1;
                int[] m16345a = m16276f[i][i3].m16345a();
                int m16307j = (c3076f.m16307j() * i) + i2;
                if (m16345a.length == 0) {
                    arrayList.add(Integer.valueOf(m16307j));
                } else if (m16345a.length == 1) {
                    iArr[m16307j] = m16345a[0];
                } else {
                    arrayList3.add(Integer.valueOf(m16307j));
                    arrayList2.add(m16345a);
                }
                i2 = i3;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = (int[]) arrayList2.get(i4);
        }
        return m16274h(c3076f.m16306k(), iArr, C3066a.m16368b(arrayList), C3066a.m16368b(arrayList3), iArr2);
    }

    /* renamed from: h */
    private static C2985e m16274h(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i2 = 100;
        while (true) {
            int i3 = i2 - 1;
            if (i2 > 0) {
                for (int i4 = 0; i4 < length; i4++) {
                    iArr[iArr3[i4]] = iArr4[i4][iArr5[i4]];
                }
                try {
                    return m16272j(iArr, i, iArr2);
                } catch (C2958d unused) {
                    if (length == 0) {
                        throw C2958d.m16766a();
                    }
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        } else if (iArr5[i5] < iArr4[i5].length - 1) {
                            iArr5[i5] = iArr5[i5] + 1;
                            break;
                        } else {
                            iArr5[i5] = 0;
                            if (i5 == length - 1) {
                                throw C2958d.m16766a();
                            }
                            i5++;
                        }
                    }
                    i2 = i3;
                }
            } else {
                throw C2958d.m16766a();
            }
        }
    }

    /* renamed from: i */
    public static C2985e m16273i(C2982b c2982b, C2971q c2971q, C2971q c2971q2, C2971q c2971q3, C2971q c2971q4, int i, int i2) {
        int i3;
        int i4;
        int i5;
        C3078h c3078h = null;
        C3078h c3078h2 = null;
        C3076f c3076f = null;
        C3071c c3071c = new C3071c(c2982b, c2971q, c2971q2, c2971q3, c2971q4);
        for (int i6 = 0; i6 < 2; i6++) {
            if (c2971q != null) {
                c3078h = m16263s(c2982b, c3071c, c2971q, true, i, i2);
            }
            if (c2971q3 != null) {
                c3078h2 = m16263s(c2982b, c3071c, c2971q3, false, i, i2);
            }
            c3076f = m16260v(c3078h, c3078h2);
            if (c3076f == null) {
                throw C2964j.m16756a();
            }
            if (i6 != 0 || c3076f.m16304m() == null || (c3076f.m16304m().m16337g() >= c3071c.m16337g() && c3076f.m16304m().m16339e() <= c3071c.m16339e())) {
                c3076f.m16301p(c3071c);
                break;
            }
            c3071c = c3076f.m16304m();
        }
        int m16307j = c3076f.m16307j() + 1;
        c3076f.m16300q(0, c3078h);
        c3076f.m16300q(m16307j, c3078h2);
        boolean z = c3078h != null;
        int i7 = i;
        int i8 = i2;
        for (int i9 = 1; i9 <= m16307j; i9++) {
            int i10 = z ? i9 : m16307j - i9;
            if (c3076f.m16303n(i10) == null) {
                C3077g c3078h3 = (i10 == 0 || i10 == m16307j) ? new C3078h(c3071c, i10 == 0) : new C3077g(c3071c);
                c3076f.m16300q(i10, c3078h3);
                int i11 = -1;
                int m16337g = c3071c.m16337g();
                int i12 = -1;
                while (m16337g <= c3071c.m16339e()) {
                    int m16262t = m16262t(c3076f, i10, m16337g, z);
                    if (m16262t >= 0 && m16262t <= c3071c.m16340d()) {
                        i5 = m16262t;
                    } else if (i12 != i11) {
                        i5 = i12;
                    } else {
                        i3 = i12;
                        i4 = m16337g;
                        i12 = i3;
                        m16337g = i4 + 1;
                        i11 = -1;
                    }
                    i3 = i12;
                    int i13 = m16337g;
                    C3072d m16271k = m16271k(c2982b, c3071c.m16338f(), c3071c.m16340d(), z, i5, i13, i7, i8);
                    i4 = i13;
                    if (m16271k != null) {
                        c3078h3.m16294f(i4, m16271k);
                        i7 = Math.min(i7, m16271k.m16328f());
                        i8 = Math.max(i8, m16271k.m16328f());
                        i12 = i5;
                        m16337g = i4 + 1;
                        i11 = -1;
                    }
                    i12 = i3;
                    m16337g = i4 + 1;
                    i11 = -1;
                }
            }
        }
        return m16275g(c3076f);
    }

    /* renamed from: j */
    private static C2985e m16272j(int[] iArr, int i, int[] iArr2) {
        if (iArr.length != 0) {
            int i2 = 1 << (i + 1);
            int m16277e = m16277e(iArr, iArr2, i2);
            m16259w(iArr, i2);
            C2985e m16322b = C3073e.m16322b(iArr, String.valueOf(i));
            m16322b.m16656k(Integer.valueOf(m16277e));
            m16322b.m16657j(Integer.valueOf(iArr2.length));
            return m16322b;
        }
        throw C2961g.m16765a();
    }

    /* renamed from: k */
    private static C3072d m16271k(C2982b c2982b, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int m16283d;
        int m16369a;
        int m16279c = m16279c(c2982b, i, i2, z, i3, i4);
        int[] m16265q = m16265q(c2982b, i, i2, z, m16279c, i4);
        if (m16265q == null) {
            return null;
        }
        int m16628d = C2993a.m16628d(m16265q);
        if (z) {
            i7 = m16279c + m16628d;
        } else {
            for (int i8 = 0; i8 < m16265q.length / 2; i8++) {
                int i9 = m16265q[i8];
                m16265q[i8] = m16265q[(m16265q.length - 1) - i8];
                m16265q[(m16265q.length - 1) - i8] = i9;
            }
            m16279c -= m16628d;
            i7 = m16279c;
        }
        if (!m16278d(m16628d, i5, i6) || (m16369a = C3066a.m16369a((m16283d = C3079i.m16283d(m16265q)))) == -1) {
            return null;
        }
        return new C3072d(m16279c, i7, m16268n(m16283d), m16369a);
    }

    /* renamed from: l */
    private static C3069a m16270l(C3078h c3078h, C3078h c3078h2) {
        C3069a m16291i;
        C3069a m16291i2;
        if (c3078h == null || (m16291i = c3078h.m16291i()) == null) {
            if (c3078h2 != null) {
                return c3078h2.m16291i();
            }
            return null;
        } else if (c3078h2 != null && (m16291i2 = c3078h2.m16291i()) != null && m16291i.m16350a() != m16291i2.m16350a() && m16291i.m16349b() != m16291i2.m16349b() && m16291i.m16348c() != m16291i2.m16348c()) {
            return null;
        } else {
            return m16291i;
        }
    }

    /* renamed from: m */
    private static int[] m16269m(int i) {
        int[] iArr = new int[8];
        int i2 = 0;
        int i3 = 7;
        while (true) {
            int i4 = i & 1;
            if (i4 != i2) {
                i3--;
                if (i3 < 0) {
                    return iArr;
                }
                i2 = i4;
            }
            iArr[i3] = iArr[i3] + 1;
            i >>= 1;
        }
    }

    /* renamed from: n */
    private static int m16268n(int i) {
        return m16267o(m16269m(i));
    }

    /* renamed from: o */
    private static int m16267o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    /* renamed from: p */
    private static int m16266p(int[] iArr) {
        int i = -1;
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027 A[EDGE_INSN: B:17:0x0027->B:18:0x0027 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int[] m16265q(C2982b c2982b, int i, int i2, boolean z, int i3, int i4) {
        int[] iArr = new int[8];
        int i5 = z ? 1 : -1;
        int i6 = 0;
        boolean z2 = z;
        while (true) {
            if (z) {
                if (i3 >= i2) {
                    break;
                }
                if (i6 < 8) {
                    break;
                } else if (c2982b.m16682d(i3, i4) == z2) {
                    iArr[i6] = iArr[i6] + 1;
                    i3 += i5;
                } else {
                    i6++;
                    z2 = !z2;
                }
            } else {
                if (i3 < i) {
                    break;
                }
                if (i6 < 8) {
                }
            }
        }
        if (i6 != 8) {
            if (z) {
                i = i2;
            }
            if (i3 != i || i6 != 7) {
                return null;
            }
        }
        return iArr;
    }

    /* renamed from: r */
    private static int m16264r(int i) {
        return 2 << i;
    }

    /* renamed from: s */
    private static C3078h m16263s(C2982b c2982b, C3071c c3071c, C2971q c2971q, boolean z, int i, int i2) {
        C3078h c3078h = new C3078h(c3071c, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int m16742c = (int) c2971q.m16742c();
            for (int m16741d = (int) c2971q.m16741d(); m16741d <= c3071c.m16339e() && m16741d >= c3071c.m16337g(); m16741d += i4) {
                C3072d m16271k = m16271k(c2982b, 0, c2982b.m16676j(), z, m16742c, m16741d, i, i2);
                if (m16271k != null) {
                    c3078h.m16294f(m16741d, m16271k);
                    m16742c = z ? m16271k.m16330d() : m16271k.m16332b();
                }
            }
            i3++;
        }
        return c3078h;
    }

    /* renamed from: t */
    private static int m16262t(C3076f c3076f, int i, int i2, boolean z) {
        C3072d[] m16296d;
        int i3 = z ? 1 : -1;
        C3072d c3072d = null;
        int i4 = i - i3;
        if (m16261u(c3076f, i4)) {
            c3072d = c3076f.m16303n(i4).m16298b(i2);
        }
        if (c3072d != null) {
            return z ? c3072d.m16332b() : c3072d.m16330d();
        }
        C3072d m16297c = c3076f.m16303n(i).m16297c(i2);
        if (m16297c != null) {
            return z ? m16297c.m16330d() : m16297c.m16332b();
        }
        if (m16261u(c3076f, i4)) {
            m16297c = c3076f.m16303n(i4).m16297c(i2);
        }
        if (m16297c != null) {
            return z ? m16297c.m16332b() : m16297c.m16330d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (!m16261u(c3076f, i)) {
                C3071c m16304m = c3076f.m16304m();
                return z ? m16304m.m16338f() : m16304m.m16340d();
            }
            for (C3072d c3072d2 : c3076f.m16303n(i).m16296d()) {
                if (c3072d2 != null) {
                    return (z ? c3072d2.m16332b() : c3072d2.m16330d()) + (i3 * i5 * (c3072d2.m16332b() - c3072d2.m16330d()));
                }
            }
            i5++;
        }
    }

    /* renamed from: u */
    private static boolean m16261u(C3076f c3076f, int i) {
        return i >= 0 && i <= c3076f.m16307j() + 1;
    }

    /* renamed from: v */
    private static C3076f m16260v(C3078h c3078h, C3078h c3078h2) {
        C3069a m16270l;
        if ((c3078h == null && c3078h2 == null) || (m16270l = m16270l(c3078h, c3078h2)) == null) {
            return null;
        }
        return new C3076f(m16270l, C3071c.m16334j(m16281a(c3078h), m16281a(c3078h2)));
    }

    /* renamed from: w */
    private static void m16259w(int[] iArr, int i) {
        if (iArr.length >= 4) {
            int i2 = iArr[0];
            if (i2 > iArr.length) {
                throw C2961g.m16765a();
            }
            if (i2 != 0) {
                return;
            }
            if (i >= iArr.length) {
                throw C2961g.m16765a();
            }
            iArr[0] = iArr.length - i;
            return;
        }
        throw C2961g.m16765a();
    }
}
