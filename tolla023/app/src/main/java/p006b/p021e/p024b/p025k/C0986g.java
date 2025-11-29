package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p006b.p021e.p024b.C0964d;
import p006b.p021e.p024b.p025k.C0982e;

/* renamed from: b.e.b.k.g */
/* loaded from: classes.dex */
public class C0986g extends C0993l {

    /* renamed from: z1 */
    private C0982e[] f5268z1;

    /* renamed from: c1 */
    private int f5245c1 = -1;

    /* renamed from: d1 */
    private int f5246d1 = -1;

    /* renamed from: e1 */
    private int f5247e1 = -1;

    /* renamed from: f1 */
    private int f5248f1 = -1;

    /* renamed from: g1 */
    private int f5249g1 = -1;

    /* renamed from: h1 */
    private int f5250h1 = -1;

    /* renamed from: i1 */
    private float f5251i1 = 0.5f;

    /* renamed from: j1 */
    private float f5252j1 = 0.5f;

    /* renamed from: k1 */
    private float f5253k1 = 0.5f;

    /* renamed from: l1 */
    private float f5254l1 = 0.5f;

    /* renamed from: m1 */
    private float f5255m1 = 0.5f;

    /* renamed from: n1 */
    private float f5256n1 = 0.5f;

    /* renamed from: o1 */
    private int f5257o1 = 0;

    /* renamed from: p1 */
    private int f5258p1 = 0;

    /* renamed from: q1 */
    private int f5259q1 = 2;

    /* renamed from: r1 */
    private int f5260r1 = 2;

    /* renamed from: s1 */
    private int f5261s1 = 0;

    /* renamed from: t1 */
    private int f5262t1 = -1;

    /* renamed from: u1 */
    private int f5263u1 = 0;

    /* renamed from: v1 */
    private ArrayList<C0987a> f5264v1 = new ArrayList<>();

    /* renamed from: w1 */
    private C0982e[] f5265w1 = null;

    /* renamed from: x1 */
    private C0982e[] f5266x1 = null;

    /* renamed from: y1 */
    private int[] f5267y1 = null;

    /* renamed from: A1 */
    private int f5244A1 = 0;

    /* renamed from: b.e.b.k.g$a */
    /* loaded from: classes.dex */
    public class C0987a {

        /* renamed from: a */
        private int f5269a;

        /* renamed from: d */
        private C0979d f5272d;

        /* renamed from: e */
        private C0979d f5273e;

        /* renamed from: f */
        private C0979d f5274f;

        /* renamed from: g */
        private C0979d f5275g;

        /* renamed from: h */
        private int f5276h;

        /* renamed from: i */
        private int f5277i;

        /* renamed from: j */
        private int f5278j;

        /* renamed from: k */
        private int f5279k;

        /* renamed from: q */
        private int f5285q;

        /* renamed from: b */
        private C0982e f5270b = null;

        /* renamed from: c */
        int f5271c = 0;

        /* renamed from: l */
        private int f5280l = 0;

        /* renamed from: m */
        private int f5281m = 0;

        /* renamed from: n */
        private int f5282n = 0;

        /* renamed from: o */
        private int f5283o = 0;

        /* renamed from: p */
        private int f5284p = 0;

        public C0987a(int i, C0979d c0979d, C0979d c0979d2, C0979d c0979d3, C0979d c0979d4, int i2) {
            C0986g.this = r3;
            this.f5269a = 0;
            this.f5276h = 0;
            this.f5277i = 0;
            this.f5278j = 0;
            this.f5279k = 0;
            this.f5285q = 0;
            this.f5269a = i;
            this.f5272d = c0979d;
            this.f5273e = c0979d2;
            this.f5274f = c0979d3;
            this.f5275g = c0979d4;
            this.f5276h = r3.m23168l1();
            this.f5277i = r3.m23166n1();
            this.f5278j = r3.m23167m1();
            this.f5279k = r3.m23169k1();
            this.f5285q = i2;
        }

        /* renamed from: h */
        private void m23201h() {
            this.f5280l = 0;
            this.f5281m = 0;
            this.f5270b = null;
            this.f5271c = 0;
            int i = this.f5283o;
            for (int i2 = 0; i2 < i && this.f5282n + i2 < C0986g.this.f5244A1; i2++) {
                C0982e c0982e = C0986g.this.f5268z1[this.f5282n + i2];
                if (this.f5269a == 0) {
                    int m23340U = c0982e.m23340U();
                    int i3 = C0986g.this.f5257o1;
                    if (c0982e.m23342T() == 8) {
                        i3 = 0;
                    }
                    this.f5280l += m23340U + i3;
                    int m23232W1 = C0986g.this.m23232W1(c0982e, this.f5285q);
                    if (this.f5270b == null || this.f5271c < m23232W1) {
                        this.f5270b = c0982e;
                        this.f5271c = m23232W1;
                        this.f5281m = m23232W1;
                    }
                } else {
                    int m23231X1 = C0986g.this.m23231X1(c0982e, this.f5285q);
                    int m23232W12 = C0986g.this.m23232W1(c0982e, this.f5285q);
                    int i4 = C0986g.this.f5258p1;
                    if (c0982e.m23342T() == 8) {
                        i4 = 0;
                    }
                    this.f5281m += m23232W12 + i4;
                    if (this.f5270b == null || this.f5271c < m23231X1) {
                        this.f5270b = c0982e;
                        this.f5271c = m23231X1;
                        this.f5280l = m23231X1;
                    }
                }
            }
        }

