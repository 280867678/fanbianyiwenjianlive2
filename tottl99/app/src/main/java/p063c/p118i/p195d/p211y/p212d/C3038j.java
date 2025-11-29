package p063c.p118i.p195d.p211y.p212d;

import java.lang.reflect.Array;
import java.util.ArrayList;
import p063c.p118i.p195d.C2916d;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.p199u.C2940b;
import p063c.p118i.p195d.p199u.C2943e;
import p063c.p118i.p195d.p199u.p200m.C2951a;
import p063c.p118i.p195d.p211y.C3024a;
import p063c.p118i.p195d.p211y.p212d.p213k.C3039a;

/* renamed from: c.i.d.y.d.j */
/* loaded from: classes.dex */
public final class C3038j {

    /* renamed from: a */
    private static final C3039a f12759a = new C3039a();

    /* renamed from: a */
    private static C3029c m14485a(C3036h c3036h) {
        int[] mo10412j;
        if (c3036h == null || (mo10412j = c3036h.mo10412j()) == null) {
            return null;
        }
        int m14500p = m14500p(mo10412j);
        int i = 0;
        int i2 = 0;
        for (int i3 : mo10412j) {
            i2 += m14500p - i3;
            if (i3 > 0) {
                break;
            }
        }
        C3030d[] mo10406d = c3036h.mo10406d();
        for (int i4 = 0; i2 > 0 && mo10406d[i4] == null; i4++) {
            i2--;
        }
        for (int length = mo10412j.length - 1; length >= 0; length--) {
            i += m14500p - mo10412j[length];
            if (mo10412j[length] > 0) {
                break;
            }
        }
        for (int length2 = mo10406d.length - 1; i > 0 && mo10406d[length2] == null; length2--) {
            i--;
        }
        return c3036h.mo10403a().mo10374a(i2, i, c3036h.mo10413k());
    }

