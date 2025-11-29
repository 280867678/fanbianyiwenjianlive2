package com.google.zxing.common;

import java.util.Arrays;

/* renamed from: com.google.zxing.common.a */
/* loaded from: classes.dex */
public final class BitArray implements Cloneable {

    /* renamed from: a */
    private int[] f23854a;

    /* renamed from: b */
    private int f23855b;

    public BitArray() {
        this.f23855b = 0;
        this.f23854a = new int[1];
    }

    public BitArray(int i) {
        this.f23855b = i;
        this.f23854a = m13117g(i);
    }

    BitArray(int[] iArr, int i) {
        this.f23854a = iArr;
        this.f23855b = i;
    }

    /* renamed from: a */
    public int m13137a() {
        return this.f23855b;
    }

    /* renamed from: b */
    public int m13130b() {
        return (this.f23855b + 7) / 8;
    }

    /* renamed from: f */
    private void m13118f(int i) {
        if (i > (this.f23854a.length << 5)) {
            int[] g = m13117g(i);
            int[] iArr = this.f23854a;
            System.arraycopy(iArr, 0, g, 0, iArr.length);
            this.f23854a = g;
        }
    }

    /* renamed from: a */
    public boolean m13136a(int i) {
        return ((1 << (i & 31)) & this.f23854a[i / 32]) != 0;
    }

    /* renamed from: b */
    public void m13129b(int i) {
        int[] iArr = this.f23854a;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) | iArr[i2];
    }

    /* renamed from: c */
    public void m13125c(int i) {
        int[] iArr = this.f23854a;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) ^ iArr[i2];
    }

    /* renamed from: d */
    public int m13122d(int i) {
        int i2 = this.f23855b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (~((1 << (i & 31)) - 1)) & this.f23854a[i3];
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f23854a;
            if (i3 == iArr.length) {
                return this.f23855b;
            }
            i4 = iArr[i3];
        }
        int numberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.f23855b;
        return numberOfTrailingZeros > i5 ? i5 : numberOfTrailingZeros;
    }

    /* renamed from: e */
    public int m13120e(int i) {
        int i2 = this.f23855b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (~((1 << (i & 31)) - 1)) & (~this.f23854a[i3]);
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f23854a;
            if (i3 == iArr.length) {
                return this.f23855b;
            }
            i4 = ~iArr[i3];
        }
        int numberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.f23855b;
        return numberOfTrailingZeros > i5 ? i5 : numberOfTrailingZeros;
    }

    /* renamed from: a */
    public void m13135a(int i, int i2) {
        this.f23854a[i / 32] = i2;
    }

    /* renamed from: b */
    public void m13128b(int i, int i2) {
        if (i2 < i || i < 0 || i2 > this.f23855b) {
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
                int[] iArr = this.f23854a;
                iArr[i6] = i9 | iArr[i6];
                i6++;
            }
        }
    }

    /* renamed from: c */
    public void m13126c() {
        int length = this.f23854a.length;
        for (int i = 0; i < length; i++) {
            this.f23854a[i] = 0;
        }
    }

    /* renamed from: a */
    public boolean m13134a(int i, int i2, boolean z) {
        if (i2 < i || i < 0 || i2 > this.f23855b) {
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
                int i10 = this.f23854a[i6] & i9;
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

    /* renamed from: a */
    public void m13131a(boolean z) {
        m13118f(this.f23855b + 1);
        if (z) {
            int[] iArr = this.f23854a;
            int i = this.f23855b;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.f23855b++;
    }

    /* renamed from: c */
    public void m13124c(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        m13118f(this.f23855b + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            m13131a(z);
            i2--;
        }
    }

    /* renamed from: a */
    public void m13132a(BitArray aVar) {
        int i = aVar.f23855b;
        m13118f(this.f23855b + i);
        for (int i2 = 0; i2 < i; i2++) {
            m13131a(aVar.m13136a(i2));
        }
    }

    /* renamed from: b */
    public void m13127b(BitArray aVar) {
        if (this.f23855b == aVar.f23855b) {
            int i = 0;
            while (true) {
                int[] iArr = this.f23854a;
                if (i < iArr.length) {
                    iArr[i] = iArr[i] ^ aVar.f23854a[i];
                    i++;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Sizes don't match");
        }
    }

    /* renamed from: a */
    public void m13133a(int i, byte[] bArr, int i2, int i3) {
        int i4 = i;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = 0;
            for (int i7 = 0; i7 < 8; i7++) {
                if (m13136a(i4)) {
                    i6 |= 1 << (7 - i7);
                }
                i4++;
            }
            bArr[i2 + i5] = (byte) i6;
            i5++;
            i4 = i4;
        }
    }

    /* renamed from: d */
    public int[] m13123d() {
        return this.f23854a;
    }

    /* renamed from: e */
    public void m13121e() {
        int[] iArr = new int[this.f23854a.length];
        int i = (this.f23855b - 1) / 32;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            long j = this.f23854a[i3];
            long j2 = ((j & 1431655765) << 1) | ((j >> 1) & 1431655765);
            long j3 = ((j2 & 858993459) << 2) | ((j2 >> 2) & 858993459);
            long j4 = ((j3 & 252645135) << 4) | ((j3 >> 4) & 252645135);
            long j5 = ((j4 & 16711935) << 8) | ((j4 >> 8) & 16711935);
            iArr[i - i3] = (int) (((j5 & 65535) << 16) | ((j5 >> 16) & 65535));
        }
        int i4 = this.f23855b;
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
        this.f23854a = iArr;
    }

    /* renamed from: g */
    private static int[] m13117g(int i) {
        return new int[(i + 31) / 32];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitArray)) {
            return false;
        }
        BitArray aVar = (BitArray) obj;
        return this.f23855b == aVar.f23855b && Arrays.equals(this.f23854a, aVar.f23854a);
    }

    public int hashCode() {
        return (this.f23855b * 31) + Arrays.hashCode(this.f23854a);
    }

    public String toString() {
        int i = this.f23855b;
        StringBuilder sb = new StringBuilder(i + (i / 8) + 1);
        for (int i2 = 0; i2 < this.f23855b; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(m13136a(i2) ? 'X' : '.');
        }
        return sb.toString();
    }

    /* renamed from: f */
    public BitArray clone() {
        return new BitArray((int[]) this.f23854a.clone(), this.f23855b);
    }
}
