package com.google.p277a.p278a.p279a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.a.a.a.b */
/* loaded from: classes.dex */
public final class GenericGFPoly {

    /* renamed from: a */
    private final GenericGF f14972a;

    /* renamed from: b */
    private final int[] f14973b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GenericGFPoly(GenericGF aVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f14972a = aVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f14973b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f14973b = new int[]{0};
                return;
            }
            this.f14973b = new int[length - i];
            int[] iArr2 = this.f14973b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] m9811a() {
        return this.f14973b;
    }

    /* renamed from: b */
    int m9807b() {
        return this.f14973b.length - 1;
    }

    /* renamed from: c */
    boolean m9805c() {
        return this.f14973b[0] == 0;
    }

    /* renamed from: a */
    int m9810a(int i) {
        int[] iArr = this.f14973b;
        return iArr[(iArr.length - 1) - i];
    }

    /* renamed from: a */
    GenericGFPoly m9808a(GenericGFPoly bVar) {
        if (!this.f14972a.equals(bVar.f14972a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (m9805c()) {
            return bVar;
        } else {
            if (bVar.m9805c()) {
                return this;
            }
            int[] iArr = this.f14973b;
            int[] iArr2 = bVar.f14973b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i = length; i < iArr2.length; i++) {
                iArr3[i] = GenericGF.m9814b(iArr[i - length], iArr2[i]);
            }
            return new GenericGFPoly(this.f14972a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public GenericGFPoly m9806b(GenericGFPoly bVar) {
        if (!this.f14972a.equals(bVar.f14972a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (m9805c() || bVar.m9805c()) {
            return this.f14972a.m9819a();
        } else {
            int[] iArr = this.f14973b;
            int length = iArr.length;
            int[] iArr2 = bVar.f14973b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = GenericGF.m9814b(iArr3[i4], this.f14972a.m9812c(i2, iArr2[i3]));
                }
            }
            return new GenericGFPoly(this.f14972a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public GenericGFPoly m9809a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f14972a.m9819a();
        } else {
            int length = this.f14973b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f14972a.m9812c(this.f14973b[i3], i2);
            }
            return new GenericGFPoly(this.f14972a, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public GenericGFPoly[] m9804c(GenericGFPoly bVar) {
        if (!this.f14972a.equals(bVar.f14972a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (!bVar.m9805c()) {
            GenericGFPoly a = this.f14972a.m9819a();
            int c = this.f14972a.m9813c(bVar.m9810a(bVar.m9807b()));
            GenericGFPoly bVar2 = this;
            while (bVar2.m9807b() >= bVar.m9807b() && !bVar2.m9805c()) {
                int b = bVar2.m9807b() - bVar.m9807b();
                int c2 = this.f14972a.m9812c(bVar2.m9810a(bVar2.m9807b()), c);
                GenericGFPoly a2 = bVar.m9809a(b, c2);
                a = a.m9808a(this.f14972a.m9817a(b, c2));
                bVar2 = bVar2.m9808a(a2);
            }
            return new GenericGFPoly[]{a, bVar2};
        } else {
            throw new IllegalArgumentException("Divide by 0");
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m9807b() * 8);
        for (int b = m9807b(); b >= 0; b--) {
            int a = m9810a(b);
            if (a != 0) {
                if (a < 0) {
                    sb.append(" - ");
                    a = -a;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (b == 0 || a != 1) {
                    int b2 = this.f14972a.m9815b(a);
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
