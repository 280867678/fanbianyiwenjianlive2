package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.e;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import com.alipay.sdk.util.g;
import java.util.HashMap;

/* compiled from: Barrier.java */
/* loaded from: classes.dex */
public class a extends h {
    public static final int u1 = 0;
    public static final int v1 = 1;
    public static final int w1 = 2;
    public static final int x1 = 3;
    private static final boolean y1 = true;
    private static final boolean z1 = false;
    private int q1 = 0;
    private boolean r1 = true;
    private int s1 = 0;
    boolean t1 = false;

    public a() {
    }

    public void A(int i) {
        this.q1 = i;
    }

    public void B(int i) {
        this.s1 = i;
    }

    @Override // androidx.constraintlayout.solver.widgets.h, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.a(constraintWidget, hashMap);
        a aVar = (a) constraintWidget;
        this.q1 = aVar.q1;
        this.r1 = aVar.r1;
        this.s1 = aVar.s1;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean a0() {
        return this.t1;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean b0() {
        return this.t1;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean c() {
        return true;
    }

    public void g(boolean z) {
        this.r1 = z;
    }

    public boolean l0() {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        boolean z = true;
        while (true) {
            i = this.p1;
            if (i4 >= i) {
                break;
            }
            ConstraintWidget constraintWidget = this.o1[i4];
            if ((this.r1 || constraintWidget.c()) && ((((i2 = this.q1) == 0 || i2 == 1) && !constraintWidget.a0()) || (((i3 = this.q1) == 2 || i3 == 3) && !constraintWidget.b0()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int i5 = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < this.p1; i6++) {
            ConstraintWidget constraintWidget2 = this.o1[i6];
            if (this.r1 || constraintWidget2.c()) {
                if (!z2) {
                    int i7 = this.q1;
                    if (i7 == 0) {
                        i5 = constraintWidget2.a(ConstraintAnchor.Type.LEFT).b();
                    } else if (i7 == 1) {
                        i5 = constraintWidget2.a(ConstraintAnchor.Type.RIGHT).b();
                    } else if (i7 == 2) {
                        i5 = constraintWidget2.a(ConstraintAnchor.Type.TOP).b();
                    } else if (i7 == 3) {
                        i5 = constraintWidget2.a(ConstraintAnchor.Type.BOTTOM).b();
                    }
                    z2 = true;
                }
                int i8 = this.q1;
                if (i8 == 0) {
                    i5 = Math.min(i5, constraintWidget2.a(ConstraintAnchor.Type.LEFT).b());
                } else if (i8 == 1) {
                    i5 = Math.max(i5, constraintWidget2.a(ConstraintAnchor.Type.RIGHT).b());
                } else if (i8 == 2) {
                    i5 = Math.min(i5, constraintWidget2.a(ConstraintAnchor.Type.TOP).b());
                } else if (i8 == 3) {
                    i5 = Math.max(i5, constraintWidget2.a(ConstraintAnchor.Type.BOTTOM).b());
                }
            }
        }
        int i9 = i5 + this.s1;
        int i10 = this.q1;
        if (i10 == 0 || i10 == 1) {
            b(i9, i9);
        } else {
            c(i9, i9);
        }
        this.t1 = true;
        return true;
    }

    public boolean m0() {
        return this.r1;
    }

    public int n0() {
        return this.q1;
    }

    public int o0() {
        return this.s1;
    }

    public int p0() {
        int i = this.q1;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void q0() {
        for (int i = 0; i < this.p1; i++) {
            ConstraintWidget constraintWidget = this.o1[i];
            int i2 = this.q1;
            if (i2 == 0 || i2 == 1) {
                constraintWidget.a(0, true);
            } else if (i2 == 2 || i2 == 3) {
                constraintWidget.a(1, true);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public String toString() {
        String str = "[Barrier] " + k() + " {";
        for (int i = 0; i < this.p1; i++) {
            ConstraintWidget constraintWidget = this.o1[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + constraintWidget.k();
        }
        return str + g.f3195d;
    }

    public a(String str) {
        a(str);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void a(e eVar, boolean z) {
        Object[] objArr;
        boolean z2;
        int i;
        int i2;
        ConstraintAnchor[] constraintAnchorArr = this.R;
        constraintAnchorArr[0] = this.J;
        constraintAnchorArr[2] = this.K;
        constraintAnchorArr[1] = this.L;
        constraintAnchorArr[3] = this.M;
        int i3 = 0;
        while (true) {
            objArr = this.R;
            if (i3 >= objArr.length) {
                break;
            }
            objArr[i3].i = eVar.a(objArr[i3]);
            i3++;
        }
        int i4 = this.q1;
        if (i4 >= 0 && i4 < 4) {
            ConstraintAnchor constraintAnchor = objArr[i4];
            if (!this.t1) {
                l0();
            }
            if (this.t1) {
                this.t1 = false;
                int i5 = this.q1;
                if (i5 == 0 || i5 == 1) {
                    eVar.a(this.J.i, this.a0);
                    eVar.a(this.L.i, this.a0);
                } else if (i5 == 2 || i5 == 3) {
                    eVar.a(this.K.i, this.b0);
                    eVar.a(this.M.i, this.b0);
                }
            } else {
                for (int i6 = 0; i6 < this.p1; i6++) {
                    ConstraintWidget constraintWidget = this.o1[i6];
                    if ((this.r1 || constraintWidget.c()) && ((((i = this.q1) == 0 || i == 1) && constraintWidget.s() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.J.f != null && constraintWidget.L.f != null) || (((i2 = this.q1) == 2 || i2 == 3) && constraintWidget.M() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.K.f != null && constraintWidget.M.f != null))) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
                boolean z3 = this.J.i() || this.L.i();
                boolean z4 = this.K.i() || this.M.i();
                boolean z5 = !z2 && ((this.q1 == 0 && z3) || ((this.q1 == 2 && z4) || ((this.q1 == 1 && z3) || (this.q1 == 3 && z4))));
                int i7 = 5;
                if (!z5) {
                    i7 = 4;
                }
                for (int i8 = 0; i8 < this.p1; i8++) {
                    ConstraintWidget constraintWidget2 = this.o1[i8];
                    if (this.r1 || constraintWidget2.c()) {
                        SolverVariable a2 = eVar.a(constraintWidget2.R[this.q1]);
                        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget2.R;
                        int i9 = this.q1;
                        constraintAnchorArr2[i9].i = a2;
                        int i10 = (constraintAnchorArr2[i9].f == null || constraintAnchorArr2[i9].f.f484d != this) ? 0 : constraintAnchorArr2[i9].g + 0;
                        int i11 = this.q1;
                        if (i11 == 0 || i11 == 2) {
                            eVar.b(constraintAnchor.i, a2, this.s1 - i10, z2);
                        } else {
                            eVar.a(constraintAnchor.i, a2, this.s1 + i10, z2);
                        }
                        eVar.a(constraintAnchor.i, a2, this.s1 + i10, i7);
                    }
                }
                int i12 = this.q1;
                if (i12 == 0) {
                    eVar.a(this.L.i, this.J.i, 0, 8);
                    eVar.a(this.J.i, this.V.L.i, 0, 4);
                    eVar.a(this.J.i, this.V.J.i, 0, 0);
                } else if (i12 == 1) {
                    eVar.a(this.J.i, this.L.i, 0, 8);
                    eVar.a(this.J.i, this.V.J.i, 0, 4);
                    eVar.a(this.J.i, this.V.L.i, 0, 0);
                } else if (i12 == 2) {
                    eVar.a(this.M.i, this.K.i, 0, 8);
                    eVar.a(this.K.i, this.V.M.i, 0, 4);
                    eVar.a(this.K.i, this.V.K.i, 0, 0);
                } else if (i12 == 3) {
                    eVar.a(this.K.i, this.M.i, 0, 8);
                    eVar.a(this.K.i, this.V.K.i, 0, 4);
                    eVar.a(this.K.i, this.V.M.i, 0, 0);
                }
            }
        }
    }
}
