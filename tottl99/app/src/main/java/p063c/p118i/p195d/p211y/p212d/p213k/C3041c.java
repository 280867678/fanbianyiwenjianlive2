package p063c.p118i.p195d.p211y.p212d.p213k;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.y.d.k.c */
/* loaded from: classes.dex */
public final class C3041c {

    /* renamed from: a */
    private final C3040b f12767a;

    /* renamed from: b */
    private final int[] f12768b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3041c(C3040b c3040b, int[] iArr) {
        if (iArr.length != 0) {
            this.f12767a = c3040b;
            int length = iArr.length;
            if (length <= 1 || iArr[0] != 0) {
                this.f12768b = iArr;
                return;
            }
            int i = 1;
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.f12768b = new int[]{0};
                return;
            }
            int[] iArr2 = new int[length - i];
            this.f12768b = iArr2;
            System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C3041c mo10425a(C3041c c3041c) {
        if (this.f12767a.equals(c3041c.f12767a)) {
            if (mo10429e()) {
                return c3041c;
            }
            if (c3041c.mo10429e()) {
                return this;
            }
            int[] iArr = this.f12768b;
            int[] iArr2 = c3041c.f12768b;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = this.f12767a.mo10415a(iArr2[i - length], iArr[i]);
            }
            return new C3041c(this.f12767a, iArr3);
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int mo10426b(int i) {
        if (i == 0) {
            return mo10427c(0);
        }
        if (i == 1) {
            int i2 = 0;
            for (int i3 : this.f12768b) {
                i2 = this.f12767a.mo10415a(i2, i3);
            }
            return i2;
        }
        int[] iArr = this.f12768b;
        int i4 = iArr[0];
        int length = iArr.length;
        for (int i5 = 1; i5 < length; i5++) {
            C3040b c3040b = this.f12767a;
            i4 = c3040b.mo10415a(c3040b.mo10423i(i, i4), this.f12768b[i5]);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo10427c(int i) {
        int[] iArr = this.f12768b;
        return iArr[(iArr.length - 1) - i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int mo10428d() {
        return this.f12768b.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean mo10429e() {
        return this.f12768b[0] == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public C3041c mo10430f(int i) {
        if (i == 0) {
            return this.f12767a.mo10420f();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f12768b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f12767a.mo10423i(this.f12768b[i2], i);
        }
        return new C3041c(this.f12767a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C3041c mo10431g(C3041c c3041c) {
        if (this.f12767a.equals(c3041c.f12767a)) {
            if (mo10429e() || c3041c.mo10429e()) {
                return this.f12767a.mo10420f();
            }
            int[] iArr = this.f12768b;
            int length = iArr.length;
            int[] iArr2 = c3041c.f12768b;
            int length2 = iArr2.length;
            int[] iArr3 = new int[(length + length2) - 1];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    C3040b c3040b = this.f12767a;
                    iArr3[i4] = c3040b.mo10415a(iArr3[i4], c3040b.mo10423i(i2, iArr2[i3]));
                }
            }
            return new C3041c(this.f12767a, iArr3);
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public C3041c mo10432h(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.f12767a.mo10420f();
            }
            int length = this.f12768b.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.f12767a.mo10423i(this.f12768b[i3], i2);
            }
            return new C3041c(this.f12767a, iArr);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public C3041c mo10433i() {
        int length = this.f12768b.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = this.f12767a.mo10424j(0, this.f12768b[i]);
        }
        return new C3041c(this.f12767a, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public C3041c mo10434j(C3041c c3041c) {
        if (this.f12767a.equals(c3041c.f12767a)) {
            return c3041c.mo10429e() ? this : mo10425a(c3041c.mo10433i());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(mo10428d() * 8);
        for (int mo10428d = mo10428d(); mo10428d >= 0; mo10428d--) {
            int mo10427c = mo10427c(mo10428d);
            if (mo10427c != 0) {
                if (mo10427c < 0) {
                    sb.append(" - ");
                    mo10427c = -mo10427c;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (mo10428d == 0 || mo10427c != 1) {
                    sb.append(mo10427c);
                }
                if (mo10428d != 0) {
                    if (mo10428d == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(mo10428d);
                    }
                }
            }
        }
        return sb.toString();
    }
}
