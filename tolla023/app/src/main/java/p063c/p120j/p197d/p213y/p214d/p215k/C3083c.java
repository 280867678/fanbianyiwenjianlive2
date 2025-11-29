package p063c.p120j.p197d.p213y.p214d.p215k;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.d.y.d.k.c */
/* loaded from: classes.dex */
public final class C3083c {

    /* renamed from: a */
    private final C3082b f12801a;

    /* renamed from: b */
    private final int[] f12802b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3083c(C3082b c3082b, int[] iArr) {
        if (iArr.length != 0) {
            this.f12801a = c3082b;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f12802b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f12802b = new int[]{0};
                return;
            }
            int[] iArr2 = new int[length - i];
            this.f12802b = iArr2;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C3083c m16244a(C3083c c3083c) {
        if (this.f12801a.equals(c3083c.f12801a)) {
            if (m16240e()) {
                return c3083c;
            }
            if (c3083c.m16240e()) {
                return this;
            }
            int[] iArr = this.f12802b;
            int[] iArr2 = c3083c.f12802b;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = this.f12801a.m16254a(iArr2[i - length], iArr[i]);
            }
            return new C3083c(this.f12801a, iArr3);
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m16243b(int i) {
        if (i == 0) {
            return m16242c(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f12802b) {
                i2 = this.f12801a.m16254a(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f12802b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            C3082b c3082b = this.f12801a;
            i4 = c3082b.m16254a(c3082b.m16246i(i, i4), this.f12802b[i5]);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m16242c(int i) {
        int[] iArr = this.f12802b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m16241d() {
        return this.f12802b.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m16240e() {
        return this.f12802b[0] == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public C3083c m16239f(int i) {
        if (i == 0) {
            return this.f12801a.m16249f();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f12802b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f12801a.m16246i(this.f12802b[i2], i);
        }
        return new C3083c(this.f12801a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C3083c m16238g(C3083c c3083c) {
        if (this.f12801a.equals(c3083c.f12801a)) {
            if (m16240e() || c3083c.m16240e()) {
                return this.f12801a.m16249f();
            }
            int[] iArr = this.f12802b;
            int length = iArr.length;
            int[] iArr2 = c3083c.f12802b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    C3082b c3082b = this.f12801a;
                    iArr3[i4] = c3082b.m16254a(iArr3[i4], c3082b.m16246i(i2, iArr2[i3]));
                }
            }
            return new C3083c(this.f12801a, iArr3);
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public C3083c m16237h(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.f12801a.m16249f();
            }
            int length = this.f12802b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f12801a.m16246i(this.f12802b[i3], i2);
            }
            return new C3083c(this.f12801a, iArr);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public C3083c m16236i() {
        int length = this.f12802b.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = this.f12801a.m16245j(0, this.f12802b[i]);
        }
        return new C3083c(this.f12801a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public C3083c m16235j(C3083c c3083c) {
        if (this.f12801a.equals(c3083c.f12801a)) {
            return c3083c.m16240e() ? this : m16244a(c3083c.m16236i());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m16241d() * 8);
        for (int m16241d = m16241d(); m16241d >= 0; m16241d--) {
            int m16242c = m16242c(m16241d);
            if (m16242c != 0) {
                if (m16242c < 0) {
                    sb.append(" - ");
                    m16242c = -m16242c;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (m16241d == 0 || m16242c != 1) {
                    sb.append(m16242c);
                }
                if (m16241d != 0) {
                    if (m16241d == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(m16241d);
                    }
                }
            }
        }
        return sb.toString();
    }
}
