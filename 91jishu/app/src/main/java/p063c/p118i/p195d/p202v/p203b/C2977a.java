package p063c.p118i.p195d.p202v.p203b;

import p063c.p118i.p195d.C2937g;
import p063c.p118i.p195d.p199u.C2958b;

/* renamed from: c.i.d.v.b.a */
/* loaded from: classes.dex */
final class C2977a {

    /* renamed from: a */
    private final C2958b f12573a;

    /* renamed from: b */
    private final C2958b f12574b;

    /* renamed from: c */
    private final C2983e f12575c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2977a(C2958b c2958b) {
        int m15672g = c2958b.m15672g();
        if (m15672g < 8 || m15672g > 144 || (m15672g & 1) != 0) {
            throw C2937g.m15758a();
        }
        this.f12575c = m15579j(c2958b);
        C2958b m15588a = m15588a(c2958b);
        this.f12573a = m15588a;
        this.f12574b = new C2958b(m15588a.m15669j(), m15588a.m15672g());
    }

    /* renamed from: a */
    private C2958b m15588a(C2958b c2958b) {
        int m15559f = this.f12575c.m15559f();
        int m15560e = this.f12575c.m15560e();
        if (c2958b.m15672g() == m15559f) {
            int m15562c = this.f12575c.m15562c();
            int m15563b = this.f12575c.m15563b();
            int i = m15559f / m15562c;
            int i2 = m15560e / m15563b;
            C2958b c2958b2 = new C2958b(i2 * m15563b, i * m15562c);
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 * m15562c;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = i5 * m15563b;
                    for (int i7 = 0; i7 < m15562c; i7++) {
                        int i8 = ((m15562c + 2) * i3) + 1 + i7;
                        int i9 = i4 + i7;
                        for (int i10 = 0; i10 < m15563b; i10++) {
                            if (c2958b.m15675d(((m15563b + 2) * i5) + 1 + i10, i8)) {
                                c2958b2.m15667m(i6 + i10, i9);
                            }
                        }
                    }
                }
            }
            return c2958b2;
        }
        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
    }

    /* renamed from: d */
    private int m15585d(int i, int i2) {
        int i3 = i - 1;
        int i4 = (m15581h(i3, 0, i, i2) ? 1 : 0) << 1;
        if (m15581h(i3, 1, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m15581h(i3, 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (m15581h(0, i2 - 2, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        int i8 = i2 - 1;
        if (m15581h(0, i8, i, i2)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        if (m15581h(1, i8, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        if (m15581h(2, i8, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        return m15581h(3, i8, i, i2) ? i11 | 1 : i11;
    }

    /* renamed from: e */
    private int m15584e(int i, int i2) {
        int i3 = (m15581h(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (m15581h(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (m15581h(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m15581h(0, i2 - 4, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (m15581h(0, i2 - 3, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        if (m15581h(0, i2 - 2, i, i2)) {
            i7 |= 1;
        }
        int i8 = i7 << 1;
        int i9 = i2 - 1;
        if (m15581h(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        return m15581h(1, i9, i, i2) ? i10 | 1 : i10;
    }

    /* renamed from: f */
    private int m15583f(int i, int i2) {
        int i3 = i - 1;
        int i4 = (m15581h(i3, 0, i, i2) ? 1 : 0) << 1;
        int i5 = i2 - 1;
        if (m15581h(i3, i5, i, i2)) {
            i4 |= 1;
        }
        int i6 = i4 << 1;
        int i7 = i2 - 3;
        if (m15581h(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        int i9 = i2 - 2;
        if (m15581h(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        if (m15581h(0, i5, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (m15581h(1, i7, i, i2)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m15581h(1, i9, i, i2)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        return m15581h(1, i5, i, i2) ? i13 | 1 : i13;
    }

    /* renamed from: g */
    private int m15582g(int i, int i2) {
        int i3 = (m15581h(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (m15581h(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (m15581h(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m15581h(0, i2 - 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        int i7 = i2 - 1;
        if (m15581h(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        if (m15581h(1, i7, i, i2)) {
            i8 |= 1;
        }
        int i9 = i8 << 1;
        if (m15581h(2, i7, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        return m15581h(3, i7, i, i2) ? i10 | 1 : i10;
    }

    /* renamed from: h */
    private boolean m15581h(int i, int i2, int i3, int i4) {
        if (i < 0) {
            i += i3;
            i2 += 4 - ((i3 + 4) & 7);
        }
        if (i2 < 0) {
            i2 += i4;
            i += 4 - ((i4 + 4) & 7);
        }
        this.f12574b.m15667m(i2, i);
        return this.f12573a.m15675d(i2, i);
    }

    /* renamed from: i */
    private int m15580i(int i, int i2, int i3, int i4) {
        int i5 = i - 2;
        int i6 = i2 - 2;
        int i7 = (m15581h(i5, i6, i3, i4) ? 1 : 0) << 1;
        int i8 = i2 - 1;
        if (m15581h(i5, i8, i3, i4)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        int i10 = i - 1;
        if (m15581h(i10, i6, i3, i4)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        if (m15581h(i10, i8, i3, i4)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m15581h(i10, i2, i3, i4)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (m15581h(i, i6, i3, i4)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m15581h(i, i8, i3, i4)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        return m15581h(i, i2, i3, i4) ? i15 | 1 : i15;
    }

    /* renamed from: j */
    private static C2983e m15579j(C2958b c2958b) {
        return C2983e.m15557h(c2958b.m15672g(), c2958b.m15669j());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C2983e m15587b() {
        return this.f12575c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public byte[] m15586c() {
        byte[] bArr = new byte[this.f12575c.m15558g()];
        int m15672g = this.f12573a.m15672g();
        int m15669j = this.f12573a.m15669j();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        int i3 = 4;
        while (true) {
            if (i3 == m15672g && i == 0 && !z) {
                bArr[i2] = (byte) m15585d(m15672g, m15669j);
                i3 -= 2;
                i += 2;
                i2++;
                z = true;
            } else {
                int i4 = m15672g - 2;
                if (i3 == i4 && i == 0 && (m15669j & 3) != 0 && !z2) {
                    bArr[i2] = (byte) m15584e(m15672g, m15669j);
                    i3 -= 2;
                    i += 2;
                    i2++;
                    z2 = true;
                } else if (i3 == m15672g + 4 && i == 2 && (m15669j & 7) == 0 && !z3) {
                    bArr[i2] = (byte) m15583f(m15672g, m15669j);
                    i3 -= 2;
                    i += 2;
                    i2++;
                    z3 = true;
                } else if (i3 == i4 && i == 0 && (m15669j & 7) == 4 && !z4) {
                    bArr[i2] = (byte) m15582g(m15672g, m15669j);
                    i3 -= 2;
                    i += 2;
                    i2++;
                    z4 = true;
                } else {
                    do {
                        if (i3 < m15672g && i >= 0 && !this.f12574b.m15675d(i, i3)) {
                            bArr[i2] = (byte) m15580i(i3, i, m15672g, m15669j);
                            i2++;
                        }
                        i3 -= 2;
                        i += 2;
                        if (i3 < 0) {
                            break;
                        }
                    } while (i < m15669j);
                    int i5 = i3 + 1;
                    int i6 = i + 3;
                    do {
                        if (i5 >= 0 && i6 < m15669j && !this.f12574b.m15675d(i6, i5)) {
                            bArr[i2] = (byte) m15580i(i5, i6, m15672g, m15669j);
                            i2++;
                        }
                        i5 += 2;
                        i6 -= 2;
                        if (i5 >= m15672g) {
                            break;
                        }
                    } while (i6 >= 0);
                    i3 = i5 + 3;
                    i = i6 + 1;
                }
            }
            if (i3 >= m15672g && i >= m15669j) {
                break;
            }
        }
        if (i2 == this.f12575c.m15558g()) {
            return bArr;
        }
        throw C2937g.m15758a();
    }
}