        /* renamed from: b */
        public void m23207b(C0982e c0982e) {
            int i = 0;
            if (this.f5269a == 0) {
                int m23231X1 = C0986g.this.m23231X1(c0982e, this.f5285q);
                if (c0982e.m23378B() == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
                    this.f5284p++;
                    m23231X1 = 0;
                }
                int i2 = C0986g.this.f5257o1;
                if (c0982e.m23342T() != 8) {
                    i = i2;
                }
                this.f5280l += m23231X1 + i;
                int m23232W1 = C0986g.this.m23232W1(c0982e, this.f5285q);
                if (this.f5270b == null || this.f5271c < m23232W1) {
                    this.f5270b = c0982e;
                    this.f5271c = m23232W1;
                    this.f5281m = m23232W1;
                }
            } else {
                int m23231X12 = C0986g.this.m23231X1(c0982e, this.f5285q);
                int m23232W12 = C0986g.this.m23232W1(c0982e, this.f5285q);
                if (c0982e.m23346R() == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
                    this.f5284p++;
                    m23232W12 = 0;
                }
                int i3 = C0986g.this.f5258p1;
                if (c0982e.m23342T() != 8) {
                    i = i3;
                }
                this.f5281m += m23232W12 + i;
                if (this.f5270b == null || this.f5271c < m23231X12) {
                    this.f5270b = c0982e;
                    this.f5271c = m23231X12;
                    this.f5280l = m23231X12;
                }
            }
            this.f5283o++;
        }

