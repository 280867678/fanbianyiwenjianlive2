package com.google.zxing.common.reedsolomon;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.common.reedsolomon.b */
/* loaded from: classes2.dex */
public final class GenericGFPoly {

    /* renamed from: a */
    private final GenericGF f25956a;

    /* renamed from: b */
    private final int[] f25957b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GenericGFPoly(GenericGF aVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f25956a = aVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f25957b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f25957b = new int[]{0};
                return;
            }
            this.f25957b = new int[length - i];
            int[] iArr2 = this.f25957b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] m15615a() {
        return this.f25957b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15611b() {
        return this.f25957b.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m15608c() {
        return this.f25957b[0] == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m15614a(int i) {
        int[] iArr = this.f25957b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15610b(int i) {
        if (i == 0) {
            return m15614a(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f25957b) {
                i2 = GenericGF.m15620b(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f25957b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            i4 = GenericGF.m15620b(this.f25956a.m15617c(i, i4), this.f25957b[i5]);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public GenericGFPoly m15612a(GenericGFPoly bVar) {
        if (!this.f25956a.equals(bVar.f25956a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (m15608c()) {
            return bVar;
        } else {
            if (bVar.m15608c()) {
                return this;
            }
            int[] iArr = this.f25957b;
            int[] iArr2 = bVar.f25957b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i = length; i < iArr2.length; i++) {
                iArr3[i] = GenericGF.m15620b(iArr[i - length], iArr2[i]);
            }
            return new GenericGFPoly(this.f25956a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public GenericGFPoly m15609b(GenericGFPoly bVar) {
        if (!this.f25956a.equals(bVar.f25956a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (m15608c() || bVar.m15608c()) {
            return this.f25956a.m15625a();
        } else {
            int[] iArr = this.f25957b;
            int length = iArr.length;
            int[] iArr2 = bVar.f25957b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = GenericGF.m15620b(iArr3[i4], this.f25956a.m15617c(i2, iArr2[i3]));
                }
            }
            return new GenericGFPoly(this.f25956a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public GenericGFPoly m15607c(int i) {
        if (i == 0) {
            return this.f25956a.m15625a();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f25957b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f25956a.m15617c(this.f25957b[i2], i);
        }
        return new GenericGFPoly(this.f25956a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public GenericGFPoly m15613a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f25956a.m15625a();
        } else {
            int length = this.f25957b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f25956a.m15617c(this.f25957b[i3], i2);
            }
            return new GenericGFPoly(this.f25956a, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public GenericGFPoly[] m15606c(GenericGFPoly bVar) {
        if (!this.f25956a.equals(bVar.f25956a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (!bVar.m15608c()) {
            GenericGFPoly a = this.f25956a.m15625a();
            int c = this.f25956a.m15618c(bVar.m15614a(bVar.m15611b()));
            GenericGFPoly bVar2 = this;
            while (bVar2.m15611b() >= bVar.m15611b() && !bVar2.m15608c()) {
                int b = bVar2.m15611b() - bVar.m15611b();
                int c2 = this.f25956a.m15617c(bVar2.m15614a(bVar2.m15611b()), c);
                GenericGFPoly a2 = bVar.m15613a(b, c2);
                a = a.m15612a(this.f25956a.m15623a(b, c2));
                bVar2 = bVar2.m15612a(a2);
            }
            return new GenericGFPoly[]{a, bVar2};
        } else {
            throw new IllegalArgumentException("Divide by 0");
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m15611b() * 8);
        for (int b = m15611b(); b >= 0; b--) {
            int a = m15614a(b);
            if (a != 0) {
                if (a < 0) {
                    sb.append(" - ");
                    a = -a;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (b == 0 || a != 1) {
                    int b2 = this.f25956a.m15621b(a);
                    if (b2 == 0) {
                        sb.append('1');
                    } else if (b2 == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(b2);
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
}
