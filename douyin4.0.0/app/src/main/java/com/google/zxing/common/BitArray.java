package com.google.zxing.common;

import java.util.Arrays;

/* renamed from: com.google.zxing.common.a */
/* loaded from: classes2.dex */
public final class BitArray implements Cloneable {

    /* renamed from: a */
    private int[] f25880a;

    /* renamed from: b */
    private int f25881b;

    public BitArray() {
        this.f25881b = 0;
        this.f25880a = new int[1];
    }

    public BitArray(int i) {
        this.f25881b = i;
        this.f25880a = m15702g(i);
    }

    BitArray(int[] iArr, int i) {
        this.f25880a = iArr;
        this.f25881b = i;
    }

    /* renamed from: a */
    public int m15722a() {
        return this.f25881b;
    }

    /* renamed from: b */
    public int m15715b() {
        return (this.f25881b + 7) / 8;
    }

    /* renamed from: f */
    private void m15703f(int i) {
        if (i > (this.f25880a.length << 5)) {
            int[] g = m15702g(i);
            int[] iArr = this.f25880a;
            System.arraycopy(iArr, 0, g, 0, iArr.length);
            this.f25880a = g;
        }
    }

    /* renamed from: a */
    public boolean m15721a(int i) {
        return ((1 << (i & 31)) & this.f25880a[i / 32]) != 0;
    }

    /* renamed from: b */
    public void m15714b(int i) {
        int[] iArr = this.f25880a;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) | iArr[i2];
    }

    /* renamed from: c */
    public void m15710c(int i) {
        int[] iArr = this.f25880a;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) ^ iArr[i2];
    }

    /* renamed from: d */
    public int m15707d(int i) {
        int i2 = this.f25881b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (~((1 << (i & 31)) - 1)) & this.f25880a[i3];
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f25880a;
            if (i3 == iArr.length) {
                return this.f25881b;
            }
            i4 = iArr[i3];
        }
        int numberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.f25881b;
        return numberOfTrailingZeros > i5 ? i5 : numberOfTrailingZeros;
    }

    /* renamed from: e */
    public int m15705e(int i) {
        int i2 = this.f25881b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (~((1 << (i & 31)) - 1)) & (~this.f25880a[i3]);
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f25880a;
            if (i3 == iArr.length) {
                return this.f25881b;
            }
            i4 = ~iArr[i3];
        }
        int numberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.f25881b;
        return numberOfTrailingZeros > i5 ? i5 : numberOfTrailingZeros;
    }

    /* renamed from: a */
    public void m15720a(int i, int i2) {
        this.f25880a[i / 32] = i2;
    }

    /* renamed from: b */
    public void m15713b(int i, int i2) {
        if (i2 < i || i < 0 || i2 > this.f25881b) {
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
                int[] iArr = this.f25880a;
                iArr[i6] = i9 | iArr[i6];
                i6++;
            }
        }
    }

    /* renamed from: c */
    public void m15711c() {
        int length = this.f25880a.length;
        for (int i = 0; i < length; i++) {
            this.f25880a[i] = 0;
        }
    }

    /* renamed from: a */
    public boolean m15719a(int i, int i2, boolean z) {
        if (i2 < i || i < 0 || i2 > this.f25881b) {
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
                int i10 = this.f25880a[i6] & i9;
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
    public void m15716a(boolean z) {
        m15703f(this.f25881b + 1);
        if (z) {
            int[] iArr = this.f25880a;
            int i = this.f25881b;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.f25881b++;
    }

    /* renamed from: c */
    public void m15709c(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        m15703f(this.f25881b + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            m15716a(z);
            i2--;
        }
    }

    /* renamed from: a */
    public void m15717a(BitArray aVar) {
        int i = aVar.f25881b;
        m15703f(this.f25881b + i);
        for (int i2 = 0; i2 < i; i2++) {
            m15716a(aVar.m15721a(i2));
        }
    }

    /* renamed from: b */
    public void m15712b(BitArray aVar) {
        if (this.f25881b == aVar.f25881b) {
            int i = 0;
            while (true) {
                int[] iArr = this.f25880a;
                if (i < iArr.length) {
                    iArr[i] = iArr[i] ^ aVar.f25880a[i];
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
    public void m15718a(int i, byte[] bArr, int i2, int i3) {
        int i4 = i;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = 0;
            for (int i7 = 0; i7 < 8; i7++) {
                if (m15721a(i4)) {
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
    public int[] m15708d() {
        return this.f25880a;
    }

    /* renamed from: e */
    public void m15706e() {
        int[] iArr = new int[this.f25880a.length];
        int i = (this.f25881b - 1) / 32;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            long j = this.f25880a[i3];
            long j2 = ((j & 1431655765) << 1) | ((j >> 1) & 1431655765);
            long j3 = ((j2 & 858993459) << 2) | ((j2 >> 2) & 858993459);
            long j4 = ((j3 & 252645135) << 4) | ((j3 >> 4) & 252645135);
            long j5 = ((j4 & 16711935) << 8) | ((j4 >> 8) & 16711935);
            iArr[i - i3] = (int) (((j5 & 65535) << 16) | ((j5 >> 16) & 65535));
        }
        int i4 = this.f25881b;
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
        this.f25880a = iArr;
    }

    /* renamed from: g */
    private static int[] m15702g(int i) {
        return new int[(i + 31) / 32];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitArray)) {
            return false;
        }
        BitArray aVar = (BitArray) obj;
        return this.f25881b == aVar.f25881b && Arrays.equals(this.f25880a, aVar.f25880a);
    }

    public int hashCode() {
        return (this.f25881b * 31) + Arrays.hashCode(this.f25880a);
    }

    public String toString() {
        int i = this.f25881b;
        StringBuilder sb = new StringBuilder(i + (i / 8) + 1);
        for (int i2 = 0; i2 < this.f25881b; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(m15721a(i2) ? 'X' : '.');
        }
        return sb.toString();
    }

    /* renamed from: f */
    public BitArray clone() {
        return new BitArray((int[]) this.f25880a.clone(), this.f25881b);
    }
}
