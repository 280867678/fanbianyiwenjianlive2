package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: Flow.java */
/* loaded from: classes.dex */
public class e extends k {
    public static final int c2 = 0;
    public static final int d2 = 1;
    public static final int e2 = 2;
    public static final int f2 = 0;
    public static final int g2 = 1;
    public static final int h2 = 2;
    public static final int i2 = 3;
    public static final int j2 = 0;
    public static final int k2 = 1;
    public static final int l2 = 2;
    private ConstraintWidget[] a2;
    private int D1 = -1;
    private int E1 = -1;
    private int F1 = -1;
    private int G1 = -1;
    private int H1 = -1;
    private int I1 = -1;
    private float J1 = 0.5f;
    private float K1 = 0.5f;
    private float L1 = 0.5f;
    private float M1 = 0.5f;
    private float N1 = 0.5f;
    private float O1 = 0.5f;
    private int P1 = 0;
    private int Q1 = 0;
    private int R1 = 2;
    private int S1 = 2;
    private int T1 = 0;
    private int U1 = -1;
    private int V1 = 0;
    private ArrayList<a> W1 = new ArrayList<>();
    private ConstraintWidget[] X1 = null;
    private ConstraintWidget[] Y1 = null;
    private int[] Z1 = null;
    private int b2 = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Flow.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        private int f498a;

        /* renamed from: d  reason: collision with root package name */
        private ConstraintAnchor f501d;
        private ConstraintAnchor e;
        private ConstraintAnchor f;
        private ConstraintAnchor g;
        private int h;
        private int i;
        private int j;
        private int k;
        private int q;

        /* renamed from: b  reason: collision with root package name */
        private ConstraintWidget f499b = null;

        /* renamed from: c  reason: collision with root package name */
        int f500c = 0;
        private int l = 0;
        private int m = 0;
        private int n = 0;
        private int o = 0;
        private int p = 0;

        public a(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2) {
            this.f498a = 0;
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.k = 0;
            this.q = 0;
            this.f498a = i;
            this.f501d = constraintAnchor;
            this.e = constraintAnchor2;
            this.f = constraintAnchor3;
            this.g = constraintAnchor4;
            this.h = e.this.p0();
            this.i = e.this.r0();
            this.j = e.this.q0();
            this.k = e.this.o0();
            this.q = i2;
        }

        private void d() {
            this.l = 0;
            this.m = 0;
            this.f499b = null;
            this.f500c = 0;
            int i = this.o;
            for (int i2 = 0; i2 < i && this.n + i2 < e.this.b2; i2++) {
                ConstraintWidget constraintWidget = e.this.a2[this.n + i2];
                if (this.f498a == 0) {
                    int P = constraintWidget.P();
                    int i3 = e.this.P1;
                    if (constraintWidget.O() == 8) {
                        i3 = 0;
                    }
                    this.l += P + i3;
                    int a2 = e.this.a(constraintWidget, this.q);
                    if (this.f499b == null || this.f500c < a2) {
                        this.f499b = constraintWidget;
                        this.f500c = a2;
                        this.m = a2;
                    }
                } else {
                    int b2 = e.this.b(constraintWidget, this.q);
                    int a3 = e.this.a(constraintWidget, this.q);
                    int i4 = e.this.Q1;
                    if (constraintWidget.O() == 8) {
                        i4 = 0;
                    }
                    this.m += a3 + i4;
                    if (this.f499b == null || this.f500c < b2) {
                        this.f499b = constraintWidget;
                        this.f500c = b2;
                        this.l = b2;
                    }
                }
            }
        }

        public void b(int i) {
            this.n = i;
        }

        public int c() {
            if (this.f498a == 0) {
                return this.l - e.this.P1;
            }
            return this.l;
        }

        public void a(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2, int i3, int i4, int i5, int i6) {
            this.f498a = i;
            this.f501d = constraintAnchor;
            this.e = constraintAnchor2;
            this.f = constraintAnchor3;
            this.g = constraintAnchor4;
            this.h = i2;
            this.i = i3;
            this.j = i4;
            this.k = i5;
            this.q = i6;
        }

        public int b() {
            if (this.f498a == 1) {
                return this.m - e.this.Q1;
            }
            return this.m;
        }

        public void a() {
            this.f500c = 0;
            this.f499b = null;
            this.l = 0;
            this.m = 0;
            this.n = 0;
            this.o = 0;
            this.p = 0;
        }

