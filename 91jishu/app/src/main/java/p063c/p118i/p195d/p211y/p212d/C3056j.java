package p063c.p118i.p195d.p211y.p212d;

import java.lang.reflect.Array;
import java.util.ArrayList;
import p063c.p118i.p195d.C2934d;
import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.p199u.C2958b;
import p063c.p118i.p195d.p199u.C2961e;
import p063c.p118i.p195d.p199u.p200m.C2969a;
import p063c.p118i.p195d.p211y.C3042a;
import p063c.p118i.p195d.p211y.p212d.p213k.C3057a;

/* renamed from: c.i.d.y.d.j */
/* loaded from: classes.dex */
public final class C3056j {

    /* renamed from: a */
    private static final C3057a f12765a = new C3057a();

    /* renamed from: a */
    private static C3047c m15274a(C3054h c3054h) {
        int[] m15283j;
        if (c3054h == null || (m15283j = c3054h.m15283j()) == null) {
            return null;
        }
        int m15259p = m15259p(m15283j);
        int i = 0;
        int i2 = 0;
        for (int i3 : m15283j) {
            i2 += m15259p - i3;
            if (i3 > 0) {
                break;
            }
        }
        C3048d[] m15289d = c3054h.m15289d();
        for (int i4 = 0; i2 > 0 && m15289d[i4] == null; i4++) {
            i2--;
        }
        for (int length = m15283j.length - 1; length >= 0; length--) {
            i += m15259p - m15283j[length];
            if (m15283j[length] > 0) {
                break;
            }
        }
        for (int length2 = m15289d.length - 1; i > 0 && m15289d[length2] == null; length2--) {
            i--;
        }
        return c3054h.m15292a().m15336a(i2, i, c3054h.m15282k());
    }

