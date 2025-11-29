package com.google.zxing.common;

import java.util.Arrays;

/* compiled from: BitArray.java */
/* loaded from: classes.dex */
public final class a implements Cloneable {
    private int[] o0;
    private int p0;

    public a() {
        this.p0 = 0;
        this.o0 = new int[1];
    }

    public void a(int i) {
        int[] iArr = this.o0;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) ^ iArr[i2];
    }

    public boolean b(int i) {
        return ((1 << (i & 31)) & this.o0[i / 32]) != 0;
    }

    public int c(int i) {
        int i2 = this.p0;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (~((1 << (i & 31)) - 1)) & this.o0[i3];
        while (i4 == 0) {
            i3++;
            int[] iArr = this.o0;
            if (i3 == iArr.length) {
                return this.p0;
            }
            i4 = iArr[i3];
        }
        int numberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.p0;
        return numberOfTrailingZeros > i5 ? i5 : numberOfTrailingZeros;
    }

    public int d(int i) {
        int i2 = this.p0;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (~((1 << (i & 31)) - 1)) & (~this.o0[i3]);
        while (i4 == 0) {
            i3++;
            int[] iArr = this.o0;
            if (i3 == iArr.length) {
                return this.p0;
            }
            i4 = ~iArr[i3];
        }
        int numberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.p0;
        return numberOfTrailingZeros > i5 ? i5 : numberOfTrailingZeros;
    }

    public int e() {
        return this.p0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.p0 == aVar.p0 && Arrays.equals(this.o0, aVar.o0);
    }

    public int f() {
        return (this.p0 + 7) / 8;
    }

    public void g() {
        int[] iArr = new int[this.o0.length];
        int i = (this.p0 - 1) / 32;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            long j = this.o0[i3];
            long j2 = ((j & 1431655765) << 1) | ((j >> 1) & 1431655765);
            long j3 = ((j2 & 858993459) << 2) | ((j2 >> 2) & 858993459);
            long j4 = ((j3 & 252645135) << 4) | ((j3 >> 4) & 252645135);
            long j5 = ((j4 & 16711935) << 8) | ((j4 >> 8) & 16711935);
            iArr[i - i3] = (int) (((j5 & 65535) << 16) | ((j5 >> 16) & 65535));
        }
        int i4 = this.p0;
        int i5 = i2 << 5;
        if (i4 != i5) {
            int i6 = i5 - i4;
            int i7 = iArr[0] >>> i6;
            for (int i8 = 1; i8 < i2; i8++) {
                int i9 = iArr[i8];
                iArr[i8 - 1] = i7 | (i9 << (32 - i6));
                i7 = i9 >>> i6;
            }
            iArr[i2 - 1] = i7;
        }
        this.o0 = iArr;
    }

    public int hashCode() {
        return (this.p0 * 31) + Arrays.hashCode(this.o0);
    }

    public String toString() {
        int i = this.p0;
        StringBuilder sb = new StringBuilder(i + (i / 8) + 1);
        for (int i2 = 0; i2 < this.p0; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(b(i2) ? 'X' : '.');
        }
        return sb.toString();
    }

    private void f(int i) {
        if (i > (this.o0.length << 5)) {
            int[] g = g(i);
            int[] iArr = this.o0;
            System.arraycopy(iArr, 0, g, 0, iArr.length);
            this.o0 = g;
        }
    }

    public boolean a(int i, int i2, boolean z) {
        if (i2 < i || i < 0 || i2 > this.p0) {
            throw new IllegalArgumentException();
        } else if (i2 == i) {
            return true;
        } else {
            int i3 = i2 - 1;
            int i4 = i / 32;
            int i5 = i3 / 32;
            int i6 = i4;
            while (i6 <= i5) {
                int i7 = 31;
                int i8 = i6 > i4 ? 0 : i & 31;
                if (i6 >= i5) {
                    i7 = 31 & i3;
                }
                int i9 = (2 << i7) - (1 << i8);
                int i10 = this.o0[i6] & i9;
                if (!z) {
                    i9 = 0;
                }
                if (i10 != i9) {
                    return false;
                }
                i6++;
            }
            return true;
        }
    }

    public void b(int i, int i2) {
        this.o0[i / 32] = i2;
    }

    public a clone() {
        return new a((int[]) this.o0.clone(), this.p0);
    }

    public void e(int i) {
        int[] iArr = this.o0;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) | iArr[i2];
    }

    public void b(a aVar) {
        if (this.p0 == aVar.p0) {
            int i = 0;
            while (true) {
                int[] iArr = this.o0;
                if (i < iArr.length) {
                    iArr[i] = iArr[i] ^ aVar.o0[i];
                    i++;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Sizes don't match");
        }
    }

    public a(int i) {
        this.p0 = i;
        this.o0 = g(i);
    }

    a(int[] iArr, int i) {
        this.o0 = iArr;
        this.p0 = i;
    }

    public void a(boolean z) {
        f(this.p0 + 1);
        if (z) {
            int[] iArr = this.o0;
            int i = this.p0;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.p0++;
    }

    public void c(int i, int i2) {
        if (i2 < i || i < 0 || i2 > this.p0) {
            throw new IllegalArgumentException();
        } else if (i2 != i) {
            int i3 = i2 - 1;
            int i4 = i / 32;
            int i5 = i3 / 32;
            int i6 = i4;
            while (i6 <= i5) {
                int i7 = 31;
                int i8 = i6 > i4 ? 0 : i & 31;
                if (i6 >= i5) {
                    i7 = 31 & i3;
                }
                int i9 = (2 << i7) - (1 << i8);
                int[] iArr = this.o0;
                iArr[i6] = i9 | iArr[i6];
                i6++;
            }
        }
    }

    public int[] d() {
        return this.o0;
    }

    public void a(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        f(this.p0 + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            a(z);
            i2--;
        }
    }

    private static int[] g(int i) {
        return new int[(i + 31) / 32];
    }

    public void a(a aVar) {
        int i = aVar.p0;
        f(this.p0 + i);
        for (int i2 = 0; i2 < i; i2++) {
            a(aVar.b(i2));
        }
    }

    public void c() {
        int length = this.o0.length;
        for (int i = 0; i < length; i++) {
            this.o0[i] = 0;
        }
    }

    public void a(int i, byte[] bArr, int i2, int i3) {
        int i4 = i;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = 0;
            for (int i7 = 0; i7 < 8; i7++) {
                if (b(i4)) {
                    i6 |= 1 << (7 - i7);
                }
                i4++;
            }
            bArr[i2 + i5] = (byte) i6;
            i5++;
            i4 = i4;
        }
    }
}
