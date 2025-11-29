package p063c.p118i.p195d.p202v.p203b;

import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.p199u.C2940b;

/* renamed from: c.i.d.v.b.a */
/* loaded from: classes.dex */
final class C2959a {

    /* renamed from: a */
    private final C2940b f12567a;

    /* renamed from: b */
    private final C2940b f12568b;

    /* renamed from: c */
    private final C2965e f12569c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2959a(C2940b c2940b) {
        int mo10193g = c2940b.mo10193g();
        if (mo10193g < 8 || mo10193g > 144 || (mo10193g & 1) != 0) {
            throw C2919g.m13951a();
        }
        this.f12569c = m14140j(c2940b);
        C2940b m14133a = m14133a(c2940b);
        this.f12567a = m14133a;
        this.f12568b = new C2940b(m14133a.mo10197j(), m14133a.mo10193g());
    }

    /* renamed from: a */
    private C2940b m14133a(C2940b c2940b) {
        int mo10262f = this.f12569c.mo10262f();
        int mo10261e = this.f12569c.mo10261e();
        if (c2940b.mo10193g() == mo10262f) {
            int mo10259c = this.f12569c.mo10259c();
            int mo10258b = this.f12569c.mo10258b();
            int i = mo10262f / mo10259c;
            int i2 = mo10261e / mo10258b;
            C2940b c2940b2 = new C2940b(i2 * mo10258b, i * mo10259c);
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 * mo10259c;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = i5 * mo10258b;
                    for (int i7 = 0; i7 < mo10259c; i7++) {
                        int i8 = ((mo10259c + 2) * i3) + 1 + i7;
                        int i9 = i4 + i7;
                        for (int i10 = 0; i10 < mo10258b; i10++) {
                            if (c2940b.mo10189d(((mo10258b + 2) * i5) + 1 + i10, i8)) {
                                c2940b2.mo10199m(i6 + i10, i9);
                            }
                        }
                    }
                }
            }
            return c2940b2;
        }
        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
    }

    /* renamed from: d */
    private int m14134d(int i, int i2) {
        int i3 = i - 1;
        int i4 = (m14138h(i3, 0, i, i2) ? 1 : 0) << 1;
        if (m14138h(i3, 1, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m14138h(i3, 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (m14138h(0, i2 - 2, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        int i8 = i2 - 1;
        if (m14138h(0, i8, i, i2)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        if (m14138h(1, i8, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        if (m14138h(2, i8, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        return m14138h(3, i8, i, i2) ? i11 | 1 : i11;
    }

    /* renamed from: e */
    private int m14135e(int i, int i2) {
        int i3 = (m14138h(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (m14138h(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (m14138h(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m14138h(0, i2 - 4, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (m14138h(0, i2 - 3, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        if (m14138h(0, i2 - 2, i, i2)) {
            i7 |= 1;
        }
        int i8 = i7 << 1;
        int i9 = i2 - 1;
        if (m14138h(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        return m14138h(1, i9, i, i2) ? i10 | 1 : i10;
    }

    /* renamed from: f */
    private int m14136f(int i, int i2) {
        int i3 = i - 1;
        int i4 = (m14138h(i3, 0, i, i2) ? 1 : 0) << 1;
        int i5 = i2 - 1;
        if (m14138h(i3, i5, i, i2)) {
            i4 |= 1;
        }
        int i6 = i4 << 1;
        int i7 = i2 - 3;
        if (m14138h(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        int i9 = i2 - 2;
        if (m14138h(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        if (m14138h(0, i5, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (m14138h(1, i7, i, i2)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m14138h(1, i9, i, i2)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        return m14138h(1, i5, i, i2) ? i13 | 1 : i13;
    }

    /* renamed from: g */
    private int m14137g(int i, int i2) {
        int i3 = (m14138h(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (m14138h(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (m14138h(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m14138h(0, i2 - 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        int i7 = i2 - 1;
        if (m14138h(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        if (m14138h(1, i7, i, i2)) {
            i8 |= 1;
        }
        int i9 = i8 << 1;
        if (m14138h(2, i7, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        return m14138h(3, i7, i, i2) ? i10 | 1 : i10;
    }

    /* renamed from: h */
    private boolean m14138h(int i, int i2, int i3, int i4) {
        if (i < 0) {
            i += i3;
            i2 += 4 - ((i3 + 4) & 7);
        }
        if (i2 < 0) {
            i2 += i4;
            i += 4 - ((i4 + 4) & 7);
        }
        this.f12568b.mo10199m(i2, i);
        return this.f12567a.mo10189d(i2, i);
    }

    /* renamed from: i */
    private int m14139i(int i, int i2, int i3, int i4) {
        int i5 = i - 2;
        int i6 = i2 - 2;
        int i7 = (m14138h(i5, i6, i3, i4) ? 1 : 0) << 1;
        int i8 = i2 - 1;
        if (m14138h(i5, i8, i3, i4)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        int i10 = i - 1;
        if (m14138h(i10, i6, i3, i4)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        if (m14138h(i10, i8, i3, i4)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m14138h(i10, i2, i3, i4)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (m14138h(i, i6, i3, i4)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m14138h(i, i8, i3, i4)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        return m14138h(i, i2, i3, i4) ? i15 | 1 : i15;
    }

    /* renamed from: j */
    private static C2965e m14140j(C2940b c2940b) {
        return C2965e.m14158h(c2940b.mo10193g(), c2940b.mo10197j());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C2965e mo10253b() {
        return this.f12569c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public byte[] mo10254c() {
        byte[] bArr = new byte[this.f12569c.mo10263g()];
        int mo10193g = this.f12567a.mo10193g();
        int mo10197j = this.f12567a.mo10197j();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        int i3 = 4;
        while (true) {
            if (i3 == mo10193g && i == 0 && !z) {
                bArr[i2] = (byte) m14134d(mo10193g, mo10197j);
                i3 -= 2;
                i += 2;
                i2++;
                z = true;
            } else {
                int i4 = mo10193g - 2;
                if (i3 == i4 && i == 0 && (mo10197j & 3) != 0 && !z2) {
                    bArr[i2] = (byte) m14135e(mo10193g, mo10197j);
                    i3 -= 2;
                    i += 2;
                    i2++;
                    z2 = true;
                } else if (i3 == mo10193g + 4 && i == 2 && (mo10197j & 7) == 0 && !z3) {
                    bArr[i2] = (byte) m14136f(mo10193g, mo10197j);
                    i3 -= 2;
                    i += 2;
                    i2++;
                    z3 = true;
                } else if (i3 == i4 && i == 0 && (mo10197j & 7) == 4 && !z4) {
                    bArr[i2] = (byte) m14137g(mo10193g, mo10197j);
                    i3 -= 2;
                    i += 2;
                    i2++;
                    z4 = true;
                } else {
                    do {
                        if (i3 < mo10193g && i >= 0 && !this.f12568b.mo10189d(i, i3)) {
                            bArr[i2] = (byte) m14139i(i3, i, mo10193g, mo10197j);
                            i2++;
                        }
                        i3 -= 2;
                        i += 2;
                        if (i3 < 0) {
                            break;
                        }
                    } while (i < mo10197j);
                    int i5 = i3 + 1;
                    int i6 = i + 3;
                    do {
                        if (i5 >= 0 && i6 < mo10197j && !this.f12568b.mo10189d(i6, i5)) {
                            bArr[i2] = (byte) m14139i(i5, i6, mo10193g, mo10197j);
                            i2++;
                        }
                        i5 += 2;
                        i6 -= 2;
                        if (i5 >= mo10193g) {
                            break;
                        }
                    } while (i6 >= 0);
                    i3 = i5 + 3;
                    i = i6 + 1;
                }
            }
            if (i3 >= mo10193g && i >= mo10197j) {
                break;
            }
        }
        if (i2 == this.f12569c.mo10263g()) {
            return bArr;
        }
        throw C2919g.m13951a();
    }
}
