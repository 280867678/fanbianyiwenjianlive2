package com.google.p277a.p278a;

import java.util.Arrays;

/* renamed from: com.google.a.a.a */
/* loaded from: classes.dex */
public final class BitArray implements Cloneable {

    /* renamed from: a */
    private int[] f14955a;

    /* renamed from: b */
    private int f14956b;

    public BitArray() {
        this.f14956b = 0;
        this.f14955a = new int[1];
    }

    BitArray(int[] iArr, int i) {
        this.f14955a = iArr;
        this.f14956b = i;
    }

    /* renamed from: a */
    public int m9830a() {
        return this.f14956b;
    }

    /* renamed from: b */
    public int m9824b() {
        return (this.f14956b + 7) / 8;
    }

    /* renamed from: b */
    private void m9823b(int i) {
        if (i > (this.f14955a.length << 5)) {
            int[] c = m9820c(i);
            int[] iArr = this.f14955a;
            System.arraycopy(iArr, 0, c, 0, iArr.length);
            this.f14955a = c;
        }
    }

    /* renamed from: a */
    public boolean m9829a(int i) {
        return ((1 << (i & 31)) & this.f14955a[i / 32]) != 0;
    }

    /* renamed from: a */
    public void m9825a(boolean z) {
        m9823b(this.f14956b + 1);
        if (z) {
            int[] iArr = this.f14955a;
            int i = this.f14956b;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.f14956b++;
    }

    /* renamed from: a */
    public void m9828a(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        m9823b(this.f14956b + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            m9825a(z);
            i2--;
        }
    }

    /* renamed from: a */
    public void m9826a(BitArray aVar) {
        int i = aVar.f14956b;
        m9823b(this.f14956b + i);
        for (int i2 = 0; i2 < i; i2++) {
            m9825a(aVar.m9829a(i2));
        }
    }

    /* renamed from: b */
    public void m9822b(BitArray aVar) {
        if (this.f14956b == aVar.f14956b) {
            int i = 0;
            while (true) {
                int[] iArr = this.f14955a;
                if (i < iArr.length) {
                    iArr[i] = iArr[i] ^ aVar.f14955a[i];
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
    public void m9827a(int i, byte[] bArr, int i2, int i3) {
        int i4 = i;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = 0;
            for (int i7 = 0; i7 < 8; i7++) {
                if (m9829a(i4)) {
                    i6 |= 1 << (7 - i7);
                }
                i4++;
            }
            bArr[i2 + i5] = (byte) i6;
            i5++;
            i4 = i4;
        }
    }

    /* renamed from: c */
    private static int[] m9820c(int i) {
        return new int[(i + 31) / 32];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitArray)) {
            return false;
        }
        BitArray aVar = (BitArray) obj;
        return this.f14956b == aVar.f14956b && Arrays.equals(this.f14955a, aVar.f14955a);
    }

    public int hashCode() {
        return (this.f14956b * 31) + Arrays.hashCode(this.f14955a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f14956b);
        for (int i = 0; i < this.f14956b; i++) {
            if ((i & 7) == 0) {
                sb.append(' ');
            }
            sb.append(m9829a(i) ? 'X' : '.');
        }
        return sb.toString();
    }

    /* renamed from: c */
    public BitArray clone() {
        return new BitArray((int[]) this.f14955a.clone(), this.f14956b);
    }
}
