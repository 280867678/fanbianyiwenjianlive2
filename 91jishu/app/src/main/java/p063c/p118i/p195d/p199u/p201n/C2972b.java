package p063c.p118i.p195d.p199u.p201n;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.u.n.b */
/* loaded from: classes.dex */
public final class C2972b {

    /* renamed from: a */
    private final C2971a f12566a;

    /* renamed from: b */
    private final int[] f12567b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2972b(C2971a c2971a, int[] iArr) {
        if (iArr.length != 0) {
            this.f12566a = c2971a;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f12567b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f12567b = new int[]{0};
                return;
            }
            int[] iArr2 = new int[length - i];
            this.f12567b = iArr2;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C2972b m15606a(C2972b c2972b) {
        if (this.f12566a.equals(c2972b.f12566a)) {
            if (m15600g()) {
                return c2972b;
            }
            if (c2972b.m15600g()) {
                return this;
            }
            int[] iArr = this.f12567b;
            int[] iArr2 = c2972b.f12567b;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = C2971a.m15616a(iArr2[i - length], iArr[i]);
            }
            return new C2972b(this.f12566a, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C2972b[] m15605b(C2972b c2972b) {
        if (this.f12566a.equals(c2972b.f12566a)) {
            if (c2972b.m15600g()) {
                throw new IllegalArgumentException("Divide by 0");
            }
            C2972b m15610g = this.f12566a.m15610g();
            int m15609h = this.f12566a.m15609h(c2972b.m15603d(c2972b.m15601f()));
            C2972b c2972b2 = this;
            while (c2972b2.m15601f() >= c2972b.m15601f() && !c2972b2.m15600g()) {
                int m15601f = c2972b2.m15601f() - c2972b.m15601f();
                int m15607j = this.f12566a.m15607j(c2972b2.m15603d(c2972b2.m15601f()), m15609h);
                C2972b m15597j = c2972b.m15597j(m15601f, m15607j);
                m15610g = m15610g.m15606a(this.f12566a.m15615b(m15601f, m15607j));
                c2972b2 = c2972b2.m15606a(m15597j);
            }
            return new C2972b[]{m15610g, c2972b2};
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15604c(int i) {
        if (i == 0) {
            return m15603d(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f12567b) {
                i2 = C2971a.m15616a(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f12567b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            i4 = C2971a.m15616a(this.f12566a.m15607j(i, i4), this.f12567b[i5]);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m15603d(int i) {
        int[] iArr = this.f12567b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int[] m15602e() {
        return this.f12567b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m15601f() {
        return this.f12567b.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m15600g() {
        return this.f12567b[0] == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public C2972b m15599h(int i) {
        if (i == 0) {
            return this.f12566a.m15610g();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f12567b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f12566a.m15607j(this.f12567b[i2], i);
        }
        return new C2972b(this.f12566a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public C2972b m15598i(C2972b c2972b) {
        if (this.f12566a.equals(c2972b.f12566a)) {
            if (m15600g() || c2972b.m15600g()) {
                return this.f12566a.m15610g();
            }
            int[] iArr = this.f12567b;
            int length = iArr.length;
            int[] iArr2 = c2972b.f12567b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = C2971a.m15616a(iArr3[i4], this.f12566a.m15607j(i2, iArr2[i3]));
                }
            }
            return new C2972b(this.f12566a, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public C2972b m15597j(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.f12566a.m15610g();
            }
            int length = this.f12567b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f12566a.m15607j(this.f12567b[i3], i2);
            }
            return new C2972b(this.f12566a, iArr);
        }
        throw new IllegalArgumentException();
    }

    public String toString() {
        char c;
        StringBuilder sb = new StringBuilder(m15601f() * 8);
        for (int m15601f = m15601f(); m15601f >= 0; m15601f--) {
            int m15603d = m15603d(m15601f);
            if (m15603d != 0) {
                if (m15603d < 0) {
                    sb.append(" - ");
                    m15603d = -m15603d;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (m15601f == 0 || m15603d != 1) {
                    int m15608i = this.f12566a.m15608i(m15603d);
                    if (m15608i == 0) {
                        c = '1';
                    } else if (m15608i == 1) {
                        c = 'a';
                    } else {
                        sb.append("a^");
                        sb.append(m15608i);
                    }
                    sb.append(c);
                }
                if (m15601f != 0) {
                    if (m15601f == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(m15601f);
                    }
                }
            }
        }
        return sb.toString();
    }
}
