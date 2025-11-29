package cd;

import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;

/* renamed from: cd.̗̖̙̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22753 {

    /* renamed from: ̗̖̙̖̗̖  reason: not valid java name and contains not printable characters */
    private int f68874;

    /* renamed from: ̗̙̖̗̖̗  reason: not valid java name and contains not printable characters */
    private ConstraintAnchor f68875;

    /* renamed from: ̙̙̖̖̖̙  reason: not valid java name and contains not printable characters */
    private ConstraintAnchor f68876;

    /* renamed from: ̙̙̖̙̖̗  reason: not valid java name and contains not printable characters */
    private ConstraintAnchor.Strength f68877;

    /* renamed from: ̙̙̙̙̙̙  reason: not valid java name and contains not printable characters */
    private int f68878;

    public C22753(ConstraintAnchor constraintAnchor) {
        this.f68876 = constraintAnchor;
        this.f68875 = constraintAnchor.̙̙̖̖();
        this.f68874 = constraintAnchor.̙̖̗̖();
        this.f68877 = constraintAnchor.̙̗̖̙();
        this.f68878 = constraintAnchor.̙̗̙̙();
    }

    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    public void m73164(ConstraintWidget constraintWidget) {
        this.f68876 = constraintWidget.̗(this.f68876.̖̙̗̗());
        ConstraintAnchor constraintAnchor = this.f68876;
        if (constraintAnchor != null) {
            this.f68875 = constraintAnchor.̙̙̖̖();
            this.f68874 = this.f68876.̙̖̗̖();
            this.f68877 = this.f68876.̙̗̖̙();
            this.f68878 = this.f68876.̙̗̙̙();
            return;
        }
        this.f68875 = null;
        this.f68874 = 0;
        this.f68877 = ConstraintAnchor.Strength.STRONG;
        this.f68878 = 0;
    }

    /* renamed from: ̙̖ */
    public void m69113(ConstraintWidget constraintWidget) {
        constraintWidget.̗(this.f68876.̖̙̗̗()).̗(this.f68875, this.f68874, this.f68877, this.f68878);
    }
}
