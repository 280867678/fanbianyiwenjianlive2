package p067e.p170j.p222b.p239t.p240e.p241j;

/* renamed from: e.j.b.t.e.j.c */
/* loaded from: classes.dex */
public final class ModulusPoly {

    /* renamed from: a */
    public final ModulusGF f16941a;

    /* renamed from: b */
    public final int[] f16942b;

    public ModulusPoly(ModulusGF bVar, int[] iArr) {
        if (iArr.length != 0) {
            this.f16941a = bVar;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f16942b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f16942b = new int[]{0};
                return;
            }
            this.f16942b = new int[length - i];
            int[] iArr2 = this.f16942b;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public int m5331a() {
        return this.f16942b.length - 1;
    }

    /* renamed from: b */
    public boolean m5327b() {
        return this.f16942b[0] == 0;
    }

    /* renamed from: c */
    public ModulusPoly m5322c(ModulusPoly cVar) {
        if (this.f16941a.equals(cVar.f16941a)) {
            return cVar.m5327b() ? this : m5328a(cVar.m5324c());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m5331a() * 8);
        for (int a = m5331a(); a >= 0; a--) {
            int b = m5326b(a);
            if (b != 0) {
                if (b < 0) {
                    sb.append(" - ");
                    b = -b;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (a == 0 || b != 1) {
                    sb.append(b);
                }
                if (a != 0) {
                    if (a == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(a);
                    }
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public int m5330a(int i) {
        if (i == 0) {
            return m5326b(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f16942b) {
                i2 = this.f16941a.m5339a(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f16942b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            ModulusGF bVar = this.f16941a;
            i4 = bVar.m5339a(bVar.m5333c(i, i4), this.f16942b[i5]);
        }
        return i4;
    }

    /* renamed from: b */
    public int m5326b(int i) {
        int[] iArr = this.f16942b;
        return iArr[(iArr.length - 1) - i];
    }

    /* renamed from: b */
    public ModulusPoly m5325b(ModulusPoly cVar) {
        if (!this.f16941a.equals(cVar.f16941a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (m5327b() || cVar.m5327b()) {
            return this.f16941a.m5335c();
        } else {
            int[] iArr = this.f16942b;
            int length = iArr.length;
            int[] iArr2 = cVar.f16942b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    ModulusGF bVar = this.f16941a;
                    iArr3[i4] = bVar.m5339a(iArr3[i4], bVar.m5333c(i2, iArr2[i3]));
                }
            }
            return new ModulusPoly(this.f16941a, iArr3);
        }
    }

    /* renamed from: c */
    public ModulusPoly m5324c() {
        int length = this.f16942b.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = this.f16941a.m5332d(0, this.f16942b[i]);
        }
        return new ModulusPoly(this.f16941a, iArr);
    }

    /* renamed from: a */
    public ModulusPoly m5328a(ModulusPoly cVar) {
        if (!this.f16941a.equals(cVar.f16941a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        } else if (m5327b()) {
            return cVar;
        } else {
            if (cVar.m5327b()) {
                return this;
            }
            int[] iArr = this.f16942b;
            int[] iArr2 = cVar.f16942b;
            if (iArr.length > iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr2.length];
            int length = iArr2.length - iArr.length;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            for (int i = length; i < iArr2.length; i++) {
                iArr3[i] = this.f16941a.m5339a(iArr[i - length], iArr2[i]);
            }
            return new ModulusPoly(this.f16941a, iArr3);
        }
    }

    /* renamed from: c */
    public ModulusPoly m5323c(int i) {
        if (i == 0) {
            return this.f16941a.m5335c();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f16942b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f16941a.m5333c(this.f16942b[i2], i);
        }
        return new ModulusPoly(this.f16941a, iArr);
    }

    /* renamed from: a */
    public ModulusPoly m5329a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f16941a.m5335c();
        } else {
            int length = this.f16942b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f16941a.m5333c(this.f16942b[i3], i2);
            }
            return new ModulusPoly(this.f16941a, iArr);
        }
    }
}
