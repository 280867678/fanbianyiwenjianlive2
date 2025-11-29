package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.C7061b;

/* renamed from: com.google.zxing.datamatrix.decoder.a */
/* loaded from: classes4.dex */
final class C7080a {

    /* renamed from: a */
    private final C7061b f23301a;

    /* renamed from: b */
    private final C7061b f23302b;

    /* renamed from: c */
    private final C7083d f23303c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7080a(C7061b bVar) throws FormatException {
        int g = bVar.m46775g();
        if (g < 8 || g > 144 || (g & 1) != 0) {
            throw FormatException.getFormatInstance();
        }
        this.f23303c = m46677a(bVar);
        this.f23301a = m46673b(bVar);
        this.f23302b = new C7061b(this.f23301a.m46776f(), this.f23301a.m46775g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7083d m46680a() {
        return this.f23303c;
    }

    /* renamed from: a */
    private static C7083d m46677a(C7061b bVar) throws FormatException {
        return C7083d.m46663a(bVar.m46775g(), bVar.m46776f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte[] m46676b() throws FormatException {
        byte[] bArr = new byte[this.f23303c.m46658f()];
        int g = this.f23301a.m46775g();
        int f = this.f23301a.m46776f();
        int i = 4;
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            if (i == g && i2 == 0 && !z) {
                i3++;
                bArr[i3] = (byte) m46679a(g, f);
                i -= 2;
                i2 += 2;
                z = true;
            } else {
                int i4 = g - 2;
                if (i == i4 && i2 == 0 && (f & 3) != 0 && !z2) {
                    i3++;
                    bArr[i3] = (byte) m46675b(g, f);
                    i -= 2;
                    i2 += 2;
                    z2 = true;
                } else if (i == g + 4 && i2 == 2 && (f & 7) == 0 && !z3) {
                    i3++;
                    bArr[i3] = (byte) m46672c(g, f);
                    i -= 2;
                    i2 += 2;
                    z3 = true;
                } else if (i == i4 && i2 == 0 && (f & 7) == 4 && !z4) {
                    i3++;
                    bArr[i3] = (byte) m46671d(g, f);
                    i -= 2;
                    i2 += 2;
                    z4 = true;
                } else {
                    do {
                        if (i < g && i2 >= 0 && !this.f23302b.m46793a(i2, i)) {
                            i3++;
                            bArr[i3] = (byte) m46674b(i, i2, g, f);
                        }
                        i -= 2;
                        i2 += 2;
                        if (i < 0) {
                            break;
                        }
                    } while (i2 < f);
                    int i5 = i + 1;
                    int i6 = i2 + 3;
                    do {
                        if (i5 >= 0 && i6 < f && !this.f23302b.m46793a(i6, i5)) {
                            i3++;
                            bArr[i3] = (byte) m46674b(i5, i6, g, f);
                        }
                        i5 += 2;
                        i6 -= 2;
                        if (i5 >= g) {
                            break;
                        }
                    } while (i6 >= 0);
                    i = i5 + 3;
                    i2 = i6 + 1;
                }
            }
            if (i >= g && i2 >= f) {
                break;
            }
        }
        if (i3 == this.f23303c.m46658f()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    private boolean m46678a(int i, int i2, int i3, int i4) {
        if (i < 0) {
            i += i3;
            i2 += 4 - ((i3 + 4) & 7);
        }
        if (i2 < 0) {
            i2 += i4;
            i += 4 - ((i4 + 4) & 7);
        }
        this.f23302b.m46785b(i2, i);
        return this.f23301a.m46793a(i2, i);
    }

    /* renamed from: b */
    private int m46674b(int i, int i2, int i3, int i4) {
        int i5 = i - 2;
        int i6 = i2 - 2;
        int i7 = (m46678a(i5, i6, i3, i4) ? 1 : 0) << 1;
        int i8 = i2 - 1;
        if (m46678a(i5, i8, i3, i4)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        int i10 = i - 1;
        if (m46678a(i10, i6, i3, i4)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        if (m46678a(i10, i8, i3, i4)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m46678a(i10, i2, i3, i4)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (m46678a(i, i6, i3, i4)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m46678a(i, i8, i3, i4)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        return m46678a(i, i2, i3, i4) ? i15 | 1 : i15;
    }

    /* renamed from: a */
    private int m46679a(int i, int i2) {
        int i3 = i - 1;
        int i4 = (m46678a(i3, 0, i, i2) ? 1 : 0) << 1;
        if (m46678a(i3, 1, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m46678a(i3, 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (m46678a(0, i2 - 2, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        int i8 = i2 - 1;
        if (m46678a(0, i8, i, i2)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        if (m46678a(1, i8, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        if (m46678a(2, i8, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        return m46678a(3, i8, i, i2) ? i11 | 1 : i11;
    }

    /* renamed from: b */
    private int m46675b(int i, int i2) {
        int i3 = (m46678a(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (m46678a(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (m46678a(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m46678a(0, i2 - 4, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (m46678a(0, i2 - 3, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        if (m46678a(0, i2 - 2, i, i2)) {
            i7 |= 1;
        }
        int i8 = i7 << 1;
        int i9 = i2 - 1;
        if (m46678a(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        return m46678a(1, i9, i, i2) ? i10 | 1 : i10;
    }

    /* renamed from: c */
    private int m46672c(int i, int i2) {
        int i3 = i - 1;
        int i4 = (m46678a(i3, 0, i, i2) ? 1 : 0) << 1;
        int i5 = i2 - 1;
        if (m46678a(i3, i5, i, i2)) {
            i4 |= 1;
        }
        int i6 = i4 << 1;
        int i7 = i2 - 3;
        if (m46678a(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        int i9 = i2 - 2;
        if (m46678a(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        if (m46678a(0, i5, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (m46678a(1, i7, i, i2)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m46678a(1, i9, i, i2)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        return m46678a(1, i5, i, i2) ? i13 | 1 : i13;
    }

    /* renamed from: d */
    private int m46671d(int i, int i2) {
        int i3 = (m46678a(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (m46678a(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (m46678a(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m46678a(0, i2 - 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        int i7 = i2 - 1;
        if (m46678a(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        if (m46678a(1, i7, i, i2)) {
            i8 |= 1;
        }
        int i9 = i8 << 1;
        if (m46678a(2, i7, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        return m46678a(3, i7, i, i2) ? i10 | 1 : i10;
    }

    /* renamed from: b */
    private C7061b m46673b(C7061b bVar) {
        int b = this.f23303c.m46662b();
        int c = this.f23303c.m46661c();
        if (bVar.m46775g() == b) {
            int d = this.f23303c.m46660d();
            int e = this.f23303c.m46659e();
            int i = b / d;
            int i2 = c / e;
            C7061b bVar2 = new C7061b(i2 * e, i * d);
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 * d;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = i5 * e;
                    for (int i7 = 0; i7 < d; i7++) {
                        int i8 = ((d + 2) * i3) + 1 + i7;
                        int i9 = i4 + i7;
                        for (int i10 = 0; i10 < e; i10++) {
                            if (bVar.m46793a(((e + 2) * i5) + 1 + i10, i8)) {
                                bVar2.m46785b(i6 + i10, i9);
                            }
                        }
                    }
                }
            }
            return bVar2;
        }
        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
    }
}
