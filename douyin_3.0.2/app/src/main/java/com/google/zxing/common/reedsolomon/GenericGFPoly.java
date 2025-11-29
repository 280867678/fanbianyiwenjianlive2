package com.google.zxing.common.reedsolomon;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.common.reedsolomon.b */
/* loaded from: classes.dex */
public final class GenericGFPoly {

    /* renamed from: a */
    private final GenericGF f23930a;

    /* renamed from: b */
    private final int[] f23931b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GenericGFPoly(GenericGF aVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f23930a = aVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f23931b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f23931b = new int[]{0};
                return;
            }
            this.f23931b = new int[length - i];
            int[] iArr2 = this.f23931b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int[] m13030a() {
        return this.f23931b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m13026b() {
        return this.f23931b.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m13023c() {
        return this.f23931b[0] == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m13029a(int i) {
        int[] iArr = this.f23931b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m13025b(int i) {
        if (i == 0) {
            return m13029a(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f23931b) {
                i2 = GenericGF.m13035b(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f23931b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            i4 = GenericGF.m13035b(this.f23930a.m13032c(i, i4), this.f23931b[i5]);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public GenericGFPoly m13027a(GenericGFPoly bVar) {
        if (!this.f23930a.equals(bVar.f23930a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (m13023c()) {
            return bVar;
        } else {
            if (bVar.m13023c()) {
                return this;
            }
            int[] iArr = this.f23931b;
            int[] iArr2 = bVar.f23931b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i = length; i < iArr2.length; i++) {
                iArr3[i] = GenericGF.m13035b(iArr[i - length], iArr2[i]);
            }
            return new GenericGFPoly(this.f23930a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public GenericGFPoly m13024b(GenericGFPoly bVar) {
        if (!this.f23930a.equals(bVar.f23930a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (m13023c() || bVar.m13023c()) {
            return this.f23930a.m13040a();
        } else {
            int[] iArr = this.f23931b;
            int length = iArr.length;
            int[] iArr2 = bVar.f23931b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = GenericGF.m13035b(iArr3[i4], this.f23930a.m13032c(i2, iArr2[i3]));
                }
            }
            return new GenericGFPoly(this.f23930a, iArr3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public GenericGFPoly m13022c(int i) {
        if (i == 0) {
            return this.f23930a.m13040a();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f23931b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f23930a.m13032c(this.f23931b[i2], i);
        }
        return new GenericGFPoly(this.f23930a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public GenericGFPoly m13028a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f23930a.m13040a();
        } else {
            int length = this.f23931b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f23930a.m13032c(this.f23931b[i3], i2);
            }
            return new GenericGFPoly(this.f23930a, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public GenericGFPoly[] m13021c(GenericGFPoly bVar) {
        if (!this.f23930a.equals(bVar.f23930a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (!bVar.m13023c()) {
            GenericGFPoly a = this.f23930a.m13040a();
            int c = this.f23930a.m13033c(bVar.m13029a(bVar.m13026b()));
            GenericGFPoly bVar2 = this;
            while (bVar2.m13026b() >= bVar.m13026b() && !bVar2.m13023c()) {
                int b = bVar2.m13026b() - bVar.m13026b();
                int c2 = this.f23930a.m13032c(bVar2.m13029a(bVar2.m13026b()), c);
                GenericGFPoly a2 = bVar.m13028a(b, c2);
                a = a.m13027a(this.f23930a.m13038a(b, c2));
                bVar2 = bVar2.m13027a(a2);
            }
            return new GenericGFPoly[]{a, bVar2};
        } else {
            throw new IllegalArgumentException("Divide by 0");
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m13026b() * 8);
        for (int b = m13026b(); b >= 0; b--) {
            int a = m13029a(b);
            if (a != 0) {
                if (a < 0) {
                    sb.append(" - ");
                    a = -a;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (b == 0 || a != 1) {
                    int b2 = this.f23930a.m13036b(a);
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