        public void a(ConstraintWidget constraintWidget) {
            int i = 0;
            if (this.f498a == 0) {
                int b2 = e.this.b(constraintWidget, this.q);
                if (constraintWidget.s() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.p++;
                    b2 = 0;
                }
                i = e.this.P1;
                if (constraintWidget.O() != 8) {
                }
                this.l += b2 + i;
                int a2 = e.this.a(constraintWidget, this.q);
                if (this.f499b == null || this.f500c < a2) {
                    this.f499b = constraintWidget;
                    this.f500c = a2;
                    this.m = a2;
                }
            } else {
                int b3 = e.this.b(constraintWidget, this.q);
                int a3 = e.this.a(constraintWidget, this.q);
                if (constraintWidget.M() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.p++;
                    a3 = 0;
                }
                i = e.this.Q1;
                if (constraintWidget.O() != 8) {
                }
                this.m += a3 + i;
                if (this.f499b == null || this.f500c < b3) {
                    this.f499b = constraintWidget;
                    this.f500c = b3;
                    this.l = b3;
                }
            }
            this.o++;
        }

        public void a(boolean z, int i, boolean z2) {
            ConstraintWidget constraintWidget;
            int i2 = this.o;
            for (int i3 = 0; i3 < i2 && this.n + i3 < e.this.b2; i3++) {
                ConstraintWidget constraintWidget2 = e.this.a2[this.n + i3];
                if (constraintWidget2 != null) {
                    constraintWidget2.j0();
                }
            }
            if (!(i2 == 0 || this.f499b == null)) {
                boolean z3 = z2 && i == 0;
                int i4 = -1;
                int i5 = -1;
                for (int i6 = 0; i6 < i2; i6++) {
                    int i7 = z ? (i2 - 1) - i6 : i6;
                    if (this.n + i7 >= e.this.b2) {
                        break;
                    }
                    if (e.this.a2[this.n + i7].O() == 0) {
                        if (i4 == -1) {
                            i4 = i6;
                        }
                        i5 = i6;
                    }
                }
                if (this.f498a == 0) {
                    ConstraintWidget constraintWidget3 = this.f499b;
                    constraintWidget3.u(e.this.E1);
                    int i8 = this.i;
                    if (i > 0) {
                        i8 += e.this.Q1;
                    }
                    constraintWidget3.K.a(this.e, i8);
                    if (z2) {
                        constraintWidget3.M.a(this.g, this.k);
                    }
                    if (i > 0) {
                        this.e.f484d.M.a(constraintWidget3.K, 0);
                    }
                    if (e.this.S1 == 3 && !constraintWidget3.S()) {
                        for (int i9 = 0; i9 < i2; i9++) {
                            int i10 = z ? (i2 - 1) - i9 : i9;
                            if (this.n + i10 >= e.this.b2) {
                                break;
                            }
                            constraintWidget = e.this.a2[this.n + i10];
                            if (constraintWidget.S()) {
                                break;
                            }
                        }
                    }
                    constraintWidget = constraintWidget3;
                    ConstraintWidget constraintWidget4 = null;
                    int i11 = 0;
                    while (i11 < i2) {
                        int i12 = z ? (i2 - 1) - i11 : i11;
                        if (this.n + i12 < e.this.b2) {
                            ConstraintWidget constraintWidget5 = e.this.a2[this.n + i12];
                            if (i11 == 0) {
                                constraintWidget5.a(constraintWidget5.J, this.f501d, this.h);
                            }
                            if (i12 == 0) {
                                int i13 = e.this.D1;
                                float f = e.this.J1;
                                if (this.n == 0 && e.this.F1 != -1) {
                                    i13 = e.this.F1;
                                    f = e.this.L1;
                                } else if (z2 && e.this.H1 != -1) {
                                    i13 = e.this.H1;
                                    f = e.this.N1;
                                }
                                constraintWidget5.p(i13);
                                constraintWidget5.a(f);
                            }
                            if (i11 == i2 - 1) {
                                constraintWidget5.a(constraintWidget5.L, this.f, this.j);
                            }
                            if (constraintWidget4 != null) {
                                constraintWidget5.J.a(constraintWidget4.L, e.this.P1);
                                if (i11 == i4) {
                                    constraintWidget5.J.b(this.h);
                                }
                                constraintWidget4.L.a(constraintWidget5.J, 0);
                                if (i11 == i5 + 1) {
                                    constraintWidget4.L.b(this.j);
                                }
                            }
                            if (constraintWidget5 != constraintWidget3) {
                                if (e.this.S1 != 3 || !constraintWidget.S() || constraintWidget5 == constraintWidget || !constraintWidget5.S()) {
                                    int i14 = e.this.S1;
                                    if (i14 == 0) {
                                        constraintWidget5.K.a(constraintWidget3.K, 0);
                                    } else if (i14 == 1) {
                                        constraintWidget5.M.a(constraintWidget3.M, 0);
                                    } else if (z3) {
                                        constraintWidget5.K.a(this.e, this.i);
                                        constraintWidget5.M.a(this.g, this.k);
                                    } else {
                                        constraintWidget5.K.a(constraintWidget3.K, 0);
                                        constraintWidget5.M.a(constraintWidget3.M, 0);
                                    }
                                } else {
                                    constraintWidget5.N.a(constraintWidget.N, 0);
                                }
                            }
                            i11++;
                            constraintWidget4 = constraintWidget5;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                ConstraintWidget constraintWidget6 = this.f499b;
                constraintWidget6.p(e.this.D1);
                int i15 = this.h;
                if (i > 0) {
                    i15 += e.this.P1;
                }
                if (z) {
                    constraintWidget6.L.a(this.f, i15);
                    if (z2) {
                        constraintWidget6.J.a(this.f501d, this.j);
                    }
                    if (i > 0) {
                        this.f.f484d.J.a(constraintWidget6.L, 0);
                    }
                } else {
                    constraintWidget6.J.a(this.f501d, i15);
                    if (z2) {
                        constraintWidget6.L.a(this.f, this.j);
                    }
                    if (i > 0) {
                        this.f501d.f484d.L.a(constraintWidget6.J, 0);
                    }
                }
                ConstraintWidget constraintWidget7 = null;
                int i16 = 0;
                while (i16 < i2 && this.n + i16 < e.this.b2) {
                    ConstraintWidget constraintWidget8 = e.this.a2[this.n + i16];
                    if (i16 == 0) {
                        constraintWidget8.a(constraintWidget8.K, this.e, this.i);
                        int i17 = e.this.E1;
                        float f2 = e.this.K1;
                        if (this.n == 0 && e.this.G1 != -1) {
                            i17 = e.this.G1;
                            f2 = e.this.M1;
                        } else if (z2 && e.this.I1 != -1) {
                            i17 = e.this.I1;
                            f2 = e.this.O1;
                        }
                        constraintWidget8.u(i17);
                        constraintWidget8.c(f2);
                    }
                    if (i16 == i2 - 1) {
                        constraintWidget8.a(constraintWidget8.M, this.g, this.k);
                    }
                    if (constraintWidget7 != null) {
                        constraintWidget8.K.a(constraintWidget7.M, e.this.Q1);
                        if (i16 == i4) {
                            constraintWidget8.K.b(this.i);
                        }
                        constraintWidget7.M.a(constraintWidget8.K, 0);
                        if (i16 == i5 + 1) {
                            constraintWidget7.M.b(this.k);
                        }
                    }
                    if (constraintWidget8 != constraintWidget6) {
                        if (z) {
                            int i18 = e.this.R1;
                            if (i18 == 0) {
                                constraintWidget8.L.a(constraintWidget6.L, 0);
                            } else if (i18 == 1) {
                                constraintWidget8.J.a(constraintWidget6.J, 0);
                            } else if (i18 == 2) {
                                constraintWidget8.J.a(constraintWidget6.J, 0);
                                constraintWidget8.L.a(constraintWidget6.L, 0);
                            }
                        } else {
                            int i19 = e.this.R1;
                            if (i19 == 0) {
                                constraintWidget8.J.a(constraintWidget6.J, 0);
                            } else if (i19 == 1) {
                                constraintWidget8.L.a(constraintWidget6.L, 0);
                            } else if (i19 == 2) {
                                if (z3) {
                                    constraintWidget8.J.a(this.f501d, this.h);
                                    constraintWidget8.L.a(this.f, this.j);
                                } else {
                                    constraintWidget8.J.a(constraintWidget6.J, 0);
                                    constraintWidget8.L.a(constraintWidget6.L, 0);
                                }
                            }
                            i16++;
                            constraintWidget7 = constraintWidget8;
                        }
                    }
                    i16++;
                    constraintWidget7 = constraintWidget8;
                }
            }
        }

        public void a(int i) {
            int i2 = this.p;
            if (i2 != 0) {
                int i3 = this.o;
                int i4 = i / i2;
                for (int i5 = 0; i5 < i3 && this.n + i5 < e.this.b2; i5++) {
                    ConstraintWidget constraintWidget = e.this.a2[this.n + i5];
                    if (this.f498a == 0) {
                        if (constraintWidget != null && constraintWidget.s() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.p == 0) {
                            e.this.a(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i4, constraintWidget.M(), constraintWidget.o());
                        }
                    } else if (constraintWidget != null && constraintWidget.M() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.q == 0) {
                        e.this.a(constraintWidget, constraintWidget.s(), constraintWidget.P(), ConstraintWidget.DimensionBehaviour.FIXED, i4);
                    }
                }
                d();
            }
        }
    }

    public void H(int i) {
        this.F1 = i;
    }

    public void I(int i) {
        this.G1 = i;
    }

    public void J(int i) {
        this.R1 = i;
    }

    public void K(int i) {
        this.P1 = i;
    }

    public void L(int i) {
        this.D1 = i;
    }

    public void M(int i) {
        this.H1 = i;
    }

    public void N(int i) {
        this.I1 = i;
    }

    public void O(int i) {
        this.U1 = i;
    }

    public void P(int i) {
        this.V1 = i;
    }

    public void Q(int i) {
        this.S1 = i;
    }

    public void R(int i) {
        this.Q1 = i;
    }

    public void S(int i) {
        this.E1 = i;
    }

    public void T(int i) {
        this.T1 = i;
    }

    private void c(ConstraintWidget[] constraintWidgetArr, int i, int i3, int i4, int[] iArr) {
        a aVar;
        if (i != 0) {
            if (this.W1.size() == 0) {
                aVar = new a(i3, this.J, this.K, this.L, this.M, i4);
                this.W1.add(aVar);
            } else {
                a aVar2 = this.W1.get(0);
                aVar2.a();
                aVar = aVar2;
                aVar.a(i3, this.J, this.K, this.L, this.M, p0(), r0(), q0(), o0(), i4);
            }
            for (int i5 = 0; i5 < i; i5++) {
                aVar.a(constraintWidgetArr[i5]);
            }
            iArr[0] = aVar.c();
            iArr[1] = aVar.b();
        }
    }

    public void e(float f) {
        this.L1 = f;
    }

    public void f(float f) {
        this.M1 = f;
    }

    public void g(float f) {
        this.J1 = f;
    }

    public void h(float f) {
        this.N1 = f;
    }

    public void i(float f) {
        this.O1 = f;
    }

    public void j(float f) {
        this.K1 = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int b(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.s() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i3 = constraintWidget.p;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (constraintWidget.u * i);
                if (i4 != constraintWidget.P()) {
                    constraintWidget.e(true);
                    a(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i4, constraintWidget.M(), constraintWidget.o());
                }
                return i4;
            } else if (i3 == 1) {
                return constraintWidget.P();
            } else {
                if (i3 == 3) {
                    return (int) ((constraintWidget.o() * constraintWidget.Y) + 0.5f);
                }
            }
        }
        return constraintWidget.P();
    }

    private void i(boolean z) {
        ConstraintWidget constraintWidget;
        if (!(this.Z1 == null || this.Y1 == null || this.X1 == null)) {
            for (int i = 0; i < this.b2; i++) {
                this.a2[i].j0();
            }
            int[] iArr = this.Z1;
            int i3 = iArr[0];
            int i4 = iArr[1];
            ConstraintWidget constraintWidget2 = null;
            for (int i5 = 0; i5 < i3; i5++) {
                ConstraintWidget constraintWidget3 = this.Y1[z ? (i3 - i5) - 1 : i5];
                if (!(constraintWidget3 == null || constraintWidget3.O() == 8)) {
                    if (i5 == 0) {
                        constraintWidget3.a(constraintWidget3.J, this.J, p0());
                        constraintWidget3.p(this.D1);
                        constraintWidget3.a(this.J1);
                    }
                    if (i5 == i3 - 1) {
                        constraintWidget3.a(constraintWidget3.L, this.L, q0());
                    }
                    if (i5 > 0) {
                        constraintWidget3.a(constraintWidget3.J, constraintWidget2.L, this.P1);
                        constraintWidget2.a(constraintWidget2.L, constraintWidget3.J, 0);
                    }
                    constraintWidget2 = constraintWidget3;
                }
            }
            for (int i6 = 0; i6 < i4; i6++) {
                ConstraintWidget constraintWidget4 = this.X1[i6];
                if (!(constraintWidget4 == null || constraintWidget4.O() == 8)) {
                    if (i6 == 0) {
                        constraintWidget4.a(constraintWidget4.K, this.K, r0());
                        constraintWidget4.u(this.E1);
                        constraintWidget4.c(this.K1);
                    }
                    if (i6 == i4 - 1) {
                        constraintWidget4.a(constraintWidget4.M, this.M, o0());
                    }
                    if (i6 > 0) {
                        constraintWidget4.a(constraintWidget4.K, constraintWidget2.M, this.Q1);
                        constraintWidget2.a(constraintWidget2.M, constraintWidget4.K, 0);
                    }
                    constraintWidget2 = constraintWidget4;
                }
            }
            for (int i7 = 0; i7 < i3; i7++) {
                for (int i8 = 0; i8 < i4; i8++) {
                    int i9 = (i8 * i3) + i7;
                    if (this.V1 == 1) {
                        i9 = (i7 * i4) + i8;
                    }
                    ConstraintWidget[] constraintWidgetArr = this.a2;
                    if (!(i9 >= constraintWidgetArr.length || (constraintWidget = constraintWidgetArr[i9]) == null || constraintWidget.O() == 8)) {
                        ConstraintWidget constraintWidget5 = this.Y1[i7];
                        ConstraintWidget constraintWidget6 = this.X1[i8];
                        if (constraintWidget != constraintWidget5) {
                            constraintWidget.a(constraintWidget.J, constraintWidget5.J, 0);
                            constraintWidget.a(constraintWidget.L, constraintWidget5.L, 0);
                        }
                        if (constraintWidget != constraintWidget6) {
                            constraintWidget.a(constraintWidget.K, constraintWidget6.K, 0);
                            constraintWidget.a(constraintWidget.M, constraintWidget6.M, 0);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.h, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.a(constraintWidget, hashMap);
        e eVar = (e) constraintWidget;
        this.D1 = eVar.D1;
        this.E1 = eVar.E1;
        this.F1 = eVar.F1;
        this.G1 = eVar.G1;
        this.H1 = eVar.H1;
        this.I1 = eVar.I1;
        this.J1 = eVar.J1;
        this.K1 = eVar.K1;
        this.L1 = eVar.L1;
        this.M1 = eVar.M1;
        this.N1 = eVar.N1;
        this.O1 = eVar.O1;
        this.P1 = eVar.P1;
        this.Q1 = eVar.Q1;
        this.R1 = eVar.R1;
        this.S1 = eVar.S1;
        this.T1 = eVar.T1;
        this.U1 = eVar.U1;
        this.V1 = eVar.V1;
    }

    @Override // androidx.constraintlayout.solver.widgets.k
    public void b(int i, int i3, int i4, int i5) {
        int i6;
        int i7;
        int[] iArr;
        boolean z;
        if (this.p1 <= 0 || s0()) {
            int p0 = p0();
            int q0 = q0();
            int r0 = r0();
            int o0 = o0();
            int[] iArr2 = new int[2];
            int i8 = (i3 - p0) - q0;
            if (this.V1 == 1) {
                i8 = (i5 - r0) - o0;
            }
            if (this.V1 == 0) {
                if (this.D1 == -1) {
                    this.D1 = 0;
                }
                if (this.E1 == -1) {
                    this.E1 = 0;
                }
            } else {
                if (this.D1 == -1) {
                    this.D1 = 0;
                }
                if (this.E1 == -1) {
                    this.E1 = 0;
                }
            }
            ConstraintWidget[] constraintWidgetArr = this.o1;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                i6 = this.p1;
                if (i9 >= i6) {
                    break;
                }
                if (this.o1[i9].O() == 8) {
                    i10++;
                }
                i9++;
            }
            if (i10 > 0) {
                constraintWidgetArr = new ConstraintWidget[i6 - i10];
                int i11 = 0;
                for (int i12 = 0; i12 < this.p1; i12++) {
                    ConstraintWidget constraintWidget = this.o1[i12];
                    if (constraintWidget.O() != 8) {
                        constraintWidgetArr[i11] = constraintWidget;
                        i11++;
                    }
                }
                i7 = i11;
            } else {
                i7 = i6;
            }
            this.a2 = constraintWidgetArr;
            this.b2 = i7;
            int i13 = this.T1;
            if (i13 == 0) {
                iArr = iArr2;
                z = true;
                c(constraintWidgetArr, i7, this.V1, i8, iArr2);
            } else if (i13 == 1) {
                iArr = iArr2;
                z = true;
                b(constraintWidgetArr, i7, this.V1, i8, iArr2);
            } else if (i13 != 2) {
                iArr = iArr2;
                z = true;
            } else {
                z = true;
                iArr = iArr2;
                a(constraintWidgetArr, i7, this.V1, i8, iArr2);
            }
            int i14 = iArr[0] + p0 + q0;
            char c3 = z ? 1 : 0;
            char c4 = z ? 1 : 0;
            char c5 = z ? 1 : 0;
            char c6 = z ? 1 : 0;
            char c7 = z ? 1 : 0;
            char c8 = z ? 1 : 0;
            int i15 = iArr[c3] + r0 + o0;
            if (i == 1073741824) {
                i14 = i3;
            } else if (i == Integer.MIN_VALUE) {
                i14 = Math.min(i14, i3);
            } else if (i != 0) {
                i14 = 0;
            }
            if (i4 == 1073741824) {
                i15 = i5;
            } else if (i4 == Integer.MIN_VALUE) {
                i15 = Math.min(i15, i5);
            } else if (i4 != 0) {
                i15 = 0;
            }
            k(i14, i15);
            w(i14);
            o(i15);
            if (this.p1 <= 0) {
                z = false;
            }
            h(z);
            return;
        }
        k(0, 0);
        h(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.M() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i3 = constraintWidget.q;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (constraintWidget.x * i);
                if (i4 != constraintWidget.o()) {
                    constraintWidget.e(true);
                    a(constraintWidget, constraintWidget.s(), constraintWidget.P(), ConstraintWidget.DimensionBehaviour.FIXED, i4);
                }
                return i4;
            } else if (i3 == 1) {
                return constraintWidget.o();
            } else {
                if (i3 == 3) {
                    return (int) ((constraintWidget.P() * constraintWidget.Y) + 0.5f);
                }
            }
        }
        return constraintWidget.o();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x006b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x011e -> B:41:0x0065). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x0120 -> B:41:0x0065). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0126 -> B:41:0x0065). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0128 -> B:41:0x0065). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(androidx.constraintlayout.solver.widgets.ConstraintWidget[] r17, int r18, int r19, int r20, int[] r21) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.e.a(androidx.constraintlayout.solver.widgets.ConstraintWidget[], int, int, int, int[]):void");
    }