    /* renamed from: b */
    private static void m14486b(C3034f c3034f, C3028b[][] c3028bArr) {
        C3028b c3028b = c3028bArr[0][1];
        int[] mo10372a = c3028b.mo10372a();
        int mo10394j = (c3034f.mo10394j() * c3034f.mo10396l()) - m14502r(c3034f.mo10395k());
        if (mo10372a.length != 0) {
            if (mo10372a[0] == mo10394j) {
                return;
            }
            c3028b.mo10373b(mo10394j);
        } else if (mo10394j <= 0 || mo10394j > 928) {
            throw C2922j.m13963a();
        } else {
            c3028b.mo10373b(mo10394j);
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
    private static int m14487c(C2940b c2940b, int i, int i2, boolean z, int i3, int i4) {
        int i5 = z ? -1 : 1;
        int i6 = i3;
        for (int i7 = 0; i7 < 2; i7++) {
            while (true) {
                if (!z) {
                    if (i6 >= i2) {
                        break;
                    }
                    if (z != c2940b.mo10189d(i6, i4)) {
                        break;
                    }
                } else {
                    if (i6 < i) {
                        break;
                    }
                    if (z != c2940b.mo10189d(i6, i4)) {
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
    private static boolean m14488d(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    /* renamed from: e */
    private static int m14489e(int[] iArr, int[] iArr2, int i) {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return f12759a.mo10414a(iArr, i, iArr2);
        }
        throw C2916d.m13950a();
    }

    /* renamed from: f */
    private static C3028b[][] m14490f(C3034f c3034f) {
        C3035g[] mo10399o;
        C3030d[] mo10406d;
        int mo10385c;
        C3028b[][] c3028bArr = (C3028b[][]) Array.newInstance(C3028b.class, c3034f.mo10396l(), c3034f.mo10394j() + 2);
        for (int i = 0; i < c3028bArr.length; i++) {
            for (int i2 = 0; i2 < c3028bArr[i].length; i2++) {
                c3028bArr[i][i2] = new C3028b();
            }
        }
        int i3 = 0;
        for (C3035g c3035g : c3034f.mo10399o()) {
            if (c3035g != null) {
                for (C3030d c3030d : c3035g.mo10406d()) {
                    if (c3030d != null && (mo10385c = c3030d.mo10385c()) >= 0 && mo10385c < c3028bArr.length) {
                        c3028bArr[mo10385c][i3].mo10373b(c3030d.mo10387e());
                    }
                }
            }
            i3++;
        }
        return c3028bArr;
    }

    /* renamed from: g */
    private static C2943e m14491g(C3034f c3034f) {
        C3028b[][] m14490f = m14490f(c3034f);
        m14486b(c3034f, m14490f);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[c3034f.mo10396l() * c3034f.mo10394j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < c3034f.mo10396l(); i++) {
            int i2 = 0;
            while (i2 < c3034f.mo10394j()) {
                int i3 = i2 + 1;
                int[] mo10372a = m14490f[i][i3].mo10372a();
                int mo10394j = (c3034f.mo10394j() * i) + i2;
                if (mo10372a.length == 0) {
                    arrayList.add(Integer.valueOf(mo10394j));
                } else if (mo10372a.length == 1) {
                    iArr[mo10394j] = mo10372a[0];
                } else {
                    arrayList3.add(Integer.valueOf(mo10394j));
                    arrayList2.add(mo10372a);
                }
                i2 = i3;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = (int[]) arrayList2.get(i4);
        }
        return m14492h(c3034f.mo10395k(), iArr, C3024a.m14397b(arrayList), C3024a.m14397b(arrayList3), iArr2);
    }

    /* renamed from: h */
    private static C2943e m14492h(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) {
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
                    return m14494j(iArr, i, iArr2);
                } catch (C2916d unused) {
                    if (length == 0) {
                        throw C2916d.m13950a();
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
                                throw C2916d.m13950a();
                            }
                            i5++;
                        }
                    }
                    i2 = i3;
                }
            } else {
                throw C2916d.m13950a();
            }
        }
    }

    /* renamed from: i */
    public static C2943e m14493i(C2940b c2940b, C2929q c2929q, C2929q c2929q2, C2929q c2929q3, C2929q c2929q4, int i, int i2) {
        int i3;
        int i4;
        int i5;
        C3036h c3036h = null;
        C3036h c3036h2 = null;
        C3034f c3034f = null;
        C3029c c3029c = new C3029c(c2940b, c2929q, c2929q2, c2929q3, c2929q4);
        for (int i6 = 0; i6 < 2; i6++) {
            if (c2929q != null) {
                c3036h = m14503s(c2940b, c3029c, c2929q, true, i, i2);
            }
            if (c2929q3 != null) {
                c3036h2 = m14503s(c2940b, c3029c, c2929q3, false, i, i2);
            }
            c3034f = m14506v(c3036h, c3036h2);
            if (c3034f == null) {
                throw C2922j.m13963a();
            }
            if (i6 != 0 || c3034f.mo10397m() == null || (c3034f.mo10397m().mo10380g() >= c3029c.mo10380g() && c3034f.mo10397m().mo10378e() <= c3029c.mo10378e())) {
                c3034f.mo10400p(c3029c);
                break;
            }
            c3029c = c3034f.mo10397m();
        }
        int mo10394j = c3034f.mo10394j() + 1;
        c3034f.mo10401q(0, c3036h);
        c3034f.mo10401q(mo10394j, c3036h2);
        boolean z = c3036h != null;
        int i7 = i;
        int i8 = i2;
        for (int i9 = 1; i9 <= mo10394j; i9++) {
            int i10 = z ? i9 : mo10394j - i9;
            if (c3034f.mo10398n(i10) == null) {
                C3035g c3036h3 = (i10 == 0 || i10 == mo10394j) ? new C3036h(c3029c, i10 == 0) : new C3035g(c3029c);
                c3034f.mo10401q(i10, c3036h3);
                int i11 = -1;
                int mo10380g = c3029c.mo10380g();
                int i12 = -1;
                while (mo10380g <= c3029c.mo10378e()) {
                    int m14504t = m14504t(c3034f, i10, mo10380g, z);
                    if (m14504t >= 0 && m14504t <= c3029c.mo10377d()) {
                        i5 = m14504t;
                    } else if (i12 != i11) {
                        i5 = i12;
                    } else {
                        i3 = i12;
                        i4 = mo10380g;
                        i12 = i3;
                        mo10380g = i4 + 1;
                        i11 = -1;
                    }
                    i3 = i12;
                    int i13 = mo10380g;
                    C3030d m14495k = m14495k(c2940b, c3029c.mo10379f(), c3029c.mo10377d(), z, i5, i13, i7, i8);
                    i4 = i13;
                    if (m14495k != null) {
                        c3036h3.mo10408f(i4, m14495k);
                        i7 = Math.min(i7, m14495k.mo10388f());
                        i8 = Math.max(i8, m14495k.mo10388f());
                        i12 = i5;
                        mo10380g = i4 + 1;
                        i11 = -1;
                    }
                    i12 = i3;
                    mo10380g = i4 + 1;
                    i11 = -1;
                }
            }
        }
        return m14491g(c3034f);
    }

    /* renamed from: j */
    private static C2943e m14494j(int[] iArr, int i, int[] iArr2) {
        if (iArr.length != 0) {
            int i2 = 1 << (i + 1);
            int m14489e = m14489e(iArr, iArr2, i2);
            m14507w(iArr, i2);
            C2943e m14444b = C3031e.m14444b(iArr, String.valueOf(i));
            m14444b.mo10219k(Integer.valueOf(m14489e));
            m14444b.mo10218j(Integer.valueOf(iArr2.length));
            return m14444b;
        }
        throw C2919g.m13951a();
    }

    /* renamed from: k */
    private static C3030d m14495k(C2940b c2940b, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int m14483d;
        int m14396a;
        int m14487c = m14487c(c2940b, i, i2, z, i3, i4);
        int[] m14501q = m14501q(c2940b, i, i2, z, m14487c, i4);
        if (m14501q == null) {
            return null;
        }
        int m14099d = C2951a.m14099d(m14501q);
        if (z) {
            i7 = m14487c + m14099d;
        } else {
            for (int i8 = 0; i8 < m14501q.length / 2; i8++) {
                int i9 = m14501q[i8];
                m14501q[i8] = m14501q[(m14501q.length - 1) - i8];
                m14501q[(m14501q.length - 1) - i8] = i9;
            }
            m14487c -= m14099d;
            i7 = m14487c;
        }
        if (!m14488d(m14099d, i5, i6) || (m14396a = C3024a.m14396a((m14483d = C3037i.m14483d(m14501q)))) == -1) {
            return null;
        }
        return new C3030d(m14487c, i7, m14498n(m14483d), m14396a);
    }

    /* renamed from: l */
    private static C3027a m14496l(C3036h c3036h, C3036h c3036h2) {
        C3027a mo10411i;
        C3027a mo10411i2;
        if (c3036h == null || (mo10411i = c3036h.mo10411i()) == null) {
            if (c3036h2 != null) {
                return c3036h2.mo10411i();
            }
            return null;
        } else if (c3036h2 != null && (mo10411i2 = c3036h2.mo10411i()) != null && mo10411i.mo10367a() != mo10411i2.mo10367a() && mo10411i.mo10368b() != mo10411i2.mo10368b() && mo10411i.mo10369c() != mo10411i2.mo10369c()) {
            return null;
        } else {
            return mo10411i;
        }
    }

    /* renamed from: m */
    private static int[] m14497m(int i) {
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
    private static int m14498n(int i) {
        return m14499o(m14497m(i));
    }

    /* renamed from: o */
    private static int m14499o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    /* renamed from: p */
    private static int m14500p(int[] iArr) {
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
    private static int[] m14501q(C2940b c2940b, int i, int i2, boolean z, int i3, int i4) {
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
                } else if (c2940b.mo10189d(i3, i4) == z2) {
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
    private static int m14502r(int i) {
        return 2 << i;
    }

    /* renamed from: s */
    private static C3036h m14503s(C2940b c2940b, C3029c c3029c, C2929q c2929q, boolean z, int i, int i2) {
        C3036h c3036h = new C3036h(c3029c, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int mo10150c = (int) c2929q.mo10150c();
            for (int mo10151d = (int) c2929q.mo10151d(); mo10151d <= c3029c.mo10378e() && mo10151d >= c3029c.mo10380g(); mo10151d += i4) {
                C3030d m14495k = m14495k(c2940b, 0, c2940b.mo10197j(), z, mo10150c, mo10151d, i, i2);
                if (m14495k != null) {
                    c3036h.mo10408f(mo10151d, m14495k);
                    mo10150c = z ? m14495k.mo10386d() : m14495k.mo10384b();
                }
            }
            i3++;
        }
        return c3036h;
    }

    /* renamed from: t */
    private static int m14504t(C3034f c3034f, int i, int i2, boolean z) {
        C3030d[] mo10406d;
        int i3 = z ? 1 : -1;
        C3030d c3030d = null;
        int i4 = i - i3;
        if (m14505u(c3034f, i4)) {
            c3030d = c3034f.mo10398n(i4).mo10404b(i2);
        }
        if (c3030d != null) {
            return z ? c3030d.mo10384b() : c3030d.mo10386d();
        }
        C3030d mo10405c = c3034f.mo10398n(i).mo10405c(i2);
        if (mo10405c != null) {
            return z ? mo10405c.mo10386d() : mo10405c.mo10384b();
        }
        if (m14505u(c3034f, i4)) {
            mo10405c = c3034f.mo10398n(i4).mo10405c(i2);
        }
        if (mo10405c != null) {
            return z ? mo10405c.mo10384b() : mo10405c.mo10386d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (!m14505u(c3034f, i)) {
                C3029c mo10397m = c3034f.mo10397m();
                return z ? mo10397m.mo10379f() : mo10397m.mo10377d();
            }
            for (C3030d c3030d2 : c3034f.mo10398n(i).mo10406d()) {
                if (c3030d2 != null) {
                    return (z ? c3030d2.mo10384b() : c3030d2.mo10386d()) + (i3 * i5 * (c3030d2.mo10384b() - c3030d2.mo10386d()));
                }
            }
            i5++;
        }
    }

    /* renamed from: u */
    private static boolean m14505u(C3034f c3034f, int i) {
        return i >= 0 && i <= c3034f.mo10394j() + 1;
    }

    /* renamed from: v */
    private static C3034f m14506v(C3036h c3036h, C3036h c3036h2) {
        C3027a m14496l;
        if ((c3036h == null && c3036h2 == null) || (m14496l = m14496l(c3036h, c3036h2)) == null) {
            return null;
        }
        return new C3034f(m14496l, C3029c.m14423j(m14485a(c3036h), m14485a(c3036h2)));
    }

    /* renamed from: w */
    private static void m14507w(int[] iArr, int i) {
        if (iArr.length >= 4) {
            int i2 = iArr[0];
            if (i2 > iArr.length) {
                throw C2919g.m13951a();
            }
            if (i2 != 0) {
                return;
            }
            if (i >= iArr.length) {
                throw C2919g.m13951a();
            }
            iArr[0] = iArr.length - i;
            return;
        }
        throw C2919g.m13951a();
    }
}
