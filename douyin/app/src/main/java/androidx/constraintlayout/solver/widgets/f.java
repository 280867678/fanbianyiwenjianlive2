package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.e;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.HashMap;

/* compiled from: Guideline.java */
/* loaded from: classes.dex */
public class f extends ConstraintWidget {
    public static final int A1 = -1;
    public static final int v1 = 0;
    public static final int w1 = 1;
    public static final int x1 = 0;
    public static final int y1 = 1;
    public static final int z1 = 2;
    protected float o1 = -1.0f;
    protected int p1 = -1;
    protected int q1 = -1;
    private ConstraintAnchor r1 = this.K;
    private int s1 = 0;
    private int t1 = 0;
    private boolean u1;

    /* compiled from: Guideline.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f502a = new int[ConstraintAnchor.Type.values().length];

        static {
            try {
                f502a[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f502a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f502a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f502a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f502a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f502a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f502a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f502a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f502a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public f() {
        this.S.clear();
        this.S.add(this.r1);
        int length = this.R.length;
        for (int i = 0; i < length; i++) {
            this.R[i] = this.r1;
        }
    }

    public void A(int i) {
        if (i > -1) {
            this.o1 = -1.0f;
            this.p1 = i;
            this.q1 = -1;
        }
    }

    public void B(int i) {
        if (i > -1) {
            this.o1 = -1.0f;
            this.p1 = -1;
            this.q1 = i;
        }
    }

    public void C(int i) {
        e(i / 100.0f);
    }

    public void D(int i) {
        this.t1 = i;
    }

    public void E(int i) {
        if (this.s1 != i) {
            this.s1 = i;
            this.S.clear();
            if (this.s1 == 1) {
                this.r1 = this.J;
            } else {
                this.r1 = this.K;
            }
            this.S.add(this.r1);
            int length = this.R.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.R[i2] = this.r1;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public String I() {
        return "Guideline";
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.a(constraintWidget, hashMap);
        f fVar = (f) constraintWidget;
        this.o1 = fVar.o1;
        this.p1 = fVar.p1;
        this.q1 = fVar.q1;
        E(fVar.s1);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean a0() {
        return this.u1;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void b(e eVar, boolean z) {
        if (D() != null) {
            int b2 = eVar.b(this.r1);
            if (this.s1 == 1) {
                x(b2);
                y(0);
                o(D().o());
                w(0);
                return;
            }
            x(0);
            y(b2);
            w(D().P());
            o(0);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean b0() {
        return this.u1;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean c() {
        return true;
    }

    public void e(float f) {
        if (f > -1.0f) {
            this.o1 = f;
            this.p1 = -1;
            this.q1 = -1;
        }
    }

    public void l0() {
        if (this.p1 != -1) {
            u0();
        } else if (this.o1 != -1.0f) {
            t0();
        } else if (this.q1 != -1) {
            s0();
        }
    }

    public ConstraintAnchor m0() {
        return this.r1;
    }

    public int n0() {
        return this.s1;
    }

    public int o0() {
        return this.p1;
    }

    public int p0() {
        if (this.o1 != -1.0f) {
            return 0;
        }
        if (this.p1 != -1) {
            return 1;
        }
        return this.q1 != -1 ? 2 : -1;
    }

    public int q0() {
        return this.q1;
    }

    public float r0() {
        return this.o1;
    }

    void s0() {
        int Q = Q();
        if (this.s1 == 0) {
            Q = R();
        }
        A(Q);
    }

    void t0() {
        int P = D().P() - Q();
        if (this.s1 == 0) {
            P = D().o() - R();
        }
        B(P);
    }

    void u0() {
        float Q = Q() / D().P();
        if (this.s1 == 0) {
            Q = R() / D().o();
        }
        e(Q);
    }

    public boolean v0() {
        return this.o1 != -1.0f && this.p1 == -1 && this.q1 == -1;
    }

    public void z(int i) {
        this.r1.a(i);
        this.u1 = true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public ConstraintAnchor a(ConstraintAnchor.Type type) {
        switch (a.f502a[type.ordinal()]) {
            case 1:
            case 2:
                if (this.s1 == 1) {
                    return this.r1;
                }
                break;
            case 3:
            case 4:
                if (this.s1 == 0) {
                    return this.r1;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(type.name());
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void a(e eVar, boolean z) {
        d dVar = (d) D();
        if (dVar != null) {
            ConstraintAnchor a2 = dVar.a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a3 = dVar.a(ConstraintAnchor.Type.RIGHT);
            ConstraintWidget constraintWidget = this.V;
            boolean z2 = constraintWidget != null && constraintWidget.U[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (this.s1 == 0) {
                a2 = dVar.a(ConstraintAnchor.Type.TOP);
                a3 = dVar.a(ConstraintAnchor.Type.BOTTOM);
                ConstraintWidget constraintWidget2 = this.V;
                z2 = constraintWidget2 != null && constraintWidget2.U[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            }
            if (this.u1 && this.r1.k()) {
                SolverVariable a4 = eVar.a(this.r1);
                eVar.a(a4, this.r1.b());
                if (this.p1 != -1) {
                    if (z2) {
                        eVar.b(eVar.a(a3), a4, 0, 5);
                    }
                } else if (this.q1 != -1 && z2) {
                    SolverVariable a5 = eVar.a(a3);
                    eVar.b(a4, eVar.a(a2), 0, 5);
                    eVar.b(a5, a4, 0, 5);
                }
                this.u1 = false;
            } else if (this.p1 != -1) {
                SolverVariable a6 = eVar.a(this.r1);
                eVar.a(a6, eVar.a(a2), this.p1, 8);
                if (z2) {
                    eVar.b(eVar.a(a3), a6, 0, 5);
                }
            } else if (this.q1 != -1) {
                SolverVariable a7 = eVar.a(this.r1);
                SolverVariable a8 = eVar.a(a3);
                eVar.a(a7, a8, -this.q1, 8);
                if (z2) {
                    eVar.b(a7, eVar.a(a2), 0, 5);
                    eVar.b(a8, a7, 0, 5);
                }
            } else if (this.o1 != -1.0f) {
                eVar.a(e.a(eVar, eVar.a(this.r1), eVar.a(a3), this.o1));
            }
        }
    }
}
