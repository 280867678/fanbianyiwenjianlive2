package p063c.p118i.p195d.p199u.p201n;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.u.n.b */
/* loaded from: classes.dex */
public final class C2954b {

    /* renamed from: a */
    private final C2953a f12560a;

    /* renamed from: b */
    private final int[] f12561b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2954b(C2953a c2953a, int[] iArr) {
        if (iArr.length != 0) {
            this.f12560a = c2953a;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f12561b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f12561b = new int[]{0};
                return;
            }
            int[] iArr2 = new int[length - i];
            this.f12561b = iArr2;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C2954b mo10240a(C2954b c2954b) {
        if (this.f12560a.equals(c2954b.f12560a)) {
            if (mo10246g()) {
                return c2954b;
            }
            if (c2954b.mo10246g()) {
                return this;
            }
            int[] iArr = this.f12561b;
            int[] iArr2 = c2954b.f12561b;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = C2953a.m14104a(iArr2[i - length], iArr[i]);
            }
            return new C2954b(this.f12560a, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C2954b[] mo10241b(C2954b c2954b) {
        if (this.f12560a.equals(c2954b.f12560a)) {
            if (c2954b.mo10246g()) {
                throw new IllegalArgumentException("Divide by 0");
            }
            C2954b mo10235g = this.f12560a.mo10235g();
            int mo10236h = this.f12560a.mo10236h(c2954b.mo10243d(c2954b.mo10245f()));
            C2954b c2954b2 = this;
            while (c2954b2.mo10245f() >= c2954b.mo10245f() && !c2954b2.mo10246g()) {
                int mo10245f = c2954b2.mo10245f() - c2954b.mo10245f();
                int mo10238j = this.f12560a.mo10238j(c2954b2.mo10243d(c2954b2.mo10245f()), mo10236h);
                C2954b mo10249j = c2954b.mo10249j(mo10245f, mo10238j);
                mo10235g = mo10235g.mo10240a(this.f12560a.mo10230b(mo10245f, mo10238j));
                c2954b2 = c2954b2.mo10240a(mo10249j);
            }
            return new C2954b[]{mo10235g, c2954b2};
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo10242c(int i) {
        if (i == 0) {
            return mo10243d(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f12561b) {
                i2 = C2953a.m14104a(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f12561b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            i4 = C2953a.m14104a(this.f12560a.mo10238j(i, i4), this.f12561b[i5]);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int mo10243d(int i) {
        int[] iArr = this.f12561b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int[] mo10244e() {
        return this.f12561b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int mo10245f() {
        return this.f12561b.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean mo10246g() {
        return this.f12561b[0] == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public C2954b mo10247h(int i) {
        if (i == 0) {
            return this.f12560a.mo10235g();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f12561b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f12560a.mo10238j(this.f12561b[i2], i);
        }
        return new C2954b(this.f12560a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public C2954b mo10248i(C2954b c2954b) {
        if (this.f12560a.equals(c2954b.f12560a)) {
            if (mo10246g() || c2954b.mo10246g()) {
                return this.f12560a.mo10235g();
            }
            int[] iArr = this.f12561b;
            int length = iArr.length;
            int[] iArr2 = c2954b.f12561b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = C2953a.m14104a(iArr3[i4], this.f12560a.mo10238j(i2, iArr2[i3]));
                }
            }
            return new C2954b(this.f12560a, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public C2954b mo10249j(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.f12560a.mo10235g();
            }
            int length = this.f12561b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f12560a.mo10238j(this.f12561b[i3], i2);
            }
            return new C2954b(this.f12560a, iArr);
        }
        throw new IllegalArgumentException();
    }

    public String toString() {
        char c;
        StringBuilder sb = new StringBuilder(mo10245f() * 8);
        for (int mo10245f = mo10245f(); mo10245f >= 0; mo10245f--) {
            int mo10243d = mo10243d(mo10245f);
            if (mo10243d != 0) {
                if (mo10243d < 0) {
                    sb.append(" - ");
                    mo10243d = -mo10243d;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (mo10245f == 0 || mo10243d != 1) {
                    int mo10237i = this.f12560a.mo10237i(mo10243d);
                    if (mo10237i == 0) {
                        c = '1';
                    } else if (mo10237i == 1) {
                        c = 'a';
                    } else {
                        sb.append("a^");
                        sb.append(mo10237i);
                    }
                    sb.append(c);
                }
                if (mo10245f != 0) {
                    if (mo10245f == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(mo10245f);
                    }
                }
            }
        }
        return sb.toString();
    }
}
