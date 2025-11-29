package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.HashMap;

/* loaded from: classes.dex */
public class Barrier extends HelperWidget {

    /* renamed from: Ia */
    public int f2285Ia = 0;

    /* renamed from: Ja */
    public boolean f2286Ja = true;

    /* renamed from: Ka */
    public int f2287Ka = 0;

    /* renamed from: J */
    public boolean m40847J() {
        return this.f2286Ja;
    }

    /* renamed from: K */
    public int m40846K() {
        return this.f2285Ia;
    }

    /* renamed from: L */
    public int m40845L() {
        return this.f2287Ka;
    }

    /* renamed from: M */
    public void m40844M() {
        for (int i = 0; i < this.f2493Ha; i++) {
            ConstraintWidget constraintWidget = this.f2492Ga[i];
            int i2 = this.f2285Ia;
            if (i2 == 0 || i2 == 1) {
                constraintWidget.m40808a(0, true);
            } else if (i2 == 2 || i2 == 3) {
                constraintWidget.m40808a(1, true);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.HelperWidget, androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40650a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo40650a(constraintWidget, hashMap);
        Barrier barrier = (Barrier) constraintWidget;
        this.f2285Ia = barrier.f2285Ia;
        this.f2286Ja = barrier.f2286Ja;
        this.f2287Ka = barrier.f2287Ka;
    }

    /* renamed from: d */
    public void m40843d(boolean z) {
        this.f2286Ja = z;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: d */
    public boolean mo40657d() {
        return true;
    }

    /* renamed from: t */
    public void m40842t(int i) {
        this.f2285Ia = i;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public String toString() {
        String str = "[Barrier] " + m40774h() + " {";
        for (int i = 0; i < this.f2493Ha; i++) {
            ConstraintWidget constraintWidget = this.f2492Ga[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + constraintWidget.m40774h();
        }
        return str + "}";
    }

    /* renamed from: u */
    public void m40841u(int i) {
        this.f2287Ka = i;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40660a(LinearSystem linearSystem) {
        Object[] objArr;
        boolean z;
        int i;
        int i2;
        ConstraintAnchor[] constraintAnchorArr = this.f2347M;
        constraintAnchorArr[0] = this.f2337E;
        constraintAnchorArr[2] = this.f2339F;
        constraintAnchorArr[1] = this.f2341G;
        constraintAnchorArr[3] = this.f2342H;
        int i3 = 0;
        while (true) {
            objArr = this.f2347M;
            if (i3 >= objArr.length) {
                break;
            }
            objArr[i3].f2316g = linearSystem.m40906a(objArr[i3]);
            i3++;
        }
        int i4 = this.f2285Ia;
        if (i4 >= 0 && i4 < 4) {
            ConstraintAnchor constraintAnchor = objArr[i4];
            for (int i5 = 0; i5 < this.f2493Ha; i5++) {
                ConstraintWidget constraintWidget = this.f2492Ga[i5];
                if ((this.f2286Ja || constraintWidget.mo40657d()) && ((((i = this.f2285Ia) == 0 || i == 1) && constraintWidget.m40762n() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f2337E.f2313d != null && constraintWidget.f2341G.f2313d != null) || (((i2 = this.f2285Ia) == 2 || i2 == 3) && constraintWidget.m40746x() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f2339F.f2313d != null && constraintWidget.f2342H.f2313d != null))) {
                    z = true;
                    break;
                }
            }
            z = false;
            boolean z2 = this.f2337E.m40824g() || this.f2341G.m40824g();
            boolean z3 = this.f2339F.m40824g() || this.f2342H.m40824g();
            boolean z4 = !z && ((this.f2285Ia == 0 && z2) || ((this.f2285Ia == 2 && z3) || ((this.f2285Ia == 1 && z2) || (this.f2285Ia == 3 && z3))));
            int i6 = 5;
            if (!z4) {
                i6 = 4;
            }
            for (int i7 = 0; i7 < this.f2493Ha; i7++) {
                ConstraintWidget constraintWidget2 = this.f2492Ga[i7];
                if (this.f2286Ja || constraintWidget2.mo40657d()) {
                    SolverVariable a = linearSystem.m40906a(constraintWidget2.f2347M[this.f2285Ia]);
                    ConstraintAnchor[] constraintAnchorArr2 = constraintWidget2.f2347M;
                    int i8 = this.f2285Ia;
                    constraintAnchorArr2[i8].f2316g = a;
                    int i9 = (constraintAnchorArr2[i8].f2313d == null || constraintAnchorArr2[i8].f2313d.f2311b != this) ? 0 : constraintAnchorArr2[i8].f2314e + 0;
                    int i10 = this.f2285Ia;
                    if (i10 == 0 || i10 == 2) {
                        linearSystem.m40901b(constraintAnchor.f2316g, a, this.f2287Ka - i9, z);
                    } else {
                        linearSystem.m40909a(constraintAnchor.f2316g, a, this.f2287Ka + i9, z);
                    }
                    linearSystem.m40910a(constraintAnchor.f2316g, a, this.f2287Ka + i9, i6);
                }
            }
            int i11 = this.f2285Ia;
            if (i11 == 0) {
                linearSystem.m40910a(this.f2341G.f2316g, this.f2337E.f2316g, 0, 8);
                linearSystem.m40910a(this.f2337E.f2316g, this.f2351Q.f2341G.f2316g, 0, 4);
                linearSystem.m40910a(this.f2337E.f2316g, this.f2351Q.f2337E.f2316g, 0, 0);
            } else if (i11 == 1) {
                linearSystem.m40910a(this.f2337E.f2316g, this.f2341G.f2316g, 0, 8);
                linearSystem.m40910a(this.f2337E.f2316g, this.f2351Q.f2337E.f2316g, 0, 4);
                linearSystem.m40910a(this.f2337E.f2316g, this.f2351Q.f2341G.f2316g, 0, 0);
            } else if (i11 == 2) {
                linearSystem.m40910a(this.f2342H.f2316g, this.f2339F.f2316g, 0, 8);
                linearSystem.m40910a(this.f2339F.f2316g, this.f2351Q.f2342H.f2316g, 0, 4);
                linearSystem.m40910a(this.f2339F.f2316g, this.f2351Q.f2339F.f2316g, 0, 0);
            } else if (i11 == 3) {
                linearSystem.m40910a(this.f2339F.f2316g, this.f2342H.f2316g, 0, 8);
                linearSystem.m40910a(this.f2339F.f2316g, this.f2351Q.f2339F.f2316g, 0, 4);
                linearSystem.m40910a(this.f2339F.f2316g, this.f2351Q.f2342H.f2316g, 0, 0);
            }
        }
    }
}