        /* renamed from: c */
        public void m23206c() {
            this.f5271c = 0;
            this.f5270b = null;
            this.f5280l = 0;
            this.f5281m = 0;
            this.f5282n = 0;
            this.f5283o = 0;
            this.f5284p = 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:138:0x024c  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x029a  */
        /* JADX WARN: Removed duplicated region for block: B:152:0x02a5  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x02d0  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m23205d(boolean z, int i, boolean z2) {
            C0979d c0979d;
            C0979d c0979d2;
            int i2;
            C0982e c0982e;
            C0979d c0979d3;
            C0979d c0979d4;
            C0979d c0979d5;
            C0979d c0979d6;
            C0982e c0982e2;
            C0979d c0979d7;
            C0979d c0979d8;
            int i3 = this.f5283o;
            for (int i4 = 0; i4 < i3 && this.f5282n + i4 < C0986g.this.f5244A1; i4++) {
                C0982e c0982e3 = C0986g.this.f5268z1[this.f5282n + i4];
                if (c0982e3 != null) {
                    c0982e3.m23311l0();
                }
            }
            if (i3 == 0 || this.f5270b == null) {
                return;
            }
            boolean z3 = z2 && i == 0;
            int i5 = -1;
            int i6 = -1;
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = z ? (i3 - 1) - i7 : i7;
                if (this.f5282n + i8 >= C0986g.this.f5244A1) {
                    break;
                }
                if (C0986g.this.f5268z1[this.f5282n + i8].m23342T() == 0) {
                    if (i5 == -1) {
                        i5 = i7;
                    }
                    i6 = i7;
                }
            }
            C0982e c0982e4 = null;
            if (this.f5269a == 0) {
                C0982e c0982e5 = this.f5270b;
                c0982e5.m23343S0(C0986g.this.f5246d1);
                int i9 = this.f5277i;
                if (i > 0) {
                    i9 += C0986g.this.f5258p1;
                }
                c0982e5.f5145L.m23401a(this.f5273e, i9);
                if (z2) {
                    c0982e5.f5149N.m23401a(this.f5275g, this.f5279k);
                }
                if (i > 0) {
                    this.f5273e.f5115d.f5149N.m23401a(c0982e5.f5145L, 0);
                }
                if (C0986g.this.f5260r1 == 3 && !c0982e5.m23334X()) {
                    for (int i10 = 0; i10 < i3; i10++) {
                        int i11 = z ? (i3 - 1) - i10 : i10;
                        if (this.f5282n + i11 >= C0986g.this.f5244A1) {
                            break;
                        }
                        c0982e2 = C0986g.this.f5268z1[this.f5282n + i11];
                        if (c0982e2.m23334X()) {
                            break;
                        }
                    }
                }
                c0982e2 = c0982e5;
                int i12 = 0;
                while (i12 < i3) {
                    int i13 = z ? (i3 - 1) - i12 : i12;
                    if (this.f5282n + i13 >= C0986g.this.f5244A1) {
                        return;
                    }
                    C0982e c0982e6 = C0986g.this.f5268z1[this.f5282n + i13];
                    if (i12 == 0) {
                        c0982e6.m23313k(c0982e6.f5143K, this.f5272d, this.f5276h);
                    }
                    if (i13 == 0) {
                        int i14 = C0986g.this.f5245c1;
                        float f = C0986g.this.f5251i1;
                        if (this.f5282n == 0 && C0986g.this.f5247e1 != -1) {
                            i14 = C0986g.this.f5247e1;
                            f = C0986g.this.f5253k1;
                        } else if (z2 && C0986g.this.f5249g1 != -1) {
                            i14 = C0986g.this.f5249g1;
                            f = C0986g.this.f5255m1;
                        }
                        c0982e6.m23377B0(i14);
                        c0982e6.m23379A0(f);
                    }
                    if (i12 == i3 - 1) {
                        c0982e6.m23313k(c0982e6.f5147M, this.f5274f, this.f5278j);
                    }
                    if (c0982e4 != null) {
                        c0982e6.f5143K.m23401a(c0982e4.f5147M, C0986g.this.f5257o1);
                        if (i12 == i5) {
                            c0982e6.f5143K.m23381u(this.f5276h);
                        }
                        c0982e4.f5147M.m23401a(c0982e6.f5143K, 0);
                        if (i12 == i6 + 1) {
                            c0982e4.f5147M.m23381u(this.f5278j);
                        }
                    }
                    if (c0982e6 != c0982e5) {
                        if (C0986g.this.f5260r1 != 3 || !c0982e2.m23334X() || c0982e6 == c0982e2 || !c0982e6.m23334X()) {
                            int i15 = C0986g.this.f5260r1;
                            if (i15 != 0) {
                                if (i15 != 1) {
                                    C0979d c0979d9 = c0982e6.f5145L;
                                    if (z3) {
                                        c0979d9.m23401a(this.f5273e, this.f5277i);
                                        c0982e6.f5149N.m23401a(this.f5275g, this.f5279k);
                                    } else {
                                        c0979d9.m23401a(c0982e5.f5145L, 0);
                                    }
                                }
                                c0979d7 = c0982e6.f5149N;
                                c0979d8 = c0982e5.f5149N;
                            } else {
                                c0979d7 = c0982e6.f5145L;
                                c0979d8 = c0982e5.f5145L;
                            }
                        } else {
                            c0979d7 = c0982e6.f5150O;
                            c0979d8 = c0982e2.f5150O;
                        }
                        c0979d7.m23401a(c0979d8, 0);
                    }
                    i12++;
                    c0982e4 = c0982e6;
                }
                return;
            }
            C0982e c0982e7 = this.f5270b;
            c0982e7.m23377B0(C0986g.this.f5245c1);
            int i16 = this.f5276h;
            if (i > 0) {
                i16 += C0986g.this.f5257o1;
            }
            if (!z) {
                c0982e7.f5143K.m23401a(this.f5272d, i16);
                if (z2) {
                    c0982e7.f5147M.m23401a(this.f5274f, this.f5278j);
                }
                if (i > 0) {
                    c0979d = this.f5272d.f5115d.f5147M;
                    c0979d2 = c0982e7.f5143K;
                    c0979d.m23401a(c0979d2, 0);
                }
                i2 = 0;
                while (i2 < i3) {
                    c0982e = C0986g.this.f5268z1[this.f5282n + i2];
                    if (i2 == 0) {
                    }
                    if (i2 == i3 - 1) {
                    }
                    if (c0982e4 != null) {
                    }
                    if (c0982e != c0982e7) {
                    }
                    i2++;
                    c0982e4 = c0982e;
                }
                return;
            }
            c0982e7.f5147M.m23401a(this.f5274f, i16);
            if (z2) {
                c0982e7.f5143K.m23401a(this.f5272d, this.f5278j);
            }
            if (i > 0) {
                c0979d = this.f5274f.f5115d.f5143K;
                c0979d2 = c0982e7.f5147M;
                c0979d.m23401a(c0979d2, 0);
            }
            i2 = 0;
            while (i2 < i3 && this.f5282n + i2 < C0986g.this.f5244A1) {
                c0982e = C0986g.this.f5268z1[this.f5282n + i2];
                if (i2 == 0) {
                    c0982e.m23313k(c0982e.f5145L, this.f5273e, this.f5277i);
                    int i17 = C0986g.this.f5246d1;
                    float f2 = C0986g.this.f5252j1;
                    if (this.f5282n == 0 && C0986g.this.f5248f1 != -1) {
                        i17 = C0986g.this.f5248f1;
                        f2 = C0986g.this.f5254l1;
                    } else if (z2 && C0986g.this.f5250h1 != -1) {
                        i17 = C0986g.this.f5250h1;
                        f2 = C0986g.this.f5256n1;
                    }
                    c0982e.m23343S0(i17);
                    c0982e.m23345R0(f2);
                }
                if (i2 == i3 - 1) {
                    c0982e.m23313k(c0982e.f5149N, this.f5275g, this.f5279k);
                }
                if (c0982e4 != null) {
                    c0982e.f5145L.m23401a(c0982e4.f5149N, C0986g.this.f5258p1);
                    if (i2 == i5) {
                        c0982e.f5145L.m23381u(this.f5277i);
                    }
                    c0982e4.f5149N.m23401a(c0982e.f5145L, 0);
                    if (i2 == i6 + 1) {
                        c0982e4.f5149N.m23381u(this.f5279k);
                    }
                }
                if (c0982e != c0982e7) {
                    int i18 = C0986g.this.f5259q1;
                    if (z) {
                        if (i18 != 0) {
                            if (i18 == 1) {
                                c0979d5 = c0982e.f5143K;
                                c0979d6 = c0982e7.f5143K;
                                c0979d5.m23401a(c0979d6, 0);
                            } else if (i18 == 2) {
                                c0982e.f5143K.m23401a(c0982e7.f5143K, 0);
                            }
                        }
                        c0979d5 = c0982e.f5147M;
                        c0979d6 = c0982e7.f5147M;
                        c0979d5.m23401a(c0979d6, 0);
                    } else {
                        if (i18 != 0) {
                            if (i18 != 1) {
                                if (i18 == 2) {
                                    C0979d c0979d10 = c0982e.f5143K;
                                    if (z3) {
                                        c0979d10.m23401a(this.f5272d, this.f5276h);
                                        c0982e.f5147M.m23401a(this.f5274f, this.f5278j);
                                    } else {
                                        c0979d10.m23401a(c0982e7.f5143K, 0);
                                    }
                                }
                                i2++;
                                c0982e4 = c0982e;
                            }
                            c0979d3 = c0982e.f5147M;
                            c0979d4 = c0982e7.f5147M;
                        } else {
                            c0979d3 = c0982e.f5143K;
                            c0979d4 = c0982e7.f5143K;
                        }
                        c0979d3.m23401a(c0979d4, 0);
                        i2++;
                        c0982e4 = c0982e;
                    }
                }
                i2++;
                c0982e4 = c0982e;
            }
        }

        /* renamed from: e */
        public int m23204e() {
            return this.f5269a == 1 ? this.f5281m - C0986g.this.f5258p1 : this.f5281m;
        }

        /* renamed from: f */
        public int m23203f() {
            return this.f5269a == 0 ? this.f5280l - C0986g.this.f5257o1 : this.f5280l;
        }

        /* renamed from: g */
        public void m23202g(int i) {
            C0986g c0986g;
            C0982e.EnumC0984b m23378B;
            int m23340U;
            C0982e.EnumC0984b enumC0984b;
            int i2;
            int i3 = this.f5284p;
            if (i3 == 0) {
                return;
            }
            int i4 = this.f5283o;
            int i5 = i / i3;
            for (int i6 = 0; i6 < i4 && this.f5282n + i6 < C0986g.this.f5244A1; i6++) {
                C0982e c0982e = C0986g.this.f5268z1[this.f5282n + i6];
                if (this.f5269a == 0) {
                    if (c0982e != null && c0982e.m23378B() == C0982e.EnumC0984b.MATCH_CONSTRAINT && c0982e.f5193q == 0) {
                        c0986g = C0986g.this;
                        m23378B = C0982e.EnumC0984b.FIXED;
                        enumC0984b = c0982e.m23346R();
                        i2 = c0982e.m23289y();
                        m23340U = i5;
                        c0986g.m23164p1(c0982e, m23378B, m23340U, enumC0984b, i2);
                    }
                } else {
                    if (c0982e != null && c0982e.m23346R() == C0982e.EnumC0984b.MATCH_CONSTRAINT && c0982e.f5195r == 0) {
                        c0986g = C0986g.this;
                        m23378B = c0982e.m23378B();
                        m23340U = c0982e.m23340U();
                        enumC0984b = C0982e.EnumC0984b.FIXED;
                        i2 = i5;
                        c0986g.m23164p1(c0982e, m23378B, m23340U, enumC0984b, i2);
                    }
                }
            }
            m23201h();
        }

        /* renamed from: i */
        public void m23200i(int i) {
            this.f5282n = i;
        }

        /* renamed from: j */
        public void m23199j(int i, C0979d c0979d, C0979d c0979d2, C0979d c0979d3, C0979d c0979d4, int i2, int i3, int i4, int i5, int i6) {
            this.f5269a = i;
            this.f5272d = c0979d;
            this.f5273e = c0979d2;
            this.f5274f = c0979d3;
            this.f5275g = c0979d4;
            this.f5276h = i2;
            this.f5277i = i3;
            this.f5278j = i4;
            this.f5279k = i5;
            this.f5285q = i6;
        }
    }

