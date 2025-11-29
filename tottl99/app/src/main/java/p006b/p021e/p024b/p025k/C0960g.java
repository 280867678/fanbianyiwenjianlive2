package p006b.p021e.p024b.p025k;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p006b.p021e.p024b.C0938d;
import p006b.p021e.p024b.p025k.C0956e;

/* renamed from: b.e.b.k.g */
/* loaded from: classes.dex */
public class C0960g extends C0967l {

    /* renamed from: z1 */
    private C0956e[] f5277z1;

    /* renamed from: c1 */
    private int f5254c1 = -1;

    /* renamed from: d1 */
    private int f5255d1 = -1;

    /* renamed from: e1 */
    private int f5256e1 = -1;

    /* renamed from: f1 */
    private int f5257f1 = -1;

    /* renamed from: g1 */
    private int f5258g1 = -1;

    /* renamed from: h1 */
    private int f5259h1 = -1;

    /* renamed from: i1 */
    private float f5260i1 = 0.5f;

    /* renamed from: j1 */
    private float f5261j1 = 0.5f;

    /* renamed from: k1 */
    private float f5262k1 = 0.5f;

    /* renamed from: l1 */
    private float f5263l1 = 0.5f;

    /* renamed from: m1 */
    private float f5264m1 = 0.5f;

    /* renamed from: n1 */
    private float f5265n1 = 0.5f;

    /* renamed from: o1 */
    private int f5266o1 = 0;

    /* renamed from: p1 */
    private int f5267p1 = 0;

    /* renamed from: q1 */
    private int f5268q1 = 2;

    /* renamed from: r1 */
    private int f5269r1 = 2;

    /* renamed from: s1 */
    private int f5270s1 = 0;

    /* renamed from: t1 */
    private int f5271t1 = -1;

    /* renamed from: u1 */
    private int f5272u1 = 0;

    /* renamed from: v1 */
    private ArrayList<C0961a> f5273v1 = new ArrayList<>();

    /* renamed from: w1 */
    private C0956e[] f5274w1 = null;

    /* renamed from: x1 */
    private C0956e[] f5275x1 = null;

    /* renamed from: y1 */
    private int[] f5276y1 = null;

    /* renamed from: A1 */
    private int f5253A1 = 0;

    /* renamed from: b.e.b.k.g$a */
    /* loaded from: classes.dex */
    public class C0961a {

        /* renamed from: a */
        private int f5278a;

        /* renamed from: d */
        private C0953d f5281d;

        /* renamed from: e */
        private C0953d f5282e;

        /* renamed from: f */
        private C0953d f5283f;

        /* renamed from: g */
        private C0953d f5284g;

        /* renamed from: h */
        private int f5285h;

        /* renamed from: i */
        private int f5286i;

        /* renamed from: j */
        private int f5287j;

        /* renamed from: k */
        private int f5288k;

        /* renamed from: q */
        private int f5294q;

        /* renamed from: b */
        private C0956e f5279b = null;

        /* renamed from: c */
        int f5280c = 0;

        /* renamed from: l */
        private int f5289l = 0;

        /* renamed from: m */
        private int f5290m = 0;

        /* renamed from: n */
        private int f5291n = 0;

        /* renamed from: o */
        private int f5292o = 0;

        /* renamed from: p */
        private int f5293p = 0;

        public C0961a(int i, C0953d c0953d, C0953d c0953d2, C0953d c0953d3, C0953d c0953d4, int i2) {
            C0960g.this = r3;
            this.f5278a = 0;
            this.f5285h = 0;
            this.f5286i = 0;
            this.f5287j = 0;
            this.f5288k = 0;
            this.f5294q = 0;
            this.f5278a = i;
            this.f5281d = c0953d;
            this.f5282e = c0953d2;
            this.f5283f = c0953d3;
            this.f5284g = c0953d4;
            this.f5285h = r3.mo5747l1();
            this.f5286i = r3.mo5749n1();
            this.f5287j = r3.mo5748m1();
            this.f5288k = r3.mo5746k1();
            this.f5294q = i2;
        }

        /* renamed from: h */
        private void m5589h() {
            this.f5289l = 0;
            this.f5290m = 0;
            this.f5279b = null;
            this.f5280c = 0;
            int i = this.f5292o;
            for (int i2 = 0; i2 < i && this.f5291n + i2 < C0960g.this.f5253A1; i2++) {
                C0956e c0956e = C0960g.this.f5277z1[this.f5291n + i2];
                if (this.f5278a == 0) {
                    int mo5615U = c0956e.mo5615U();
                    int i3 = C0960g.this.f5266o1;
                    if (c0956e.mo5613T() == 8) {
                        i3 = 0;
                    }
                    this.f5289l += mo5615U + i3;
                    int m5561W1 = C0960g.this.m5561W1(c0956e, this.f5294q);
                    if (this.f5279b == null || this.f5280c < m5561W1) {
                        this.f5279b = c0956e;
                        this.f5280c = m5561W1;
                        this.f5290m = m5561W1;
                    }
                } else {
                    int m5562X1 = C0960g.this.m5562X1(c0956e, this.f5294q);
                    int m5561W12 = C0960g.this.m5561W1(c0956e, this.f5294q);
                    int i4 = C0960g.this.f5267p1;
                    if (c0956e.mo5613T() == 8) {
                        i4 = 0;
                    }
                    this.f5290m += m5561W12 + i4;
                    if (this.f5279b == null || this.f5280c < m5562X1) {
                        this.f5279b = c0956e;
                        this.f5280c = m5562X1;
                        this.f5289l = m5562X1;
                    }
                }
            }
        }

