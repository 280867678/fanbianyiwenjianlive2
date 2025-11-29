package e.j.b.p.c;

import com.google.zxing.FormatException;
import e.j.b.o.b;

/* compiled from: BitMatrixParser.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final b f11107a;

    /* renamed from: b  reason: collision with root package name */
    public final b f11108b;

    /* renamed from: c  reason: collision with root package name */
    public final d f11109c;

    public a(b bVar) throws FormatException {
        int d2 = bVar.d();
        if (d2 < 8 || d2 > 144 || (d2 & 1) != 0) {
            throw FormatException.getFormatInstance();
        }
        this.f11109c = b(bVar);
        this.f11107a = a(bVar);
        this.f11108b = new b(this.f11107a.f(), this.f11107a.d());
    }

    public static d b(b bVar) throws FormatException {
        return d.a(bVar.d(), bVar.f());
    }

    public d a() {
        return this.f11109c;
    }

    public final int c(int i2, int i3) {
        int i4 = i2 - 1;
        int i5 = (a(i4, 0, i2, i3) ? 1 : 0) << 1;
        int i6 = i3 - 1;
        if (a(i4, i6, i2, i3)) {
            i5 |= 1;
        }
        int i7 = i5 << 1;
        int i8 = i3 - 3;
        if (a(0, i8, i2, i3)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        int i10 = i3 - 2;
        if (a(0, i10, i2, i3)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        if (a(0, i6, i2, i3)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (a(1, i8, i2, i3)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (a(1, i10, i2, i3)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        return a(1, i6, i2, i3) ? i14 | 1 : i14;
    }

    public final int d(int i2, int i3) {
        int i4 = (a(i2 + (-3), 0, i2, i3) ? 1 : 0) << 1;
        if (a(i2 - 2, 0, i2, i3)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (a(i2 - 1, 0, i2, i3)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (a(0, i3 - 2, i2, i3)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        int i8 = i3 - 1;
        if (a(0, i8, i2, i3)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        if (a(1, i8, i2, i3)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        if (a(2, i8, i2, i3)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        return a(3, i8, i2, i3) ? i11 | 1 : i11;
    }

    public final boolean a(int i2, int i3, int i4, int i5) {
        if (i2 < 0) {
            i2 += i4;
            i3 += 4 - ((i4 + 4) & 7);
        }
        if (i3 < 0) {
            i3 += i5;
            i2 += 4 - ((i5 + 4) & 7);
        }
        this.f11108b.c(i3, i2);
        return this.f11107a.b(i3, i2);
    }

    public final int a(int i2, int i3) {
        int i4 = i2 - 1;
        int i5 = (a(i4, 0, i2, i3) ? 1 : 0) << 1;
        if (a(i4, 1, i2, i3)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (a(i4, 2, i2, i3)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        if (a(0, i3 - 2, i2, i3)) {
            i7 |= 1;
        }
        int i8 = i7 << 1;
        int i9 = i3 - 1;
        if (a(0, i9, i2, i3)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        if (a(1, i9, i2, i3)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (a(2, i9, i2, i3)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        return a(3, i9, i2, i3) ? i12 | 1 : i12;
    }

    public byte[] b() throws FormatException {
        byte[] bArr = new byte[this.f11109c.f()];
        int d2 = this.f11107a.d();
        int f2 = this.f11107a.f();
        int i2 = 4;
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            if (i2 == d2 && i3 == 0 && !z) {
                i4++;
                bArr[i4] = (byte) a(d2, f2);
                i2 -= 2;
                i3 += 2;
                z = true;
            } else {
                int i5 = d2 - 2;
                if (i2 == i5 && i3 == 0 && (f2 & 3) != 0 && !z2) {
                    i4++;
                    bArr[i4] = (byte) b(d2, f2);
                    i2 -= 2;
                    i3 += 2;
                    z2 = true;
                } else if (i2 == d2 + 4 && i3 == 2 && (f2 & 7) == 0 && !z3) {
                    i4++;
                    bArr[i4] = (byte) c(d2, f2);
                    i2 -= 2;
                    i3 += 2;
                    z3 = true;
                } else if (i2 == i5 && i3 == 0 && (f2 & 7) == 4 && !z4) {
                    i4++;
                    bArr[i4] = (byte) d(d2, f2);
                    i2 -= 2;
                    i3 += 2;
                    z4 = true;
                } else {
                    do {
                        if (i2 < d2 && i3 >= 0 && !this.f11108b.b(i3, i2)) {
                            i4++;
                            bArr[i4] = (byte) b(i2, i3, d2, f2);
                        }
                        i2 -= 2;
                        i3 += 2;
                        if (i2 < 0) {
                            break;
                        }
                    } while (i3 < f2);
                    int i6 = i2 + 1;
                    int i7 = i3 + 3;
                    do {
                        if (i6 >= 0 && i7 < f2 && !this.f11108b.b(i7, i6)) {
                            i4++;
                            bArr[i4] = (byte) b(i6, i7, d2, f2);
                        }
                        i6 += 2;
                        i7 -= 2;
                        if (i6 >= d2) {
                            break;
                        }
                    } while (i7 >= 0);
                    i2 = i6 + 3;
                    i3 = i7 + 1;
                }
            }
            if (i2 >= d2 && i3 >= f2) {
                break;
            }
        }
        if (i4 == this.f11109c.f()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    public final b a(b bVar) {
        int e2 = this.f11109c.e();
        int d2 = this.f11109c.d();
        if (bVar.d() == e2) {
            int b2 = this.f11109c.b();
            int a2 = this.f11109c.a();
            int i2 = e2 / b2;
            int i3 = d2 / a2;
            b bVar2 = new b(i3 * a2, i2 * b2);
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = i4 * b2;
                for (int i6 = 0; i6 < i3; i6++) {
                    int i7 = i6 * a2;
                    for (int i8 = 0; i8 < b2; i8++) {
                        int i9 = ((b2 + 2) * i4) + 1 + i8;
                        int i10 = i5 + i8;
                        for (int i11 = 0; i11 < a2; i11++) {
                            if (bVar.b(((a2 + 2) * i6) + 1 + i11, i9)) {
                                bVar2.c(i7 + i11, i10);
                            }
                        }
                    }
                }
            }
            return bVar2;
        }
        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
    }

    public final int b(int i2, int i3, int i4, int i5) {
        int i6 = i2 - 2;
        int i7 = i3 - 2;
        int i8 = (a(i6, i7, i4, i5) ? 1 : 0) << 1;
        int i9 = i3 - 1;
        if (a(i6, i9, i4, i5)) {
            i8 |= 1;
        }
        int i10 = i8 << 1;
        int i11 = i2 - 1;
        if (a(i11, i7, i4, i5)) {
            i10 |= 1;
        }
        int i12 = i10 << 1;
        if (a(i11, i9, i4, i5)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (a(i11, i3, i4, i5)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (a(i2, i7, i4, i5)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (a(i2, i9, i4, i5)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        return a(i2, i3, i4, i5) ? i16 | 1 : i16;
    }

    public final int b(int i2, int i3) {
        int i4 = (a(i2 + (-3), 0, i2, i3) ? 1 : 0) << 1;
        if (a(i2 - 2, 0, i2, i3)) {
            i4 |= 1;
        }
        int i5 = i4 << 1;
        if (a(i2 - 1, 0, i2, i3)) {
            i5 |= 1;
        }
        int i6 = i5 << 1;
        if (a(0, i3 - 4, i2, i3)) {
            i6 |= 1;
        }
        int i7 = i6 << 1;
        if (a(0, i3 - 3, i2, i3)) {
            i7 |= 1;
        }
        int i8 = i7 << 1;
        if (a(0, i3 - 2, i2, i3)) {
            i8 |= 1;
        }
        int i9 = i8 << 1;
        int i10 = i3 - 1;
        if (a(0, i10, i2, i3)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        return a(1, i10, i2, i3) ? i11 | 1 : i11;
    }
}
