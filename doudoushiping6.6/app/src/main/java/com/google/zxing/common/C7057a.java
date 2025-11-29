package com.google.zxing.common;

import java.util.Arrays;

/* renamed from: com.google.zxing.common.a */
/* loaded from: classes4.dex */
public final class C7057a implements Cloneable {

    /* renamed from: a */
    private int[] f23208a;

    /* renamed from: b */
    private int f23209b;

    public C7057a() {
        this.f23209b = 0;
        this.f23208a = new int[1];
    }

    public C7057a(int i) {
        this.f23209b = i;
        this.f23208a = m46806g(i);
    }

    C7057a(int[] iArr, int i) {
        this.f23208a = iArr;
        this.f23209b = i;
    }

    /* renamed from: a */
    public int m46826a() {
        return this.f23209b;
    }

    /* renamed from: b */
    public int m46819b() {
        return (this.f23209b + 7) / 8;
    }

    /* renamed from: f */
    private void m46807f(int i) {
        if (i > (this.f23208a.length << 5)) {
            int[] g = m46806g(i);
            int[] iArr = this.f23208a;
            System.arraycopy(iArr, 0, g, 0, iArr.length);
            this.f23208a = g;
        }
    }

    /* renamed from: a */
    public boolean m46825a(int i) {
        return ((1 << (i & 31)) & this.f23208a[i / 32]) != 0;
    }

    /* renamed from: b */
    public void m46818b(int i) {
        int[] iArr = this.f23208a;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) | iArr[i2];
    }

    /* renamed from: c */
    public void m46814c(int i) {
        int[] iArr = this.f23208a;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) ^ iArr[i2];
    }

    /* renamed from: d */
    public int m46811d(int i) {
        int i2 = this.f23209b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (-(1 << (i & 31))) & this.f23208a[i3];
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f23208a;
            if (i3 == iArr.length) {
                return this.f23209b;
            }
            i4 = iArr[i3];
        }
        int numberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.f23209b;
        return numberOfTrailingZeros > i5 ? i5 : numberOfTrailingZeros;
    }

    /* renamed from: e */
    public int m46809e(int i) {
        int i2 = this.f23209b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (-(1 << (i & 31))) & (this.f23208a[i3] ^ (-1));
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f23208a;
            if (i3 == iArr.length) {
                return this.f23209b;
            }
            i4 = iArr[i3] ^ (-1);
        }
        int numberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.f23209b;
        return numberOfTrailingZeros > i5 ? i5 : numberOfTrailingZeros;
    }

    /* renamed from: a */
    public void m46824a(int i, int i2) {
        this.f23208a[i / 32] = i2;
    }

    /* renamed from: b */
    public void m46817b(int i, int i2) {
        if (i2 < i || i < 0 || i2 > this.f23209b) {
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
                int[] iArr = this.f23208a;
                iArr[i6] = i9 | iArr[i6];
                i6++;
            }
        }
    }

    /* renamed from: c */
    public void m46815c() {
        int length = this.f23208a.length;
        for (int i = 0; i < length; i++) {
            this.f23208a[i] = 0;
        }
    }

    /* renamed from: a */
    public boolean m46823a(int i, int i2, boolean z) {
        if (i2 < i || i < 0 || i2 > this.f23209b) {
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
                int i10 = this.f23208a[i6] & i9;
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
    public void m46820a(boolean z) {
        m46807f(this.f23209b + 1);
        if (z) {
            int[] iArr = this.f23208a;
            int i = this.f23209b;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.f23209b++;
    }

    /* renamed from: c */
    public void m46813c(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        m46807f(this.f23209b + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            m46820a(z);
            i2--;
        }
    }

    /* renamed from: a */
    public void m46821a(C7057a aVar) {
        int i = aVar.f23209b;
        m46807f(this.f23209b + i);
        for (int i2 = 0; i2 < i; i2++) {
            m46820a(aVar.m46825a(i2));
        }
    }

    /* renamed from: b */
    public void m46816b(C7057a aVar) {
        if (this.f23209b == aVar.f23209b) {
            int i = 0;
            while (true) {
                int[] iArr = this.f23208a;
                if (i < iArr.length) {
                    iArr[i] = iArr[i] ^ aVar.f23208a[i];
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
    public void m46822a(int i, byte[] bArr, int i2, int i3) {
        int i4 = i;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = i4;
            int i7 = 0;
            for (int i8 = 0; i8 < 8; i8++) {
                if (m46825a(i6)) {
                    i7 |= 1 << (7 - i8);
                }
                i6++;
            }
            bArr[i2 + i5] = (byte) i7;
            i5++;
            i4 = i6;
        }
    }

    /* renamed from: d */
    public int[] m46812d() {
        return this.f23208a;
    }

    /* renamed from: e */
    public void m46810e() {
        int[] iArr = new int[this.f23208a.length];
        int i = (this.f23209b - 1) / 32;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            long j = this.f23208a[i3];
            long j2 = ((j & 1431655765) << 1) | ((j >> 1) & 1431655765);
            long j3 = ((j2 & 858993459) << 2) | ((j2 >> 2) & 858993459);
            long j4 = ((j3 & 252645135) << 4) | ((j3 >> 4) & 252645135);
            long j5 = ((j4 & 16711935) << 8) | ((j4 >> 8) & 16711935);
            iArr[i - i3] = (int) (((j5 & 65535) << 16) | ((j5 >> 16) & 65535));
        }
        int i4 = this.f23209b;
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
        this.f23208a = iArr;
    }

    /* renamed from: g */
    private static int[] m46806g(int i) {
        return new int[(i + 31) / 32];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C7057a)) {
            return false;
        }
        C7057a aVar = (C7057a) obj;
        return this.f23209b == aVar.f23209b && Arrays.equals(this.f23208a, aVar.f23208a);
    }

    public int hashCode() {
        return (this.f23209b * 31) + Arrays.hashCode(this.f23208a);
    }

    public String toString() {
        int i = this.f23209b;
        StringBuilder sb = new StringBuilder(i + (i / 8) + 1);
        for (int i2 = 0; i2 < this.f23209b; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(m46825a(i2) ? 'X' : '.');
        }
        return sb.toString();
    }

    /* renamed from: f */
    public C7057a clone() {
        return new C7057a((int[]) this.f23208a.clone(), this.f23209b);
    }
}