        /* renamed from: b */
        public void mo5718b(C0956e c0956e) {
            int i = 0;
            if (this.f5278a == 0) {
                int m5562X1 = C0960g.this.m5562X1(c0956e, this.f5294q);
                if (c0956e.mo5577B() == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
                    this.f5293p++;
                    m5562X1 = 0;
                }
                int i2 = C0960g.this.f5266o1;
                if (c0956e.mo5613T() != 8) {
                    i = i2;
                }
                this.f5289l += m5562X1 + i;
                int m5561W1 = C0960g.this.m5561W1(c0956e, this.f5294q);
                if (this.f5279b == null || this.f5280c < m5561W1) {
                    this.f5279b = c0956e;
                    this.f5280c = m5561W1;
                    this.f5290m = m5561W1;
                }
            } else {
                int m5562X12 = C0960g.this.m5562X1(c0956e, this.f5294q);
                int m5561W12 = C0960g.this.m5561W1(c0956e, this.f5294q);
                if (c0956e.mo5609R() == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
                    this.f5293p++;
                    m5561W12 = 0;
                }
                int i3 = C0960g.this.f5267p1;
                if (c0956e.mo5613T() != 8) {
                    i = i3;
                }
                this.f5290m += m5561W12 + i;
                if (this.f5279b == null || this.f5280c < m5562X12) {
                    this.f5279b = c0956e;
                    this.f5280c = m5562X12;
                    this.f5289l = m5562X12;
                }
            }
            this.f5292o++;
        }

