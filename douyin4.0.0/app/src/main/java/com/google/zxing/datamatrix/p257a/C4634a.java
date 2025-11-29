package com.google.zxing.datamatrix.p257a;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;

/* compiled from: BitMatrixParser.java */
/* renamed from: com.google.zxing.datamatrix.a.a */
/* loaded from: classes2.dex */
final class C4634a {

    /* renamed from: a */
    private final BitMatrix f26168a;

    /* renamed from: b */
    private final BitMatrix f26169b;

    /* renamed from: c */
    private final Version f26170c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4634a(BitMatrix bVar) throws FormatException {
        int g = bVar.m15671g();
        if (g < 8 || g > 144 || (g & 1) != 0) {
            throw FormatException.getFormatInstance();
        }
        this.f26170c = m15411a(bVar);
        this.f26168a = m15407b(bVar);
        this.f26169b = new BitMatrix(this.f26168a.m15672f(), this.f26168a.m15671g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Version m15414a() {
        return this.f26170c;
    }

    /* renamed from: a */
    private static Version m15411a(BitMatrix bVar) throws FormatException {
        return Version.m15388a(bVar.m15671g(), bVar.m15672f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte[] m15410b() throws FormatException {
        byte[] bArr = new byte[this.f26170c.m15383f()];
        int g = this.f26168a.m15671g();
        int f = this.f26168a.m15672f();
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
                bArr[i3] = (byte) m15413a(g, f);
                i -= 2;
                i2 += 2;
                z = true;
            } else {
                int i4 = g - 2;
                if (i == i4 && i2 == 0 && (f & 3) != 0 && !z2) {
                    i3++;
                    bArr[i3] = (byte) m15409b(g, f);
                    i -= 2;
                    i2 += 2;
                    z2 = true;
                } else if (i == g + 4 && i2 == 2 && (f & 7) == 0 && !z3) {
                    i3++;
                    bArr[i3] = (byte) m15406c(g, f);
                    i -= 2;
                    i2 += 2;
                    z3 = true;
                } else if (i == i4 && i2 == 0 && (f & 7) == 4 && !z4) {
                    i3++;
                    bArr[i3] = (byte) m15405d(g, f);
                    i -= 2;
                    i2 += 2;
                    z4 = true;
                } else {
                    do {
                        if (i < g && i2 >= 0 && !this.f26169b.m15689a(i2, i)) {
                            i3++;
                            bArr[i3] = (byte) m15408b(i, i2, g, f);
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
                        if (i5 >= 0 && i6 < f && !this.f26169b.m15689a(i6, i5)) {
                            i3++;
                            bArr[i3] = (byte) m15408b(i5, i6, g, f);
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
        if (i3 == this.f26170c.m15383f()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    private boolean m15412a(int i, int i2, int i3, int i4) {
        if (i < 0) {
            i += i3;
            i2 += 4 - ((i3 + 4) & 7);
        }
        if (i2 < 0) {
            i2 += i4;
            i += 4 - ((i4 + 4) & 7);
        }
        this.f26169b.m15681b(i2, i);
        return this.f26168a.m15689a(i2, i);
    }

    /* renamed from: b */
    private int m15408b(int i, int i2, int i3, int i4) {
        int i5 = i - 2;
        int i6 = i2 - 2;
        int i7 = (m15412a(i5, i6, i3, i4) ? 1 : 0) << 1;
        int i8 = i2 - 1;
        if (m15412a(i5, i8, i3, i4)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        int i10 = i - 1;
        if (m15412a(i10, i6, i3, i4)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        if (m15412a(i10, i8, i3, i4)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m15412a(i10, i2, i3, i4)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (m15412a(i, i6, i3, i4)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m15412a(i, i8, i3, i4)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        return m15412a(i, i2, i3, i4) ? i15 | 1 : i15;
    }

    /* renamed from: a */
    private int m15413a(int i, int i2) {
        int i3 = i - 1;
        int i4 = (m15412a(i3, 0, i, i2) ? 1 : 0) << 1;
        if (m15412a(i3, 1, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m15412a(i3, 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (m15412a(0, i2 - 2, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        int i8 = i2 - 1;
        if (m15412a(0, i8, i, i2)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        if (m15412a(1, i8, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        if (m15412a(2, i8, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        return m15412a(3, i8, i, i2) ? i11 | 1 : i11;
    }

    /* renamed from: b */
    private int m15409b(int i, int i2) {
        int i3 = (m15412a(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (m15412a(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (m15412a(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m15412a(0, i2 - 4, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (m15412a(0, i2 - 3, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        if (m15412a(0, i2 - 2, i, i2)) {
            i7 |= 1;
        }
        int i8 = i7 << 1;
        int i9 = i2 - 1;
        if (m15412a(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        return m15412a(1, i9, i, i2) ? i10 | 1 : i10;
    }

    /* renamed from: c */
    private int m15406c(int i, int i2) {
        int i3 = i - 1;
        int i4 = (m15412a(i3, 0, i, i2) ? 1 : 0) << 1;
        int i5 = i2 - 1;
        if (m15412a(i3, i5, i, i2)) {
            i4 |= 1;
        }
        int i6 = i4 << 1;
        int i7 = i2 - 3;
        if (m15412a(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        int i9 = i2 - 2;
        if (m15412a(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        if (m15412a(0, i5, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (m15412a(1, i7, i, i2)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m15412a(1, i9, i, i2)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        return m15412a(1, i5, i, i2) ? i13 | 1 : i13;
    }

    /* renamed from: d */
    private int m15405d(int i, int i2) {
        int i3 = (m15412a(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (m15412a(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (m15412a(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m15412a(0, i2 - 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        int i7 = i2 - 1;
        if (m15412a(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        if (m15412a(1, i7, i, i2)) {
            i8 |= 1;
        }
        int i9 = i8 << 1;
        if (m15412a(2, i7, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        return m15412a(3, i7, i, i2) ? i10 | 1 : i10;
    }

    /* renamed from: b */
    private BitMatrix m15407b(BitMatrix bVar) {
        int b = this.f26170c.m15387b();
        int c = this.f26170c.m15386c();
        if (bVar.m15671g() == b) {
            int d = this.f26170c.m15385d();
            int e = this.f26170c.m15384e();
            int i = b / d;
            int i2 = c / e;
            BitMatrix bVar2 = new BitMatrix(i2 * e, i * d);
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 * d;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = i5 * e;
                    for (int i7 = 0; i7 < d; i7++) {
                        int i8 = ((d + 2) * i3) + 1 + i7;
                        int i9 = i4 + i7;
                        for (int i10 = 0; i10 < e; i10++) {
                            if (bVar.m15689a(((e + 2) * i5) + 1 + i10, i8)) {
                                bVar2.m15681b(i6 + i10, i9);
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
