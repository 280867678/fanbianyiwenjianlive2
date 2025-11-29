package tencent.p747xa;

import java.util.Arrays;

/* renamed from: tencent.xa.a */
/* loaded from: classes.dex */
public final class BitArray implements Cloneable {

    /* renamed from: a */
    public int[] f25354a;

    /* renamed from: b */
    public int f25355b;

    public BitArray() {
        this.f25355b = 0;
        this.f25354a = new int[1];
    }

    /* renamed from: a */
    public void m1255a(boolean z) {
        m1252d(this.f25355b + 1);
        if (z) {
            int[] iArr = this.f25354a;
            int i = this.f25355b;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.f25355b++;
    }

    /* renamed from: b */
    public void m1254b(BitArray aVar) {
        int i = aVar.f25355b;
        m1252d(this.f25355b + i);
        for (int i2 = 0; i2 < i; i2++) {
            m1255a(aVar.m1251e(i2));
        }
    }

    /* renamed from: c */
    public void m1253c(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        m1252d(this.f25355b + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            m1255a(z);
            i2--;
        }
    }

    public Object clone() {
        return new BitArray((int[]) this.f25354a.clone(), this.f25355b);
    }

    /* renamed from: d */
    public final void m1252d(int i) {
        int[] iArr = this.f25354a;
        if (i > iArr.length * 32) {
            int[] iArr2 = new int[(i + 31) / 32];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f25354a = iArr2;
        }
    }

    /* renamed from: e */
    public boolean m1251e(int i) {
        return ((1 << (i & 31)) & this.f25354a[i / 32]) != 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitArray)) {
            return false;
        }
        BitArray aVar = (BitArray) obj;
        return this.f25355b == aVar.f25355b && Arrays.equals(this.f25354a, aVar.f25354a);
    }

    /* renamed from: f */
    public int m1250f() {
        return (this.f25355b + 7) / 8;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f25354a) + (this.f25355b * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f25355b);
        for (int i = 0; i < this.f25355b; i++) {
            if ((i & 7) == 0) {
                sb.append(' ');
            }
            sb.append(m1251e(i) ? 'X' : '.');
        }
        return sb.toString();
    }

    public BitArray(int[] iArr, int i) {
        this.f25354a = iArr;
        this.f25355b = i;
    }
}