    /* renamed from: V1 */
    private void m23233V1(boolean z) {
        C0982e c0982e;
        if (this.f5267y1 == null || this.f5266x1 == null || this.f5265w1 == null) {
            return;
        }
        for (int i = 0; i < this.f5244A1; i++) {
            this.f5268z1[i].m23311l0();
        }
        int[] iArr = this.f5267y1;
        int i2 = iArr[0];
        int i3 = iArr[1];
        C0982e c0982e2 = null;
        for (int i4 = 0; i4 < i2; i4++) {
            C0982e c0982e3 = this.f5266x1[z ? (i2 - i4) - 1 : i4];
            if (c0982e3 != null && c0982e3.m23342T() != 8) {
                if (i4 == 0) {
                    c0982e3.m23313k(c0982e3.f5143K, this.f5143K, m23168l1());
                    c0982e3.m23377B0(this.f5245c1);
                    c0982e3.m23379A0(this.f5251i1);
                }
                if (i4 == i2 - 1) {
                    c0982e3.m23313k(c0982e3.f5147M, this.f5147M, m23167m1());
                }
                if (i4 > 0) {
                    c0982e3.m23313k(c0982e3.f5143K, c0982e2.f5147M, this.f5257o1);
                    c0982e2.m23313k(c0982e2.f5147M, c0982e3.f5143K, 0);
                }
                c0982e2 = c0982e3;
            }
        }
        for (int i5 = 0; i5 < i3; i5++) {
            C0982e c0982e4 = this.f5265w1[i5];
            if (c0982e4 != null && c0982e4.m23342T() != 8) {
                if (i5 == 0) {
                    c0982e4.m23313k(c0982e4.f5145L, this.f5145L, m23166n1());
                    c0982e4.m23343S0(this.f5246d1);
                    c0982e4.m23345R0(this.f5252j1);
                }
                if (i5 == i3 - 1) {
                    c0982e4.m23313k(c0982e4.f5149N, this.f5149N, m23169k1());
                }
                if (i5 > 0) {
                    c0982e4.m23313k(c0982e4.f5145L, c0982e2.f5149N, this.f5258p1);
                    c0982e2.m23313k(c0982e2.f5149N, c0982e4.f5145L, 0);
                }
                c0982e2 = c0982e4;
            }
        }
        for (int i6 = 0; i6 < i2; i6++) {
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = (i7 * i2) + i6;
                if (this.f5263u1 == 1) {
                    i8 = (i6 * i3) + i7;
                }
                C0982e[] c0982eArr = this.f5268z1;
                if (i8 < c0982eArr.length && (c0982e = c0982eArr[i8]) != null && c0982e.m23342T() != 8) {
                    C0982e c0982e5 = this.f5266x1[i6];
                    C0982e c0982e6 = this.f5265w1[i7];
                    if (c0982e != c0982e5) {
                        c0982e.m23313k(c0982e.f5143K, c0982e5.f5143K, 0);
                        c0982e.m23313k(c0982e.f5147M, c0982e5.f5147M, 0);
                    }
                    if (c0982e != c0982e6) {
                        c0982e.m23313k(c0982e.f5145L, c0982e6.f5145L, 0);
                        c0982e.m23313k(c0982e.f5149N, c0982e6.f5149N, 0);
                    }
                }
            }
        }
    }

