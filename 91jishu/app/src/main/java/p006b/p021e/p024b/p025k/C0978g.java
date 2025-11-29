package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p006b.p021e.p024b.C0956d;
import p006b.p021e.p024b.p025k.C0974e;

/* renamed from: b.e.b.k.g */
/* loaded from: classes.dex */
public class C0978g extends C0985l {

    /* renamed from: z1 */
    private C0974e[] f5283z1;

    /* renamed from: c1 */
    private int f5260c1 = -1;

    /* renamed from: d1 */
    private int f5261d1 = -1;

    /* renamed from: e1 */
    private int f5262e1 = -1;

    /* renamed from: f1 */
    private int f5263f1 = -1;

    /* renamed from: g1 */
    private int f5264g1 = -1;

    /* renamed from: h1 */
    private int f5265h1 = -1;

    /* renamed from: i1 */
    private float f5266i1 = 0.5f;

    /* renamed from: j1 */
    private float f5267j1 = 0.5f;

    /* renamed from: k1 */
    private float f5268k1 = 0.5f;

    /* renamed from: l1 */
    private float f5269l1 = 0.5f;

    /* renamed from: m1 */
    private float f5270m1 = 0.5f;

    /* renamed from: n1 */
    private float f5271n1 = 0.5f;

    /* renamed from: o1 */
    private int f5272o1 = 0;

    /* renamed from: p1 */
    private int f5273p1 = 0;

    /* renamed from: q1 */
    private int f5274q1 = 2;

    /* renamed from: r1 */
    private int f5275r1 = 2;

    /* renamed from: s1 */
    private int f5276s1 = 0;

    /* renamed from: t1 */
    private int f5277t1 = -1;

    /* renamed from: u1 */
    private int f5278u1 = 0;

    /* renamed from: v1 */
    private ArrayList<C0979a> f5279v1 = new ArrayList<>();

    /* renamed from: w1 */
    private C0974e[] f5280w1 = null;

    /* renamed from: x1 */
    private C0974e[] f5281x1 = null;

    /* renamed from: y1 */
    private int[] f5282y1 = null;

    /* renamed from: A1 */
    private int f5259A1 = 0;

    /* renamed from: b.e.b.k.g$a */
    /* loaded from: classes.dex */
    public class C0979a {

        /* renamed from: a */
        private int f5284a;

        /* renamed from: d */
        private C0971d f5287d;

        /* renamed from: e */
        private C0971d f5288e;

        /* renamed from: f */
        private C0971d f5289f;

        /* renamed from: g */
        private C0971d f5290g;

        /* renamed from: h */
        private int f5291h;

        /* renamed from: i */
        private int f5292i;

        /* renamed from: j */
        private int f5293j;

        /* renamed from: k */
        private int f5294k;

        /* renamed from: q */
        private int f5300q;

        /* renamed from: b */
        private C0974e f5285b = null;

        /* renamed from: c */
        int f5286c = 0;

        /* renamed from: l */
        private int f5295l = 0;

        /* renamed from: m */
        private int f5296m = 0;

        /* renamed from: n */
        private int f5297n = 0;

        /* renamed from: o */
        private int f5298o = 0;

        /* renamed from: p */
        private int f5299p = 0;

        public C0979a(int i, C0971d c0971d, C0971d c0971d2, C0971d c0971d3, C0971d c0971d4, int i2) {
            C0978g.this = r3;
            this.f5284a = 0;
            this.f5291h = 0;
            this.f5292i = 0;
            this.f5293j = 0;
            this.f5294k = 0;
            this.f5300q = 0;
            this.f5284a = i;
            this.f5287d = c0971d;
            this.f5288e = c0971d2;
            this.f5289f = c0971d3;
            this.f5290g = c0971d4;
            this.f5291h = r3.m22123l1();
            this.f5292i = r3.m22121n1();
            this.f5293j = r3.m22122m1();
            this.f5294k = r3.m22124k1();
            this.f5300q = i2;
        }

        /* renamed from: h */
        private void m22156h() {
            this.f5295l = 0;
            this.f5296m = 0;
            this.f5285b = null;
            this.f5286c = 0;
            int i = this.f5298o;
            for (int i2 = 0; i2 < i && this.f5297n + i2 < C0978g.this.f5259A1; i2++) {
                C0974e c0974e = C0978g.this.f5283z1[this.f5297n + i2];
                if (this.f5284a == 0) {
                    int m22295U = c0974e.m22295U();
                    int i3 = C0978g.this.f5272o1;
                    if (c0974e.m22297T() == 8) {
                        i3 = 0;
                    }
                    this.f5295l += m22295U + i3;
                    int m22187W1 = C0978g.this.m22187W1(c0974e, this.f5300q);
                    if (this.f5285b == null || this.f5286c < m22187W1) {
                        this.f5285b = c0974e;
                        this.f5286c = m22187W1;
                        this.f5296m = m22187W1;
                    }
                } else {
                    int m22186X1 = C0978g.this.m22186X1(c0974e, this.f5300q);
                    int m22187W12 = C0978g.this.m22187W1(c0974e, this.f5300q);
                    int i4 = C0978g.this.f5273p1;
                    if (c0974e.m22297T() == 8) {
                        i4 = 0;
                    }
                    this.f5296m += m22187W12 + i4;
                    if (this.f5285b == null || this.f5286c < m22186X1) {
                        this.f5285b = c0974e;
                        this.f5286c = m22186X1;
                        this.f5295l = m22186X1;
                    }
                }
            }
        }