    /* renamed from: b */
    private static void m15273b(C3052f c3052f, C3046b[][] c3046bArr) {
        C3046b c3046b = c3046bArr[0][1];
        int[] m15338a = c3046b.m15338a();
        int m15300j = (c3052f.m15300j() * c3052f.m15298l()) - m15257r(c3052f.m15299k());
        if (m15338a.length != 0) {
            if (m15338a[0] == m15300j) {
                return;
            }
            c3046b.m15337b(m15300j);
        } else if (m15300j <= 0 || m15300j > 928) {
            throw C2940j.m15749a();
        } else {
            c3046b.m15337b(m15300j);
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
    private static int m15272c(C2958b c2958b, int i, int i2, boolean z, int i3, int i4) {
        int i5 = z ? -1 : 1;
        int i6 = i3;
        for (int i7 = 0; i7 < 2; i7++) {
            while (true) {
                if (!z) {
                    if (i6 >= i2) {
                        break;
                    }
                    if (z != c2958b.m15675d(i6, i4)) {
                        break;
                    }
                } else {
                    if (i6 < i) {
                        break;
                    }
                    if (z != c2958b.m15675d(i6, i4)) {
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
    private static boolean m15271d(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    /* renamed from: e */
    private static int m15270e(int[] iArr, int[] iArr2, int i) {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return f12765a.m15251a(iArr, i, iArr2);
        }
        throw C2934d.m15759a();
    }

    /* renamed from: f */
    private static C3046b[][] m15269f(C3052f c3052f) {
        C3053g[] m15295o;
        C3048d[] m15289d;
        int m15324c;
        C3046b[][] c3046bArr = (C3046b[][]) Array.newInstance(C3046b.class, c3052f.m15298l(), c3052f.m15300j() + 2);
        for (int i = 0; i < c3046bArr.length; i++) {
            for (int i2 = 0; i2 < c3046bArr[i].length; i2++) {
                c3046bArr[i][i2] = new C3046b();
            }
        }
        int i3 = 0;
        for (C3053g c3053g : c3052f.m15295o()) {
            if (c3053g != null) {
                for (C3048d c3048d : c3053g.m15289d()) {
                    if (c3048d != null && (m15324c = c3048d.m15324c()) >= 0 && m15324c < c3046bArr.length) {
                        c3046bArr[m15324c][i3].m15337b(c3048d.m15322e());
                    }
                }
            }
            i3++;
        }
        return c3046bArr;
    }

    /* renamed from: g */
    private static C2961e m15268g(C3052f c3052f) {
        C3046b[][] m15269f = m15269f(c3052f);
        m15273b(c3052f, m15269f);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[c3052f.m15298l() * c3052f.m15300j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < c3052f.m15298l(); i++) {
            int i2 = 0;
            while (i2 < c3052f.m15300j()) {
                int i3 = i2 + 1;
                int[] m15338a = m15269f[i][i3].m15338a();
                int m15300j = (c3052f.m15300j() * i) + i2;
                if (m15338a.length == 0) {
                    arrayList.add(Integer.valueOf(m15300j));
                } else if (m15338a.length == 1) {
                    iArr[m15300j] = m15338a[0];
                } else {
                    arrayList3.add(Integer.valueOf(m15300j));
                    arrayList2.add(m15338a);
                }
                i2 = i3;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = (int[]) arrayList2.get(i4);
        }
        return m15267h(c3052f.m15299k(), iArr, C3042a.m15361b(arrayList), C3042a.m15361b(arrayList3), iArr2);
    }

    /* renamed from: h */
    private static C2961e m15267h(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) {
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
                    return m15265j(iArr, i, iArr2);
                } catch (C2934d unused) {
                    if (length == 0) {
                        throw C2934d.m15759a();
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
                                throw C2934d.m15759a();
                            }
                            i5++;
                        }
                    }
                    i2 = i3;
                }
            } else {
                throw C2934d.m15759a();
            }
        }
    }

    /* renamed from: i */
    public static C2961e m15266i(C2958b c2958b, C2947q c2947q, C2947q c2947q2, C2947q c2947q3, C2947q c2947q4, int i, int i2) {
        int i3;
        int i4;
        int i5;
        C3054h c3054h = null;
        C3054h c3054h2 = null;
        C3052f c3052f = null;
        C3047c c3047c = new C3047c(c2958b, c2947q, c2947q2, c2947q3, c2947q4);
        for (int i6 = 0; i6 < 2; i6++) {
            if (c2947q != null) {
                c3054h = m15256s(c2958b, c3047c, c2947q, true, i, i2);
            }
            if (c2947q3 != null) {
                c3054h2 = m15256s(c2958b, c3047c, c2947q3, false, i, i2);
            }
            c3052f = m15253v(c3054h, c3054h2);
            if (c3052f == null) {
                throw C2940j.m15749a();
            }
            if (i6 != 0 || c3052f.m15297m() == null || (c3052f.m15297m().m15330g() >= c3047c.m15330g() && c3052f.m15297m().m15332e() <= c3047c.m15332e())) {
                c3052f.m15294p(c3047c);
                break;
            }
            c3047c = c3052f.m15297m();
        }
        int m15300j = c3052f.m15300j() + 1;
        c3052f.m15293q(0, c3054h);
        c3052f.m15293q(m15300j, c3054h2);
        boolean z = c3054h != null;
        int i7 = i;
        int i8 = i2;
        for (int i9 = 1; i9 <= m15300j; i9++) {
            int i10 = z ? i9 : m15300j - i9;
            if (c3052f.m15296n(i10) == null) {
                C3053g c3054h3 = (i10 == 0 || i10 == m15300j) ? new C3054h(c3047c, i10 == 0) : new C3053g(c3047c);
                c3052f.m15293q(i10, c3054h3);
                int i11 = -1;
                int m15330g = c3047c.m15330g();
                int i12 = -1;
                while (m15330g <= c3047c.m15332e()) {
                    int m15255t = m15255t(c3052f, i10, m15330g, z);
                    if (m15255t >= 0 && m15255t <= c3047c.m15333d()) {
                        i5 = m15255t;
                    } else if (i12 != i11) {
                        i5 = i12;
                    } else {
                        i3 = i12;
                        i4 = m15330g;
                        i12 = i3;
                        m15330g = i4 + 1;
                        i11 = -1;
                    }
                    i3 = i12;
                    int i13 = m15330g;
                    C3048d m15264k = m15264k(c2958b, c3047c.m15331f(), c3047c.m15333d(), z, i5, i13, i7, i8);
                    i4 = i13;
                    if (m15264k != null) {
                        c3054h3.m15287f(i4, m15264k);
                        i7 = Math.min(i7, m15264k.m15321f());
                        i8 = Math.max(i8, m15264k.m15321f());
                        i12 = i5;
                        m15330g = i4 + 1;
                        i11 = -1;
                    }
                    i12 = i3;
                    m15330g = i4 + 1;
                    i11 = -1;
                }
            }
        }
        return m15268g(c3052f);
    }

    /* renamed from: j */
    private static C2961e m15265j(int[] iArr, int i, int[] iArr2) {
        if (iArr.length != 0) {
            int i2 = 1 << (i + 1);
            int m15270e = m15270e(iArr, iArr2, i2);
            m15252w(iArr, i2);
            C2961e m15315b = C3049e.m15315b(iArr, String.valueOf(i));
            m15315b.m15649k(Integer.valueOf(m15270e));
            m15315b.m15650j(Integer.valueOf(iArr2.length));
            return m15315b;
        }
        throw C2937g.m15758a();
    }

    /* renamed from: k */
    private static C3048d m15264k(C2958b c2958b, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int m15276d;
        int m15362a;
        int m15272c = m15272c(c2958b, i, i2, z, i3, i4);
        int[] m15258q = m15258q(c2958b, i, i2, z, m15272c, i4);
        if (m15258q == null) {
            return null;
        }
        int m15621d = C2969a.m15621d(m15258q);
        if (z) {
            i7 = m15272c + m15621d;
        } else {
            for (int i8 = 0; i8 < m15258q.length / 2; i8++) {
                int i9 = m15258q[i8];
                m15258q[i8] = m15258q[(m15258q.length - 1) - i8];
                m15258q[(m15258q.length - 1) - i8] = i9;
            }
            m15272c -= m15621d;
            i7 = m15272c;
        }
        if (!m15271d(m15621d, i5, i6) || (m15362a = C3042a.m15362a((m15276d = C3055i.m15276d(m15258q)))) == -1) {
            return null;
        }
        return new C3048d(m15272c, i7, m15261n(m15276d), m15362a);
    }

    /* renamed from: l */
    private static C3045a m15263l(C3054h c3054h, C3054h c3054h2) {
        C3045a m15284i;
        C3045a m15284i2;
        if (c3054h == null || (m15284i = c3054h.m15284i()) == null) {
            if (c3054h2 != null) {
                return c3054h2.m15284i();
            }
            return null;
        } else if (c3054h2 != null && (m15284i2 = c3054h2.m15284i()) != null && m15284i.m15343a() != m15284i2.m15343a() && m15284i.m15342b() != m15284i2.m15342b() && m15284i.m15341c() != m15284i2.m15341c()) {
            return null;
        } else {
            return m15284i;
        }
    }

    /* renamed from: m */
    private static int[] m15262m(int i) {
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
    private static int m15261n(int i) {
        return m15260o(m15262m(i));
    }

    /* renamed from: o */
    private static int m15260o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    /* renamed from: p */
    private static int m15259p(int[] iArr) {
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
    private static int[] m15258q(C2958b c2958b, int i, int i2, boolean z, int i3, int i4) {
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
                } else if (c2958b.m15675d(i3, i4) == z2) {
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
    private static int m15257r(int i) {
        return 2 << i;
    }

    /* renamed from: s */
    private static C3054h m15256s(C2958b c2958b, C3047c c3047c, C2947q c2947q, boolean z, int i, int i2) {
        C3054h c3054h = new C3054h(c3047c, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int m15735c = (int) c2947q.m15735c();
            for (int m15734d = (int) c2947q.m15734d(); m15734d <= c3047c.m15332e() && m15734d >= c3047c.m15330g(); m15734d += i4) {
                C3048d m15264k = m15264k(c2958b, 0, c2958b.m15669j(), z, m15735c, m15734d, i, i2);
                if (m15264k != null) {
                    c3054h.m15287f(m15734d, m15264k);
                    m15735c = z ? m15264k.m15323d() : m15264k.m15325b();
                }
            }
            i3++;
        }
        return c3054h;
    }

    /* renamed from: t */
    private static int m15255t(C3052f c3052f, int i, int i2, boolean z) {
        C3048d[] m15289d;
        int i3 = z ? 1 : -1;
        C3048d c3048d = null;
        int i4 = i - i3;
        if (m15254u(c3052f, i4)) {
            c3048d = c3052f.m15296n(i4).m15291b(i2);
        }
        if (c3048d != null) {
            return z ? c3048d.m15325b() : c3048d.m15323d();
        }
        C3048d m15290c = c3052f.m15296n(i).m15290c(i2);
        if (m15290c != null) {
            return z ? m15290c.m15323d() : m15290c.m15325b();
        }
        if (m15254u(c3052f, i4)) {
            m15290c = c3052f.m15296n(i4).m15290c(i2);
        }
        if (m15290c != null) {
            return z ? m15290c.m15325b() : m15290c.m15323d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (!m15254u(c3052f, i)) {
                C3047c m15297m = c3052f.m15297m();
                return z ? m15297m.m15331f() : m15297m.m15333d();
            }
            for (C3048d c3048d2 : c3052f.m15296n(i).m15289d()) {
                if (c3048d2 != null) {
                    return (z ? c3048d2.m15325b() : c3048d2.m15323d()) + (i3 * i5 * (c3048d2.m15325b() - c3048d2.m15323d()));
                }
            }
            i5++;
        }
    }

    /* renamed from: u */
    private static boolean m15254u(C3052f c3052f, int i) {
        return i >= 0 && i <= c3052f.m15300j() + 1;
    }

    /* renamed from: v */
    private static C3052f m15253v(C3054h c3054h, C3054h c3054h2) {
        C3045a m15263l;
        if ((c3054h == null && c3054h2 == null) || (m15263l = m15263l(c3054h, c3054h2)) == null) {
            return null;
        }
        return new C3052f(m15263l, C3047c.m15327j(m15274a(c3054h), m15274a(c3054h2)));
    }

    /* renamed from: w */
    private static void m15252w(int[] iArr, int i) {
        if (iArr.length >= 4) {
            int i2 = iArr[0];
            if (i2 > iArr.length) {
                throw C2937g.m15758a();
            }
            if (i2 != 0) {
                return;
            }
            if (i >= iArr.length) {
                throw C2937g.m15758a();
            }
            iArr[0] = iArr.length - i;
            return;
        }
        throw C2937g.m15758a();
    }
}