    private void b(ConstraintWidget[] constraintWidgetArr, int i, int i3, int i4, int[] iArr) {
        int i5;
        int i6;
        int i7;
        if (i != 0) {
            this.W1.clear();
            a aVar = new a(i3, this.J, this.K, this.L, this.M, i4);
            this.W1.add(aVar);
            if (i3 == 0) {
                a aVar2 = aVar;
                i5 = 0;
                int i8 = 0;
                int i9 = 0;
                while (i9 < i) {
                    ConstraintWidget constraintWidget = constraintWidgetArr[i9];
                    int b2 = b(constraintWidget, i4);
                    if (constraintWidget.s() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        i5++;
                    }
                    boolean z = (i8 == i4 || (this.P1 + i8) + b2 > i4) && aVar2.f499b != null;
                    if (!z && i9 > 0 && (i7 = this.U1) > 0 && i9 % i7 == 0) {
                        z = true;
                    }
                    if (z) {
                        a aVar3 = new a(i3, this.J, this.K, this.L, this.M, i4);
                        aVar3.b(i9);
                        this.W1.add(aVar3);
                        i8 = b2;
                        aVar2 = aVar3;
                    } else {
                        i8 = i9 > 0 ? i8 + this.P1 + b2 : b2;
                    }
                    aVar2.a(constraintWidget);
                    i9++;
                }
            } else {
                a aVar4 = aVar;
                i5 = 0;
                int i10 = 0;
                int i11 = 0;
                while (i11 < i) {
                    ConstraintWidget constraintWidget2 = constraintWidgetArr[i11];
                    int a2 = a(constraintWidget2, i4);
                    if (constraintWidget2.M() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        i5++;
                    }
                    boolean z2 = (i10 == i4 || (this.Q1 + i10) + a2 > i4) && aVar4.f499b != null;
                    if (!z2 && i11 > 0 && (i6 = this.U1) > 0 && i11 % i6 == 0) {
                        z2 = true;
                    }
                    if (z2) {
                        a aVar5 = new a(i3, this.J, this.K, this.L, this.M, i4);
                        aVar5.b(i11);
                        this.W1.add(aVar5);
                        i10 = a2;
                        aVar4 = aVar5;
                    } else {
                        i10 = i11 > 0 ? i10 + this.Q1 + a2 : a2;
                    }
                    aVar4.a(constraintWidget2);
                    i11++;
                }
            }
            int size = this.W1.size();
            ConstraintAnchor constraintAnchor = this.J;
            ConstraintAnchor constraintAnchor2 = this.K;
            ConstraintAnchor constraintAnchor3 = this.L;
            ConstraintAnchor constraintAnchor4 = this.M;
            int p0 = p0();
            int r0 = r0();
            int q0 = q0();
            int o0 = o0();
            boolean z3 = s() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || M() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (i5 > 0 && z3) {
                for (int i12 = 0; i12 < size; i12++) {
                    a aVar6 = this.W1.get(i12);
                    if (i3 == 0) {
                        aVar6.a(i4 - aVar6.c());
                    } else {
                        aVar6.a(i4 - aVar6.b());
                    }
                }
            }
            ConstraintAnchor constraintAnchor5 = constraintAnchor3;
            int i13 = r0;
            int i14 = q0;
            int i15 = o0;
            ConstraintAnchor constraintAnchor6 = constraintAnchor;
            int i16 = p0;
            int i17 = 0;
            ConstraintAnchor constraintAnchor7 = constraintAnchor4;
            ConstraintAnchor constraintAnchor8 = constraintAnchor2;
            int i18 = 0;
            for (int i19 = 0; i19 < size; i19++) {
                a aVar7 = this.W1.get(i19);
                if (i3 == 0) {
                    if (i19 < size - 1) {
                        constraintAnchor7 = this.W1.get(i19 + 1).f499b.K;
                        i15 = 0;
                    } else {
                        constraintAnchor7 = this.M;
                        i15 = o0();
                    }
                    constraintAnchor8 = aVar7.f499b.M;
                    aVar7.a(i3, constraintAnchor6, constraintAnchor8, constraintAnchor5, constraintAnchor7, i16, i13, i14, i15, i4);
                    i17 = Math.max(i17, aVar7.c());
                    i18 += aVar7.b();
                    if (i19 > 0) {
                        i18 += this.Q1;
                    }
                    i13 = 0;
                } else {
                    if (i19 < size - 1) {
                        constraintAnchor5 = this.W1.get(i19 + 1).f499b.J;
                        i14 = 0;
                    } else {
                        constraintAnchor5 = this.L;
                        i14 = q0();
                    }
                    constraintAnchor6 = aVar7.f499b.L;
                    aVar7.a(i3, constraintAnchor6, constraintAnchor8, constraintAnchor5, constraintAnchor7, i16, i13, i14, i15, i4);
                    i17 += aVar7.c();
                    i18 = Math.max(i18, aVar7.b());
                    if (i19 > 0) {
                        i17 += this.P1;
                    }
                    i16 = 0;
                }
            }
            iArr[0] = i17;
            iArr[1] = i18;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void a(androidx.constraintlayout.solver.e eVar, boolean z) {
        super.a(eVar, z);
        boolean z0 = D() != null ? ((d) D()).z0() : false;
        int i = this.T1;
        if (i != 0) {
            if (i == 1) {
                int size = this.W1.size();
                int i3 = 0;
                while (i3 < size) {
                    this.W1.get(i3).a(z0, i3, i3 == size + (-1));
                    i3++;
                }
            } else if (i == 2) {
                i(z0);
            }
        } else if (this.W1.size() > 0) {
            this.W1.get(0).a(z0, 0, true);
        }
        h(false);
    }
}