        /* renamed from: b */
        public void m22162b(C0974e c0974e) {
            int i = 0;
            if (this.f5284a == 0) {
                int m22186X1 = C0978g.this.m22186X1(c0974e, this.f5300q);
                if (c0974e.m22333B() == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
                    this.f5299p++;
                    m22186X1 = 0;
                }
                int i2 = C0978g.this.f5272o1;
                if (c0974e.m22297T() != 8) {
                    i = i2;
                }
                this.f5295l += m22186X1 + i;
                int m22187W1 = C0978g.this.m22187W1(c0974e, this.f5300q);
                if (this.f5285b == null || this.f5286c < m22187W1) {
                    this.f5285b = c0974e;
                    this.f5286c = m22187W1;
                    this.f5296m = m22187W1;
                }
            } else {
                int m22186X12 = C0978g.this.m22186X1(c0974e, this.f5300q);
                int m22187W12 = C0978g.this.m22187W1(c0974e, this.f5300q);
                if (c0974e.m22301R() == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
                    this.f5299p++;
                    m22187W12 = 0;
                }
                int i3 = C0978g.this.f5273p1;
                if (c0974e.m22297T() != 8) {
                    i = i3;
                }
                this.f5296m += m22187W12 + i;
                if (this.f5285b == null || this.f5286c < m22186X12) {
                    this.f5285b = c0974e;
                    this.f5286c = m22186X12;
                    this.f5295l = m22186X12;
                }
            }
            this.f5298o++;
        }

