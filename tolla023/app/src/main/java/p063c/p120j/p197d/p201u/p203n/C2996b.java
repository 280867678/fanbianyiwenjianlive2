package p063c.p120j.p197d.p201u.p203n;

/* renamed from: c.j.d.u.n.b */
/* loaded from: classes.dex */
public final class C2996b {

    /* renamed from: a */
    private final C2995a f12594a;

    /* renamed from: b */
    private final int[] f12595b;

    public C2996b(C2995a c2995a, int[] iArr) {
        if (iArr.length != 0) {
            this.f12594a = c2995a;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f12595b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f12595b = new int[]{0};
                return;
            }
            int[] iArr2 = new int[length - i];
            this.f12595b = iArr2;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public C2996b m16613a(C2996b c2996b) {
        if (this.f12594a.equals(c2996b.f12594a)) {
            if (m16607g()) {
                return c2996b;
            }
            if (c2996b.m16607g()) {
                return this;
            }
            int[] iArr = this.f12595b;
            int[] iArr2 = c2996b.f12595b;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = C2995a.m16623a(iArr2[i - length], iArr[i]);
            }
            return new C2996b(this.f12594a, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    /* renamed from: b */
    public C2996b[] m16612b(C2996b c2996b) {
        if (this.f12594a.equals(c2996b.f12594a)) {
            if (c2996b.m16607g()) {
                throw new IllegalArgumentException("Divide by 0");
            }
            C2996b m16617g = this.f12594a.m16617g();
            int m16616h = this.f12594a.m16616h(c2996b.m16610d(c2996b.m16608f()));
            C2996b c2996b2 = this;
            while (c2996b2.m16608f() >= c2996b.m16608f() && !c2996b2.m16607g()) {
                int m16608f = c2996b2.m16608f() - c2996b.m16608f();
                int m16614j = this.f12594a.m16614j(c2996b2.m16610d(c2996b2.m16608f()), m16616h);
                C2996b m16604j = c2996b.m16604j(m16608f, m16614j);
                m16617g = m16617g.m16613a(this.f12594a.m16622b(m16608f, m16614j));
                c2996b2 = c2996b2.m16613a(m16604j);
            }
            return new C2996b[]{m16617g, c2996b2};
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    /* renamed from: c */
    public int m16611c(int i) {
        if (i == 0) {
            return m16610d(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f12595b) {
                i2 = C2995a.m16623a(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f12595b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            i4 = C2995a.m16623a(this.f12594a.m16614j(i, i4), this.f12595b[i5]);
        }
        return i4;
    }

    /* renamed from: d */
    public int m16610d(int i) {
        int[] iArr = this.f12595b;
        return iArr[(iArr.length - 1) - i];
    }

    /* renamed from: e */
    public int[] m16609e() {
        return this.f12595b;
    }

    /* renamed from: f */
    public int m16608f() {
        return this.f12595b.length - 1;
    }

    /* renamed from: g */
    public boolean m16607g() {
        return this.f12595b[0] == 0;
    }

    /* renamed from: h */
    public C2996b m16606h(int i) {
        if (i == 0) {
            return this.f12594a.m16617g();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f12595b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f12594a.m16614j(this.f12595b[i2], i);
        }
        return new C2996b(this.f12594a, iArr);
    }

    /* renamed from: i */
    public C2996b m16605i(C2996b c2996b) {
        if (this.f12594a.equals(c2996b.f12594a)) {
            if (m16607g() || c2996b.m16607g()) {
                return this.f12594a.m16617g();
            }
            int[] iArr = this.f12595b;
            int length = iArr.length;
            int[] iArr2 = c2996b.f12595b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = C2995a.m16623a(iArr3[i4], this.f12594a.m16614j(i2, iArr2[i3]));
                }
            }
            return new C2996b(this.f12594a, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    /* renamed from: j */
    public C2996b m16604j(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.f12594a.m16617g();
            }
            int length = this.f12595b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f12594a.m16614j(this.f12595b[i3], i2);
            }
            return new C2996b(this.f12594a, iArr);
        }
        throw new IllegalArgumentException();
    }

    public String toString() {
        char c;
        StringBuilder sb = new StringBuilder(m16608f() * 8);
        for (int m16608f = m16608f(); m16608f >= 0; m16608f--) {
            int m16610d = m16610d(m16608f);
            if (m16610d != 0) {
                if (m16610d < 0) {
                    sb.append(" - ");
                    m16610d = -m16610d;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (m16608f == 0 || m16610d != 1) {
                    int m16615i = this.f12594a.m16615i(m16610d);
                    if (m16615i == 0) {
                        c = '1';
                    } else if (m16615i == 1) {
                        c = 'a';
                    } else {
                        sb.append("a^");
                        sb.append(m16615i);
                    }
                    sb.append(c);
                }
                if (m16608f != 0) {
                    if (m16608f == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(m16608f);
                    }
                }
            }
        }
        return sb.toString();
    }
}