    /* renamed from: W1 */
    public final int m23232W1(C0982e c0982e, int i) {
        if (c0982e == null) {
            return 0;
        }
        if (c0982e.m23346R() == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
            int i2 = c0982e.f5195r;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (c0982e.f5209y * i);
                if (i3 != c0982e.m23289y()) {
                    c0982e.m23355M0(true);
                    m23164p1(c0982e, c0982e.m23378B(), c0982e.m23340U(), C0982e.EnumC0984b.FIXED, i3);
                }
                return i3;
            } else if (i2 == 1) {
                return c0982e.m23289y();
            } else {
                if (i2 == 3) {
                    return (int) ((c0982e.m23340U() * c0982e.f5161Z) + 0.5f);
                }
            }
        }
        return c0982e.m23289y();
    }

    /* renamed from: X1 */
    public final int m23231X1(C0982e c0982e, int i) {
        if (c0982e == null) {
            return 0;
        }
        if (c0982e.m23378B() == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
            int i2 = c0982e.f5193q;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (c0982e.f5203v * i);
                if (i3 != c0982e.m23340U()) {
                    c0982e.m23355M0(true);
                    m23164p1(c0982e, C0982e.EnumC0984b.FIXED, i3, c0982e.m23346R(), c0982e.m23289y());
                }
                return i3;
            } else if (i2 == 1) {
                return c0982e.m23340U();
            } else {
                if (i2 == 3) {
                    return (int) ((c0982e.m23289y() * c0982e.f5161Z) + 0.5f);
                }
            }
        }
        return c0982e.m23340U();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0119 -> B:21:0x0061). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x011b -> B:21:0x0061). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0121 -> B:21:0x0061). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0123 -> B:21:0x0061). Please submit an issue!!! */
    /* renamed from: Y1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m23230Y1(C0982e[] c0982eArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        boolean z;
        C0982e c0982e;
        int i5 = this.f5262t1;
        if (i2 == 0) {
            if (i5 <= 0) {
                i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < i; i7++) {
                    if (i7 > 0) {
                        i6 += this.f5257o1;
                    }
                    C0982e c0982e2 = c0982eArr[i7];
                    if (c0982e2 != null) {
                        i6 += m23231X1(c0982e2, i3);
                        if (i6 > i3) {
                            break;
                        }
                        i5++;
                    }
                }
            }
            i4 = i5;
            i5 = 0;
        } else {
            if (i5 <= 0) {
                i5 = 0;
                int i8 = 0;
                for (int i9 = 0; i9 < i; i9++) {
                    if (i9 > 0) {
                        i8 += this.f5258p1;
                    }
                    C0982e c0982e3 = c0982eArr[i9];
                    if (c0982e3 != null) {
                        i8 += m23232W1(c0982e3, i3);
                        if (i8 > i3) {
                            break;
                        }
                        i5++;
                    }
                }
            }
            i4 = 0;
        }
        if (this.f5267y1 == null) {
            this.f5267y1 = new int[2];
        }
        if ((i5 != 0 || i2 != 1) && (i4 != 0 || i2 != 0)) {
            z = false;
            while (!z) {
                if (i2 == 0) {
                    i5 = (int) Math.ceil(i / i4);
                } else {
                    i4 = (int) Math.ceil(i / i5);
                }
                C0982e[] c0982eArr2 = this.f5266x1;
                if (c0982eArr2 == null || c0982eArr2.length < i4) {
                    this.f5266x1 = new C0982e[i4];
                } else {
                    Arrays.fill(c0982eArr2, (Object) null);
                }
                C0982e[] c0982eArr3 = this.f5265w1;
                if (c0982eArr3 == null || c0982eArr3.length < i5) {
                    this.f5265w1 = new C0982e[i5];
                } else {
                    Arrays.fill(c0982eArr3, (Object) null);
                }
                for (int i10 = 0; i10 < i4; i10++) {
                    for (int i11 = 0; i11 < i5; i11++) {
                        int i12 = (i11 * i4) + i10;
                        if (i2 == 1) {
                            i12 = (i10 * i5) + i11;
                        }
                        if (i12 < c0982eArr.length && (c0982e = c0982eArr[i12]) != null) {
                            int m23231X1 = m23231X1(c0982e, i3);
                            C0982e[] c0982eArr4 = this.f5266x1;
                            if (c0982eArr4[i10] == null || c0982eArr4[i10].m23340U() < m23231X1) {
                                this.f5266x1[i10] = c0982e;
                            }
                            int m23232W1 = m23232W1(c0982e, i3);
                            C0982e[] c0982eArr5 = this.f5265w1;
                            if (c0982eArr5[i11] == null || c0982eArr5[i11].m23289y() < m23232W1) {
                                this.f5265w1[i11] = c0982e;
                            }
                        }
                    }
                }
                int i13 = 0;
                for (int i14 = 0; i14 < i4; i14++) {
                    C0982e c0982e4 = this.f5266x1[i14];
                    if (c0982e4 != null) {
                        if (i14 > 0) {
                            i13 += this.f5257o1;
                        }
                        i13 += m23231X1(c0982e4, i3);
                    }
                }
                int i15 = 0;
                for (int i16 = 0; i16 < i5; i16++) {
                    C0982e c0982e5 = this.f5265w1[i16];
                    if (c0982e5 != null) {
                        if (i16 > 0) {
                            i15 += this.f5258p1;
                        }
                        i15 += m23232W1(c0982e5, i3);
                    }
                }
                iArr[0] = i13;
                iArr[1] = i15;
                if (i2 != 0) {
                    if (i15 > i3 && i5 > 1) {
                        i5--;
                    }
                } else if (i13 > i3 && i4 > 1) {
                    i4--;
                }
                while (!z) {
                }
            }
            int[] iArr2 = this.f5267y1;
            iArr2[0] = i4;
            iArr2[1] = i5;
        }
        z = true;
        while (!z) {
        }
        int[] iArr22 = this.f5267y1;
        iArr22[0] = i4;
        iArr22[1] = i5;
    }

    /* renamed from: Z1 */
    private void m23229Z1(C0982e[] c0982eArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        C0979d c0979d;
        int m23167m1;
        C0979d c0979d2;
        int m23169k1;
        int i6;
        if (i == 0) {
            return;
        }
        this.f5264v1.clear();
        C0987a c0987a = new C0987a(i2, this.f5143K, this.f5145L, this.f5147M, this.f5149N, i3);
        this.f5264v1.add(c0987a);
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        if (i2 == 0) {
            while (i9 < i) {
                C0982e c0982e = c0982eArr[i9];
                int m23231X1 = m23231X1(c0982e, i3);
                if (c0982e.m23378B() == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
                    i7++;
                }
                int i10 = i7;
                boolean z = (i8 == i3 || (this.f5257o1 + i8) + m23231X1 > i3) && c0987a.f5270b != null;
                if (!z && i9 > 0 && (i6 = this.f5262t1) > 0 && i9 % i6 == 0) {
                    z = true;
                }
                if (z) {
                    c0987a = new C0987a(i2, this.f5143K, this.f5145L, this.f5147M, this.f5149N, i3);
                    c0987a.m23200i(i9);
                    this.f5264v1.add(c0987a);
                } else if (i9 > 0) {
                    i8 += this.f5257o1 + m23231X1;
                    c0987a.m23207b(c0982e);
                    i9++;
                    i7 = i10;
                }
                i8 = m23231X1;
                c0987a.m23207b(c0982e);
                i9++;
                i7 = i10;
            }
        } else {
            while (i9 < i) {
                C0982e c0982e2 = c0982eArr[i9];
                int m23232W1 = m23232W1(c0982e2, i3);
                if (c0982e2.m23346R() == C0982e.EnumC0984b.MATCH_CONSTRAINT) {
                    i7++;
                }
                int i11 = i7;
                boolean z2 = (i8 == i3 || (this.f5258p1 + i8) + m23232W1 > i3) && c0987a.f5270b != null;
                if (!z2 && i9 > 0 && (i4 = this.f5262t1) > 0 && i9 % i4 == 0) {
                    z2 = true;
                }
                if (z2) {
                    c0987a = new C0987a(i2, this.f5143K, this.f5145L, this.f5147M, this.f5149N, i3);
                    c0987a.m23200i(i9);
                    this.f5264v1.add(c0987a);
                } else if (i9 > 0) {
                    i8 += this.f5258p1 + m23232W1;
                    c0987a.m23207b(c0982e2);
                    i9++;
                    i7 = i11;
                }
                i8 = m23232W1;
                c0987a.m23207b(c0982e2);
                i9++;
                i7 = i11;
            }
        }
        int size = this.f5264v1.size();
        C0979d c0979d3 = this.f5143K;
        C0979d c0979d4 = this.f5145L;
        C0979d c0979d5 = this.f5147M;
        C0979d c0979d6 = this.f5149N;
        int m23168l1 = m23168l1();
        int m23166n1 = m23166n1();
        int m23167m12 = m23167m1();
        int m23169k12 = m23169k1();
        C0982e.EnumC0984b m23378B = m23378B();
        C0982e.EnumC0984b enumC0984b = C0982e.EnumC0984b.WRAP_CONTENT;
        boolean z3 = m23378B == enumC0984b || m23346R() == enumC0984b;
        if (i7 > 0 && z3) {
            for (int i12 = 0; i12 < size; i12++) {
                C0987a c0987a2 = this.f5264v1.get(i12);
                c0987a2.m23202g(i3 - (i2 == 0 ? c0987a2.m23203f() : c0987a2.m23204e()));
            }
        }
        int i13 = m23166n1;
        int i14 = m23167m12;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = m23168l1;
        C0979d c0979d7 = c0979d4;
        C0979d c0979d8 = c0979d3;
        int i19 = m23169k12;
        while (i17 < size) {
            C0987a c0987a3 = this.f5264v1.get(i17);
            if (i2 == 0) {
                if (i17 < size - 1) {
                    c0979d2 = this.f5264v1.get(i17 + 1).f5270b.f5145L;
                    m23169k1 = 0;
                } else {
                    c0979d2 = this.f5149N;
                    m23169k1 = m23169k1();
                }
                C0979d c0979d9 = c0987a3.f5270b.f5149N;
                C0979d c0979d10 = c0979d8;
                C0979d c0979d11 = c0979d8;
                int i20 = i15;
                C0979d c0979d12 = c0979d7;
                int i21 = i16;
                C0979d c0979d13 = c0979d5;
                C0979d c0979d14 = c0979d5;
                i5 = i17;
                c0987a3.m23199j(i2, c0979d10, c0979d12, c0979d13, c0979d2, i18, i13, i14, m23169k1, i3);
                int max = Math.max(i21, c0987a3.m23203f());
                i15 = i20 + c0987a3.m23204e();
                if (i5 > 0) {
                    i15 += this.f5258p1;
                }
                c0979d8 = c0979d11;
                i16 = max;
                c0979d7 = c0979d9;
                i13 = 0;
                c0979d = c0979d14;
                int i22 = m23169k1;
                c0979d6 = c0979d2;
                i19 = i22;
            } else {
                C0979d c0979d15 = c0979d8;
                int i23 = i15;
                int i24 = i16;
                i5 = i17;
                if (i5 < size - 1) {
                    c0979d = this.f5264v1.get(i5 + 1).f5270b.f5143K;
                    m23167m1 = 0;
                } else {
                    c0979d = this.f5147M;
                    m23167m1 = m23167m1();
                }
                C0979d c0979d16 = c0987a3.f5270b.f5147M;
                c0987a3.m23199j(i2, c0979d15, c0979d7, c0979d, c0979d6, i18, i13, m23167m1, i19, i3);
                i16 = i24 + c0987a3.m23203f();
                int max2 = Math.max(i23, c0987a3.m23204e());
                if (i5 > 0) {
                    i16 += this.f5257o1;
                }
                i15 = max2;
                i14 = m23167m1;
                c0979d8 = c0979d16;
                i18 = 0;
            }
            i17 = i5 + 1;
            c0979d5 = c0979d;
        }
        iArr[0] = i16;
        iArr[1] = i15;
    }

    /* renamed from: a2 */
    private void m23228a2(C0982e[] c0982eArr, int i, int i2, int i3, int[] iArr) {
        C0987a c0987a;
        if (i == 0) {
            return;
        }
        if (this.f5264v1.size() == 0) {
            c0987a = new C0987a(i2, this.f5143K, this.f5145L, this.f5147M, this.f5149N, i3);
            this.f5264v1.add(c0987a);
        } else {
            C0987a c0987a2 = this.f5264v1.get(0);
            c0987a2.m23206c();
            c0987a = c0987a2;
            c0987a.m23199j(i2, this.f5143K, this.f5145L, this.f5147M, this.f5149N, m23168l1(), m23166n1(), m23167m1(), m23169k1(), i3);
        }
        for (int i4 = 0; i4 < i; i4++) {
            c0987a.m23207b(c0982eArr[i4]);
        }
        iArr[0] = c0987a.m23203f();
        iArr[1] = c0987a.m23204e();
    }

    /* renamed from: b2 */
    public void m23227b2(float f) {
        this.f5253k1 = f;
    }

    /* renamed from: c2 */
    public void m23226c2(int i) {
        this.f5247e1 = i;
    }

    /* renamed from: d2 */
    public void m23225d2(float f) {
        this.f5254l1 = f;
    }

    /* renamed from: e2 */
    public void m23224e2(int i) {
        this.f5248f1 = i;
    }

    /* renamed from: f2 */
    public void m23223f2(int i) {
        this.f5259q1 = i;
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: g */
    public void mo23195g(C0964d c0964d, boolean z) {
        super.mo23195g(c0964d, z);
        boolean m23283C1 = m23358L() != null ? ((C0985f) m23358L()).m23283C1() : false;
        int i = this.f5261s1;
        if (i != 0) {
            if (i == 1) {
                int size = this.f5264v1.size();
                int i2 = 0;
                while (i2 < size) {
                    this.f5264v1.get(i2).m23205d(m23283C1, i2, i2 == size + (-1));
                    i2++;
                }
            } else if (i == 2) {
                m23233V1(m23283C1);
            }
        } else if (this.f5264v1.size() > 0) {
            this.f5264v1.get(0).m23205d(m23283C1, 0, true);
        }
        m23161s1(false);
    }

    /* renamed from: g2 */
    public void m23222g2(float f) {
        this.f5251i1 = f;
    }

    /* renamed from: h2 */
    public void m23221h2(int i) {
        this.f5257o1 = i;
    }

    /* renamed from: i2 */
    public void m23220i2(int i) {
        this.f5245c1 = i;
    }

    /* renamed from: j2 */
    public void m23219j2(float f) {
        this.f5255m1 = f;
    }

    /* renamed from: k2 */
    public void m23218k2(int i) {
        this.f5249g1 = i;
    }

    /* renamed from: l2 */
    public void m23217l2(float f) {
        this.f5256n1 = f;
    }

    @Override // p006b.p021e.p024b.p025k.C0991j, p006b.p021e.p024b.p025k.C0982e
    /* renamed from: m */
    public void mo23178m(C0982e c0982e, HashMap<C0982e, C0982e> hashMap) {
        super.mo23178m(c0982e, hashMap);
        C0986g c0986g = (C0986g) c0982e;
        this.f5245c1 = c0986g.f5245c1;
        this.f5246d1 = c0986g.f5246d1;
        this.f5247e1 = c0986g.f5247e1;
        this.f5248f1 = c0986g.f5248f1;
        this.f5249g1 = c0986g.f5249g1;
        this.f5250h1 = c0986g.f5250h1;
        this.f5251i1 = c0986g.f5251i1;
        this.f5252j1 = c0986g.f5252j1;
        this.f5253k1 = c0986g.f5253k1;
        this.f5254l1 = c0986g.f5254l1;
        this.f5255m1 = c0986g.f5255m1;
        this.f5256n1 = c0986g.f5256n1;
        this.f5257o1 = c0986g.f5257o1;
        this.f5258p1 = c0986g.f5258p1;
        this.f5259q1 = c0986g.f5259q1;
        this.f5260r1 = c0986g.f5260r1;
        this.f5261s1 = c0986g.f5261s1;
        this.f5262t1 = c0986g.f5262t1;
        this.f5263u1 = c0986g.f5263u1;
    }

    /* renamed from: m2 */
    public void m23216m2(int i) {
        this.f5250h1 = i;
    }

    /* renamed from: n2 */
    public void m23215n2(int i) {
        this.f5262t1 = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
        if (r18.f5246d1 == (-1)) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0054, code lost:
        r18.f5246d1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0052, code lost:
        if (r18.f5246d1 == (-1)) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00da  */
    @Override // p006b.p021e.p024b.p025k.C0993l
    /* renamed from: o1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo23165o1(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int[] iArr;
        boolean z;
        char c;
        if (this.f5296O0 > 0 && !m23163q1()) {
            m23160t1(0, 0);
            m23161s1(false);
            return;
        }
        int m23168l1 = m23168l1();
        int m23167m1 = m23167m1();
        int m23166n1 = m23166n1();
        int m23169k1 = m23169k1();
        int[] iArr2 = new int[2];
        int i7 = (i2 - m23168l1) - m23167m1;
        int i8 = this.f5263u1;
        if (i8 == 1) {
            i7 = (i4 - m23166n1) - m23169k1;
        }
        int i9 = i7;
        if (i8 == 0) {
            if (this.f5245c1 == -1) {
                this.f5245c1 = 0;
            }
        } else if (this.f5245c1 == -1) {
            this.f5245c1 = 0;
        }
        C0982e[] c0982eArr = this.f5295N0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i5 = this.f5296O0;
            if (i10 >= i5) {
                break;
            }
            if (this.f5295N0[i10].m23342T() == 8) {
                i11++;
            }
            i10++;
        }
        if (i11 > 0) {
            c0982eArr = new C0982e[i5 - i11];
            int i12 = 0;
            for (int i13 = 0; i13 < this.f5296O0; i13++) {
                C0982e c0982e = this.f5295N0[i13];
                if (c0982e.m23342T() != 8) {
                    c0982eArr[i12] = c0982e;
                    i12++;
                }
            }
            i6 = i12;
        } else {
            i6 = i5;
        }
        this.f5268z1 = c0982eArr;
        this.f5244A1 = i6;
        int i14 = this.f5261s1;
        if (i14 == 0) {
            iArr = iArr2;
            z = true;
            m23228a2(c0982eArr, i6, this.f5263u1, i9, iArr2);
        } else if (i14 == 1) {
            iArr = iArr2;
            z = true;
            m23229Z1(c0982eArr, i6, this.f5263u1, i9, iArr2);
        } else if (i14 != 2) {
            iArr = iArr2;
            c = 0;
            z = true;
            int i15 = iArr[c] + m23168l1 + m23167m1;
            char c2 = z ? 1 : 0;
            char c3 = z ? 1 : 0;
            char c4 = z ? 1 : 0;
            char c5 = z ? 1 : 0;
            char c6 = z ? 1 : 0;
            char c7 = z ? 1 : 0;
            int i16 = iArr[c2] + m23166n1 + m23169k1;
            if (i != 1073741824) {
                i15 = i2;
            } else if (i == Integer.MIN_VALUE) {
                i15 = Math.min(i15, i2);
            } else if (i != 0) {
                i15 = 0;
            }
            if (i3 != 1073741824) {
                i16 = i4;
            } else if (i3 == Integer.MIN_VALUE) {
                i16 = Math.min(i16, i4);
            } else if (i3 != 0) {
                i16 = 0;
            }
            m23160t1(i15, i16);
            m23331Y0(i15);
            m23286z0(i16);
            if (this.f5296O0 <= 0) {
                z = false;
            }
            m23161s1(z);
        } else {
            z = true;
            iArr = iArr2;
            m23230Y1(c0982eArr, i6, this.f5263u1, i9, iArr2);
        }
        c = 0;
        int i152 = iArr[c] + m23168l1 + m23167m1;
        char c22 = z ? 1 : 0;
        char c32 = z ? 1 : 0;
        char c42 = z ? 1 : 0;
        char c52 = z ? 1 : 0;
        char c62 = z ? 1 : 0;
        char c72 = z ? 1 : 0;
        int i162 = iArr[c22] + m23166n1 + m23169k1;
        if (i != 1073741824) {
        }
        if (i3 != 1073741824) {
        }
        m23160t1(i152, i162);
        m23331Y0(i152);
        m23286z0(i162);
        if (this.f5296O0 <= 0) {
        }
        m23161s1(z);
    }

    /* renamed from: o2 */
    public void m23214o2(int i) {
        this.f5263u1 = i;
    }

    /* renamed from: p2 */
    public void m23213p2(int i) {
        this.f5260r1 = i;
    }

    /* renamed from: q2 */
    public void m23212q2(float f) {
        this.f5252j1 = f;
    }

    /* renamed from: r2 */
    public void m23211r2(int i) {
        this.f5258p1 = i;
    }

    /* renamed from: s2 */
    public void m23210s2(int i) {
        this.f5246d1 = i;
    }

    /* renamed from: t2 */
    public void m23209t2(int i) {
        this.f5261s1 = i;
    }
}