        /* renamed from: c */
        public void m22161c() {
            this.f5286c = 0;
            this.f5285b = null;
            this.f5295l = 0;
            this.f5296m = 0;
            this.f5297n = 0;
            this.f5298o = 0;
            this.f5299p = 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:138:0x024c  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x029a  */
        /* JADX WARN: Removed duplicated region for block: B:152:0x02a5  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x02d0  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m22160d(boolean z, int i, boolean z2) {
            C0971d c0971d;
            C0971d c0971d2;
            int i2;
            C0974e c0974e;
            C0971d c0971d3;
            C0971d c0971d4;
            C0971d c0971d5;
            C0971d c0971d6;
            C0974e c0974e2;
            C0971d c0971d7;
            C0971d c0971d8;
            int i3 = this.f5298o;
            for (int i4 = 0; i4 < i3 && this.f5297n + i4 < C0978g.this.f5259A1; i4++) {
                C0974e c0974e3 = C0978g.this.f5283z1[this.f5297n + i4];
                if (c0974e3 != null) {
                    c0974e3.m22266l0();
                }
            }
            if (i3 == 0 || this.f5285b == null) {
                return;
            }
            boolean z3 = z2 && i == 0;
            int i5 = -1;
            int i6 = -1;
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = z ? (i3 - 1) - i7 : i7;
                if (this.f5297n + i8 >= C0978g.this.f5259A1) {
                    break;
                }
                if (C0978g.this.f5283z1[this.f5297n + i8].m22297T() == 0) {
                    if (i5 == -1) {
                        i5 = i7;
                    }
                    i6 = i7;
                }
            }
            C0974e c0974e4 = null;
            if (this.f5284a == 0) {
                C0974e c0974e5 = this.f5285b;
                c0974e5.m22298S0(C0978g.this.f5261d1);
                int i9 = this.f5292i;
                if (i > 0) {
                    i9 += C0978g.this.f5273p1;
                }
                c0974e5.f5160L.m22356a(this.f5288e, i9);
                if (z2) {
                    c0974e5.f5164N.m22356a(this.f5290g, this.f5294k);
                }
                if (i > 0) {
                    this.f5288e.f5130d.f5164N.m22356a(c0974e5.f5160L, 0);
                }
                if (C0978g.this.f5275r1 == 3 && !c0974e5.m22289X()) {
                    for (int i10 = 0; i10 < i3; i10++) {
                        int i11 = z ? (i3 - 1) - i10 : i10;
                        if (this.f5297n + i11 >= C0978g.this.f5259A1) {
                            break;
                        }
                        c0974e2 = C0978g.this.f5283z1[this.f5297n + i11];
                        if (c0974e2.m22289X()) {
                            break;
                        }
                    }
                }
                c0974e2 = c0974e5;
                int i12 = 0;
                while (i12 < i3) {
                    int i13 = z ? (i3 - 1) - i12 : i12;
                    if (this.f5297n + i13 >= C0978g.this.f5259A1) {
                        return;
                    }
                    C0974e c0974e6 = C0978g.this.f5283z1[this.f5297n + i13];
                    if (i12 == 0) {
                        c0974e6.m22268k(c0974e6.f5158K, this.f5287d, this.f5291h);
                    }
                    if (i13 == 0) {
                        int i14 = C0978g.this.f5260c1;
                        float f = C0978g.this.f5266i1;
                        if (this.f5297n == 0 && C0978g.this.f5262e1 != -1) {
                            i14 = C0978g.this.f5262e1;
                            f = C0978g.this.f5268k1;
                        } else if (z2 && C0978g.this.f5264g1 != -1) {
                            i14 = C0978g.this.f5264g1;
                            f = C0978g.this.f5270m1;
                        }
                        c0974e6.m22332B0(i14);
                        c0974e6.m22334A0(f);
                    }
                    if (i12 == i3 - 1) {
                        c0974e6.m22268k(c0974e6.f5162M, this.f5289f, this.f5293j);
                    }
                    if (c0974e4 != null) {
                        c0974e6.f5158K.m22356a(c0974e4.f5162M, C0978g.this.f5272o1);
                        if (i12 == i5) {
                            c0974e6.f5158K.m22336u(this.f5291h);
                        }
                        c0974e4.f5162M.m22356a(c0974e6.f5158K, 0);
                        if (i12 == i6 + 1) {
                            c0974e4.f5162M.m22336u(this.f5293j);
                        }
                    }
                    if (c0974e6 != c0974e5) {
                        if (C0978g.this.f5275r1 != 3 || !c0974e2.m22289X() || c0974e6 == c0974e2 || !c0974e6.m22289X()) {
                            int i15 = C0978g.this.f5275r1;
                            if (i15 != 0) {
                                if (i15 != 1) {
                                    C0971d c0971d9 = c0974e6.f5160L;
                                    if (z3) {
                                        c0971d9.m22356a(this.f5288e, this.f5292i);
                                        c0974e6.f5164N.m22356a(this.f5290g, this.f5294k);
                                    } else {
                                        c0971d9.m22356a(c0974e5.f5160L, 0);
                                    }
                                }
                                c0971d7 = c0974e6.f5164N;
                                c0971d8 = c0974e5.f5164N;
                            } else {
                                c0971d7 = c0974e6.f5160L;
                                c0971d8 = c0974e5.f5160L;
                            }
                        } else {
                            c0971d7 = c0974e6.f5165O;
                            c0971d8 = c0974e2.f5165O;
                        }
                        c0971d7.m22356a(c0971d8, 0);
                    }
                    i12++;
                    c0974e4 = c0974e6;
                }
                return;
            }
            C0974e c0974e7 = this.f5285b;
            c0974e7.m22332B0(C0978g.this.f5260c1);
            int i16 = this.f5291h;
            if (i > 0) {
                i16 += C0978g.this.f5272o1;
            }
            if (!z) {
                c0974e7.f5158K.m22356a(this.f5287d, i16);
                if (z2) {
                    c0974e7.f5162M.m22356a(this.f5289f, this.f5293j);
                }
                if (i > 0) {
                    c0971d = this.f5287d.f5130d.f5162M;
                    c0971d2 = c0974e7.f5158K;
                    c0971d.m22356a(c0971d2, 0);
                }
                i2 = 0;
                while (i2 < i3) {
                    c0974e = C0978g.this.f5283z1[this.f5297n + i2];
                    if (i2 == 0) {
                    }
                    if (i2 == i3 - 1) {
                    }
                    if (c0974e4 != null) {
                    }
                    if (c0974e != c0974e7) {
                    }
                    i2++;
                    c0974e4 = c0974e;
                }
                return;
            }
            c0974e7.f5162M.m22356a(this.f5289f, i16);
            if (z2) {
                c0974e7.f5158K.m22356a(this.f5287d, this.f5293j);
            }
            if (i > 0) {
                c0971d = this.f5289f.f5130d.f5158K;
                c0971d2 = c0974e7.f5162M;
                c0971d.m22356a(c0971d2, 0);
            }
            i2 = 0;
            while (i2 < i3 && this.f5297n + i2 < C0978g.this.f5259A1) {
                c0974e = C0978g.this.f5283z1[this.f5297n + i2];
                if (i2 == 0) {
                    c0974e.m22268k(c0974e.f5160L, this.f5288e, this.f5292i);
                    int i17 = C0978g.this.f5261d1;
                    float f2 = C0978g.this.f5267j1;
                    if (this.f5297n == 0 && C0978g.this.f5263f1 != -1) {
                        i17 = C0978g.this.f5263f1;
                        f2 = C0978g.this.f5269l1;
                    } else if (z2 && C0978g.this.f5265h1 != -1) {
                        i17 = C0978g.this.f5265h1;
                        f2 = C0978g.this.f5271n1;
                    }
                    c0974e.m22298S0(i17);
                    c0974e.m22300R0(f2);
                }
                if (i2 == i3 - 1) {
                    c0974e.m22268k(c0974e.f5164N, this.f5290g, this.f5294k);
                }
                if (c0974e4 != null) {
                    c0974e.f5160L.m22356a(c0974e4.f5164N, C0978g.this.f5273p1);
                    if (i2 == i5) {
                        c0974e.f5160L.m22336u(this.f5292i);
                    }
                    c0974e4.f5164N.m22356a(c0974e.f5160L, 0);
                    if (i2 == i6 + 1) {
                        c0974e4.f5164N.m22336u(this.f5294k);
                    }
                }
                if (c0974e != c0974e7) {
                    int i18 = C0978g.this.f5274q1;
                    if (z) {
                        if (i18 != 0) {
                            if (i18 == 1) {
                                c0971d5 = c0974e.f5158K;
                                c0971d6 = c0974e7.f5158K;
                                c0971d5.m22356a(c0971d6, 0);
                            } else if (i18 == 2) {
                                c0974e.f5158K.m22356a(c0974e7.f5158K, 0);
                            }
                        }
                        c0971d5 = c0974e.f5162M;
                        c0971d6 = c0974e7.f5162M;
                        c0971d5.m22356a(c0971d6, 0);
                    } else {
                        if (i18 != 0) {
                            if (i18 != 1) {
                                if (i18 == 2) {
                                    C0971d c0971d10 = c0974e.f5158K;
                                    if (z3) {
                                        c0971d10.m22356a(this.f5287d, this.f5291h);
                                        c0974e.f5162M.m22356a(this.f5289f, this.f5293j);
                                    } else {
                                        c0971d10.m22356a(c0974e7.f5158K, 0);
                                    }
                                }
                                i2++;
                                c0974e4 = c0974e;
                            }
                            c0971d3 = c0974e.f5162M;
                            c0971d4 = c0974e7.f5162M;
                        } else {
                            c0971d3 = c0974e.f5158K;
                            c0971d4 = c0974e7.f5158K;
                        }
                        c0971d3.m22356a(c0971d4, 0);
                        i2++;
                        c0974e4 = c0974e;
                    }
                }
                i2++;
                c0974e4 = c0974e;
            }
        }

        /* renamed from: e */
        public int m22159e() {
            return this.f5284a == 1 ? this.f5296m - C0978g.this.f5273p1 : this.f5296m;
        }

        /* renamed from: f */
        public int m22158f() {
            return this.f5284a == 0 ? this.f5295l - C0978g.this.f5272o1 : this.f5295l;
        }

        /* renamed from: g */
        public void m22157g(int i) {
            C0978g c0978g;
            C0974e.EnumC0976b m22333B;
            int m22295U;
            C0974e.EnumC0976b enumC0976b;
            int i2;
            int i3 = this.f5299p;
            if (i3 == 0) {
                return;
            }
            int i4 = this.f5298o;
            int i5 = i / i3;
            for (int i6 = 0; i6 < i4 && this.f5297n + i6 < C0978g.this.f5259A1; i6++) {
                C0974e c0974e = C0978g.this.f5283z1[this.f5297n + i6];
                if (this.f5284a == 0) {
                    if (c0974e != null && c0974e.m22333B() == C0974e.EnumC0976b.MATCH_CONSTRAINT && c0974e.f5208q == 0) {
                        c0978g = C0978g.this;
                        m22333B = C0974e.EnumC0976b.FIXED;
                        enumC0976b = c0974e.m22301R();
                        i2 = c0974e.m22244y();
                        m22295U = i5;
                        c0978g.m22119p1(c0974e, m22333B, m22295U, enumC0976b, i2);
                    }
                } else {
                    if (c0974e != null && c0974e.m22301R() == C0974e.EnumC0976b.MATCH_CONSTRAINT && c0974e.f5210r == 0) {
                        c0978g = C0978g.this;
                        m22333B = c0974e.m22333B();
                        m22295U = c0974e.m22295U();
                        enumC0976b = C0974e.EnumC0976b.FIXED;
                        i2 = i5;
                        c0978g.m22119p1(c0974e, m22333B, m22295U, enumC0976b, i2);
                    }
                }
            }
            m22156h();
        }

        /* renamed from: i */
        public void m22155i(int i) {
            this.f5297n = i;
        }

        /* renamed from: j */
        public void m22154j(int i, C0971d c0971d, C0971d c0971d2, C0971d c0971d3, C0971d c0971d4, int i2, int i3, int i4, int i5, int i6) {
            this.f5284a = i;
            this.f5287d = c0971d;
            this.f5288e = c0971d2;
            this.f5289f = c0971d3;
            this.f5290g = c0971d4;
            this.f5291h = i2;
            this.f5292i = i3;
            this.f5293j = i4;
            this.f5294k = i5;
            this.f5300q = i6;
        }
    }

