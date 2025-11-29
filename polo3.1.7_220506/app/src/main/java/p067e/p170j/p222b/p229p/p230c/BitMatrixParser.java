package p067e.p170j.p222b.p229p.p230c;

import com.google.zxing.FormatException;
import p067e.p170j.p222b.p226o.BitMatrix;

/* renamed from: e.j.b.p.c.a */
/* loaded from: classes.dex */
public final class BitMatrixParser {

    /* renamed from: a */
    public final BitMatrix f16735a;

    /* renamed from: b */
    public final BitMatrix f16736b;

    /* renamed from: c */
    public final Version f16737c;

    public BitMatrixParser(BitMatrix bVar) throws FormatException {
        int d = bVar.m5812d();
        if (d < 8 || d > 144 || (d & 1) != 0) {
            throw FormatException.getFormatInstance();
        }
        this.f16737c = m5725b(bVar);
        this.f16735a = m5729a(bVar);
        this.f16736b = new BitMatrix(this.f16735a.m5810f(), this.f16735a.m5812d());
    }

    /* renamed from: b */
    public static Version m5725b(BitMatrix bVar) throws FormatException {
        return Version.m5716a(bVar.m5812d(), bVar.m5810f());
    }

    /* renamed from: a */
    public Version m5732a() {
        return this.f16737c;
    }

    /* renamed from: c */
    public final int m5724c(int i, int i2) {
        int i3 = i - 1;
        int i4 = (m5730a(i3, 0, i, i2) ? 1 : 0) << 1;
        int i5 = i2 - 1;
        if (m5730a(i3, i5, i, i2)) {
            i4 |= 1;
        }
        int i6 = i4 << 1;
        int i7 = i2 - 3;
        if (m5730a(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        int i9 = i2 - 2;
        if (m5730a(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        if (m5730a(0, i5, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (m5730a(1, i7, i, i2)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m5730a(1, i9, i, i2)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        return m5730a(1, i5, i, i2) ? i13 | 1 : i13;
    }

    /* renamed from: d */
    public final int m5723d(int i, int i2) {
        int i3 = (m5730a(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (m5730a(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (m5730a(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m5730a(0, i2 - 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        int i7 = i2 - 1;
        if (m5730a(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        if (m5730a(1, i7, i, i2)) {
            i8 |= 1;
        }
        int i9 = i8 << 1;
        if (m5730a(2, i7, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        return m5730a(3, i7, i, i2) ? i10 | 1 : i10;
    }

    /* renamed from: a */
    public final boolean m5730a(int i, int i2, int i3, int i4) {
        if (i < 0) {
            i += i3;
            i2 += 4 - ((i3 + 4) & 7);
        }
        if (i2 < 0) {
            i2 += i4;
            i += 4 - ((i4 + 4) & 7);
        }
        this.f16736b.m5813c(i2, i);
        return this.f16735a.m5816b(i2, i);
    }

    /* renamed from: a */
    public final int m5731a(int i, int i2) {
        int i3 = i - 1;
        int i4 = (m5730a(i3, 0, i, i2) ? 1 : 0) << 1;
        if (m5730a(i3, 1, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m5730a(i3, 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (m5730a(0, i2 - 2, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        int i8 = i2 - 1;
        if (m5730a(0, i8, i, i2)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        if (m5730a(1, i8, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        if (m5730a(2, i8, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        return m5730a(3, i8, i, i2) ? i11 | 1 : i11;
    }

    /* renamed from: b */
    public byte[] m5728b() throws FormatException {
        byte[] bArr = new byte[this.f16737c.m5711f()];
        int d = this.f16735a.m5812d();
        int f = this.f16735a.m5810f();
        int i = 4;
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            if (i == d && i2 == 0 && !z) {
                i3++;
                bArr[i3] = (byte) m5731a(d, f);
                i -= 2;
                i2 += 2;
                z = true;
            } else {
                int i4 = d - 2;
                if (i == i4 && i2 == 0 && (f & 3) != 0 && !z2) {
                    i3++;
                    bArr[i3] = (byte) m5727b(d, f);
                    i -= 2;
                    i2 += 2;
                    z2 = true;
                } else if (i == d + 4 && i2 == 2 && (f & 7) == 0 && !z3) {
                    i3++;
                    bArr[i3] = (byte) m5724c(d, f);
                    i -= 2;
                    i2 += 2;
                    z3 = true;
                } else if (i == i4 && i2 == 0 && (f & 7) == 4 && !z4) {
                    i3++;
                    bArr[i3] = (byte) m5723d(d, f);
                    i -= 2;
                    i2 += 2;
                    z4 = true;
                } else {
                    do {
                        if (i < d && i2 >= 0 && !this.f16736b.m5816b(i2, i)) {
                            i3++;
                            bArr[i3] = (byte) m5726b(i, i2, d, f);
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
                        if (i5 >= 0 && i6 < f && !this.f16736b.m5816b(i6, i5)) {
                            i3++;
                            bArr[i3] = (byte) m5726b(i5, i6, d, f);
                        }
                        i5 += 2;
                        i6 -= 2;
                        if (i5 >= d) {
                            break;
                        }
                    } while (i6 >= 0);
                    i = i5 + 3;
                    i2 = i6 + 1;
                }
            }
            if (i >= d && i2 >= f) {
                break;
            }
        }
        if (i3 == this.f16737c.m5711f()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: a */
    public final BitMatrix m5729a(BitMatrix bVar) {
        int e = this.f16737c.m5712e();
        int d = this.f16737c.m5713d();
        if (bVar.m5812d() == e) {
            int b = this.f16737c.m5715b();
            int a = this.f16737c.m5717a();
            int i = e / b;
            int i2 = d / a;
            BitMatrix bVar2 = new BitMatrix(i2 * a, i * b);
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 * b;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = i5 * a;
                    for (int i7 = 0; i7 < b; i7++) {
                        int i8 = ((b + 2) * i3) + 1 + i7;
                        int i9 = i4 + i7;
                        for (int i10 = 0; i10 < a; i10++) {
                            if (bVar.m5816b(((a + 2) * i5) + 1 + i10, i8)) {
                                bVar2.m5813c(i6 + i10, i9);
                            }
                        }
                    }
                }
            }
            return bVar2;
        }
        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
    }

    /* renamed from: b */
    public final int m5726b(int i, int i2, int i3, int i4) {
        int i5 = i - 2;
        int i6 = i2 - 2;
        int i7 = (m5730a(i5, i6, i3, i4) ? 1 : 0) << 1;
        int i8 = i2 - 1;
        if (m5730a(i5, i8, i3, i4)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        int i10 = i - 1;
        if (m5730a(i10, i6, i3, i4)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        if (m5730a(i10, i8, i3, i4)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (m5730a(i10, i2, i3, i4)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (m5730a(i, i6, i3, i4)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m5730a(i, i8, i3, i4)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        return m5730a(i, i2, i3, i4) ? i15 | 1 : i15;
    }

    /* renamed from: b */
    public final int m5727b(int i, int i2) {
        int i3 = (m5730a(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (m5730a(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (m5730a(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (m5730a(0, i2 - 4, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (m5730a(0, i2 - 3, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        if (m5730a(0, i2 - 2, i, i2)) {
            i7 |= 1;
        }
        int i8 = i7 << 1;
        int i9 = i2 - 1;
        if (m5730a(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        return m5730a(1, i9, i, i2) ? i10 | 1 : i10;
    }
}
