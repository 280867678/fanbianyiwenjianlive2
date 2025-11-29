package p063c.p118i.p195d.p207x.p208r;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2930r;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2939a;
import p063c.p118i.p195d.p199u.p200m.C2951a;
import p063c.p118i.p195d.p207x.AbstractC2987k;

/* renamed from: c.i.d.x.r.e */
/* loaded from: classes.dex */
public final class C2998e extends AbstractC2994a {

    /* renamed from: g */
    private static final int[] f12664g = {1, 10, 34, 70, 126};

    /* renamed from: h */
    private static final int[] f12665h = {4, 20, 48, 81};

    /* renamed from: i */
    private static final int[] f12666i = {0, 161, 961, 2015, 2715};

    /* renamed from: j */
    private static final int[] f12667j = {0, 336, 1036, 1516};

    /* renamed from: k */
    private static final int[] f12668k = {8, 6, 4, 3, 1};

    /* renamed from: l */
    private static final int[] f12669l = {2, 4, 6, 8};

    /* renamed from: m */
    private static final int[][] f12670m = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: n */
    private final List<C2997d> f12671n = new ArrayList();

    /* renamed from: o */
    private final List<C2997d> f12672o = new ArrayList();

    /* renamed from: q */
    private static void m14294q(Collection<C2997d> collection, C2997d c2997d) {
        if (c2997d == null) {
            return;
        }
        boolean z = false;
        Iterator<C2997d> it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C2997d next = it.next();
            if (next.mo10296b() == c2997d.mo10296b()) {
                next.mo10307e();
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        collection.add(c2997d);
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
    private void m14295r(boolean z, int i) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int m14099d = C2951a.m14099d(mo10293l());
        int m14099d2 = C2951a.m14099d(mo10291j());
        boolean z6 = false;
        boolean z7 = true;
        if (z) {
            if (m14099d > 12) {
                z2 = false;
                z3 = true;
            } else {
                z2 = m14099d < 4;
                z3 = false;
            }
            if (m14099d2 <= 12) {
            }
            z4 = false;
            z5 = true;
        } else {
            if (m14099d > 11) {
                z2 = false;
                z3 = true;
            } else {
                z2 = m14099d < 5;
                z3 = false;
            }
            if (m14099d2 <= 10) {
            }
            z4 = false;
            z5 = true;
        }
        int i2 = (m14099d + m14099d2) - i;
        boolean z8 = (m14099d & 1) == z;
        if ((m14099d2 & 1) == 1) {
            z6 = true;
        }
        if (i2 == 1) {
            if (z8) {
                if (z6) {
                    throw C2922j.m13963a();
                }
                z7 = z2;
                z3 = true;
            } else if (!z6) {
                throw C2922j.m13963a();
            } else {
                z7 = z2;
                z5 = true;
            }
        } else if (i2 == -1) {
            if (z8) {
                if (z6) {
                    throw C2922j.m13963a();
                }
            } else if (!z6) {
                throw C2922j.m13963a();
            } else {
                z7 = z2;
                z4 = true;
            }
        } else if (i2 != 0) {
            throw C2922j.m13963a();
        } else {
            if (z8) {
                if (!z6) {
                    throw C2922j.m13963a();
                }
                if (m14099d >= m14099d2) {
                    z7 = z2;
                    z4 = true;
                    z3 = true;
                }
                z5 = true;
            } else if (z6) {
                throw C2922j.m13963a();
            } else {
                z7 = z2;
            }
        }
        if (z7) {
            if (z3) {
                throw C2922j.m13963a();
            }
            AbstractC2994a.m14277n(mo10293l(), mo10294m());
        }
        if (z3) {
            AbstractC2994a.m14276g(mo10293l(), mo10294m());
        }
        if (z4) {
            if (z5) {
                throw C2922j.m13963a();
            }
            AbstractC2994a.m14277n(mo10291j(), mo10294m());
        }
        if (z5) {
            AbstractC2994a.m14276g(mo10291j(), mo10292k());
        }
    }

    /* renamed from: s */
    private static boolean m14296s(C2997d c2997d, C2997d c2997d2) {
        int mo10295a = (c2997d.mo10295a() + (c2997d2.mo10295a() * 16)) % 79;
        int mo10302c = (c2997d.mo10306d().mo10302c() * 9) + c2997d2.mo10306d().mo10302c();
        if (mo10302c > 72) {
            mo10302c--;
        }
        if (mo10302c > 8) {
            mo10302c--;
        }
        return mo10295a == mo10302c;
    }

    /* renamed from: t */
    private static C2927o m14297t(C2997d c2997d, C2997d c2997d2) {
        String valueOf = String.valueOf((c2997d.mo10296b() * 4537077) + c2997d2.mo10296b());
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
        C2929q[] mo10300a = c2997d.mo10306d().mo10300a();
        C2929q[] mo10300a2 = c2997d2.mo10306d().mo10300a();
        return new C2927o(sb.toString(), null, new C2929q[]{mo10300a[0], mo10300a[1], mo10300a2[0], mo10300a2[1]}, EnumC2913a.RSS_14);
    }

    /* renamed from: u */
    private C2995b m14298u(C2939a c2939a, C2996c c2996c, boolean z) {
        int[] mo10289h = mo10289h();
        for (int i = 0; i < mo10289h.length; i++) {
            mo10289h[i] = 0;
        }
        int[] mo10301b = c2996c.mo10301b();
        if (z) {
            AbstractC2987k.m14239f(c2939a, mo10301b[0], mo10289h);
        } else {
            AbstractC2987k.m14238e(c2939a, mo10301b[1] + 1, mo10289h);
            int i2 = 0;
            for (int length = mo10289h.length - 1; i2 < length; length--) {
                int i3 = mo10289h[i2];
                mo10289h[i2] = mo10289h[length];
                mo10289h[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float m14099d = C2951a.m14099d(mo10289h) / i4;
        int[] mo10293l = mo10293l();
        int[] mo10291j = mo10291j();
        float[] mo10294m = mo10294m();
        float[] mo10292k = mo10292k();
        for (int i5 = 0; i5 < mo10289h.length; i5++) {
            float f = mo10289h[i5] / m14099d;
            int i6 = (int) (0.5f + f);
            if (i6 <= 0) {
                i6 = 1;
            } else if (i6 > 8) {
                i6 = 8;
            }
            int i7 = i5 / 2;
            if ((i5 & 1) == 0) {
                mo10293l[i7] = i6;
                mo10294m[i7] = f - i6;
            } else {
                mo10291j[i7] = i6;
                mo10292k[i7] = f - i6;
            }
        }
        m14295r(z, i4);
        int i8 = 0;
        int i9 = 0;
        for (int length2 = mo10293l.length - 1; length2 >= 0; length2--) {
            i8 = (i8 * 9) + mo10293l[length2];
            i9 += mo10293l[length2];
        }
        int i10 = 0;
        int i11 = 0;
        for (int length3 = mo10291j.length - 1; length3 >= 0; length3--) {
            i10 = (i10 * 9) + mo10291j[length3];
            i11 += mo10291j[length3];
        }
        int i12 = i8 + (i10 * 3);
        if (!z) {
            if ((i11 & 1) != 0 || i11 > 10 || i11 < 4) {
                throw C2922j.m13963a();
            }
            int i13 = (10 - i11) / 2;
            int i14 = f12669l[i13];
            return new C2995b((C2999f.m14304b(mo10291j, 9 - i14, false) * f12665h[i13]) + C2999f.m14304b(mo10293l, i14, true) + f12667j[i13], i12);
        } else if ((i9 & 1) != 0 || i9 > 12 || i9 < 4) {
            throw C2922j.m13963a();
        } else {
            int i15 = (12 - i9) / 2;
            int i16 = f12668k[i15];
            return new C2995b((C2999f.m14304b(mo10293l, i16, false) * f12664g[i15]) + C2999f.m14304b(mo10291j, 9 - i16, true) + f12666i[i15], i12);
        }
    }

    /* renamed from: v */
    private C2997d m14299v(C2939a c2939a, boolean z, int i, Map<EnumC2917e, ?> map) {
        try {
            int[] m14300w = m14300w(c2939a, z);
            C2996c m14301x = m14301x(c2939a, i, z, m14300w);
            AbstractC2930r abstractC2930r = map == null ? null : (AbstractC2930r) map.get(EnumC2917e.NEED_RESULT_POINT_CALLBACK);
            if (abstractC2930r != null) {
                float f = (m14300w[0] + m14300w[1]) / 2.0f;
                if (z) {
                    f = (c2939a.mo10177k() - 1) - f;
                }
                abstractC2930r.mo10155a(new C2929q(f, i));
            }
            C2995b m14298u = m14298u(c2939a, m14301x, true);
            C2995b m14298u2 = m14298u(c2939a, m14301x, false);
            return new C2997d((m14298u.mo10296b() * 1597) + m14298u2.mo10296b(), m14298u.mo10295a() + (m14298u2.mo10295a() * 4), m14301x);
        } catch (C2922j unused) {
            return null;
        }
    }

    /* renamed from: w */
    private int[] m14300w(C2939a c2939a, boolean z) {
        int[] mo10290i = mo10290i();
        mo10290i[0] = 0;
        mo10290i[1] = 0;
        mo10290i[2] = 0;
        mo10290i[3] = 0;
        int mo10177k = c2939a.mo10177k();
        int i = 0;
        boolean z2 = false;
        while (i < mo10177k) {
            z2 = !c2939a.mo10172g(i);
            if (z == z2) {
                break;
            }
            i++;
        }
        int i2 = i;
        int i3 = 0;
        while (i < mo10177k) {
            if (c2939a.mo10172g(i) != z2) {
                mo10290i[i3] = mo10290i[i3] + 1;
            } else {
                if (i3 != 3) {
                    i3++;
                } else if (AbstractC2994a.m14278o(mo10290i)) {
                    return new int[]{i2, i};
                } else {
                    i2 += mo10290i[0] + mo10290i[1];
                    mo10290i[0] = mo10290i[2];
                    mo10290i[1] = mo10290i[3];
                    mo10290i[2] = 0;
                    mo10290i[3] = 0;
                    i3--;
                }
                mo10290i[i3] = 1;
                z2 = !z2;
            }
            i++;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: x */
    private C2996c m14301x(C2939a c2939a, int i, boolean z, int[] iArr) {
        int i2;
        int i3;
        boolean mo10172g = c2939a.mo10172g(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && mo10172g != c2939a.mo10172g(i4)) {
            i4--;
        }
        int i5 = i4 + 1;
        int[] mo10290i = mo10290i();
        System.arraycopy(mo10290i, 0, mo10290i, 1, mo10290i.length - 1);
        mo10290i[0] = iArr[0] - i5;
        int m14279p = AbstractC2994a.m14279p(mo10290i, f12670m);
        int i6 = iArr[1];
        if (z) {
            i2 = (c2939a.mo10177k() - 1) - i6;
            i3 = (c2939a.mo10177k() - 1) - i5;
        } else {
            i2 = i6;
            i3 = i5;
        }
        return new C2996c(m14279p, new int[]{i5, iArr[1]}, i3, i2, i);
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k
    /* renamed from: b */
    public C2927o mo10279b(int i, C2939a c2939a, Map<EnumC2917e, ?> map) {
        m14294q(this.f12671n, m14299v(c2939a, false, i, map));
        c2939a.mo10180p();
        m14294q(this.f12672o, m14299v(c2939a, true, i, map));
        c2939a.mo10180p();
        for (C2997d c2997d : this.f12671n) {
            if (c2997d.mo10305c() > 1) {
                for (C2997d c2997d2 : this.f12672o) {
                    if (c2997d2.mo10305c() > 1 && m14296s(c2997d, c2997d2)) {
                        return m14297t(c2997d, c2997d2);
                    }
                }
                continue;
            }
        }
        throw C2922j.m13963a();
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k, p063c.p118i.p195d.AbstractC2925m
    public void reset() {
        this.f12671n.clear();
        this.f12672o.clear();
    }
}