    /* renamed from: V1 */
    private void m22188V1(boolean z) {
        C0974e c0974e;
        if (this.f5282y1 == null || this.f5281x1 == null || this.f5280w1 == null) {
            return;
        }
        for (int i = 0; i < this.f5259A1; i++) {
            this.f5283z1[i].m22266l0();
        }
        int[] iArr = this.f5282y1;
        int i2 = iArr[0];
        int i3 = iArr[1];
        C0974e c0974e2 = null;
        for (int i4 = 0; i4 < i2; i4++) {
            C0974e c0974e3 = this.f5281x1[z ? (i2 - i4) - 1 : i4];
            if (c0974e3 != null && c0974e3.m22297T() != 8) {
                if (i4 == 0) {
                    c0974e3.m22268k(c0974e3.f5158K, this.f5158K, m22123l1());
                    c0974e3.m22332B0(this.f5260c1);
                    c0974e3.m22334A0(this.f5266i1);
                }
                if (i4 == i2 - 1) {
                    c0974e3.m22268k(c0974e3.f5162M, this.f5162M, m22122m1());
                }
                if (i4 > 0) {
                    c0974e3.m22268k(c0974e3.f5158K, c0974e2.f5162M, this.f5272o1);
                    c0974e2.m22268k(c0974e2.f5162M, c0974e3.f5158K, 0);
                }
                c0974e2 = c0974e3;
            }
        }
        for (int i5 = 0; i5 < i3; i5++) {
            C0974e c0974e4 = this.f5280w1[i5];
            if (c0974e4 != null && c0974e4.m22297T() != 8) {
                if (i5 == 0) {
                    c0974e4.m22268k(c0974e4.f5160L, this.f5160L, m22121n1());
                    c0974e4.m22298S0(this.f5261d1);
                    c0974e4.m22300R0(this.f5267j1);
                }
                if (i5 == i3 - 1) {
                    c0974e4.m22268k(c0974e4.f5164N, this.f5164N, m22124k1());
                }
                if (i5 > 0) {
                    c0974e4.m22268k(c0974e4.f5160L, c0974e2.f5164N, this.f5273p1);
                    c0974e2.m22268k(c0974e2.f5164N, c0974e4.f5160L, 0);
                }
                c0974e2 = c0974e4;
            }
        }
        for (int i6 = 0; i6 < i2; i6++) {
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = (i7 * i2) + i6;
                if (this.f5278u1 == 1) {
                    i8 = (i6 * i3) + i7;
                }
                C0974e[] c0974eArr = this.f5283z1;
                if (i8 < c0974eArr.length && (c0974e = c0974eArr[i8]) != null && c0974e.m22297T() != 8) {
                    C0974e c0974e5 = this.f5281x1[i6];
                    C0974e c0974e6 = this.f5280w1[i7];
                    if (c0974e != c0974e5) {
                        c0974e.m22268k(c0974e.f5158K, c0974e5.f5158K, 0);
                        c0974e.m22268k(c0974e.f5162M, c0974e5.f5162M, 0);
                    }
                    if (c0974e != c0974e6) {
                        c0974e.m22268k(c0974e.f5160L, c0974e6.f5160L, 0);
                        c0974e.m22268k(c0974e.f5164N, c0974e6.f5164N, 0);
                    }
                }
            }
        }
    }

