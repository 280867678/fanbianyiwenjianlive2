package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.HashMap;

/* loaded from: classes.dex */
public class Guideline extends ConstraintWidget {

    /* renamed from: Ga */
    public float f2485Ga = -1.0f;

    /* renamed from: Ha */
    public int f2486Ha = -1;

    /* renamed from: Ia */
    public int f2487Ia = -1;

    /* renamed from: Ja */
    public ConstraintAnchor f2488Ja = this.f2339F;

    /* renamed from: Ka */
    public int f2489Ka = 0;

    /* renamed from: La */
    public int f2490La = 0;

    /* renamed from: androidx.constraintlayout.solver.widgets.Guideline$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C02101 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2491a = new int[ConstraintAnchor.Type.values().length];

        static {
            try {
                f2491a[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2491a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2491a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2491a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2491a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2491a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2491a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2491a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2491a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public Guideline() {
        this.f2348N.clear();
        this.f2348N.add(this.f2488Ja);
        int length = this.f2347M.length;
        for (int i = 0; i < length; i++) {
            this.f2347M[i] = this.f2488Ja;
        }
    }

    /* renamed from: J */
    public int m40664J() {
        return this.f2489Ka;
    }

    /* renamed from: K */
    public int m40663K() {
        return this.f2486Ha;
    }

    /* renamed from: L */
    public int m40662L() {
        return this.f2487Ia;
    }

    /* renamed from: M */
    public float m40661M() {
        return this.f2485Ga;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40650a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo40650a(constraintWidget, hashMap);
        Guideline guideline = (Guideline) constraintWidget;
        this.f2485Ga = guideline.f2485Ga;
        this.f2486Ha = guideline.f2486Ha;
        this.f2487Ia = guideline.f2487Ia;
        m40653v(guideline.f2489Ka);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: c */
    public void mo40658c(LinearSystem linearSystem) {
        if (m40750t() != null) {
            int b = linearSystem.m40900b(this.f2488Ja);
            if (this.f2489Ka == 1) {
                m40753r(b);
                m40751s(0);
                m40771i(m40750t().m40768k());
                m40755q(0);
                return;
            }
            m40753r(0);
            m40751s(b);
            m40755q(m40750t().m40821A());
            m40771i(0);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: d */
    public boolean mo40657d() {
        return true;
    }

    /* renamed from: e */
    public void m40656e(float f) {
        if (f > -1.0f) {
            this.f2485Ga = f;
            this.f2486Ha = -1;
            this.f2487Ia = -1;
        }
    }

    /* renamed from: t */
    public void m40655t(int i) {
        if (i > -1) {
            this.f2485Ga = -1.0f;
            this.f2486Ha = i;
            this.f2487Ia = -1;
        }
    }

    /* renamed from: u */
    public void m40654u(int i) {
        if (i > -1) {
            this.f2485Ga = -1.0f;
            this.f2486Ha = -1;
            this.f2487Ia = i;
        }
    }

    /* renamed from: v */
    public void m40653v(int i) {
        if (this.f2489Ka != i) {
            this.f2489Ka = i;
            this.f2348N.clear();
            if (this.f2489Ka == 1) {
                this.f2488Ja = this.f2337E;
            } else {
                this.f2488Ja = this.f2339F;
            }
            this.f2348N.add(this.f2488Ja);
            int length = this.f2347M.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f2347M[i2] = this.f2488Ja;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public ConstraintAnchor mo40659a(ConstraintAnchor.Type type) {
        switch (C02101.f2491a[type.ordinal()]) {
            case 1:
            case 2:
                if (this.f2489Ka == 1) {
                    return this.f2488Ja;
                }
                break;
            case 3:
            case 4:
                if (this.f2489Ka == 0) {
                    return this.f2488Ja;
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
    /* renamed from: a */
    public void mo40660a(LinearSystem linearSystem) {
        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) m40750t();
        if (constraintWidgetContainer != null) {
            ConstraintAnchor a = constraintWidgetContainer.mo40659a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a2 = constraintWidgetContainer.mo40659a(ConstraintAnchor.Type.RIGHT);
            ConstraintWidget constraintWidget = this.f2351Q;
            boolean z = constraintWidget != null && constraintWidget.f2350P[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (this.f2489Ka == 0) {
                a = constraintWidgetContainer.mo40659a(ConstraintAnchor.Type.TOP);
                a2 = constraintWidgetContainer.mo40659a(ConstraintAnchor.Type.BOTTOM);
                ConstraintWidget constraintWidget2 = this.f2351Q;
                z = constraintWidget2 != null && constraintWidget2.f2350P[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            }
            if (this.f2486Ha != -1) {
                SolverVariable a3 = linearSystem.m40906a(this.f2488Ja);
                linearSystem.m40910a(a3, linearSystem.m40906a(a), this.f2486Ha, 8);
                if (z) {
                    linearSystem.m40902b(linearSystem.m40906a(a2), a3, 0, 5);
                }
            } else if (this.f2487Ia != -1) {
                SolverVariable a4 = linearSystem.m40906a(this.f2488Ja);
                SolverVariable a5 = linearSystem.m40906a(a2);
                linearSystem.m40910a(a4, a5, -this.f2487Ia, 8);
                if (z) {
                    linearSystem.m40902b(a4, linearSystem.m40906a(a), 0, 5);
                    linearSystem.m40902b(a5, a4, 0, 5);
                }
            } else if (this.f2485Ga != -1.0f) {
                linearSystem.m40918a(LinearSystem.m40914a(linearSystem, linearSystem.m40906a(this.f2488Ja), linearSystem.m40906a(a2), this.f2485Ga));
            }
        }
    }
}
