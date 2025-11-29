package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.dy */
/* loaded from: classes.dex */
public class IntArray {

    /* renamed from: a */
    public int[] f9381a;

    /* renamed from: b */
    public int f9382b;

    /* renamed from: c */
    public boolean f9383c;

    public int hashCode() {
        return 42;
    }

    public IntArray() {
        this(true, 16);
    }

    public IntArray(boolean z, int i) {
        this.f9383c = z;
        this.f9381a = new int[i];
    }

    /* renamed from: a */
    public void m15529a(int i) {
        int[] iArr = this.f9381a;
        int i2 = this.f9382b;
        if (i2 == iArr.length) {
            iArr = m15526d(Math.max(8, (int) (i2 * 1.75f)));
        }
        int i3 = this.f9382b;
        this.f9382b = i3 + 1;
        iArr[i3] = i;
    }

    /* renamed from: b */
    public int m15528b(int i) {
        int i2 = this.f9382b;
        if (i < i2) {
            int[] iArr = this.f9381a;
            int i3 = iArr[i];
            this.f9382b = i2 - 1;
            if (this.f9383c) {
                System.arraycopy(iArr, i + 1, iArr, i, this.f9382b - i);
            } else {
                iArr[i] = iArr[this.f9382b];
            }
            return i3;
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i + " >= " + this.f9382b);
    }

    /* renamed from: a */
    public void m15530a() {
        this.f9382b = 0;
    }

    /* renamed from: c */
    public int[] m15527c(int i) {
        int i2 = this.f9382b + i;
        if (i2 > this.f9381a.length) {
            m15526d(Math.max(8, i2));
        }
        return this.f9381a;
    }

    /* renamed from: d */
    protected int[] m15526d(int i) {
        int[] iArr = new int[i];
        System.arraycopy(this.f9381a, 0, iArr, 0, Math.min(this.f9382b, iArr.length));
        this.f9381a = iArr;
        return iArr;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IntArray)) {
            return false;
        }
        IntArray dyVar = (IntArray) obj;
        int i = this.f9382b;
        if (i != dyVar.f9382b) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f9381a[i2] != dyVar.f9381a[i2]) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        if (this.f9382b == 0) {
            return "[]";
        }
        int[] iArr = this.f9381a;
        StringBuilder sb = new StringBuilder(32);
        sb.append('[');
        sb.append(iArr[0]);
        for (int i = 1; i < this.f9382b; i++) {
            sb.append(", ");
            sb.append(iArr[i]);
        }
        sb.append(']');
        return sb.toString();
    }
}