    /* renamed from: W1 */
    public final int m22187W1(C0974e c0974e, int i) {
        if (c0974e == null) {
            return 0;
        }
        if (c0974e.m22301R() == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
            int i2 = c0974e.f5210r;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (c0974e.f5224y * i);
                if (i3 != c0974e.m22244y()) {
                    c0974e.m22310M0(true);
                    m22119p1(c0974e, c0974e.m22333B(), c0974e.m22295U(), C0974e.EnumC0976b.FIXED, i3);
                }
                return i3;
            } else if (i2 == 1) {
                return c0974e.m22244y();
            } else {
                if (i2 == 3) {
                    return (int) ((c0974e.m22295U() * c0974e.f5176Z) + 0.5f);
                }
            }
        }
        return c0974e.m22244y();
    }

    /* renamed from: X1 */
    public final int m22186X1(C0974e c0974e, int i) {
        if (c0974e == null) {
            return 0;
        }
        if (c0974e.m22333B() == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
            int i2 = c0974e.f5208q;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (c0974e.f5218v * i);
                if (i3 != c0974e.m22295U()) {
                    c0974e.m22310M0(true);
                    m22119p1(c0974e, C0974e.EnumC0976b.FIXED, i3, c0974e.m22301R(), c0974e.m22244y());
                }
                return i3;
            } else if (i2 == 1) {
                return c0974e.m22295U();
            } else {
                if (i2 == 3) {
                    return (int) ((c0974e.m22244y() * c0974e.f5176Z) + 0.5f);
                }
            }
        }
        return c0974e.m22295U();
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
    private void m22185Y1(C0974e[] c0974eArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        boolean z;
        C0974e c0974e;
        int i5 = this.f5277t1;
        if (i2 == 0) {
            if (i5 <= 0) {
                i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < i; i7++) {
                    if (i7 > 0) {
                        i6 += this.f5272o1;
                    }
                    C0974e c0974e2 = c0974eArr[i7];
                    if (c0974e2 != null) {
                        i6 += m22186X1(c0974e2, i3);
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
                        i8 += this.f5273p1;
                    }
                    C0974e c0974e3 = c0974eArr[i9];
                    if (c0974e3 != null) {
                        i8 += m22187W1(c0974e3, i3);
                        if (i8 > i3) {
                            break;
                        }
                        i5++;
                    }
                }
            }
            i4 = 0;
        }
        if (this.f5282y1 == null) {
            this.f5282y1 = new int[2];
        }
        if ((i5 != 0 || i2 != 1) && (i4 != 0 || i2 != 0)) {
            z = false;
            while (!z) {
                if (i2 == 0) {
                    i5 = (int) Math.ceil(i / i4);
                } else {
                    i4 = (int) Math.ceil(i / i5);
                }
                C0974e[] c0974eArr2 = this.f5281x1;
                if (c0974eArr2 == null || c0974eArr2.length < i4) {
                    this.f5281x1 = new C0974e[i4];
                } else {
                    Arrays.fill(c0974eArr2, (Object) null);
                }
                C0974e[] c0974eArr3 = this.f5280w1;
                if (c0974eArr3 == null || c0974eArr3.length < i5) {
                    this.f5280w1 = new C0974e[i5];
                } else {
                    Arrays.fill(c0974eArr3, (Object) null);
                }
                for (int i10 = 0; i10 < i4; i10++) {
                    for (int i11 = 0; i11 < i5; i11++) {
                        int i12 = (i11 * i4) + i10;
                        if (i2 == 1) {
                            i12 = (i10 * i5) + i11;
                        }
                        if (i12 < c0974eArr.length && (c0974e = c0974eArr[i12]) != null) {
                            int m22186X1 = m22186X1(c0974e, i3);
                            C0974e[] c0974eArr4 = this.f5281x1;
                            if (c0974eArr4[i10] == null || c0974eArr4[i10].m22295U() < m22186X1) {
                                this.f5281x1[i10] = c0974e;
                            }
                            int m22187W1 = m22187W1(c0974e, i3);
                            C0974e[] c0974eArr5 = this.f5280w1;
                            if (c0974eArr5[i11] == null || c0974eArr5[i11].m22244y() < m22187W1) {
                                this.f5280w1[i11] = c0974e;
                            }
                        }
                    }
                }
                int i13 = 0;
                for (int i14 = 0; i14 < i4; i14++) {
                    C0974e c0974e4 = this.f5281x1[i14];
                    if (c0974e4 != null) {
                        if (i14 > 0) {
                            i13 += this.f5272o1;
                        }
                        i13 += m22186X1(c0974e4, i3);
                    }
                }
                int i15 = 0;
                for (int i16 = 0; i16 < i5; i16++) {
                    C0974e c0974e5 = this.f5280w1[i16];
                    if (c0974e5 != null) {
                        if (i16 > 0) {
                            i15 += this.f5273p1;
                        }
                        i15 += m22187W1(c0974e5, i3);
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
            int[] iArr2 = this.f5282y1;
            iArr2[0] = i4;
            iArr2[1] = i5;
        }
        z = true;
        while (!z) {
        }
        int[] iArr22 = this.f5282y1;
        iArr22[0] = i4;
        iArr22[1] = i5;
    }

    /* renamed from: Z1 */
    private void m22184Z1(C0974e[] c0974eArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        C0971d c0971d;
        int m22122m1;
        C0971d c0971d2;
        int m22124k1;
        int i6;
        if (i == 0) {
            return;
        }
        this.f5279v1.clear();
        C0979a c0979a = new C0979a(i2, this.f5158K, this.f5160L, this.f5162M, this.f5164N, i3);
        this.f5279v1.add(c0979a);
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        if (i2 == 0) {
            while (i9 < i) {
                C0974e c0974e = c0974eArr[i9];
                int m22186X1 = m22186X1(c0974e, i3);
                if (c0974e.m22333B() == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
                    i7++;
                }
                int i10 = i7;
                boolean z = (i8 == i3 || (this.f5272o1 + i8) + m22186X1 > i3) && c0979a.f5285b != null;
                if (!z && i9 > 0 && (i6 = this.f5277t1) > 0 && i9 % i6 == 0) {
                    z = true;
                }
                if (z) {
                    c0979a = new C0979a(i2, this.f5158K, this.f5160L, this.f5162M, this.f5164N, i3);
                    c0979a.m22155i(i9);
                    this.f5279v1.add(c0979a);
                } else if (i9 > 0) {
                    i8 += this.f5272o1 + m22186X1;
                    c0979a.m22162b(c0974e);
                    i9++;
                    i7 = i10;
                }
                i8 = m22186X1;
                c0979a.m22162b(c0974e);
                i9++;
                i7 = i10;
            }
        } else {
            while (i9 < i) {
                C0974e c0974e2 = c0974eArr[i9];
                int m22187W1 = m22187W1(c0974e2, i3);
                if (c0974e2.m22301R() == C0974e.EnumC0976b.MATCH_CONSTRAINT) {
                    i7++;
                }
                int i11 = i7;
                boolean z2 = (i8 == i3 || (this.f5273p1 + i8) + m22187W1 > i3) && c0979a.f5285b != null;
                if (!z2 && i9 > 0 && (i4 = this.f5277t1) > 0 && i9 % i4 == 0) {
                    z2 = true;
                }
                if (z2) {
                    c0979a = new C0979a(i2, this.f5158K, this.f5160L, this.f5162M, this.f5164N, i3);
                    c0979a.m22155i(i9);
                    this.f5279v1.add(c0979a);
                } else if (i9 > 0) {
                    i8 += this.f5273p1 + m22187W1;
                    c0979a.m22162b(c0974e2);
                    i9++;
                    i7 = i11;
                }
                i8 = m22187W1;
                c0979a.m22162b(c0974e2);
                i9++;
                i7 = i11;
            }
        }
        int size = this.f5279v1.size();
        C0971d c0971d3 = this.f5158K;
        C0971d c0971d4 = this.f5160L;
        C0971d c0971d5 = this.f5162M;
        C0971d c0971d6 = this.f5164N;
        int m22123l1 = m22123l1();
        int m22121n1 = m22121n1();
        int m22122m12 = m22122m1();
        int m22124k12 = m22124k1();
        C0974e.EnumC0976b m22333B = m22333B();
        C0974e.EnumC0976b enumC0976b = C0974e.EnumC0976b.WRAP_CONTENT;
        boolean z3 = m22333B == enumC0976b || m22301R() == enumC0976b;
        if (i7 > 0 && z3) {
            for (int i12 = 0; i12 < size; i12++) {
                C0979a c0979a2 = this.f5279v1.get(i12);
                c0979a2.m22157g(i3 - (i2 == 0 ? c0979a2.m22158f() : c0979a2.m22159e()));
            }
        }
        int i13 = m22121n1;
        int i14 = m22122m12;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = m22123l1;
        C0971d c0971d7 = c0971d4;
        C0971d c0971d8 = c0971d3;
        int i19 = m22124k12;
        while (i17 < size) {
            C0979a c0979a3 = this.f5279v1.get(i17);
            if (i2 == 0) {
                if (i17 < size - 1) {
                    c0971d2 = this.f5279v1.get(i17 + 1).f5285b.f5160L;
                    m22124k1 = 0;
                } else {
                    c0971d2 = this.f5164N;
                    m22124k1 = m22124k1();
                }
                C0971d c0971d9 = c0979a3.f5285b.f5164N;
                C0971d c0971d10 = c0971d8;
                C0971d c0971d11 = c0971d8;
                int i20 = i15;
                C0971d c0971d12 = c0971d7;
                int i21 = i16;
                C0971d c0971d13 = c0971d5;
                C0971d c0971d14 = c0971d5;
                i5 = i17;
                c0979a3.m22154j(i2, c0971d10, c0971d12, c0971d13, c0971d2, i18, i13, i14, m22124k1, i3);
                int max = Math.max(i21, c0979a3.m22158f());
                i15 = i20 + c0979a3.m22159e();
                if (i5 > 0) {
                    i15 += this.f5273p1;
                }
                c0971d8 = c0971d11;
                i16 = max;
                c0971d7 = c0971d9;
                i13 = 0;
                c0971d = c0971d14;
                int i22 = m22124k1;
                c0971d6 = c0971d2;
                i19 = i22;
            } else {
                C0971d c0971d15 = c0971d8;
                int i23 = i15;
                int i24 = i16;
                i5 = i17;
                if (i5 < size - 1) {
                    c0971d = this.f5279v1.get(i5 + 1).f5285b.f5158K;
                    m22122m1 = 0;
                } else {
                    c0971d = this.f5162M;
                    m22122m1 = m22122m1();
                }
                C0971d c0971d16 = c0979a3.f5285b.f5162M;
                c0979a3.m22154j(i2, c0971d15, c0971d7, c0971d, c0971d6, i18, i13, m22122m1, i19, i3);
                i16 = i24 + c0979a3.m22158f();
                int max2 = Math.max(i23, c0979a3.m22159e());
                if (i5 > 0) {
                    i16 += this.f5272o1;
                }
                i15 = max2;
                i14 = m22122m1;
                c0971d8 = c0971d16;
                i18 = 0;
            }
            i17 = i5 + 1;
            c0971d5 = c0971d;
        }
        iArr[0] = i16;
        iArr[1] = i15;
    }

    /* renamed from: a2 */
    private void m22183a2(C0974e[] c0974eArr, int i, int i2, int i3, int[] iArr) {
        C0979a c0979a;
        if (i == 0) {
            return;
        }
        if (this.f5279v1.size() == 0) {
            c0979a = new C0979a(i2, this.f5158K, this.f5160L, this.f5162M, this.f5164N, i3);
            this.f5279v1.add(c0979a);
        } else {
            C0979a c0979a2 = this.f5279v1.get(0);
            c0979a2.m22161c();
            c0979a = c0979a2;
            c0979a.m22154j(i2, this.f5158K, this.f5160L, this.f5162M, this.f5164N, m22123l1(), m22121n1(), m22122m1(), m22124k1(), i3);
        }
        for (int i4 = 0; i4 < i; i4++) {
            c0979a.m22162b(c0974eArr[i4]);
        }
        iArr[0] = c0979a.m22158f();
        iArr[1] = c0979a.m22159e();
    }

    /* renamed from: b2 */
    public void m22182b2(float f) {
        this.f5268k1 = f;
    }

    /* renamed from: c2 */
    public void m22181c2(int i) {
        this.f5262e1 = i;
    }

    /* renamed from: d2 */
    public void m22180d2(float f) {
        this.f5269l1 = f;
    }

    /* renamed from: e2 */
    public void m22179e2(int i) {
        this.f5263f1 = i;
    }

    /* renamed from: f2 */
    public void m22178f2(int i) {
        this.f5274q1 = i;
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: g */
    public void mo22150g(C0956d c0956d, boolean z) {
        super.mo22150g(c0956d, z);
        boolean m22238C1 = m22313L() != null ? ((C0977f) m22313L()).m22238C1() : false;
        int i = this.f5276s1;
        if (i != 0) {
            if (i == 1) {
                int size = this.f5279v1.size();
                int i2 = 0;
                while (i2 < size) {
                    this.f5279v1.get(i2).m22160d(m22238C1, i2, i2 == size + (-1));
                    i2++;
                }
            } else if (i == 2) {
                m22188V1(m22238C1);
            }
        } else if (this.f5279v1.size() > 0) {
            this.f5279v1.get(0).m22160d(m22238C1, 0, true);
        }
        m22116s1(false);
    }

    /* renamed from: g2 */
    public void m22177g2(float f) {
        this.f5266i1 = f;
    }

    /* renamed from: h2 */
    public void m22176h2(int i) {
        this.f5272o1 = i;
    }

    /* renamed from: i2 */
    public void m22175i2(int i) {
        this.f5260c1 = i;
    }

    /* renamed from: j2 */
    public void m22174j2(float f) {
        this.f5270m1 = f;
    }

    /* renamed from: k2 */
    public void m22173k2(int i) {
        this.f5264g1 = i;
    }

    /* renamed from: l2 */
    public void m22172l2(float f) {
        this.f5271n1 = f;
    }

    @Override // p006b.p021e.p024b.p025k.C0983j, p006b.p021e.p024b.p025k.C0974e
    /* renamed from: m */
    public void mo22133m(C0974e c0974e, HashMap<C0974e, C0974e> hashMap) {
        super.mo22133m(c0974e, hashMap);
        C0978g c0978g = (C0978g) c0974e;
        this.f5260c1 = c0978g.f5260c1;
        this.f5261d1 = c0978g.f5261d1;
        this.f5262e1 = c0978g.f5262e1;
        this.f5263f1 = c0978g.f5263f1;
        this.f5264g1 = c0978g.f5264g1;
        this.f5265h1 = c0978g.f5265h1;
        this.f5266i1 = c0978g.f5266i1;
        this.f5267j1 = c0978g.f5267j1;
        this.f5268k1 = c0978g.f5268k1;
        this.f5269l1 = c0978g.f5269l1;
        this.f5270m1 = c0978g.f5270m1;
        this.f5271n1 = c0978g.f5271n1;
        this.f5272o1 = c0978g.f5272o1;
        this.f5273p1 = c0978g.f5273p1;
        this.f5274q1 = c0978g.f5274q1;
        this.f5275r1 = c0978g.f5275r1;
        this.f5276s1 = c0978g.f5276s1;
        this.f5277t1 = c0978g.f5277t1;
        this.f5278u1 = c0978g.f5278u1;
    }

    /* renamed from: m2 */
    public void m22171m2(int i) {
        this.f5265h1 = i;
    }

    /* renamed from: n2 */
    public void m22170n2(int i) {
        this.f5277t1 = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
        if (r18.f5261d1 == (-1)) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0054, code lost:
        r18.f5261d1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0052, code lost:
        if (r18.f5261d1 == (-1)) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00da  */
    @Override // p006b.p021e.p024b.p025k.C0985l
    /* renamed from: o1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo22120o1(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int[] iArr;
        boolean z;
        char c;
        if (this.f5311O0 > 0 && !m22118q1()) {
            m22115t1(0, 0);
            m22116s1(false);
            return;
        }
        int m22123l1 = m22123l1();
        int m22122m1 = m22122m1();
        int m22121n1 = m22121n1();
        int m22124k1 = m22124k1();
        int[] iArr2 = new int[2];
        int i7 = (i2 - m22123l1) - m22122m1;
        int i8 = this.f5278u1;
        if (i8 == 1) {
            i7 = (i4 - m22121n1) - m22124k1;
        }
        int i9 = i7;
        if (i8 == 0) {
            if (this.f5260c1 == -1) {
                this.f5260c1 = 0;
            }
        } else if (this.f5260c1 == -1) {
            this.f5260c1 = 0;
        }
        C0974e[] c0974eArr = this.f5310N0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i5 = this.f5311O0;
            if (i10 >= i5) {
                break;
            }
            if (this.f5310N0[i10].m22297T() == 8) {
                i11++;
            }
            i10++;
        }
        if (i11 > 0) {
            c0974eArr = new C0974e[i5 - i11];
            int i12 = 0;
            for (int i13 = 0; i13 < this.f5311O0; i13++) {
                C0974e c0974e = this.f5310N0[i13];
                if (c0974e.m22297T() != 8) {
                    c0974eArr[i12] = c0974e;
                    i12++;
                }
            }
            i6 = i12;
        } else {
            i6 = i5;
        }
        this.f5283z1 = c0974eArr;
        this.f5259A1 = i6;
        int i14 = this.f5276s1;
        if (i14 == 0) {
            iArr = iArr2;
            z = true;
            m22183a2(c0974eArr, i6, this.f5278u1, i9, iArr2);
        } else if (i14 == 1) {
            iArr = iArr2;
            z = true;
            m22184Z1(c0974eArr, i6, this.f5278u1, i9, iArr2);
        } else if (i14 != 2) {
            iArr = iArr2;
            c = 0;
            z = true;
            int i15 = iArr[c] + m22123l1 + m22122m1;
            char c2 = z ? 1 : 0;
            char c3 = z ? 1 : 0;
            char c4 = z ? 1 : 0;
            char c5 = z ? 1 : 0;
            char c6 = z ? 1 : 0;
            char c7 = z ? 1 : 0;
            int i16 = iArr[c2] + m22121n1 + m22124k1;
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
            m22115t1(i15, i16);
            m22286Y0(i15);
            m22241z0(i16);
            if (this.f5311O0 <= 0) {
                z = false;
            }
            m22116s1(z);
        } else {
            z = true;
            iArr = iArr2;
            m22185Y1(c0974eArr, i6, this.f5278u1, i9, iArr2);
        }
        c = 0;
        int i152 = iArr[c] + m22123l1 + m22122m1;
        char c22 = z ? 1 : 0;
        char c32 = z ? 1 : 0;
        char c42 = z ? 1 : 0;
        char c52 = z ? 1 : 0;
        char c62 = z ? 1 : 0;
        char c72 = z ? 1 : 0;
        int i162 = iArr[c22] + m22121n1 + m22124k1;
        if (i != 1073741824) {
        }
        if (i3 != 1073741824) {
        }
        m22115t1(i152, i162);
        m22286Y0(i152);
        m22241z0(i162);
        if (this.f5311O0 <= 0) {
        }
        m22116s1(z);
    }

    /* renamed from: o2 */
    public void m22169o2(int i) {
        this.f5278u1 = i;
    }

    /* renamed from: p2 */
    public void m22168p2(int i) {
        this.f5275r1 = i;
    }

    /* renamed from: q2 */
    public void m22167q2(float f) {
        this.f5267j1 = f;
    }

    /* renamed from: r2 */
    public void m22166r2(int i) {
        this.f5273p1 = i;
    }

    /* renamed from: s2 */
    public void m22165s2(int i) {
        this.f5261d1 = i;
    }

    /* renamed from: t2 */
    public void m22164t2(int i) {
        this.f5276s1 = i;
    }
}
