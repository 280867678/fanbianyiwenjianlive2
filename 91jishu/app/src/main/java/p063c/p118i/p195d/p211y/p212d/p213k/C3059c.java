package p063c.p118i.p195d.p211y.p212d.p213k;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.y.d.k.c */
/* loaded from: classes.dex */
public final class C3059c {

    /* renamed from: a */
    private final C3058b f12773a;

    /* renamed from: b */
    private final int[] f12774b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3059c(C3058b c3058b, int[] iArr) {
        if (iArr.length != 0) {
            this.f12773a = c3058b;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f12774b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f12774b = new int[]{0};
                return;
            }
            int[] iArr2 = new int[length - i];
            this.f12774b = iArr2;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C3059c m15237a(C3059c c3059c) {
        if (this.f12773a.equals(c3059c.f12773a)) {
            if (m15233e()) {
                return c3059c;
            }
            if (c3059c.m15233e()) {
                return this;
            }
            int[] iArr = this.f12774b;
            int[] iArr2 = c3059c.f12774b;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = this.f12773a.m15247a(iArr2[i - length], iArr[i]);
            }
            return new C3059c(this.f12773a, iArr3);
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15236b(int i) {
        if (i == 0) {
            return m15235c(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f12774b) {
                i2 = this.f12773a.m15247a(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f12774b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            C3058b c3058b = this.f12773a;
            i4 = c3058b.m15247a(c3058b.m15239i(i, i4), this.f12774b[i5]);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15235c(int i) {
        int[] iArr = this.f12774b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m15234d() {
        return this.f12774b.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m15233e() {
        return this.f12774b[0] == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public C3059c m15232f(int i) {
        if (i == 0) {
            return this.f12773a.m15242f();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f12774b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f12773a.m15239i(this.f12774b[i2], i);
        }
        return new C3059c(this.f12773a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C3059c m15231g(C3059c c3059c) {
        if (this.f12773a.equals(c3059c.f12773a)) {
            if (m15233e() || c3059c.m15233e()) {
                return this.f12773a.m15242f();
            }
            int[] iArr = this.f12774b;
            int length = iArr.length;
            int[] iArr2 = c3059c.f12774b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    C3058b c3058b = this.f12773a;
                    iArr3[i4] = c3058b.m15247a(iArr3[i4], c3058b.m15239i(i2, iArr2[i3]));
                }
            }
            return new C3059c(this.f12773a, iArr3);
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public C3059c m15230h(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.f12773a.m15242f();
            }
            int length = this.f12774b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f12773a.m15239i(this.f12774b[i3], i2);
            }
            return new C3059c(this.f12773a, iArr);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public C3059c m15229i() {
        int length = this.f12774b.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = this.f12773a.m15238j(0, this.f12774b[i]);
        }
        return new C3059c(this.f12773a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public C3059c m15228j(C3059c c3059c) {
        if (this.f12773a.equals(c3059c.f12773a)) {
            return c3059c.m15233e() ? this : m15237a(c3059c.m15229i());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m15234d() * 8);
        for (int m15234d = m15234d(); m15234d >= 0; m15234d--) {
            int m15235c = m15235c(m15234d);
            if (m15235c != 0) {
                if (m15235c < 0) {
                    sb.append(" - ");
                    m15235c = -m15235c;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (m15234d == 0 || m15235c != 1) {
                    sb.append(m15235c);
                }
                if (m15234d != 0) {
                    if (m15234d == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(m15234d);
                    }
                }
            }
        }
        return sb.toString();
    }
}
