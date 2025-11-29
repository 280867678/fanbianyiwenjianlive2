package com.google.zxing.common.reedsolomon;

/* loaded from: classes2.dex */
public final class GenericGFPoly {

    /* renamed from: a */
    public final GenericGF f28229a;

    /* renamed from: b */
    public final int[] f28230b;

    public GenericGFPoly(GenericGF genericGF, int[] iArr) {
        if (iArr.length != 0) {
            this.f28229a = genericGF;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f28230b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f28230b = new int[]{0};
                return;
            }
            this.f28230b = new int[length - i];
            int[] iArr2 = this.f28230b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public int[] m15106a() {
        return this.f28230b;
    }

    /* renamed from: b */
    public int m15102b() {
        return this.f28230b.length - 1;
    }

    /* renamed from: c */
    public boolean m15100c() {
        return this.f28230b[0] == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m15102b() * 8);
        for (int b = m15102b(); b >= 0; b--) {
            int a = m15105a(b);
            if (a != 0) {
                if (a < 0) {
                    sb.append(" - ");
                    a = -a;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (b == 0 || a != 1) {
                    int c = this.f28229a.m15108c(a);
                    if (c == 0) {
                        sb.append('1');
                    } else if (c == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(c);
                    }
                }
                if (b != 0) {
                    if (b == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(b);
                    }
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public int m15105a(int i) {
        int[] iArr = this.f28230b;
        return iArr[(iArr.length - 1) - i];
    }

    /* renamed from: b */
    public GenericGFPoly[] m15101b(GenericGFPoly genericGFPoly) {
        if (!this.f28229a.equals(genericGFPoly.f28229a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (!genericGFPoly.m15100c()) {
            GenericGFPoly b = this.f28229a.m15111b();
            int b2 = this.f28229a.m15110b(genericGFPoly.m15105a(genericGFPoly.m15102b()));
            GenericGFPoly genericGFPoly2 = this;
            while (genericGFPoly2.m15102b() >= genericGFPoly.m15102b() && !genericGFPoly2.m15100c()) {
                int b3 = genericGFPoly2.m15102b() - genericGFPoly.m15102b();
                int c = this.f28229a.m15107c(genericGFPoly2.m15105a(genericGFPoly2.m15102b()), b2);
                GenericGFPoly a = genericGFPoly.m15104a(b3, c);
                b = b.m15103a(this.f28229a.m15109b(b3, c));
                genericGFPoly2 = genericGFPoly2.m15103a(a);
            }
            return new GenericGFPoly[]{b, genericGFPoly2};
        } else {
            throw new IllegalArgumentException("Divide by 0");
        }
    }

    /* renamed from: c */
    public GenericGFPoly m15099c(GenericGFPoly genericGFPoly) {
        if (!this.f28229a.equals(genericGFPoly.f28229a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (m15100c() || genericGFPoly.m15100c()) {
            return this.f28229a.m15111b();
        } else {
            int[] iArr = this.f28230b;
            int length = iArr.length;
            int[] iArr2 = genericGFPoly.f28230b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = GenericGF.m15112a(iArr3[i4], this.f28229a.m15107c(i2, iArr2[i3]));
                }
            }
            return new GenericGFPoly(this.f28229a, iArr3);
        }
    }

    /* renamed from: a */
    public GenericGFPoly m15103a(GenericGFPoly genericGFPoly) {
        if (!this.f28229a.equals(genericGFPoly.f28229a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (m15100c()) {
            return genericGFPoly;
        } else {
            if (genericGFPoly.m15100c()) {
                return this;
            }
            int[] iArr = this.f28230b;
            int[] iArr2 = genericGFPoly.f28230b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i = length; i < iArr2.length; i++) {
                iArr3[i] = GenericGF.m15112a(iArr[i - length], iArr2[i]);
            }
            return new GenericGFPoly(this.f28229a, iArr3);
        }
    }

    /* renamed from: a */
    public GenericGFPoly m15104a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f28229a.m15111b();
        } else {
            int length = this.f28230b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f28229a.m15107c(this.f28230b[i3], i2);
            }
            return new GenericGFPoly(this.f28229a, iArr);
        }
    }
}