        /* renamed from: c */
        public void mo5719c() {
            this.f5280c = 0;
            this.f5279b = null;
            this.f5289l = 0;
            this.f5290m = 0;
            this.f5291n = 0;
            this.f5292o = 0;
            this.f5293p = 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:138:0x024c  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x029a  */
        /* JADX WARN: Removed duplicated region for block: B:152:0x02a5  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x02d0  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo5720d(boolean z, int i, boolean z2) {
            C0953d c0953d;
            C0953d c0953d2;
            int i2;
            C0956e c0956e;
            C0953d c0953d3;
            C0953d c0953d4;
            C0953d c0953d5;
            C0953d c0953d6;
            C0956e c0956e2;
            C0953d c0953d7;
            C0953d c0953d8;
            int i3 = this.f5292o;
            for (int i4 = 0; i4 < i3 && this.f5291n + i4 < C0960g.this.f5253A1; i4++) {
                C0956e c0956e3 = C0960g.this.f5277z1[this.f5291n + i4];
                if (c0956e3 != null) {
                    c0956e3.mo5644l0();
                }
            }
            if (i3 == 0 || this.f5279b == null) {
                return;
            }
            boolean z3 = z2 && i == 0;
            int i5 = -1;
            int i6 = -1;
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = z ? (i3 - 1) - i7 : i7;
                if (this.f5291n + i8 >= C0960g.this.f5253A1) {
                    break;
                }
                if (C0960g.this.f5277z1[this.f5291n + i8].mo5613T() == 0) {
                    if (i5 == -1) {
                        i5 = i7;
                    }
                    i6 = i7;
                }
            }
            C0956e c0956e4 = null;
            if (this.f5278a == 0) {
                C0956e c0956e5 = this.f5279b;
                c0956e5.mo5612S0(C0960g.this.f5255d1);
                int i9 = this.f5286i;
                if (i > 0) {
                    i9 += C0960g.this.f5267p1;
                }
                c0956e5.f5154L.mo5553a(this.f5282e, i9);
                if (z2) {
                    c0956e5.f5158N.mo5553a(this.f5284g, this.f5288k);
                }
                if (i > 0) {
                    this.f5282e.f5124d.f5158N.mo5553a(c0956e5.f5154L, 0);
                }
                if (C0960g.this.f5269r1 == 3 && !c0956e5.mo5621X()) {
                    for (int i10 = 0; i10 < i3; i10++) {
                        int i11 = z ? (i3 - 1) - i10 : i10;
                        if (this.f5291n + i11 >= C0960g.this.f5253A1) {
                            break;
                        }
                        c0956e2 = C0960g.this.f5277z1[this.f5291n + i11];
                        if (c0956e2.mo5621X()) {
                            break;
                        }
                    }
                }
                c0956e2 = c0956e5;
                int i12 = 0;
                while (i12 < i3) {
                    int i13 = z ? (i3 - 1) - i12 : i12;
                    if (this.f5291n + i13 >= C0960g.this.f5253A1) {
                        return;
                    }
                    C0956e c0956e6 = C0960g.this.f5277z1[this.f5291n + i13];
                    if (i12 == 0) {
                        c0956e6.mo5641k(c0956e6.f5152K, this.f5281d, this.f5285h);
                    }
                    if (i13 == 0) {
                        int i14 = C0960g.this.f5254c1;
                        float f = C0960g.this.f5260i1;
                        if (this.f5291n == 0 && C0960g.this.f5256e1 != -1) {
                            i14 = C0960g.this.f5256e1;
                            f = C0960g.this.f5262k1;
                        } else if (z2 && C0960g.this.f5258g1 != -1) {
                            i14 = C0960g.this.f5258g1;
                            f = C0960g.this.f5264m1;
                        }
                        c0956e6.mo5578B0(i14);
                        c0956e6.mo5576A0(f);
                    }
                    if (i12 == i3 - 1) {
                        c0956e6.mo5641k(c0956e6.f5156M, this.f5283f, this.f5287j);
                    }
                    if (c0956e4 != null) {
                        c0956e6.f5152K.mo5553a(c0956e4.f5156M, C0960g.this.f5266o1);
                        if (i12 == i5) {
                            c0956e6.f5152K.mo5574u(this.f5285h);
                        }
                        c0956e4.f5156M.mo5553a(c0956e6.f5152K, 0);
                        if (i12 == i6 + 1) {
                            c0956e4.f5156M.mo5574u(this.f5287j);
                        }
                    }
                    if (c0956e6 != c0956e5) {
                        if (C0960g.this.f5269r1 != 3 || !c0956e2.mo5621X() || c0956e6 == c0956e2 || !c0956e6.mo5621X()) {
                            int i15 = C0960g.this.f5269r1;
                            if (i15 != 0) {
                                if (i15 != 1) {
                                    C0953d c0953d9 = c0956e6.f5154L;
                                    if (z3) {
                                        c0953d9.mo5553a(this.f5282e, this.f5286i);
                                        c0956e6.f5158N.mo5553a(this.f5284g, this.f5288k);
                                    } else {
                                        c0953d9.mo5553a(c0956e5.f5154L, 0);
                                    }
                                }
                                c0953d7 = c0956e6.f5158N;
                                c0953d8 = c0956e5.f5158N;
                            } else {
                                c0953d7 = c0956e6.f5154L;
                                c0953d8 = c0956e5.f5154L;
                            }
                        } else {
                            c0953d7 = c0956e6.f5159O;
                            c0953d8 = c0956e2.f5159O;
                        }
                        c0953d7.mo5553a(c0953d8, 0);
                    }
                    i12++;
                    c0956e4 = c0956e6;
                }
                return;
            }
            C0956e c0956e7 = this.f5279b;
            c0956e7.mo5578B0(C0960g.this.f5254c1);
            int i16 = this.f5285h;
            if (i > 0) {
                i16 += C0960g.this.f5266o1;
            }
            if (!z) {
                c0956e7.f5152K.mo5553a(this.f5281d, i16);
                if (z2) {
                    c0956e7.f5156M.mo5553a(this.f5283f, this.f5287j);
                }
                if (i > 0) {
                    c0953d = this.f5281d.f5124d.f5156M;
                    c0953d2 = c0956e7.f5152K;
                    c0953d.mo5553a(c0953d2, 0);
                }
                i2 = 0;
                while (i2 < i3) {
                    c0956e = C0960g.this.f5277z1[this.f5291n + i2];
                    if (i2 == 0) {
                    }
                    if (i2 == i3 - 1) {
                    }
                    if (c0956e4 != null) {
                    }
                    if (c0956e != c0956e7) {
                    }
                    i2++;
                    c0956e4 = c0956e;
                }
                return;
            }
            c0956e7.f5156M.mo5553a(this.f5283f, i16);
            if (z2) {
                c0956e7.f5152K.mo5553a(this.f5281d, this.f5287j);
            }
            if (i > 0) {
                c0953d = this.f5283f.f5124d.f5152K;
                c0953d2 = c0956e7.f5156M;
                c0953d.mo5553a(c0953d2, 0);
            }
            i2 = 0;
            while (i2 < i3 && this.f5291n + i2 < C0960g.this.f5253A1) {
                c0956e = C0960g.this.f5277z1[this.f5291n + i2];
                if (i2 == 0) {
                    c0956e.mo5641k(c0956e.f5154L, this.f5282e, this.f5286i);
                    int i17 = C0960g.this.f5255d1;
                    float f2 = C0960g.this.f5261j1;
                    if (this.f5291n == 0 && C0960g.this.f5257f1 != -1) {
                        i17 = C0960g.this.f5257f1;
                        f2 = C0960g.this.f5263l1;
                    } else if (z2 && C0960g.this.f5259h1 != -1) {
                        i17 = C0960g.this.f5259h1;
                        f2 = C0960g.this.f5265n1;
                    }
                    c0956e.mo5612S0(i17);
                    c0956e.mo5610R0(f2);
                }
                if (i2 == i3 - 1) {
                    c0956e.mo5641k(c0956e.f5158N, this.f5284g, this.f5288k);
                }
                if (c0956e4 != null) {
                    c0956e.f5154L.mo5553a(c0956e4.f5158N, C0960g.this.f5267p1);
                    if (i2 == i5) {
                        c0956e.f5154L.mo5574u(this.f5286i);
                    }
                    c0956e4.f5158N.mo5553a(c0956e.f5154L, 0);
                    if (i2 == i6 + 1) {
                        c0956e4.f5158N.mo5574u(this.f5288k);
                    }
                }
                if (c0956e != c0956e7) {
                    int i18 = C0960g.this.f5268q1;
                    if (z) {
                        if (i18 != 0) {
                            if (i18 == 1) {
                                c0953d5 = c0956e.f5152K;
                                c0953d6 = c0956e7.f5152K;
                                c0953d5.mo5553a(c0953d6, 0);
                            } else if (i18 == 2) {
                                c0956e.f5152K.mo5553a(c0956e7.f5152K, 0);
                            }
                        }
                        c0953d5 = c0956e.f5156M;
                        c0953d6 = c0956e7.f5156M;
                        c0953d5.mo5553a(c0953d6, 0);
                    } else {
                        if (i18 != 0) {
                            if (i18 != 1) {
                                if (i18 == 2) {
                                    C0953d c0953d10 = c0956e.f5152K;
                                    if (z3) {
                                        c0953d10.mo5553a(this.f5281d, this.f5285h);
                                        c0956e.f5156M.mo5553a(this.f5283f, this.f5287j);
                                    } else {
                                        c0953d10.mo5553a(c0956e7.f5152K, 0);
                                    }
                                }
                                i2++;
                                c0956e4 = c0956e;
                            }
                            c0953d3 = c0956e.f5156M;
                            c0953d4 = c0956e7.f5156M;
                        } else {
                            c0953d3 = c0956e.f5152K;
                            c0953d4 = c0956e7.f5152K;
                        }
                        c0953d3.mo5553a(c0953d4, 0);
                        i2++;
                        c0956e4 = c0956e;
                    }
                }
                i2++;
                c0956e4 = c0956e;
            }
        }

        /* renamed from: e */
        public int mo5721e() {
            return this.f5278a == 1 ? this.f5290m - C0960g.this.f5267p1 : this.f5290m;
        }

        /* renamed from: f */
        public int mo5722f() {
            return this.f5278a == 0 ? this.f5289l - C0960g.this.f5266o1 : this.f5289l;
        }

        /* renamed from: g */
        public void mo5723g(int i) {
            C0960g c0960g;
            C0956e.EnumC0958b mo5577B;
            int mo5615U;
            C0956e.EnumC0958b enumC0958b;
            int i2;
            int i3 = this.f5293p;
            if (i3 == 0) {
                return;
            }
            int i4 = this.f5292o;
            int i5 = i / i3;
            for (int i6 = 0; i6 < i4 && this.f5291n + i6 < C0960g.this.f5253A1; i6++) {
                C0956e c0956e = C0960g.this.f5277z1[this.f5291n + i6];
                if (this.f5278a == 0) {
                    if (c0956e != null && c0956e.mo5577B() == C0956e.EnumC0958b.MATCH_CONSTRAINT && c0956e.f5202q == 0) {
                        c0960g = C0960g.this;
                        mo5577B = C0956e.EnumC0958b.FIXED;
                        enumC0958b = c0956e.mo5609R();
                        i2 = c0956e.mo5668y();
                        mo5615U = i5;
                        c0960g.mo5750p1(c0956e, mo5577B, mo5615U, enumC0958b, i2);
                    }
                } else {
                    if (c0956e != null && c0956e.mo5609R() == C0956e.EnumC0958b.MATCH_CONSTRAINT && c0956e.f5204r == 0) {
                        c0960g = C0960g.this;
                        mo5577B = c0956e.mo5577B();
                        mo5615U = c0956e.mo5615U();
                        enumC0958b = C0956e.EnumC0958b.FIXED;
                        i2 = i5;
                        c0960g.mo5750p1(c0956e, mo5577B, mo5615U, enumC0958b, i2);
                    }
                }
            }
            m5589h();
        }

        /* renamed from: i */
        public void mo5724i(int i) {
            this.f5291n = i;
        }

        /* renamed from: j */
        public void mo5725j(int i, C0953d c0953d, C0953d c0953d2, C0953d c0953d3, C0953d c0953d4, int i2, int i3, int i4, int i5, int i6) {
            this.f5278a = i;
            this.f5281d = c0953d;
            this.f5282e = c0953d2;
            this.f5283f = c0953d3;
            this.f5284g = c0953d4;
            this.f5285h = i2;
            this.f5286i = i3;
            this.f5287j = i4;
            this.f5288k = i5;
            this.f5294q = i6;
        }
    }

