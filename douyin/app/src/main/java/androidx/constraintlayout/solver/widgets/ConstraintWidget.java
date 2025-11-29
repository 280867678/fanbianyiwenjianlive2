package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.e;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.m.c;
import androidx.constraintlayout.solver.widgets.m.f;
import androidx.constraintlayout.solver.widgets.m.l;
import androidx.constraintlayout.solver.widgets.m.n;
import androidx.constraintlayout.solver.widgets.m.p;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ConstraintWidget {
    private static final boolean M0 = false;
    protected static final int N0 = 1;
    protected static final int O0 = 2;
    private static final boolean P0 = false;
    public static final int Q0 = 0;
    public static final int R0 = 1;
    public static final int S0 = 2;
    public static final int T0 = 3;
    public static final int U0 = 4;
    public static final int V0 = -1;
    public static final int W0 = 0;
    public static final int X0 = 1;
    public static final int Y0 = 2;
    public static final int Z0 = 0;
    public static final int a1 = 4;
    public static final int b1 = 8;
    public static final int c1 = 0;
    public static final int d1 = 1;
    public static final int e1 = 2;
    private static final int f1 = -2;
    public static final int g1 = 0;
    public static final int h1 = 1;
    public static final int i1 = 2;
    public static final int j1 = 3;
    public static final int k1 = 4;
    static final int l1 = 0;
    static final int m1 = 1;
    public static float n1 = 0.5f;
    int A;
    boolean A0;
    float B;
    int B0;
    private int[] C;
    int C0;
    private float D;
    boolean D0;
    private boolean E;
    boolean E0;
    private boolean F;
    public float[] F0;
    private boolean G;
    protected ConstraintWidget[] G0;
    private int H;
    protected ConstraintWidget[] H0;
    private int I;
    ConstraintWidget I0;
    public ConstraintAnchor J;
    ConstraintWidget J0;
    public ConstraintAnchor K;
    public int K0;
    public ConstraintAnchor L;
    public int L0;
    public ConstraintAnchor M;
    public ConstraintAnchor N;
    ConstraintAnchor O;
    ConstraintAnchor P;
    public ConstraintAnchor Q;
    public ConstraintAnchor[] R;
    protected ArrayList<ConstraintAnchor> S;
    private boolean[] T;
    public DimensionBehaviour[] U;
    public ConstraintWidget V;
    int W;
    int X;
    public float Y;
    protected int Z;

    /* renamed from: a  reason: collision with root package name */
    public boolean f486a;
    protected int a0;

    /* renamed from: b  reason: collision with root package name */
    public p[] f487b;
    protected int b0;

    /* renamed from: c  reason: collision with root package name */
    public c f488c;
    int c0;

    /* renamed from: d  reason: collision with root package name */
    public c f489d;
    int d0;
    public l e;
    protected int e0;
    public n f;
    protected int f0;
    public boolean[] g;
    int g0;
    boolean h;
    protected int h0;
    private boolean i;
    protected int i0;
    private boolean j;
    float j0;
    private boolean k;
    float k0;
    private boolean l;
    private Object l0;
    private boolean m;
    private int m0;
    public int n;
    private int n0;
    public int o;
    private String o0;
    public int p;
    private String p0;
    public int q;
    int q0;
    public int[] r;
    int r0;
    public int s;
    int s0;
    public int t;
    int t0;
    public float u;
    boolean u0;
    public int v;
    boolean v0;
    public int w;
    boolean w0;
    public float x;
    boolean x0;
    public boolean y;
    boolean y0;
    public boolean z;
    boolean z0;

    /* loaded from: classes.dex */
    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f490a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f491b = new int[DimensionBehaviour.values().length];

        static {
            try {
                f491b[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f491b[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f491b[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f491b[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f490a = new int[ConstraintAnchor.Type.values().length];
            try {
                f490a[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f490a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f490a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f490a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f490a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f490a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f490a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f490a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f490a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public ConstraintWidget() {
        this.f486a = false;
        this.f487b = new p[2];
        this.e = null;
        this.f = null;
        this.g = new boolean[]{true, true};
        this.h = false;
        this.i = true;
        this.j = false;
        this.k = true;
        this.l = false;
        this.m = false;
        this.n = -1;
        this.o = -1;
        this.p = 0;
        this.q = 0;
        this.r = new int[2];
        this.s = 0;
        this.t = 0;
        this.u = 1.0f;
        this.v = 0;
        this.w = 0;
        this.x = 1.0f;
        this.A = -1;
        this.B = 1.0f;
        this.C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.D = 0.0f;
        this.E = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        this.J = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.K = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.L = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.M = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.N = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.O = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.P = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        this.Q = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.R = new ConstraintAnchor[]{this.J, this.L, this.K, this.M, this.N, this.Q};
        this.S = new ArrayList<>();
        this.T = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.U = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.V = null;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0;
        this.g0 = 0;
        float f = n1;
        this.j0 = f;
        this.k0 = f;
        this.m0 = 0;
        this.n0 = 0;
        this.o0 = null;
        this.p0 = null;
        this.A0 = false;
        this.B0 = 0;
        this.C0 = 0;
        this.F0 = new float[]{-1.0f, -1.0f};
        this.G0 = new ConstraintWidget[]{null, null};
        this.H0 = new ConstraintWidget[]{null, null};
        this.I0 = null;
        this.J0 = null;
        this.K0 = -1;
        this.L0 = -1;
        l0();
    }

    private void l0() {
        this.S.add(this.J);
        this.S.add(this.K);
        this.S.add(this.L);
        this.S.add(this.M);
        this.S.add(this.O);
        this.S.add(this.P);
        this.S.add(this.Q);
        this.S.add(this.N);
    }

    public int A() {
        return this.h0;
    }

    public int B() {
        int i;
        int i2 = this.X;
        if (this.U[1] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i2;
        }
        if (this.q == 1) {
            i = Math.max(this.v, i2);
        } else {
            i = this.v;
            if (i > 0) {
                this.X = i;
            } else {
                i = 0;
            }
        }
        int i3 = this.w;
        return (i3 <= 0 || i3 >= i) ? i : i3;
    }

    public int C() {
        int i;
        int i2 = this.W;
        if (this.U[0] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i2;
        }
        if (this.p == 1) {
            i = Math.max(this.s, i2);
        } else {
            i = this.s;
            if (i > 0) {
                this.W = i;
            } else {
                i = 0;
            }
        }
        int i3 = this.t;
        return (i3 <= 0 || i3 >= i) ? i : i3;
    }

    public ConstraintWidget D() {
        return this.V;
    }

    public int E() {
        return Q() + this.W;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int F() {
        return this.a0 + this.e0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int G() {
        return this.b0 + this.f0;
    }

    public int H() {
        return R();
    }

    public String I() {
        return this.p0;
    }

    public float J() {
        return this.k0;
    }

    public ConstraintWidget K() {
        if (!X()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor a2 = constraintWidget.a(ConstraintAnchor.Type.TOP);
            ConstraintAnchor g = a2 == null ? null : a2.g();
            ConstraintWidget e = g == null ? null : g.e();
            if (e == D()) {
                return constraintWidget;
            }
            ConstraintAnchor g2 = e == null ? null : e.a(ConstraintAnchor.Type.BOTTOM).g();
            if (g2 == null || g2.e() == constraintWidget) {
                constraintWidget = e;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    public int L() {
        return this.C0;
    }

    public DimensionBehaviour M() {
        return this.U[1];
    }

    public int N() {
        int i = 0;
        if (this.J != null) {
            i = 0 + this.K.g;
        }
        return this.L != null ? i + this.M.g : i;
    }

    public int O() {
        return this.n0;
    }

    public int P() {
        if (this.n0 == 8) {
            return 0;
        }
        return this.W;
    }

    public int Q() {
        ConstraintWidget constraintWidget = this.V;
        if (constraintWidget == null || !(constraintWidget instanceof d)) {
            return this.a0;
        }
        return ((d) constraintWidget).v1 + this.a0;
    }

    public int R() {
        ConstraintWidget constraintWidget = this.V;
        if (constraintWidget == null || !(constraintWidget instanceof d)) {
            return this.b0;
        }
        return ((d) constraintWidget).w1 + this.b0;
    }

    public boolean S() {
        return this.E;
    }

    public boolean T() {
        int size = this.S.size();
        for (int i = 0; i < size; i++) {
            if (this.S.get(i).j()) {
                return true;
            }
        }
        return false;
    }

    public boolean U() {
        return this.z;
    }

    public boolean V() {
        ConstraintAnchor constraintAnchor = this.J;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f;
        if (constraintAnchor2 != null && constraintAnchor2.f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.L;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f;
        return constraintAnchor4 != null && constraintAnchor4.f == constraintAnchor3;
    }

    public boolean W() {
        return this.F;
    }

    public boolean X() {
        ConstraintAnchor constraintAnchor = this.K;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f;
        if (constraintAnchor2 != null && constraintAnchor2.f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.M;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f;
        return constraintAnchor4 != null && constraintAnchor4.f == constraintAnchor3;
    }

    public boolean Y() {
        return this.G;
    }

    public boolean Z() {
        return this.i && this.n0 != 8;
    }

    public void a(int i, int i2, int i3, int i4, int i5, int i6) {
        a(i, i2, i3, i4);
        j(i5);
        if (i6 == 0) {
            this.l = true;
            this.m = false;
        } else if (i6 == 1) {
            this.l = false;
            this.m = true;
        } else if (i6 == 2) {
            this.l = true;
            this.m = true;
        } else {
            this.l = false;
            this.m = false;
        }
    }

    public boolean a0() {
        return this.l || (this.J.k() && this.L.k());
    }

    public void b(int i, int i2) {
        this.J.a(i);
        this.L.a(i2);
        this.a0 = i;
        this.W = i2 - i;
        this.l = true;
    }

    public boolean b0() {
        return this.m || (this.K.k() && this.M.k());
    }

    public void c(int i, int i2) {
        this.K.a(i);
        this.M.a(i2);
        this.b0 = i;
        this.X = i2 - i;
        if (this.E) {
            this.N.a(i + this.g0);
        }
        this.m = true;
    }

    public boolean c0() {
        return this.V == null;
    }

    public void d() {
        this.i = true;
    }

    public boolean d0() {
        return this.q == 0 && this.Y == 0.0f && this.v == 0 && this.w == 0 && this.U[1] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public void e(boolean z) {
        this.i = z;
    }

    public boolean e0() {
        return this.p == 0 && this.Y == 0.0f && this.s == 0 && this.t == 0 && this.U[0] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public void f(boolean z) {
        this.y = z;
    }

    public boolean f0() {
        return this.y;
    }

    public p g(int i) {
        if (i == 0) {
            return this.e;
        }
        if (i == 1) {
            return this.f;
        }
        return null;
    }

    public boolean g0() {
        DimensionBehaviour[] dimensionBehaviourArr = this.U;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2;
    }

    public boolean h(int i) {
        if (i == 0) {
            return (this.J.f != null ? 1 : 0) + (this.L.f != null ? 1 : 0) < 2;
        }
        return ((this.K.f != null ? 1 : 0) + (this.M.f != null ? 1 : 0)) + (this.N.f != null ? 1 : 0) < 2;
    }

    public void h0() {
        this.J.o();
        this.K.o();
        this.L.o();
        this.M.o();
        this.N.o();
        this.O.o();
        this.P.o();
        this.Q.o();
        this.V = null;
        this.D = 0.0f;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.e0 = 0;
        this.f0 = 0;
        this.g0 = 0;
        this.h0 = 0;
        this.i0 = 0;
        float f = n1;
        this.j0 = f;
        this.k0 = f;
        DimensionBehaviour[] dimensionBehaviourArr = this.U;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.l0 = null;
        this.m0 = 0;
        this.n0 = 0;
        this.p0 = null;
        this.y0 = false;
        this.z0 = false;
        this.B0 = 0;
        this.C0 = 0;
        this.D0 = false;
        this.E0 = false;
        float[] fArr = this.F0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.n = -1;
        this.o = -1;
        int[] iArr = this.C;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.p = 0;
        this.q = 0;
        this.u = 1.0f;
        this.x = 1.0f;
        this.t = Integer.MAX_VALUE;
        this.w = Integer.MAX_VALUE;
        this.s = 0;
        this.v = 0;
        this.h = false;
        this.A = -1;
        this.B = 1.0f;
        this.A0 = false;
        boolean[] zArr = this.g;
        zArr[0] = true;
        zArr[1] = true;
        this.G = false;
        boolean[] zArr2 = this.T;
        zArr2[0] = false;
        zArr2[1] = false;
        this.i = true;
    }

    public boolean i(int i) {
        char c2 = i == 0 ? (char) 1 : (char) 0;
        DimensionBehaviour[] dimensionBehaviourArr = this.U;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[i];
        DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[c2];
        DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour3 && dimensionBehaviour2 == dimensionBehaviour3;
    }

    public void i0() {
        j0();
        c(n1);
        a(n1);
    }

    public void j(int i, int i2) {
        this.b0 = i;
        this.X = i2 - i;
        int i3 = this.X;
        int i4 = this.i0;
        if (i3 < i4) {
            this.X = i4;
        }
    }

    public void j0() {
        ConstraintWidget D = D();
        if (D == null || !(D instanceof d) || !((d) D()).v0()) {
            int size = this.S.size();
            for (int i = 0; i < size; i++) {
                this.S.get(i).o();
            }
        }
    }

    public String k() {
        return this.o0;
    }

    public void k0() {
        this.l = false;
        this.m = false;
        int size = this.S.size();
        for (int i = 0; i < size; i++) {
            this.S.get(i).p();
        }
    }

    public void l(int i) {
        if (this.E) {
            int i2 = i - this.g0;
            int i3 = this.X + i2;
            this.b0 = i2;
            this.K.a(i2);
            this.M.a(i3);
            this.N.a(i);
            this.m = true;
        }
    }

    public void m(int i) {
        this.J.a(i);
        this.a0 = i;
    }

    public void n(int i) {
        this.K.a(i);
        this.b0 = i;
    }

    public int o() {
        if (this.n0 == 8) {
            return 0;
        }
        return this.X;
    }

    public float p() {
        return this.j0;
    }

    public void q(int i) {
        this.C[1] = i;
    }

    public void r(int i) {
        this.C[0] = i;
    }

    public void s(int i) {
        if (i < 0) {
            this.i0 = 0;
        } else {
            this.i0 = i;
        }
    }

    public int t() {
        ConstraintAnchor constraintAnchor = this.J;
        int i = 0;
        if (constraintAnchor != null) {
            i = 0 + constraintAnchor.g;
        }
        ConstraintAnchor constraintAnchor2 = this.L;
        return constraintAnchor2 != null ? i + constraintAnchor2.g : i;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.p0 != null) {
            str = "type: " + this.p0 + " ";
        } else {
            str = str2;
        }
        sb.append(str);
        if (this.o0 != null) {
            str2 = "id: " + this.o0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.a0);
        sb.append(", ");
        sb.append(this.b0);
        sb.append(") - (");
        sb.append(this.W);
        sb.append(" x ");
        sb.append(this.X);
        sb.append(")");
        return sb.toString();
    }

    public int u() {
        return this.H;
    }

    public int v() {
        return this.I;
    }

    public int w() {
        return Q();
    }

    public int x() {
        return this.C[1];
    }

    public int y() {
        return this.C[0];
    }

    public int z() {
        return this.i0;
    }

    private boolean z(int i) {
        int i2 = i * 2;
        ConstraintAnchor[] constraintAnchorArr = this.R;
        if (!(constraintAnchorArr[i2].f == null || constraintAnchorArr[i2].f.f == constraintAnchorArr[i2])) {
            int i3 = i2 + 1;
            if (constraintAnchorArr[i3].f != null && constraintAnchorArr[i3].f.f == constraintAnchorArr[i3]) {
                return true;
            }
        }
        return false;
    }

    public void d(boolean z) {
        this.G = z;
    }

    public void e(int i, int i2) {
        this.H = i;
        this.I = i2;
        e(false);
    }

    public ArrayList<ConstraintAnchor> f() {
        return this.S;
    }

    public void k(int i) {
        if (i >= 0) {
            this.m0 = i;
        } else {
            this.m0 = 0;
        }
    }

    public void p(int i) {
        this.B0 = i;
    }

    public ConstraintWidget q() {
        if (!V()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor a2 = constraintWidget.a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor g = a2 == null ? null : a2.g();
            ConstraintWidget e = g == null ? null : g.e();
            if (e == D()) {
                return constraintWidget;
            }
            ConstraintAnchor g2 = e == null ? null : e.a(ConstraintAnchor.Type.RIGHT).g();
            if (g2 == null || g2.e() == constraintWidget) {
                constraintWidget = e;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    public int r() {
        return this.B0;
    }

    public void u(int i) {
        this.C0 = i;
    }

    public void v(int i) {
        this.n0 = i;
    }

    public void w(int i) {
        this.W = i;
        int i2 = this.W;
        int i3 = this.h0;
        if (i2 < i3) {
            this.W = i3;
        }
    }

    public void x(int i) {
        this.a0 = i;
    }

    public void y(int i) {
        this.b0 = i;
    }

    public void d(int i, int i2) {
        this.a0 = i;
        this.W = i2 - i;
        int i3 = this.W;
        int i4 = this.h0;
        if (i3 < i4) {
            this.W = i4;
        }
    }

    public void f(int i, int i2) {
        if (i2 == 0) {
            w(i);
        } else if (i2 == 1) {
            o(i);
        }
    }

    public int g() {
        return this.g0;
    }

    public int h() {
        return R() + this.X;
    }

    public int m() {
        return this.Z;
    }

    public boolean n() {
        return this.E;
    }

    public void o(int i) {
        this.X = i;
        int i2 = this.X;
        int i3 = this.i0;
        if (i2 < i3) {
            this.X = i3;
        }
    }

    public DimensionBehaviour s() {
        return this.U[0];
    }

    public void g(int i, int i2) {
        this.e0 = i;
        this.f0 = i2;
    }

    public void h(int i, int i2) {
        this.a0 = i;
        this.b0 = i2;
    }

    public Object i() {
        return this.l0;
    }

    public void e() {
        if (this.e == null) {
            this.e = new l(this);
        }
        if (this.f == null) {
            this.f = new n(this);
        }
    }

    int f(int i) {
        if (i == 0) {
            return this.c0;
        }
        if (i == 1) {
            return this.d0;
        }
        return 0;
    }

    void i(int i, int i2) {
        if (i2 == 0) {
            this.c0 = i;
        } else if (i2 == 1) {
            this.d0 = i;
        }
    }

    public void j(int i) {
        this.g0 = i;
        this.E = i > 0;
    }

    public void t(int i) {
        if (i < 0) {
            this.h0 = 0;
        } else {
            this.h0 = i;
        }
    }

    public void b(ConstraintWidget constraintWidget) {
        this.V = constraintWidget;
    }

    public void b(boolean z) {
        this.z = z;
    }

    public void d(float f) {
        this.F0[1] = f;
    }

    public int j() {
        return this.m0;
    }

    public void b(int i, int i2, int i3, float f) {
        this.q = i;
        this.v = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.w = i3;
        this.x = f;
        if (f > 0.0f && f < 1.0f && this.q == 0) {
            this.q = 2;
        }
    }

    public void c(boolean z) {
        this.F = z;
    }

    public ConstraintWidget d(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i == 0) {
            ConstraintAnchor constraintAnchor3 = this.L;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.f;
            if (constraintAnchor4 == null || constraintAnchor4.f != constraintAnchor3) {
                return null;
            }
            return constraintAnchor4.f484d;
        } else if (i == 1 && (constraintAnchor2 = (constraintAnchor = this.M).f) != null && constraintAnchor2.f == constraintAnchor) {
            return constraintAnchor2.f484d;
        } else {
            return null;
        }
    }

    public void c(String str) {
        this.p0 = str;
    }

    public ConstraintWidget e(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i == 0) {
            ConstraintAnchor constraintAnchor3 = this.J;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.f;
            if (constraintAnchor4 == null || constraintAnchor4.f != constraintAnchor3) {
                return null;
            }
            return constraintAnchor4.f484d;
        } else if (i == 1 && (constraintAnchor2 = (constraintAnchor = this.K).f) != null && constraintAnchor2.f == constraintAnchor) {
            return constraintAnchor2.f484d;
        } else {
            return null;
        }
    }

    public float l() {
        return this.Y;
    }

    public int c(int i) {
        if (i == 0) {
            return P();
        }
        if (i == 1) {
            return o();
        }
        return 0;
    }

    public void a(boolean z) {
        this.E = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i, boolean z) {
        this.T[i] = z;
    }

    public void c(float f) {
        this.k0 = f;
    }

    public void a(androidx.constraintlayout.solver.c cVar) {
        this.J.a(cVar);
        this.K.a(cVar);
        this.L.a(cVar);
        this.M.a(cVar);
        this.N.a(cVar);
        this.Q.a(cVar);
        this.O.a(cVar);
        this.P.a(cVar);
    }

    public boolean c() {
        return this.n0 != 8;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0084 -> B:36:0x0085). Please submit an issue!!! */
    public void b(String str) {
        float f;
        int i = 0;
        if (str == null || str.length() == 0) {
            this.Y = 0.0f;
            return;
        }
        int i2 = -1;
        int length = str.length();
        int indexOf = str.indexOf(44);
        int i3 = 0;
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            if (substring.equalsIgnoreCase(ExifInterface.T4)) {
                i2 = 0;
            } else if (substring.equalsIgnoreCase("H")) {
                i2 = 1;
            }
            i3 = indexOf + 1;
        }
        int indexOf2 = str.indexOf(58);
        if (indexOf2 < 0 || indexOf2 >= length - 1) {
            String substring2 = str.substring(i3);
            if (substring2.length() > 0) {
                f = Float.parseFloat(substring2);
            }
            f = 0.0f;
        } else {
            String substring3 = str.substring(i3, indexOf2);
            String substring4 = str.substring(indexOf2 + 1);
            if (substring3.length() > 0 && substring4.length() > 0) {
                float parseFloat = Float.parseFloat(substring3);
                float parseFloat2 = Float.parseFloat(substring4);
                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                    if (i2 == 1) {
                        f = Math.abs(parseFloat2 / parseFloat);
                    } else {
                        f = Math.abs(parseFloat / parseFloat2);
                    }
                }
            }
            f = 0.0f;
        }
        i = (f > i ? 1 : (f == i ? 0 : -1));
        if (i > 0) {
            this.Y = f;
            this.Z = i2;
        }
    }

    public void a(ConstraintWidget constraintWidget, float f, int i) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        a(type, constraintWidget, type, i, 0);
        this.D = f;
    }

    public void a(String str) {
        this.o0 = str;
    }

    public void a(e eVar, String str) {
        this.o0 = str;
        SolverVariable a2 = eVar.a(this.J);
        SolverVariable a3 = eVar.a(this.K);
        SolverVariable a4 = eVar.a(this.L);
        SolverVariable a5 = eVar.a(this.M);
        a2.a(str + ".left");
        a3.a(str + ".top");
        a4.a(str + ".right");
        a5.a(str + ".bottom");
        SolverVariable a6 = eVar.a(this.N);
        a6.a(str + ".baseline");
    }

    public void b(float f) {
        this.F0[0] = f;
    }

    public void a(e eVar) {
        eVar.a(this.J);
        eVar.a(this.K);
        eVar.a(this.L);
        eVar.a(this.M);
        if (this.g0 > 0) {
            eVar.a(this.N);
        }
    }

    public DimensionBehaviour b(int i) {
        if (i == 0) {
            return s();
        }
        if (i == 1) {
            return M();
        }
        return null;
    }

    public void b(DimensionBehaviour dimensionBehaviour) {
        this.U[1] = dimensionBehaviour;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        return (this instanceof k) || (this instanceof f);
    }

    public void b(e eVar, boolean z) {
        n nVar;
        l lVar;
        int b2 = eVar.b(this.J);
        int b3 = eVar.b(this.K);
        int b4 = eVar.b(this.L);
        int b5 = eVar.b(this.M);
        if (z && (lVar = this.e) != null) {
            f fVar = lVar.h;
            if (fVar.j) {
                f fVar2 = lVar.i;
                if (fVar2.j) {
                    b2 = fVar.g;
                    b4 = fVar2.g;
                }
            }
        }
        if (z && (nVar = this.f) != null) {
            f fVar3 = nVar.h;
            if (fVar3.j) {
                f fVar4 = nVar.i;
                if (fVar4.j) {
                    b3 = fVar3.g;
                    b5 = fVar4.g;
                }
            }
        }
        int i = b5 - b3;
        if (b4 - b2 < 0 || i < 0 || b2 == Integer.MIN_VALUE || b2 == Integer.MAX_VALUE || b3 == Integer.MIN_VALUE || b3 == Integer.MAX_VALUE || b4 == Integer.MIN_VALUE || b4 == Integer.MAX_VALUE || b5 == Integer.MIN_VALUE || b5 == Integer.MAX_VALUE) {
            b5 = 0;
            b2 = 0;
            b3 = 0;
            b4 = 0;
        }
        a(b2, b3, b4, b5);
    }

    public float a(int i) {
        if (i == 0) {
            return this.j0;
        }
        if (i == 1) {
            return this.k0;
        }
        return -1.0f;
    }

    public void a(ConstraintAnchor.Type type, int i) {
        int i2 = a.f490a[type.ordinal()];
        if (i2 == 1) {
            this.J.h = i;
        } else if (i2 == 2) {
            this.K.h = i;
        } else if (i2 == 3) {
            this.L.h = i;
        } else if (i2 == 4) {
            this.M.h = i;
        }
    }

    public void a(int i, int i2, int i3, float f) {
        this.p = i;
        this.s = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.t = i3;
        this.u = f;
        if (f > 0.0f && f < 1.0f && this.p == 0) {
            this.p = 2;
        }
    }

    public void a(float f, int i) {
        this.Y = f;
        this.Z = i;
    }

    public void a(float f) {
        this.j0 = f;
    }

    public void a(int i, int i2) {
        this.W = i;
        int i3 = this.W;
        int i4 = this.h0;
        if (i3 < i4) {
            this.W = i4;
        }
        this.X = i2;
        int i5 = this.X;
        int i6 = this.i0;
        if (i5 < i6) {
            this.X = i6;
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.a0 = i;
        this.b0 = i2;
        if (this.n0 == 8) {
            this.W = 0;
            this.X = 0;
            return;
        }
        if (this.U[0] != DimensionBehaviour.FIXED || i7 >= (i5 = this.W)) {
            i5 = i7;
        }
        if (this.U[1] != DimensionBehaviour.FIXED || i8 >= (i6 = this.X)) {
            i6 = i8;
        }
        this.W = i5;
        this.X = i6;
        int i9 = this.X;
        int i10 = this.i0;
        if (i9 < i10) {
            this.X = i10;
        }
        int i11 = this.W;
        int i12 = this.h0;
        if (i11 < i12) {
            this.W = i12;
        }
    }

    public ConstraintWidget(String str) {
        this.f486a = false;
        this.f487b = new p[2];
        this.e = null;
        this.f = null;
        this.g = new boolean[]{true, true};
        this.h = false;
        this.i = true;
        this.j = false;
        this.k = true;
        this.l = false;
        this.m = false;
        this.n = -1;
        this.o = -1;
        this.p = 0;
        this.q = 0;
        this.r = new int[2];
        this.s = 0;
        this.t = 0;
        this.u = 1.0f;
        this.v = 0;
        this.w = 0;
        this.x = 1.0f;
        this.A = -1;
        this.B = 1.0f;
        this.C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.D = 0.0f;
        this.E = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        this.J = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.K = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.L = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.M = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.N = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.O = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.P = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        this.Q = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.R = new ConstraintAnchor[]{this.J, this.L, this.K, this.M, this.N, this.Q};
        this.S = new ArrayList<>();
        this.T = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.U = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.V = null;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0;
        this.g0 = 0;
        float f = n1;
        this.j0 = f;
        this.k0 = f;
        this.m0 = 0;
        this.n0 = 0;
        this.o0 = null;
        this.p0 = null;
        this.A0 = false;
        this.B0 = 0;
        this.C0 = 0;
        this.F0 = new float[]{-1.0f, -1.0f};
        this.G0 = new ConstraintWidget[]{null, null};
        this.H0 = new ConstraintWidget[]{null, null};
        this.I0 = null;
        this.J0 = null;
        this.K0 = -1;
        this.L0 = -1;
        l0();
        a(str);
    }

    public void a(int i, int i2, int i3) {
        if (i3 == 0) {
            d(i, i2);
        } else if (i3 == 1) {
            j(i, i2);
        }
    }

    public void a(Object obj) {
        this.l0 = obj;
    }

    public void a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i, int i2) {
        a(type).a(constraintWidget.a(type2), i, i2, true);
    }

    public void a(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        if (constraintAnchor.e() == this) {
            a(constraintAnchor.h(), constraintAnchor2.e(), constraintAnchor2.h(), i);
        }
    }

    public void a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        a(type, constraintWidget, type2, 0);
    }

    public void a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i) {
        boolean z;
        ConstraintAnchor.Type type3 = ConstraintAnchor.Type.CENTER;
        if (type == type3) {
            if (type2 == type3) {
                ConstraintAnchor a2 = a(ConstraintAnchor.Type.LEFT);
                ConstraintAnchor a3 = a(ConstraintAnchor.Type.RIGHT);
                ConstraintAnchor a4 = a(ConstraintAnchor.Type.TOP);
                ConstraintAnchor a5 = a(ConstraintAnchor.Type.BOTTOM);
                boolean z2 = true;
                if ((a2 == null || !a2.l()) && (a3 == null || !a3.l())) {
                    ConstraintAnchor.Type type4 = ConstraintAnchor.Type.LEFT;
                    a(type4, constraintWidget, type4, 0);
                    ConstraintAnchor.Type type5 = ConstraintAnchor.Type.RIGHT;
                    a(type5, constraintWidget, type5, 0);
                    z = true;
                } else {
                    z = false;
                }
                if ((a4 == null || !a4.l()) && (a5 == null || !a5.l())) {
                    ConstraintAnchor.Type type6 = ConstraintAnchor.Type.TOP;
                    a(type6, constraintWidget, type6, 0);
                    ConstraintAnchor.Type type7 = ConstraintAnchor.Type.BOTTOM;
                    a(type7, constraintWidget, type7, 0);
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    a(ConstraintAnchor.Type.CENTER).a(constraintWidget.a(ConstraintAnchor.Type.CENTER), 0);
                } else if (z) {
                    a(ConstraintAnchor.Type.CENTER_X).a(constraintWidget.a(ConstraintAnchor.Type.CENTER_X), 0);
                } else if (z2) {
                    a(ConstraintAnchor.Type.CENTER_Y).a(constraintWidget.a(ConstraintAnchor.Type.CENTER_Y), 0);
                }
            } else if (type2 == ConstraintAnchor.Type.LEFT || type2 == ConstraintAnchor.Type.RIGHT) {
                a(ConstraintAnchor.Type.LEFT, constraintWidget, type2, 0);
                a(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                a(ConstraintAnchor.Type.CENTER).a(constraintWidget.a(type2), 0);
            } else if (type2 == ConstraintAnchor.Type.TOP || type2 == ConstraintAnchor.Type.BOTTOM) {
                a(ConstraintAnchor.Type.TOP, constraintWidget, type2, 0);
                a(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                a(ConstraintAnchor.Type.CENTER).a(constraintWidget.a(type2), 0);
            }
        } else if (type == ConstraintAnchor.Type.CENTER_X && (type2 == ConstraintAnchor.Type.LEFT || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor a6 = a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a7 = constraintWidget.a(type2);
            ConstraintAnchor a8 = a(ConstraintAnchor.Type.RIGHT);
            a6.a(a7, 0);
            a8.a(a7, 0);
            a(ConstraintAnchor.Type.CENTER_X).a(a7, 0);
        } else if (type == ConstraintAnchor.Type.CENTER_Y && (type2 == ConstraintAnchor.Type.TOP || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor a9 = constraintWidget.a(type2);
            a(ConstraintAnchor.Type.TOP).a(a9, 0);
            a(ConstraintAnchor.Type.BOTTOM).a(a9, 0);
            a(ConstraintAnchor.Type.CENTER_Y).a(a9, 0);
        } else {
            ConstraintAnchor.Type type8 = ConstraintAnchor.Type.CENTER_X;
            if (type == type8 && type2 == type8) {
                a(ConstraintAnchor.Type.LEFT).a(constraintWidget.a(ConstraintAnchor.Type.LEFT), 0);
                a(ConstraintAnchor.Type.RIGHT).a(constraintWidget.a(ConstraintAnchor.Type.RIGHT), 0);
                a(ConstraintAnchor.Type.CENTER_X).a(constraintWidget.a(type2), 0);
                return;
            }
            ConstraintAnchor.Type type9 = ConstraintAnchor.Type.CENTER_Y;
            if (type == type9 && type2 == type9) {
                a(ConstraintAnchor.Type.TOP).a(constraintWidget.a(ConstraintAnchor.Type.TOP), 0);
                a(ConstraintAnchor.Type.BOTTOM).a(constraintWidget.a(ConstraintAnchor.Type.BOTTOM), 0);
                a(ConstraintAnchor.Type.CENTER_Y).a(constraintWidget.a(type2), 0);
                return;
            }
            ConstraintAnchor a10 = a(type);
            ConstraintAnchor a11 = constraintWidget.a(type2);
            if (a10.b(a11)) {
                if (type == ConstraintAnchor.Type.BASELINE) {
                    ConstraintAnchor a12 = a(ConstraintAnchor.Type.TOP);
                    ConstraintAnchor a13 = a(ConstraintAnchor.Type.BOTTOM);
                    if (a12 != null) {
                        a12.o();
                    }
                    if (a13 != null) {
                        a13.o();
                    }
                    i = 0;
                } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                    ConstraintAnchor a14 = a(ConstraintAnchor.Type.BASELINE);
                    if (a14 != null) {
                        a14.o();
                    }
                    ConstraintAnchor a15 = a(ConstraintAnchor.Type.CENTER);
                    if (a15.g() != a11) {
                        a15.o();
                    }
                    ConstraintAnchor d2 = a(type).d();
                    ConstraintAnchor a16 = a(ConstraintAnchor.Type.CENTER_Y);
                    if (a16.l()) {
                        d2.o();
                        a16.o();
                    }
                } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                    ConstraintAnchor a17 = a(ConstraintAnchor.Type.CENTER);
                    if (a17.g() != a11) {
                        a17.o();
                    }
                    ConstraintAnchor d3 = a(type).d();
                    ConstraintAnchor a18 = a(ConstraintAnchor.Type.CENTER_X);
                    if (a18.l()) {
                        d3.o();
                        a18.o();
                    }
                }
                a10.a(a11, i);
            }
        }
    }

    public ConstraintWidget(int i, int i2, int i3, int i4) {
        this.f486a = false;
        this.f487b = new p[2];
        this.e = null;
        this.f = null;
        this.g = new boolean[]{true, true};
        this.h = false;
        this.i = true;
        this.j = false;
        this.k = true;
        this.l = false;
        this.m = false;
        this.n = -1;
        this.o = -1;
        this.p = 0;
        this.q = 0;
        this.r = new int[2];
        this.s = 0;
        this.t = 0;
        this.u = 1.0f;
        this.v = 0;
        this.w = 0;
        this.x = 1.0f;
        this.A = -1;
        this.B = 1.0f;
        this.C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.D = 0.0f;
        this.E = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        this.J = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.K = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.L = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.M = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.N = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.O = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.P = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        this.Q = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.R = new ConstraintAnchor[]{this.J, this.L, this.K, this.M, this.N, this.Q};
        this.S = new ArrayList<>();
        this.T = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.U = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.V = null;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0;
        this.g0 = 0;
        float f = n1;
        this.j0 = f;
        this.k0 = f;
        this.m0 = 0;
        this.n0 = 0;
        this.o0 = null;
        this.p0 = null;
        this.A0 = false;
        this.B0 = 0;
        this.C0 = 0;
        this.F0 = new float[]{-1.0f, -1.0f};
        this.G0 = new ConstraintWidget[]{null, null};
        this.H0 = new ConstraintWidget[]{null, null};
        this.I0 = null;
        this.J0 = null;
        this.K0 = -1;
        this.L0 = -1;
        this.a0 = i;
        this.b0 = i2;
        this.W = i3;
        this.X = i4;
        l0();
    }

    public void a(ConstraintAnchor constraintAnchor) {
        if (D() == null || !(D() instanceof d) || !((d) D()).v0()) {
            ConstraintAnchor a2 = a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a3 = a(ConstraintAnchor.Type.RIGHT);
            ConstraintAnchor a4 = a(ConstraintAnchor.Type.TOP);
            ConstraintAnchor a5 = a(ConstraintAnchor.Type.BOTTOM);
            ConstraintAnchor a6 = a(ConstraintAnchor.Type.CENTER);
            ConstraintAnchor a7 = a(ConstraintAnchor.Type.CENTER_X);
            ConstraintAnchor a8 = a(ConstraintAnchor.Type.CENTER_Y);
            if (constraintAnchor == a6) {
                if (a2.l() && a3.l() && a2.g() == a3.g()) {
                    a2.o();
                    a3.o();
                }
                if (a4.l() && a5.l() && a4.g() == a5.g()) {
                    a4.o();
                    a5.o();
                }
                this.j0 = 0.5f;
                this.k0 = 0.5f;
            } else if (constraintAnchor == a7) {
                if (a2.l() && a3.l() && a2.g().e() == a3.g().e()) {
                    a2.o();
                    a3.o();
                }
                this.j0 = 0.5f;
            } else if (constraintAnchor == a8) {
                if (a4.l() && a5.l() && a4.g().e() == a5.g().e()) {
                    a4.o();
                    a5.o();
                }
                this.k0 = 0.5f;
            } else if (constraintAnchor == a2 || constraintAnchor == a3) {
                if (a2.l() && a2.g() == a3.g()) {
                    a6.o();
                }
            } else if ((constraintAnchor == a4 || constraintAnchor == a5) && a4.l() && a4.g() == a5.g()) {
                a6.o();
            }
            constraintAnchor.o();
        }
    }

    public ConstraintAnchor a(ConstraintAnchor.Type type) {
        switch (a.f490a[type.ordinal()]) {
            case 1:
                return this.J;
            case 2:
                return this.K;
            case 3:
                return this.L;
            case 4:
                return this.M;
            case 5:
                return this.N;
            case 6:
                return this.Q;
            case 7:
                return this.O;
            case 8:
                return this.P;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public ConstraintWidget(String str, int i, int i2, int i3, int i4) {
        this(i, i2, i3, i4);
        a(str);
    }

    public ConstraintWidget(int i, int i2) {
        this(0, 0, i, i2);
    }

    public void a(DimensionBehaviour dimensionBehaviour) {
        this.U[0] = dimensionBehaviour;
    }

    public ConstraintWidget(String str, int i, int i2) {
        this(i, i2);
        a(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(androidx.constraintlayout.solver.e r51, boolean r52) {
        /*
            Method dump skipped, instructions count: 1515
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.a(androidx.constraintlayout.solver.e, boolean):void");
    }

    public void a(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.A == -1) {
            if (z3 && !z4) {
                this.A = 0;
            } else if (!z3 && z4) {
                this.A = 1;
                if (this.Z == -1) {
                    this.B = 1.0f / this.B;
                }
            }
        }
        if (this.A == 0 && (!this.K.l() || !this.M.l())) {
            this.A = 1;
        } else if (this.A == 1 && (!this.J.l() || !this.L.l())) {
            this.A = 0;
        }
        if (this.A == -1 && (!this.K.l() || !this.M.l() || !this.J.l() || !this.L.l())) {
            if (this.K.l() && this.M.l()) {
                this.A = 0;
            } else if (this.J.l() && this.L.l()) {
                this.B = 1.0f / this.B;
                this.A = 1;
            }
        }
        if (this.A != -1) {
            return;
        }
        if (this.s > 0 && this.v == 0) {
            this.A = 0;
        } else if (this.s == 0 && this.v > 0) {
            this.B = 1.0f / this.B;
            this.A = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:238:0x0439, code lost:
        if ((r3 instanceof androidx.constraintlayout.solver.widgets.a) != false) goto L_0x043e;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03ba A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x045e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0531 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:351:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:354:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(androidx.constraintlayout.solver.e r35, boolean r36, boolean r37, boolean r38, boolean r39, androidx.constraintlayout.solver.SolverVariable r40, androidx.constraintlayout.solver.SolverVariable r41, androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour r42, boolean r43, androidx.constraintlayout.solver.widgets.ConstraintAnchor r44, androidx.constraintlayout.solver.widgets.ConstraintAnchor r45, int r46, int r47, int r48, int r49, float r50, boolean r51, boolean r52, boolean r53, boolean r54, boolean r55, int r56, int r57, int r58, int r59, float r60, boolean r61) {
        /*
            Method dump skipped, instructions count: 1386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.a(androidx.constraintlayout.solver.e, boolean, boolean, boolean, boolean, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour, boolean, androidx.constraintlayout.solver.widgets.ConstraintAnchor, androidx.constraintlayout.solver.widgets.ConstraintAnchor, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    public void a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        this.n = constraintWidget.n;
        this.o = constraintWidget.o;
        this.p = constraintWidget.p;
        this.q = constraintWidget.q;
        int[] iArr = this.r;
        int[] iArr2 = constraintWidget.r;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.s = constraintWidget.s;
        this.t = constraintWidget.t;
        this.v = constraintWidget.v;
        this.w = constraintWidget.w;
        this.x = constraintWidget.x;
        this.y = constraintWidget.y;
        this.z = constraintWidget.z;
        this.A = constraintWidget.A;
        this.B = constraintWidget.B;
        int[] iArr3 = constraintWidget.C;
        this.C = Arrays.copyOf(iArr3, iArr3.length);
        this.D = constraintWidget.D;
        this.E = constraintWidget.E;
        this.F = constraintWidget.F;
        this.J.o();
        this.K.o();
        this.L.o();
        this.M.o();
        this.N.o();
        this.O.o();
        this.P.o();
        this.Q.o();
        this.U = (DimensionBehaviour[]) Arrays.copyOf(this.U, 2);
        ConstraintWidget constraintWidget2 = null;
        this.V = this.V == null ? null : hashMap.get(constraintWidget.V);
        this.W = constraintWidget.W;
        this.X = constraintWidget.X;
        this.Y = constraintWidget.Y;
        this.Z = constraintWidget.Z;
        this.a0 = constraintWidget.a0;
        this.b0 = constraintWidget.b0;
        this.c0 = constraintWidget.c0;
        this.d0 = constraintWidget.d0;
        this.e0 = constraintWidget.e0;
        this.f0 = constraintWidget.f0;
        this.g0 = constraintWidget.g0;
        this.h0 = constraintWidget.h0;
        this.i0 = constraintWidget.i0;
        this.j0 = constraintWidget.j0;
        this.k0 = constraintWidget.k0;
        this.l0 = constraintWidget.l0;
        this.m0 = constraintWidget.m0;
        this.n0 = constraintWidget.n0;
        this.o0 = constraintWidget.o0;
        this.p0 = constraintWidget.p0;
        this.q0 = constraintWidget.q0;
        this.r0 = constraintWidget.r0;
        this.s0 = constraintWidget.s0;
        this.t0 = constraintWidget.t0;
        this.u0 = constraintWidget.u0;
        this.v0 = constraintWidget.v0;
        this.w0 = constraintWidget.w0;
        this.x0 = constraintWidget.x0;
        this.y0 = constraintWidget.y0;
        this.z0 = constraintWidget.z0;
        this.B0 = constraintWidget.B0;
        this.C0 = constraintWidget.C0;
        this.D0 = constraintWidget.D0;
        this.E0 = constraintWidget.E0;
        float[] fArr = this.F0;
        float[] fArr2 = constraintWidget.F0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.G0;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.G0;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.H0;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.H0;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget3 = constraintWidget.I0;
        this.I0 = constraintWidget3 == null ? null : hashMap.get(constraintWidget3);
        ConstraintWidget constraintWidget4 = constraintWidget.J0;
        if (constraintWidget4 != null) {
            constraintWidget2 = hashMap.get(constraintWidget4);
        }
        this.J0 = constraintWidget2;
    }

    public void a(boolean z, boolean z2) {
        int i;
        int i2;
        boolean g = z & this.e.g();
        boolean g2 = z2 & this.f.g();
        l lVar = this.e;
        int i3 = lVar.h.g;
        n nVar = this.f;
        int i4 = nVar.h.g;
        int i5 = lVar.i.g;
        int i6 = nVar.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i3 = 0;
            i6 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (g) {
            this.a0 = i3;
        }
        if (g2) {
            this.b0 = i4;
        }
        if (this.n0 == 8) {
            this.W = 0;
            this.X = 0;
            return;
        }
        if (g) {
            if (this.U[0] != DimensionBehaviour.FIXED || i8 >= (i2 = this.W)) {
                i2 = i8;
            }
            this.W = i2;
            int i10 = this.W;
            int i11 = this.h0;
            if (i10 < i11) {
                this.W = i11;
            }
        }
        if (g2) {
            if (this.U[1] != DimensionBehaviour.FIXED || i9 >= (i = this.X)) {
                i = i9;
            }
            this.X = i;
            int i12 = this.X;
            int i13 = this.i0;
            if (i12 < i13) {
                this.X = i13;
            }
        }
    }

    public void a(d dVar, e eVar, HashSet<ConstraintWidget> hashSet, int i, boolean z) {
        if (z) {
            if (hashSet.contains(this)) {
                i.a(dVar, eVar, this);
                hashSet.remove(this);
                a(eVar, dVar.z(64));
            } else {
                return;
            }
        }
        if (i == 0) {
            HashSet<ConstraintAnchor> a2 = this.J.a();
            if (a2 != null) {
                Iterator<ConstraintAnchor> it = a2.iterator();
                while (it.hasNext()) {
                    it.next().f484d.a(dVar, eVar, hashSet, i, true);
                }
            }
            HashSet<ConstraintAnchor> a3 = this.L.a();
            if (a3 != null) {
                Iterator<ConstraintAnchor> it2 = a3.iterator();
                while (it2.hasNext()) {
                    it2.next().f484d.a(dVar, eVar, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet<ConstraintAnchor> a4 = this.K.a();
        if (a4 != null) {
            Iterator<ConstraintAnchor> it3 = a4.iterator();
            while (it3.hasNext()) {
                it3.next().f484d.a(dVar, eVar, hashSet, i, true);
            }
        }
        HashSet<ConstraintAnchor> a5 = this.M.a();
        if (a5 != null) {
            Iterator<ConstraintAnchor> it4 = a5.iterator();
            while (it4.hasNext()) {
                it4.next().f484d.a(dVar, eVar, hashSet, i, true);
            }
        }
        HashSet<ConstraintAnchor> a6 = this.N.a();
        if (a6 != null) {
            Iterator<ConstraintAnchor> it5 = a6.iterator();
            while (it5.hasNext()) {
                it5.next().f484d.a(dVar, eVar, hashSet, i, true);
            }
        }
    }
}
