package p067e.p170j.p222b.p226o.p228m;

/* renamed from: e.j.b.o.m.b */
/* loaded from: classes.dex */
public final class GenericGFPoly {

    /* renamed from: a */
    public final GenericGF f16728a;

    /* renamed from: b */
    public final int[] f16729b;

    public GenericGFPoly(GenericGF aVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f16728a = aVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f16729b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f16729b = new int[]{0};
                return;
            }
            this.f16729b = new int[length - i];
            int[] iArr2 = this.f16729b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public int[] m5752a() {
        return this.f16729b;
    }

    /* renamed from: b */
    public int m5748b() {
        return this.f16729b.length - 1;
    }

    /* renamed from: c */
    public boolean m5745c() {
        return this.f16729b[0] == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m5748b() * 8);
        for (int b = m5748b(); b >= 0; b--) {
            int b2 = m5747b(b);
            if (b2 != 0) {
                if (b2 < 0) {
                    sb.append(" - ");
                    b2 = -b2;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (b == 0 || b2 != 1) {
                    int c = this.f16728a.m5755c(b2);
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
    public int m5751a(int i) {
        if (i == 0) {
            return m5747b(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f16729b) {
                i2 = GenericGF.m5754c(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f16729b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            i4 = GenericGF.m5754c(this.f16728a.m5757b(i, i4), this.f16729b[i5]);
        }
        return i4;
    }

    /* renamed from: b */
    public int m5747b(int i) {
        int[] iArr = this.f16729b;
        return iArr[(iArr.length - 1) - i];
    }

    /* renamed from: c */
    public GenericGFPoly m5743c(GenericGFPoly bVar) {
        if (!this.f16728a.equals(bVar.f16728a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (m5745c() || bVar.m5745c()) {
            return this.f16728a.m5753d();
        } else {
            int[] iArr = this.f16729b;
            int length = iArr.length;
            int[] iArr2 = bVar.f16729b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = GenericGF.m5754c(iArr3[i4], this.f16728a.m5757b(i2, iArr2[i3]));
                }
            }
            return new GenericGFPoly(this.f16728a, iArr3);
        }
    }

    /* renamed from: b */
    public GenericGFPoly[] m5746b(GenericGFPoly bVar) {
        if (!this.f16728a.equals(bVar.f16728a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (!bVar.m5745c()) {
            GenericGFPoly d = this.f16728a.m5753d();
            int b = this.f16728a.m5758b(bVar.m5747b(bVar.m5748b()));
            GenericGFPoly bVar2 = this;
            while (bVar2.m5748b() >= bVar.m5748b() && !bVar2.m5745c()) {
                int b2 = bVar2.m5748b() - bVar.m5748b();
                int b3 = this.f16728a.m5757b(bVar2.m5747b(bVar2.m5748b()), b);
                GenericGFPoly a = bVar.m5750a(b2, b3);
                d = d.m5749a(this.f16728a.m5760a(b2, b3));
                bVar2 = bVar2.m5749a(a);
            }
            return new GenericGFPoly[]{d, bVar2};
        } else {
            throw new IllegalArgumentException("Divide by 0");
        }
    }

    /* renamed from: a */
    public GenericGFPoly m5749a(GenericGFPoly bVar) {
        if (!this.f16728a.equals(bVar.f16728a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (m5745c()) {
            return bVar;
        } else {
            if (bVar.m5745c()) {
                return this;
            }
            int[] iArr = this.f16729b;
            int[] iArr2 = bVar.f16729b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i = length; i < iArr2.length; i++) {
                iArr3[i] = GenericGF.m5754c(iArr[i - length], iArr2[i]);
            }
            return new GenericGFPoly(this.f16728a, iArr3);
        }
    }

    /* renamed from: c */
    public GenericGFPoly m5744c(int i) {
        if (i == 0) {
            return this.f16728a.m5753d();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f16729b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f16728a.m5757b(this.f16729b[i2], i);
        }
        return new GenericGFPoly(this.f16728a, iArr);
    }

    /* renamed from: a */
    public GenericGFPoly m5750a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f16728a.m5753d();
        } else {
            int length = this.f16729b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f16728a.m5757b(this.f16729b[i3], i2);
            }
            return new GenericGFPoly(this.f16728a, iArr);
        }
    }
}