    /* renamed from: V1 */
    private void m5560V1(boolean z) {
        C0956e c0956e;
        if (this.f5276y1 == null || this.f5275x1 == null || this.f5274w1 == null) {
            return;
        }
        for (int i = 0; i < this.f5253A1; i++) {
            this.f5277z1[i].mo5644l0();
        }
        int[] iArr = this.f5276y1;
        int i2 = iArr[0];
        int i3 = iArr[1];
        C0956e c0956e2 = null;
        for (int i4 = 0; i4 < i2; i4++) {
            C0956e c0956e3 = this.f5275x1[z ? (i2 - i4) - 1 : i4];
            if (c0956e3 != null && c0956e3.mo5613T() != 8) {
                if (i4 == 0) {
                    c0956e3.mo5641k(c0956e3.f5152K, this.f5152K, mo5747l1());
                    c0956e3.mo5578B0(this.f5254c1);
                    c0956e3.mo5576A0(this.f5260i1);
                }
                if (i4 == i2 - 1) {
                    c0956e3.mo5641k(c0956e3.f5156M, this.f5156M, mo5748m1());
                }
                if (i4 > 0) {
                    c0956e3.mo5641k(c0956e3.f5152K, c0956e2.f5156M, this.f5266o1);
                    c0956e2.mo5641k(c0956e2.f5156M, c0956e3.f5152K, 0);
                }
                c0956e2 = c0956e3;
            }
        }
        for (int i5 = 0; i5 < i3; i5++) {
            C0956e c0956e4 = this.f5274w1[i5];
            if (c0956e4 != null && c0956e4.mo5613T() != 8) {
                if (i5 == 0) {
                    c0956e4.mo5641k(c0956e4.f5154L, this.f5154L, mo5749n1());
                    c0956e4.mo5612S0(this.f5255d1);
                    c0956e4.mo5610R0(this.f5261j1);
                }
                if (i5 == i3 - 1) {
                    c0956e4.mo5641k(c0956e4.f5158N, this.f5158N, mo5746k1());
                }
                if (i5 > 0) {
                    c0956e4.mo5641k(c0956e4.f5154L, c0956e2.f5158N, this.f5267p1);
                    c0956e2.mo5641k(c0956e2.f5158N, c0956e4.f5154L, 0);
                }
                c0956e2 = c0956e4;
            }
        }
        for (int i6 = 0; i6 < i2; i6++) {
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = (i7 * i2) + i6;
                if (this.f5272u1 == 1) {
                    i8 = (i6 * i3) + i7;
                }
                C0956e[] c0956eArr = this.f5277z1;
                if (i8 < c0956eArr.length && (c0956e = c0956eArr[i8]) != null && c0956e.mo5613T() != 8) {
                    C0956e c0956e5 = this.f5275x1[i6];
                    C0956e c0956e6 = this.f5274w1[i7];
                    if (c0956e != c0956e5) {
                        c0956e.mo5641k(c0956e.f5152K, c0956e5.f5152K, 0);
                        c0956e.mo5641k(c0956e.f5156M, c0956e5.f5156M, 0);
                    }
                    if (c0956e != c0956e6) {
                        c0956e.mo5641k(c0956e.f5154L, c0956e6.f5154L, 0);
                        c0956e.mo5641k(c0956e.f5158N, c0956e6.f5158N, 0);
                    }
                }
            }
        }
    }

