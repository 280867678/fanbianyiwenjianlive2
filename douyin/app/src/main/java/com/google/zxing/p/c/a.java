package com.google.zxing.p.c;

import com.google.zxing.FormatException;
import com.google.zxing.common.b;

/* compiled from: BitMatrixParser.java */
/* loaded from: classes2.dex */
final class a {

    /* renamed from: a  reason: collision with root package name */
    private final b f7459a;

    /* renamed from: b  reason: collision with root package name */
    private final b f7460b;

    /* renamed from: c  reason: collision with root package name */
    private final e f7461c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(b bVar) throws FormatException {
        int f = bVar.f();
        if (f < 8 || f > 144 || (f & 1) != 0) {
            throw FormatException.getFormatInstance();
        }
        this.f7461c = b(bVar);
        this.f7459a = a(bVar);
        this.f7460b = new b(this.f7459a.i(), this.f7459a.f());
    }

    private static e b(b bVar) throws FormatException {
        return e.a(bVar.f(), bVar.i());
    }

    private int c(int i, int i2) {
        int i3 = i - 1;
        int i4 = (a(i3, 0, i, i2) ? 1 : 0) << 1;
        int i5 = i2 - 1;
        if (a(i3, i5, i, i2)) {
            i4 |= 1;
        }
        int i6 = i4 << 1;
        int i7 = i2 - 3;
        if (a(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        int i9 = i2 - 2;
        if (a(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        if (a(0, i5, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (a(1, i7, i, i2)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (a(1, i9, i, i2)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        return a(1, i5, i, i2) ? i13 | 1 : i13;
    }

    private int d(int i, int i2) {
        int i3 = (a(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (a(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (a(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (a(0, i2 - 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        int i7 = i2 - 1;
        if (a(0, i7, i, i2)) {
            i6 |= 1;
        }
        int i8 = i6 << 1;
        if (a(1, i7, i, i2)) {
            i8 |= 1;
        }
        int i9 = i8 << 1;
        if (a(2, i7, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        return a(3, i7, i, i2) ? i10 | 1 : i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e a() {
        return this.f7461c;
    }

    private boolean a(int i, int i2, int i3, int i4) {
        if (i < 0) {
            i += i3;
            i2 += 4 - ((i3 + 4) & 7);
        }
        if (i2 < 0) {
            i2 += i4;
            i += 4 - ((i4 + 4) & 7);
        }
        this.f7460b.c(i2, i);
        return this.f7459a.b(i2, i);
    }

    private int a(int i, int i2) {
        int i3 = i - 1;
        int i4 = (a(i3, 0, i, i2) ? 1 : 0) << 1;
        if (a(i3, 1, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (a(i3, 2, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (a(0, i2 - 2, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        int i8 = i2 - 1;
        if (a(0, i8, i, i2)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        if (a(1, i8, i, i2)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        if (a(2, i8, i, i2)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        return a(3, i8, i, i2) ? i11 | 1 : i11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] b() throws FormatException {
        byte[] bArr = new byte[this.f7461c.f()];
        int f = this.f7459a.f();
        int i = this.f7459a.i();
        int i2 = 4;
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            if (i2 == f && i3 == 0 && !z) {
                i4++;
                bArr[i4] = (byte) a(f, i);
                i2 -= 2;
                i3 += 2;
                z = true;
            } else {
                int i5 = f - 2;
                if (i2 == i5 && i3 == 0 && (i & 3) != 0 && !z2) {
                    i4++;
                    bArr[i4] = (byte) b(f, i);
                    i2 -= 2;
                    i3 += 2;
                    z2 = true;
                } else if (i2 == f + 4 && i3 == 2 && (i & 7) == 0 && !z3) {
                    i4++;
                    bArr[i4] = (byte) c(f, i);
                    i2 -= 2;
                    i3 += 2;
                    z3 = true;
                } else if (i2 == i5 && i3 == 0 && (i & 7) == 4 && !z4) {
                    i4++;
                    bArr[i4] = (byte) d(f, i);
                    i2 -= 2;
                    i3 += 2;
                    z4 = true;
                } else {
                    do {
                        if (i2 < f && i3 >= 0 && !this.f7460b.b(i3, i2)) {
                            i4++;
                            bArr[i4] = (byte) b(i2, i3, f, i);
                        }
                        i2 -= 2;
                        i3 += 2;
                        if (i2 < 0) {
                            break;
                        }
                    } while (i3 < i);
                    int i6 = i2 + 1;
                    int i7 = i3 + 3;
                    do {
                        if (i6 >= 0 && i7 < i && !this.f7460b.b(i7, i6)) {
                            i4++;
                            bArr[i4] = (byte) b(i6, i7, f, i);
                        }
                        i6 += 2;
                        i7 -= 2;
                        if (i6 >= f) {
                            break;
                        }
                    } while (i7 >= 0);
                    i2 = i6 + 3;
                    i3 = i7 + 1;
                }
            }
            if (i2 >= f && i3 >= i) {
                break;
            }
        }
        if (i4 == this.f7461c.f()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    private b a(b bVar) {
        int e = this.f7461c.e();
        int d2 = this.f7461c.d();
        if (bVar.f() == e) {
            int b2 = this.f7461c.b();
            int a2 = this.f7461c.a();
            int i = e / b2;
            int i2 = d2 / a2;
            b bVar2 = new b(i2 * a2, i * b2);
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 * b2;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = i5 * a2;
                    for (int i7 = 0; i7 < b2; i7++) {
                        int i8 = ((b2 + 2) * i3) + 1 + i7;
                        int i9 = i4 + i7;
                        for (int i10 = 0; i10 < a2; i10++) {
                            if (bVar.b(((a2 + 2) * i5) + 1 + i10, i8)) {
                                bVar2.c(i6 + i10, i9);
                            }
                        }
                    }
                }
            }
            return bVar2;
        }
        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
    }

    private int b(int i, int i2, int i3, int i4) {
        int i5 = i - 2;
        int i6 = i2 - 2;
        int i7 = (a(i5, i6, i3, i4) ? 1 : 0) << 1;
        int i8 = i2 - 1;
        if (a(i5, i8, i3, i4)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        int i10 = i - 1;
        if (a(i10, i6, i3, i4)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        if (a(i10, i8, i3, i4)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (a(i10, i2, i3, i4)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (a(i, i6, i3, i4)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (a(i, i8, i3, i4)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        return a(i, i2, i3, i4) ? i15 | 1 : i15;
    }

    private int b(int i, int i2) {
        int i3 = (a(i + (-3), 0, i, i2) ? 1 : 0) << 1;
        if (a(i - 2, 0, i, i2)) {
            i3 |= 1;
        }
        int i4 = i3 << 1;
        if (a(i - 1, 0, i, i2)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (a(0, i2 - 4, i, i2)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (a(0, i2 - 3, i, i2)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        if (a(0, i2 - 2, i, i2)) {
            i7 |= 1;
        }
        int i8 = i7 << 1;
        int i9 = i2 - 1;
        if (a(0, i9, i, i2)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        return a(1, i9, i, i2) ? i10 | 1 : i10;
    }
}
