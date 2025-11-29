package p063c.p118i.p195d.p199u;

import java.util.Arrays;

/* renamed from: c.i.d.u.a */
/* loaded from: classes.dex */
public final class C2939a implements Cloneable {

    /* renamed from: a */
    private int[] f12501a;

    /* renamed from: b */
    private int f12502b;

    public C2939a() {
        this.f12502b = 0;
        this.f12501a = new int[1];
    }

    public C2939a(int i) {
        this.f12502b = i;
        this.f12501a = m14020o(i);
    }

    C2939a(int[] iArr, int i) {
        this.f12501a = iArr;
        this.f12502b = i;
    }

    /* renamed from: f */
    private void m14019f(int i) {
        if (i > (this.f12501a.length << 5)) {
            int[] m14020o = m14020o(i);
            int[] iArr = this.f12501a;
            System.arraycopy(iArr, 0, m14020o, 0, iArr.length);
            this.f12501a = m14020o;
        }
    }

    /* renamed from: o */
    private static int[] m14020o(int i) {
        return new int[(i + 31) / 32];
    }

    /* renamed from: a */
    public void mo10165a(boolean z) {
        m14019f(this.f12502b + 1);
        if (z) {
            int[] iArr = this.f12501a;
            int i = this.f12502b;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.f12502b++;
    }

    /* renamed from: b */
    public void mo10166b(C2939a c2939a) {
        int i = c2939a.f12502b;
        m14019f(this.f12502b + i);
        for (int i2 = 0; i2 < i; i2++) {
            mo10165a(c2939a.mo10172g(i2));
        }
    }

    /* renamed from: c */
    public void mo10167c(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        m14019f(this.f12502b + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            mo10165a(z);
            i2--;
        }
    }

    /* renamed from: d */
    public void mo10169d() {
        int length = this.f12501a.length;
        for (int i = 0; i < length; i++) {
            this.f12501a[i] = 0;
        }
    }

    /* renamed from: e */
    public C2939a clone() {
        return new C2939a((int[]) this.f12501a.clone(), this.f12502b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2939a)) {
            return false;
        }
        C2939a c2939a = (C2939a) obj;
        return this.f12502b == c2939a.f12502b && Arrays.equals(this.f12501a, c2939a.f12501a);
    }

    /* renamed from: g */
    public boolean mo10172g(int i) {
        return ((1 << (i & 31)) & this.f12501a[i / 32]) != 0;
    }

    /* renamed from: h */
    public int[] mo10173h() {
        return this.f12501a;
    }

    public int hashCode() {
        return (this.f12502b * 31) + Arrays.hashCode(this.f12501a);
    }

    /* renamed from: i */
    public int mo10175i(int i) {
        int i2 = this.f12502b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (~((1 << (i & 31)) - 1)) & this.f12501a[i3];
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f12501a;
            if (i3 == iArr.length) {
                return this.f12502b;
            }
            i4 = iArr[i3];
        }
        int numberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.f12502b;
        return numberOfTrailingZeros > i5 ? i5 : numberOfTrailingZeros;
    }

    /* renamed from: j */
    public int mo10176j(int i) {
        int i2 = this.f12502b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (~((1 << (i & 31)) - 1)) & (~this.f12501a[i3]);
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f12501a;
            if (i3 == iArr.length) {
                return this.f12502b;
            }
            i4 = ~iArr[i3];
        }
        int numberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.f12502b;
        return numberOfTrailingZeros > i5 ? i5 : numberOfTrailingZeros;
    }

    /* renamed from: k */
    public int mo10177k() {
        return this.f12502b;
    }

    /* renamed from: m */
    public int mo10178m() {
        return (this.f12502b + 7) / 8;
    }

    /* renamed from: n */
    public boolean mo10179n(int i, int i2, boolean z) {
        if (i2 < i || i < 0 || i2 > this.f12502b) {
            throw new IllegalArgumentException();
        }
        if (i2 == i) {
            return true;
        }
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
            int i10 = this.f12501a[i6] & i9;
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

    /* renamed from: p */
    public void mo10180p() {
        int[] iArr = new int[this.f12501a.length];
        int i = (this.f12502b - 1) / 32;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            long j = this.f12501a[i3];
            long j2 = ((j & 1431655765) << 1) | ((j >> 1) & 1431655765);
            long j3 = ((j2 & 858993459) << 2) | ((j2 >> 2) & 858993459);
            long j4 = ((j3 & 252645135) << 4) | ((j3 >> 4) & 252645135);
            long j5 = ((j4 & 16711935) << 8) | ((j4 >> 8) & 16711935);
            iArr[i - i3] = (int) (((j5 & 65535) << 16) | ((j5 >> 16) & 65535));
        }
        int i4 = this.f12502b;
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
        this.f12501a = iArr;
    }

    /* renamed from: q */
    public void mo10181q(int i) {
        int[] iArr = this.f12501a;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) | iArr[i2];
    }

    /* renamed from: r */
    public void mo10182r(int i, int i2) {
        this.f12501a[i / 32] = i2;
    }

    /* renamed from: s */
    public void mo10183s(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < 8; i6++) {
                if (mo10172g(i)) {
                    i5 |= 1 << (7 - i6);
                }
                i++;
            }
            bArr[i2 + i4] = (byte) i5;
        }
    }

    /* renamed from: t */
    public void mo10184t(C2939a c2939a) {
        if (this.f12502b == c2939a.f12502b) {
            int i = 0;
            while (true) {
                int[] iArr = this.f12501a;
                if (i >= iArr.length) {
                    return;
                }
                iArr[i] = iArr[i] ^ c2939a.f12501a[i];
                i++;
            }
        } else {
            throw new IllegalArgumentException("Sizes don't match");
        }
    }

    public String toString() {
        int i = this.f12502b;
        StringBuilder sb = new StringBuilder(i + (i / 8) + 1);
        for (int i2 = 0; i2 < this.f12502b; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(mo10172g(i2) ? 'X' : '.');
        }
        return sb.toString();
    }
}
