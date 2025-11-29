package p063c.p120j.p197d.p204v.p205b;

import p063c.p120j.p197d.C2961g;
import p063c.p120j.p197d.p201u.C2982b;

/* renamed from: c.j.d.v.b.a */
/* loaded from: classes.dex */
final class C3001a {

    /* renamed from: a */
    private final C2982b f12601a;

    /* renamed from: b */
    private final C2982b f12602b;

    /* renamed from: c */
    private final C3007e f12603c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3001a(C2982b c2982b) {
        int m16679g = c2982b.m16679g();
        if (m16679g < 8 || m16679g > 144 || (m16679g & 1) != 0) {
            throw C2961g.m16765a();
        }
        this.f12603c = m16586j(c2982b);
        C2982b m16595a = m16595a(c2982b);
        this.f12601a = m16595a;
        this.f12602b = new C2982b(m16595a.m16676j(), m16595a.m16679g());
    }

    /* renamed from: a */
    private C2982b m16595a(C2982b c2982b) {
        int m16566f = this.f12603c.m16566f();
        int m16567e = this.f12603c.m16567e();
        if (c2982b.m16679g() == m16566f) {
            int m16569c = this.f12603c.m16569c();
            int m16570b = this.f12603c.m16570b();
            int i = m16566f / m16569c;
            int i2 = m16567e / m16570b;
            C2982b c2982b2 = new C2982b(i2 * m16570b, i * m16569c);
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 * m16569c;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = i5 * m16570b;
                    for (int i7 = 0; i7 < m16569c; i7++) {
                        int i8 = ((m16569c + 2) * i3) + 1 + i7;
                        int i9 = i4 + i7;
                        for (int i10 = 0; i10 < m16570b; i10++) {
                            if (c2982b.m16682d(((m16570b + 2) * i5) + 1 + i10, i8)) {
                                c2982b2.m16674l(i6 + i10, i9);
                            }
                        }
                    }
                }
            }
            return c2982b2;
        }
        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
    }

    /* renamed from: d */
    private int m16592d(int i, int i2) {
        int i3 = i - 1;
        int i4 = (m16588h(i3, 0, i, i2) ? 1 : 0) << 1;
        if (m16588h(i3, 1, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m16588h(i3, 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (m16588h(0, i2 - 2, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        int i8 = i2 - 1;
        if (m16588h(0, i8, i, i2)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        if (m16588h(1, i8, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        if (m16588h(2, i8, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        return m16588h(3, i8, i, i2) ? i11 | 1 : i11;
    }

    /* renamed from: e */
    private int m16591e(int i, int i2) {
        int i3 = (m16588h(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (m16588h(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (m16588h(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m16588h(0, i2 - 4, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (m16588h(0, i2 - 3, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        if (m16588h(0, i2 - 2, i, i2)) {
            i7 |= 1;
        }
        int i8 = i7 << 1;
        int i9 = i2 - 1;
        if (m16588h(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        return m16588h(1, i9, i, i2) ? i10 | 1 : i10;
    }

    /* renamed from: f */
    private int m16590f(int i, int i2) {
        int i3 = i - 1;
        int i4 = (m16588h(i3, 0, i, i2) ? 1 : 0) << 1;
        int i5 = i2 - 1;
        if (m16588h(i3, i5, i, i2)) {
            i4 |= 1;
        }
        int i6 = i4 << 1;
        int i7 = i2 - 3;
        if (m16588h(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        int i9 = i2 - 2;
        if (m16588h(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        if (m16588h(0, i5, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (m16588h(1, i7, i, i2)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m16588h(1, i9, i, i2)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        return m16588h(1, i5, i, i2) ? i13 | 1 : i13;
    }

    /* renamed from: g */
    private int m16589g(int i, int i2) {
        int i3 = (m16588h(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (m16588h(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (m16588h(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m16588h(0, i2 - 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        int i7 = i2 - 1;
        if (m16588h(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        if (m16588h(1, i7, i, i2)) {
            i8 |= 1;
        }
        int i9 = i8 << 1;
        if (m16588h(2, i7, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        return m16588h(3, i7, i, i2) ? i10 | 1 : i10;
    }

    /* renamed from: h */
    private boolean m16588h(int i, int i2, int i3, int i4) {
        if (i < 0) {
            i += i3;
            i2 += 4 - ((i3 + 4) & 7);
        }
        if (i2 < 0) {
            i2 += i4;
            i += 4 - ((i4 + 4) & 7);
        }
        this.f12602b.m16674l(i2, i);
        return this.f12601a.m16682d(i2, i);
    }

    /* renamed from: i */
    private int m16587i(int i, int i2, int i3, int i4) {
        int i5 = i - 2;
        int i6 = i2 - 2;
        int i7 = (m16588h(i5, i6, i3, i4) ? 1 : 0) << 1;
        int i8 = i2 - 1;
        if (m16588h(i5, i8, i3, i4)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        int i10 = i - 1;
        if (m16588h(i10, i6, i3, i4)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        if (m16588h(i10, i8, i3, i4)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m16588h(i10, i2, i3, i4)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (m16588h(i, i6, i3, i4)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m16588h(i, i8, i3, i4)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        return m16588h(i, i2, i3, i4) ? i15 | 1 : i15;
    }

    /* renamed from: j */
    private static C3007e m16586j(C2982b c2982b) {
        return C3007e.m16564h(c2982b.m16679g(), c2982b.m16676j());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C3007e m16594b() {
        return this.f12603c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public byte[] m16593c() {
        byte[] bArr = new byte[this.f12603c.m16565g()];
        int m16679g = this.f12601a.m16679g();
        int m16676j = this.f12601a.m16676j();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        int i3 = 4;
        while (true) {
            if (i3 == m16679g && i == 0 && !z) {
                bArr[i2] = (byte) m16592d(m16679g, m16676j);
                i3 -= 2;
                i += 2;
                i2++;
                z = true;
            } else {
                int i4 = m16679g - 2;
                if (i3 == i4 && i == 0 && (m16676j & 3) != 0 && !z2) {
                    bArr[i2] = (byte) m16591e(m16679g, m16676j);
                    i3 -= 2;
                    i += 2;
                    i2++;
                    z2 = true;
                } else if (i3 == m16679g + 4 && i == 2 && (m16676j & 7) == 0 && !z3) {
                    bArr[i2] = (byte) m16590f(m16679g, m16676j);
                    i3 -= 2;
                    i += 2;
                    i2++;
                    z3 = true;
                } else if (i3 == i4 && i == 0 && (m16676j & 7) == 4 && !z4) {
                    bArr[i2] = (byte) m16589g(m16679g, m16676j);
                    i3 -= 2;
                    i += 2;
                    i2++;
                    z4 = true;
                } else {
                    do {
                        if (i3 < m16679g && i >= 0 && !this.f12602b.m16682d(i, i3)) {
                            bArr[i2] = (byte) m16587i(i3, i, m16679g, m16676j);
                            i2++;
                        }
                        i3 -= 2;
                        i += 2;
                        if (i3 < 0) {
                            break;
                        }
                    } while (i < m16676j);
                    int i5 = i3 + 1;
                    int i6 = i + 3;
                    do {
                        if (i5 >= 0 && i6 < m16676j && !this.f12602b.m16682d(i6, i5)) {
                            bArr[i2] = (byte) m16587i(i5, i6, m16679g, m16676j);
                            i2++;
                        }
                        i5 += 2;
                        i6 -= 2;
                        if (i5 >= m16679g) {
                            break;
                        }
                    } while (i6 >= 0);
                    i3 = i5 + 3;
                    i = i6 + 1;
                }
            }
            if (i3 >= m16679g && i >= m16676j) {
                break;
            }
        }
        if (i2 == this.f12603c.m16565g()) {
            return bArr;
        }
        throw C2961g.m16765a();
    }
}
