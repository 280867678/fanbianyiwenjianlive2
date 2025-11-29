package com.android.p331dx.util;

import java.util.Arrays;

/* renamed from: com.android.dx.util.IntList */
/* loaded from: classes.dex */
public final class IntList extends MutabilityControl {

    /* renamed from: b */
    public static final IntList f11136b = new IntList(0);

    /* renamed from: c */
    public int[] f11137c;

    /* renamed from: d */
    public int f11138d;

    /* renamed from: e */
    public boolean f11139e;

    static {
        f11136b.mo33273j();
    }

    public IntList() {
        this(4);
    }

    /* renamed from: b */
    public static IntList m33301b(int i, int i2) {
        IntList intList = new IntList(2);
        intList.m33300c(i);
        intList.m33300c(i2);
        intList.mo33273j();
        return intList;
    }

    /* renamed from: g */
    public static IntList m33295g(int i) {
        IntList intList = new IntList(1);
        intList.m33300c(i);
        intList.mo33273j();
        return intList;
    }

    /* renamed from: a */
    public void m33302a(int i, int i2) {
        if (i <= this.f11138d) {
            m33292q();
            int[] iArr = this.f11137c;
            int i3 = i + 1;
            System.arraycopy(iArr, i, iArr, i3, this.f11138d - i);
            int[] iArr2 = this.f11137c;
            iArr2[i] = i2;
            boolean z = true;
            this.f11138d++;
            if (!this.f11139e || ((i != 0 && i2 <= iArr2[i - 1]) || (i != this.f11138d - 1 && i2 >= this.f11137c[i3]))) {
                z = false;
            }
            this.f11139e = z;
            return;
        }
        throw new IndexOutOfBoundsException("n > size()");
    }

    /* renamed from: c */
    public void m33299c(int i, int i2) {
        m33272k();
        if (i < this.f11138d) {
            try {
                this.f11137c[i] = i2;
                this.f11139e = false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                if (i < 0) {
                    throw new IllegalArgumentException("n < 0");
                }
            }
        } else {
            throw new IndexOutOfBoundsException("n >= size()");
        }
    }

    /* renamed from: d */
    public int m33298d(int i) {
        int i2 = this.f11138d;
        if (!this.f11139e) {
            for (int i3 = 0; i3 < i2; i3++) {
                if (this.f11137c[i3] == i) {
                    return i3;
                }
            }
            return -i2;
        }
        int i4 = i2;
        int i5 = -1;
        while (i4 > i5 + 1) {
            int i6 = ((i4 - i5) >> 1) + i5;
            if (i <= this.f11137c[i6]) {
                i4 = i6;
            } else {
                i5 = i6;
            }
        }
        return i4 != i2 ? i == this.f11137c[i4] ? i4 : (-i4) - 1 : (-i2) - 1;
    }

    /* renamed from: e */
    public boolean m33297e(int i) {
        return m33296f(i) >= 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IntList)) {
            return false;
        }
        IntList intList = (IntList) obj;
        if (!(this.f11139e == intList.f11139e && this.f11138d == intList.f11138d)) {
            return false;
        }
        for (int i = 0; i < this.f11138d; i++) {
            if (this.f11137c[i] != intList.f11137c[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public int m33296f(int i) {
        int d = m33298d(i);
        if (d >= 0) {
            return d;
        }
        return -1;
    }

    public int get(int i) {
        if (i < this.f11138d) {
            try {
                return this.f11137c[i];
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IndexOutOfBoundsException("n < 0");
            }
        } else {
            throw new IndexOutOfBoundsException("n >= size()");
        }
    }

    /* renamed from: h */
    public void m33294h(int i) {
        int i2;
        if (i < this.f11138d) {
            int[] iArr = this.f11137c;
            System.arraycopy(iArr, i + 1, iArr, i, (i2 - i) - 1);
            this.f11138d--;
            return;
        }
        throw new IndexOutOfBoundsException("n >= size()");
    }

    public int hashCode() {
        int i = 0;
        for (int i2 = 0; i2 < this.f11138d; i2++) {
            i = (i * 31) + this.f11137c[i2];
        }
        return i;
    }

    /* renamed from: i */
    public void m33293i(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("newSize < 0");
        } else if (i <= this.f11138d) {
            m33272k();
            this.f11138d = i;
        } else {
            throw new IllegalArgumentException("newSize > size");
        }
    }

    /* renamed from: q */
    public final void m33292q() {
        int i = this.f11138d;
        int[] iArr = this.f11137c;
        if (i == iArr.length) {
            int[] iArr2 = new int[((i * 3) / 2) + 10];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            this.f11137c = iArr2;
        }
    }

    /* renamed from: r */
    public IntList m33291r() {
        int i = this.f11138d;
        IntList intList = new IntList(i);
        for (int i2 = 0; i2 < i; i2++) {
            intList.m33300c(this.f11137c[i2]);
        }
        return intList;
    }

    /* renamed from: s */
    public int m33290s() {
        m33272k();
        this.f11138d--;
        return get(this.f11138d - 1);
    }

    public int size() {
        return this.f11138d;
    }

    /* renamed from: t */
    public void m33289t() {
        m33272k();
        if (!this.f11139e) {
            Arrays.sort(this.f11137c, 0, this.f11138d);
            this.f11139e = true;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f11138d * 5) + 10);
        sb.append('{');
        for (int i = 0; i < this.f11138d; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(this.f11137c[i]);
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: u */
    public int m33288u() {
        return get(this.f11138d - 1);
    }

    public IntList(int i) {
        super(true);
        try {
            this.f11137c = new int[i];
            this.f11138d = 0;
            this.f11139e = true;
        } catch (NegativeArraySizeException unused) {
            throw new IllegalArgumentException("size < 0");
        }
    }

    /* renamed from: c */
    public void m33300c(int i) {
        m33272k();
        m33292q();
        int[] iArr = this.f11137c;
        int i2 = this.f11138d;
        this.f11138d = i2 + 1;
        iArr[i2] = i;
        if (this.f11139e) {
            int i3 = this.f11138d;
            boolean z = true;
            if (i3 > 1) {
                if (i < iArr[i3 - 2]) {
                    z = false;
                }
                this.f11139e = z;
            }
        }
    }
}
