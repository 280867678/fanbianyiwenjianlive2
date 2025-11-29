package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;

/* loaded from: classes.dex */
public class VirtualLayout extends HelperWidget {

    /* renamed from: Ia */
    public int f2495Ia = 0;

    /* renamed from: Ja */
    public int f2496Ja = 0;

    /* renamed from: Ka */
    public int f2497Ka = 0;

    /* renamed from: La */
    public int f2498La = 0;

    /* renamed from: Ma */
    public int f2499Ma = 0;

    /* renamed from: Na */
    public int f2500Na = 0;

    /* renamed from: Oa */
    public int f2501Oa = 0;

    /* renamed from: Pa */
    public int f2502Pa = 0;

    /* renamed from: Qa */
    public boolean f2503Qa = false;

    /* renamed from: Ra */
    public int f2504Ra = 0;

    /* renamed from: Sa */
    public int f2505Sa = 0;

    /* renamed from: Ta */
    public BasicMeasure.Measure f2506Ta = new BasicMeasure.Measure();

    /* renamed from: Ua */
    public BasicMeasure.Measurer f2507Ua = null;

    /* renamed from: J */
    public void m40647J() {
        for (int i = 0; i < this.f2493Ha; i++) {
            ConstraintWidget constraintWidget = this.f2492Ga[i];
            if (constraintWidget != null) {
                constraintWidget.m40783c(true);
            }
        }
    }

    /* renamed from: K */
    public int m40646K() {
        return this.f2505Sa;
    }

    /* renamed from: L */
    public int m40645L() {
        return this.f2504Ra;
    }

    /* renamed from: M */
    public int m40644M() {
        return this.f2496Ja;
    }

    /* renamed from: N */
    public int m40643N() {
        return this.f2501Oa;
    }

    /* renamed from: O */
    public int m40642O() {
        return this.f2502Pa;
    }

    /* renamed from: P */
    public int m40641P() {
        return this.f2495Ia;
    }

    /* renamed from: Q */
    public boolean m40640Q() {
        ConstraintWidget constraintWidget = this.f2351Q;
        BasicMeasure.Measurer M = constraintWidget != null ? ((ConstraintWidgetContainer) constraintWidget).m40743M() : null;
        if (M == null) {
            return false;
        }
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= this.f2493Ha) {
                return true;
            }
            ConstraintWidget constraintWidget2 = this.f2492Ga[i];
            if (constraintWidget2 != null && !(constraintWidget2 instanceof Guideline)) {
                ConstraintWidget.DimensionBehaviour b = constraintWidget2.m40795b(0);
                ConstraintWidget.DimensionBehaviour b2 = constraintWidget2.m40795b(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (b != dimensionBehaviour || constraintWidget2.f2384m == 1 || b2 != dimensionBehaviour || constraintWidget2.f2386n == 1) {
                    z = false;
                }
                if (!z) {
                    if (b == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    if (b2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        b2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    BasicMeasure.Measure measure = this.f2506Ta;
                    measure.f2512a = b;
                    measure.f2513b = b2;
                    measure.f2514c = constraintWidget2.m40821A();
                    this.f2506Ta.f2515d = constraintWidget2.m40768k();
                    M.mo40508a(constraintWidget2, this.f2506Ta);
                    constraintWidget2.m40755q(this.f2506Ta.f2516e);
                    constraintWidget2.m40771i(this.f2506Ta.f2517f);
                    constraintWidget2.m40773h(this.f2506Ta.f2518g);
                }
            }
            i++;
        }
    }

    /* renamed from: R */
    public boolean m40639R() {
        return this.f2503Qa;
    }

    @Override // androidx.constraintlayout.solver.widgets.HelperWidget, androidx.constraintlayout.solver.widgets.Helper
    /* renamed from: a */
    public void mo40637a(ConstraintWidgetContainer constraintWidgetContainer) {
        m40647J();
    }

    /* renamed from: b */
    public void mo40636b(int i, int i2, int i3, int i4) {
    }

    /* renamed from: d */
    public void m40634d(boolean z) {
        if (this.f2499Ma <= 0 && this.f2500Na <= 0) {
            return;
        }
        if (z) {
            this.f2501Oa = this.f2500Na;
            this.f2502Pa = this.f2499Ma;
            return;
        }
        this.f2501Oa = this.f2499Ma;
        this.f2502Pa = this.f2500Na;
    }

    /* renamed from: e */
    public void m40633e(boolean z) {
        this.f2503Qa = z;
    }

    /* renamed from: t */
    public void m40632t(int i) {
        this.f2497Ka = i;
        this.f2495Ia = i;
        this.f2498La = i;
        this.f2496Ja = i;
        this.f2499Ma = i;
        this.f2500Na = i;
    }

    /* renamed from: u */
    public void m40631u(int i) {
        this.f2496Ja = i;
    }

    /* renamed from: v */
    public void m40630v(int i) {
        this.f2500Na = i;
    }

    /* renamed from: w */
    public void m40629w(int i) {
        this.f2497Ka = i;
        this.f2501Oa = i;
    }

    /* renamed from: x */
    public void m40628x(int i) {
        this.f2498La = i;
        this.f2502Pa = i;
    }

    /* renamed from: y */
    public void m40627y(int i) {
        this.f2499Ma = i;
        this.f2501Oa = i;
        this.f2502Pa = i;
    }

    /* renamed from: z */
    public void m40626z(int i) {
        this.f2495Ia = i;
    }

    /* renamed from: a */
    public void m40638a(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i2) {
        while (this.f2507Ua == null && m40750t() != null) {
            this.f2507Ua = ((ConstraintWidgetContainer) m40750t()).m40743M();
        }
        BasicMeasure.Measure measure = this.f2506Ta;
        measure.f2512a = dimensionBehaviour;
        measure.f2513b = dimensionBehaviour2;
        measure.f2514c = i;
        measure.f2515d = i2;
        this.f2507Ua.mo40508a(constraintWidget, measure);
        constraintWidget.m40755q(this.f2506Ta.f2516e);
        constraintWidget.m40771i(this.f2506Ta.f2517f);
        constraintWidget.m40799a(this.f2506Ta.f2519h);
        constraintWidget.m40773h(this.f2506Ta.f2518g);
    }

    /* renamed from: d */
    public void m40635d(int i, int i2) {
        this.f2504Ra = i;
        this.f2505Sa = i2;
    }
}
