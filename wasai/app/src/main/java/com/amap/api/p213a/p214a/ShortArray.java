package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.ej */
/* loaded from: classes.dex */
public class ShortArray {

    /* renamed from: a */
    public short[] f9438a;

    /* renamed from: b */
    public int f9439b;

    /* renamed from: c */
    public boolean f9440c;

    public int hashCode() {
        return 42;
    }

    public ShortArray() {
        this(true, 16);
    }

    public ShortArray(boolean z, int i) {
        this.f9440c = z;
        this.f9438a = new short[i];
    }

    /* renamed from: a */
    public void m15458a(short s) {
        short[] sArr = this.f9438a;
        int i = this.f9439b;
        if (i == sArr.length) {
            sArr = m15455d(Math.max(8, (int) (i * 1.75f)));
        }
        int i2 = this.f9439b;
        this.f9439b = i2 + 1;
        sArr[i2] = s;
    }

    /* renamed from: a */
    public short m15459a(int i) {
        if (i < this.f9439b) {
            return this.f9438a[i];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i + " >= " + this.f9439b);
    }

    /* renamed from: b */
    public short m15457b(int i) {
        int i2 = this.f9439b;
        if (i < i2) {
            short[] sArr = this.f9438a;
            short s = sArr[i];
            this.f9439b = i2 - 1;
            if (this.f9440c) {
                System.arraycopy(sArr, i + 1, sArr, i, this.f9439b - i);
            } else {
                sArr[i] = sArr[this.f9439b];
            }
            return s;
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i + " >= " + this.f9439b);
    }

    /* renamed from: a */
    public void m15460a() {
        this.f9439b = 0;
    }

    /* renamed from: c */
    public short[] m15456c(int i) {
        int i2 = this.f9439b + i;
        if (i2 > this.f9438a.length) {
            m15455d(Math.max(8, i2));
        }
        return this.f9438a;
    }

    /* renamed from: d */
    protected short[] m15455d(int i) {
        short[] sArr = new short[i];
        System.arraycopy(this.f9438a, 0, sArr, 0, Math.min(this.f9439b, sArr.length));
        this.f9438a = sArr;
        return sArr;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShortArray)) {
            return false;
        }
        ShortArray ejVar = (ShortArray) obj;
        int i = this.f9439b;
        if (i != ejVar.f9439b) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f9438a[i2] != ejVar.f9438a[i2]) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        if (this.f9439b == 0) {
            return "[]";
        }
        short[] sArr = this.f9438a;
        StringBuilder sb = new StringBuilder(32);
        sb.append('[');
        sb.append((int) sArr[0]);
        for (int i = 1; i < this.f9439b; i++) {
            sb.append(", ");
            sb.append((int) sArr[i]);
        }
        sb.append(']');
        return sb.toString();
    }
}