    /* renamed from: W1 */
    public final int m5561W1(C0956e c0956e, int i) {
        if (c0956e == null) {
            return 0;
        }
        if (c0956e.mo5609R() == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
            int i2 = c0956e.f5204r;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (c0956e.f5218y * i);
                if (i3 != c0956e.mo5668y()) {
                    c0956e.mo5600M0(true);
                    mo5750p1(c0956e, c0956e.mo5577B(), c0956e.mo5615U(), C0956e.EnumC0958b.FIXED, i3);
                }
                return i3;
            } else if (i2 == 1) {
                return c0956e.mo5668y();
            } else {
                if (i2 == 3) {
                    return (int) ((c0956e.mo5615U() * c0956e.f5170Z) + 0.5f);
                }
            }
        }
        return c0956e.mo5668y();
    }

    /* renamed from: X1 */
    public final int m5562X1(C0956e c0956e, int i) {
        if (c0956e == null) {
            return 0;
        }
        if (c0956e.mo5577B() == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
            int i2 = c0956e.f5202q;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (c0956e.f5212v * i);
                if (i3 != c0956e.mo5615U()) {
                    c0956e.mo5600M0(true);
                    mo5750p1(c0956e, C0956e.EnumC0958b.FIXED, i3, c0956e.mo5609R(), c0956e.mo5668y());
                }
                return i3;
            } else if (i2 == 1) {
                return c0956e.mo5615U();
            } else {
                if (i2 == 3) {
                    return (int) ((c0956e.mo5668y() * c0956e.f5170Z) + 0.5f);
                }
            }
        }
        return c0956e.mo5615U();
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
    private void m5563Y1(C0956e[] c0956eArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        boolean z;
        C0956e c0956e;
        int i5 = this.f5271t1;
        if (i2 == 0) {
            if (i5 <= 0) {
                i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < i; i7++) {
                    if (i7 > 0) {
                        i6 += this.f5266o1;
                    }
                    C0956e c0956e2 = c0956eArr[i7];
                    if (c0956e2 != null) {
                        i6 += m5562X1(c0956e2, i3);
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
                        i8 += this.f5267p1;
                    }
                    C0956e c0956e3 = c0956eArr[i9];
                    if (c0956e3 != null) {
                        i8 += m5561W1(c0956e3, i3);
                        if (i8 > i3) {
                            break;
                        }
                        i5++;
                    }
                }
            }
            i4 = 0;
        }
        if (this.f5276y1 == null) {
            this.f5276y1 = new int[2];
        }
        if ((i5 != 0 || i2 != 1) && (i4 != 0 || i2 != 0)) {
            z = false;
            while (!z) {
                if (i2 == 0) {
                    i5 = (int) Math.ceil(i / i4);
                } else {
                    i4 = (int) Math.ceil(i / i5);
                }
                C0956e[] c0956eArr2 = this.f5275x1;
                if (c0956eArr2 == null || c0956eArr2.length < i4) {
                    this.f5275x1 = new C0956e[i4];
                } else {
                    Arrays.fill(c0956eArr2, (Object) null);
                }
                C0956e[] c0956eArr3 = this.f5274w1;
                if (c0956eArr3 == null || c0956eArr3.length < i5) {
                    this.f5274w1 = new C0956e[i5];
                } else {
                    Arrays.fill(c0956eArr3, (Object) null);
                }
                for (int i10 = 0; i10 < i4; i10++) {
                    for (int i11 = 0; i11 < i5; i11++) {
                        int i12 = (i11 * i4) + i10;
                        if (i2 == 1) {
                            i12 = (i10 * i5) + i11;
                        }
                        if (i12 < c0956eArr.length && (c0956e = c0956eArr[i12]) != null) {
                            int m5562X1 = m5562X1(c0956e, i3);
                            C0956e[] c0956eArr4 = this.f5275x1;
                            if (c0956eArr4[i10] == null || c0956eArr4[i10].mo5615U() < m5562X1) {
                                this.f5275x1[i10] = c0956e;
                            }
                            int m5561W1 = m5561W1(c0956e, i3);
                            C0956e[] c0956eArr5 = this.f5274w1;
                            if (c0956eArr5[i11] == null || c0956eArr5[i11].mo5668y() < m5561W1) {
                                this.f5274w1[i11] = c0956e;
                            }
                        }
                    }
                }
                int i13 = 0;
                for (int i14 = 0; i14 < i4; i14++) {
                    C0956e c0956e4 = this.f5275x1[i14];
                    if (c0956e4 != null) {
                        if (i14 > 0) {
                            i13 += this.f5266o1;
                        }
                        i13 += m5562X1(c0956e4, i3);
                    }
                }
                int i15 = 0;
                for (int i16 = 0; i16 < i5; i16++) {
                    C0956e c0956e5 = this.f5274w1[i16];
                    if (c0956e5 != null) {
                        if (i16 > 0) {
                            i15 += this.f5267p1;
                        }
                        i15 += m5561W1(c0956e5, i3);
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
            int[] iArr2 = this.f5276y1;
            iArr2[0] = i4;
            iArr2[1] = i5;
        }
        z = true;
        while (!z) {
        }
        int[] iArr22 = this.f5276y1;
        iArr22[0] = i4;
        iArr22[1] = i5;
    }

    /* renamed from: Z1 */
    private void m5564Z1(C0956e[] c0956eArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        C0953d c0953d;
        int mo5748m1;
        C0953d c0953d2;
        int mo5746k1;
        int i6;
        if (i == 0) {
            return;
        }
        this.f5273v1.clear();
        C0961a c0961a = new C0961a(i2, this.f5152K, this.f5154L, this.f5156M, this.f5158N, i3);
        this.f5273v1.add(c0961a);
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        if (i2 == 0) {
            while (i9 < i) {
                C0956e c0956e = c0956eArr[i9];
                int m5562X1 = m5562X1(c0956e, i3);
                if (c0956e.mo5577B() == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
                    i7++;
                }
                int i10 = i7;
                boolean z = (i8 == i3 || (this.f5266o1 + i8) + m5562X1 > i3) && c0961a.f5279b != null;
                if (!z && i9 > 0 && (i6 = this.f5271t1) > 0 && i9 % i6 == 0) {
                    z = true;
                }
                if (z) {
                    c0961a = new C0961a(i2, this.f5152K, this.f5154L, this.f5156M, this.f5158N, i3);
                    c0961a.mo5724i(i9);
                    this.f5273v1.add(c0961a);
                } else if (i9 > 0) {
                    i8 += this.f5266o1 + m5562X1;
                    c0961a.mo5718b(c0956e);
                    i9++;
                    i7 = i10;
                }
                i8 = m5562X1;
                c0961a.mo5718b(c0956e);
                i9++;
                i7 = i10;
            }
        } else {
            while (i9 < i) {
                C0956e c0956e2 = c0956eArr[i9];
                int m5561W1 = m5561W1(c0956e2, i3);
                if (c0956e2.mo5609R() == C0956e.EnumC0958b.MATCH_CONSTRAINT) {
                    i7++;
                }
                int i11 = i7;
                boolean z2 = (i8 == i3 || (this.f5267p1 + i8) + m5561W1 > i3) && c0961a.f5279b != null;
                if (!z2 && i9 > 0 && (i4 = this.f5271t1) > 0 && i9 % i4 == 0) {
                    z2 = true;
                }
                if (z2) {
                    c0961a = new C0961a(i2, this.f5152K, this.f5154L, this.f5156M, this.f5158N, i3);
                    c0961a.mo5724i(i9);
                    this.f5273v1.add(c0961a);
                } else if (i9 > 0) {
                    i8 += this.f5267p1 + m5561W1;
                    c0961a.mo5718b(c0956e2);
                    i9++;
                    i7 = i11;
                }
                i8 = m5561W1;
                c0961a.mo5718b(c0956e2);
                i9++;
                i7 = i11;
            }
        }
        int size = this.f5273v1.size();
        C0953d c0953d3 = this.f5152K;
        C0953d c0953d4 = this.f5154L;
        C0953d c0953d5 = this.f5156M;
        C0953d c0953d6 = this.f5158N;
        int mo5747l1 = mo5747l1();
        int mo5749n1 = mo5749n1();
        int mo5748m12 = mo5748m1();
        int mo5746k12 = mo5746k1();
        C0956e.EnumC0958b mo5577B = mo5577B();
        C0956e.EnumC0958b enumC0958b = C0956e.EnumC0958b.WRAP_CONTENT;
        boolean z3 = mo5577B == enumC0958b || mo5609R() == enumC0958b;
        if (i7 > 0 && z3) {
            for (int i12 = 0; i12 < size; i12++) {
                C0961a c0961a2 = this.f5273v1.get(i12);
                c0961a2.mo5723g(i3 - (i2 == 0 ? c0961a2.mo5722f() : c0961a2.mo5721e()));
            }
        }
        int i13 = mo5749n1;
        int i14 = mo5748m12;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = mo5747l1;
        C0953d c0953d7 = c0953d4;
        C0953d c0953d8 = c0953d3;
        int i19 = mo5746k12;
        while (i17 < size) {
            C0961a c0961a3 = this.f5273v1.get(i17);
            if (i2 == 0) {
                if (i17 < size - 1) {
                    c0953d2 = this.f5273v1.get(i17 + 1).f5279b.f5154L;
                    mo5746k1 = 0;
                } else {
                    c0953d2 = this.f5158N;
                    mo5746k1 = mo5746k1();
                }
                C0953d c0953d9 = c0961a3.f5279b.f5158N;
                C0953d c0953d10 = c0953d8;
                C0953d c0953d11 = c0953d8;
                int i20 = i15;
                C0953d c0953d12 = c0953d7;
                int i21 = i16;
                C0953d c0953d13 = c0953d5;
                C0953d c0953d14 = c0953d5;
                i5 = i17;
                c0961a3.mo5725j(i2, c0953d10, c0953d12, c0953d13, c0953d2, i18, i13, i14, mo5746k1, i3);
                int max = Math.max(i21, c0961a3.mo5722f());
                i15 = i20 + c0961a3.mo5721e();
                if (i5 > 0) {
                    i15 += this.f5267p1;
                }
                c0953d8 = c0953d11;
                i16 = max;
                c0953d7 = c0953d9;
                i13 = 0;
                c0953d = c0953d14;
                int i22 = mo5746k1;
                c0953d6 = c0953d2;
                i19 = i22;
            } else {
                C0953d c0953d15 = c0953d8;
                int i23 = i15;
                int i24 = i16;
                i5 = i17;
                if (i5 < size - 1) {
                    c0953d = this.f5273v1.get(i5 + 1).f5279b.f5152K;
                    mo5748m1 = 0;
                } else {
                    c0953d = this.f5156M;
                    mo5748m1 = mo5748m1();
                }
                C0953d c0953d16 = c0961a3.f5279b.f5156M;
                c0961a3.mo5725j(i2, c0953d15, c0953d7, c0953d, c0953d6, i18, i13, mo5748m1, i19, i3);
                i16 = i24 + c0961a3.mo5722f();
                int max2 = Math.max(i23, c0961a3.mo5721e());
                if (i5 > 0) {
                    i16 += this.f5266o1;
                }
                i15 = max2;
                i14 = mo5748m1;
                c0953d8 = c0953d16;
                i18 = 0;
            }
            i17 = i5 + 1;
            c0953d5 = c0953d;
        }
        iArr[0] = i16;
        iArr[1] = i15;
    }

    /* renamed from: a2 */
    private void m5565a2(C0956e[] c0956eArr, int i, int i2, int i3, int[] iArr) {
        C0961a c0961a;
        if (i == 0) {
            return;
        }
        if (this.f5273v1.size() == 0) {
            c0961a = new C0961a(i2, this.f5152K, this.f5154L, this.f5156M, this.f5158N, i3);
            this.f5273v1.add(c0961a);
        } else {
            C0961a c0961a2 = this.f5273v1.get(0);
            c0961a2.mo5719c();
            c0961a = c0961a2;
            c0961a.mo5725j(i2, this.f5152K, this.f5154L, this.f5156M, this.f5158N, mo5747l1(), mo5749n1(), mo5748m1(), mo5746k1(), i3);
        }
        for (int i4 = 0; i4 < i; i4++) {
            c0961a.mo5718b(c0956eArr[i4]);
        }
        iArr[0] = c0961a.mo5722f();
        iArr[1] = c0961a.mo5721e();
    }

    /* renamed from: b2 */
    public void mo5698b2(float f) {
        this.f5262k1 = f;
    }

    /* renamed from: c2 */
    public void mo5699c2(int i) {
        this.f5256e1 = i;
    }

    /* renamed from: d2 */
    public void mo5700d2(float f) {
        this.f5263l1 = f;
    }

    /* renamed from: e2 */
    public void mo5701e2(int i) {
        this.f5257f1 = i;
    }

    /* renamed from: f2 */
    public void mo5702f2(int i) {
        this.f5268q1 = i;
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: g */
    public void mo5537g(C0938d c0938d, boolean z) {
        super.mo5537g(c0938d, z);
        boolean mo5674C1 = mo5597L() != null ? ((C0959f) mo5597L()).mo5674C1() : false;
        int i = this.f5270s1;
        if (i != 0) {
            if (i == 1) {
                int size = this.f5273v1.size();
                int i2 = 0;
                while (i2 < size) {
                    this.f5273v1.get(i2).mo5720d(mo5674C1, i2, i2 == size + (-1));
                    i2++;
                }
            } else if (i == 2) {
                m5560V1(mo5674C1);
            }
        } else if (this.f5273v1.size() > 0) {
            this.f5273v1.get(0).mo5720d(mo5674C1, 0, true);
        }
        mo5753s1(false);
    }

    /* renamed from: g2 */
    public void mo5703g2(float f) {
        this.f5260i1 = f;
    }

    /* renamed from: h2 */
    public void mo5704h2(int i) {
        this.f5266o1 = i;
    }

    /* renamed from: i2 */
    public void mo5705i2(int i) {
        this.f5254c1 = i;
    }

    /* renamed from: j2 */
    public void mo5706j2(float f) {
        this.f5264m1 = f;
    }

    /* renamed from: k2 */
    public void mo5707k2(int i) {
        this.f5258g1 = i;
    }

    /* renamed from: l2 */
    public void mo5708l2(float f) {
        this.f5265n1 = f;
    }

    @Override // p006b.p021e.p024b.p025k.C0965j, p006b.p021e.p024b.p025k.C0956e
    /* renamed from: m */
    public void mo5547m(C0956e c0956e, HashMap<C0956e, C0956e> hashMap) {
        super.mo5547m(c0956e, hashMap);
        C0960g c0960g = (C0960g) c0956e;
        this.f5254c1 = c0960g.f5254c1;
        this.f5255d1 = c0960g.f5255d1;
        this.f5256e1 = c0960g.f5256e1;
        this.f5257f1 = c0960g.f5257f1;
        this.f5258g1 = c0960g.f5258g1;
        this.f5259h1 = c0960g.f5259h1;
        this.f5260i1 = c0960g.f5260i1;
        this.f5261j1 = c0960g.f5261j1;
        this.f5262k1 = c0960g.f5262k1;
        this.f5263l1 = c0960g.f5263l1;
        this.f5264m1 = c0960g.f5264m1;
        this.f5265n1 = c0960g.f5265n1;
        this.f5266o1 = c0960g.f5266o1;
        this.f5267p1 = c0960g.f5267p1;
        this.f5268q1 = c0960g.f5268q1;
        this.f5269r1 = c0960g.f5269r1;
        this.f5270s1 = c0960g.f5270s1;
        this.f5271t1 = c0960g.f5271t1;
        this.f5272u1 = c0960g.f5272u1;
    }

    /* renamed from: m2 */
    public void mo5709m2(int i) {
        this.f5259h1 = i;
    }

    /* renamed from: n2 */
    public void mo5710n2(int i) {
        this.f5271t1 = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
        if (r18.f5255d1 == (-1)) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0054, code lost:
        r18.f5255d1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0052, code lost:
        if (r18.f5255d1 == (-1)) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00da  */
    @Override // p006b.p021e.p024b.p025k.C0967l
    /* renamed from: o1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo5711o1(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int[] iArr;
        boolean z;
        char c;
        if (this.f5305O0 > 0 && !mo5751q1()) {
            mo5754t1(0, 0);
            mo5753s1(false);
            return;
        }
        int mo5747l1 = mo5747l1();
        int mo5748m1 = mo5748m1();
        int mo5749n1 = mo5749n1();
        int mo5746k1 = mo5746k1();
        int[] iArr2 = new int[2];
        int i7 = (i2 - mo5747l1) - mo5748m1;
        int i8 = this.f5272u1;
        if (i8 == 1) {
            i7 = (i4 - mo5749n1) - mo5746k1;
        }
        int i9 = i7;
        if (i8 == 0) {
            if (this.f5254c1 == -1) {
                this.f5254c1 = 0;
            }
        } else if (this.f5254c1 == -1) {
            this.f5254c1 = 0;
        }
        C0956e[] c0956eArr = this.f5304N0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i5 = this.f5305O0;
            if (i10 >= i5) {
                break;
            }
            if (this.f5304N0[i10].mo5613T() == 8) {
                i11++;
            }
            i10++;
        }
        if (i11 > 0) {
            c0956eArr = new C0956e[i5 - i11];
            int i12 = 0;
            for (int i13 = 0; i13 < this.f5305O0; i13++) {
                C0956e c0956e = this.f5304N0[i13];
                if (c0956e.mo5613T() != 8) {
                    c0956eArr[i12] = c0956e;
                    i12++;
                }
            }
            i6 = i12;
        } else {
            i6 = i5;
        }
        this.f5277z1 = c0956eArr;
        this.f5253A1 = i6;
        int i14 = this.f5270s1;
        if (i14 == 0) {
            iArr = iArr2;
            z = true;
            m5565a2(c0956eArr, i6, this.f5272u1, i9, iArr2);
        } else if (i14 == 1) {
            iArr = iArr2;
            z = true;
            m5564Z1(c0956eArr, i6, this.f5272u1, i9, iArr2);
        } else if (i14 != 2) {
            iArr = iArr2;
            c = 0;
            z = true;
            int i15 = iArr[c] + mo5747l1 + mo5748m1;
            char c2 = z ? 1 : 0;
            char c3 = z ? 1 : 0;
            char c4 = z ? 1 : 0;
            char c5 = z ? 1 : 0;
            char c6 = z ? 1 : 0;
            char c7 = z ? 1 : 0;
            int i16 = iArr[c2] + mo5749n1 + mo5746k1;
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
            mo5754t1(i15, i16);
            mo5624Y0(i15);
            mo5671z0(i16);
            if (this.f5305O0 <= 0) {
                z = false;
            }
            mo5753s1(z);
        } else {
            z = true;
            iArr = iArr2;
            m5563Y1(c0956eArr, i6, this.f5272u1, i9, iArr2);
        }
        c = 0;
        int i152 = iArr[c] + mo5747l1 + mo5748m1;
        char c22 = z ? 1 : 0;
        char c32 = z ? 1 : 0;
        char c42 = z ? 1 : 0;
        char c52 = z ? 1 : 0;
        char c62 = z ? 1 : 0;
        char c72 = z ? 1 : 0;
        int i162 = iArr[c22] + mo5749n1 + mo5746k1;
        if (i != 1073741824) {
        }
        if (i3 != 1073741824) {
        }
        mo5754t1(i152, i162);
        mo5624Y0(i152);
        mo5671z0(i162);
        if (this.f5305O0 <= 0) {
        }
        mo5753s1(z);
    }

    /* renamed from: o2 */
    public void mo5712o2(int i) {
        this.f5272u1 = i;
    }

    /* renamed from: p2 */
    public void mo5713p2(int i) {
        this.f5269r1 = i;
    }

    /* renamed from: q2 */
    public void mo5714q2(float f) {
        this.f5261j1 = f;
    }

    /* renamed from: r2 */
    public void mo5715r2(int i) {
        this.f5267p1 = i;
    }

    /* renamed from: s2 */
    public void mo5716s2(int i) {
        this.f5255d1 = i;
    }

    /* renamed from: t2 */
    public void mo5717t2(int i) {
        this.f5270s1 = i;
    }
}
