package com.google.zxing.common;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class BitArray implements Cloneable {

    /* renamed from: a */
    public int[] f28169a;

    /* renamed from: b */
    public int f28170b;

    public BitArray() {
        this.f28170b = 0;
        this.f28169a = new int[1];
    }

    /* renamed from: a */
    public int m15137a() {
        return this.f28170b;
    }

    /* renamed from: b */
    public boolean m15131b(int i) {
        return ((1 << (i & 31)) & this.f28169a[i / 32]) != 0;
    }

    /* renamed from: c */
    public int m15129c() {
        return (this.f28170b + 7) / 8;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitArray)) {
            return false;
        }
        BitArray bitArray = (BitArray) obj;
        return this.f28170b == bitArray.f28170b && Arrays.equals(this.f28169a, bitArray.f28169a);
    }

    public int hashCode() {
        return (this.f28170b * 31) + Arrays.hashCode(this.f28169a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f28170b);
        for (int i = 0; i < this.f28170b; i++) {
            if ((i & 7) == 0) {
                sb.append(' ');
            }
            sb.append(m15131b(i) ? 'X' : '.');
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static int[] m15128c(int i) {
        return new int[(i + 31) / 32];
    }

    /* renamed from: a */
    public final void m15136a(int i) {
        if (i > this.f28169a.length * 32) {
            int[] c = m15128c(i);
            int[] iArr = this.f28169a;
            System.arraycopy(iArr, 0, c, 0, iArr.length);
            this.f28169a = c;
        }
    }

    /* renamed from: b */
    public void m15130b(BitArray bitArray) {
        if (this.f28169a.length == bitArray.f28169a.length) {
            int i = 0;
            while (true) {
                int[] iArr = this.f28169a;
                if (i < iArr.length) {
                    iArr[i] = iArr[i] ^ bitArray.f28169a[i];
                    i++;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Sizes don't match");
        }
    }

    public BitArray clone() {
        return new BitArray((int[]) this.f28169a.clone(), this.f28170b);
    }

    public BitArray(int[] iArr, int i) {
        this.f28169a = iArr;
        this.f28170b = i;
    }

    /* renamed from: a */
    public void m15132a(boolean z) {
        m15136a(this.f28170b + 1);
        if (z) {
            int[] iArr = this.f28169a;
            int i = this.f28170b;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.f28170b++;
    }

    /* renamed from: a */
    public void m15135a(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        m15136a(this.f28170b + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            m15132a(z);
            i2--;
        }
    }

    /* renamed from: a */
    public void m15133a(BitArray bitArray) {
        int i = bitArray.f28170b;
        m15136a(this.f28170b + i);
        for (int i2 = 0; i2 < i; i2++) {
            m15132a(bitArray.m15131b(i2));
        }
    }

    /* renamed from: a */
    public void m15134a(int i, byte[] bArr, int i2, int i3) {
        int i4 = i;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = i4;
            int i7 = 0;
            for (int i8 = 0; i8 < 8; i8++) {
                if (m15131b(i6)) {
                    i7 |= 1 << (7 - i8);
                }
                i6++;
            }
            bArr[i2 + i5] = (byte) i7;
            i5++;
            i4 = i6;
        }
    }
}
