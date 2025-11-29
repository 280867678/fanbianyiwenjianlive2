package androidx.constraintlayout.solver.widgets;

import java.util.Arrays;

/* renamed from: androidx.constraintlayout.solver.widgets.i */
/* loaded from: classes.dex */
public class Helper extends ConstraintWidget {

    /* renamed from: aR */
    protected ConstraintWidget[] f2247aR = new ConstraintWidget[4];

    /* renamed from: aS */
    protected int f2248aS = 0;

    /* renamed from: f */
    public void m36773f(ConstraintWidget constraintWidget) {
        int i = this.f2248aS + 1;
        ConstraintWidget[] constraintWidgetArr = this.f2247aR;
        if (i > constraintWidgetArr.length) {
            this.f2247aR = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
        }
        ConstraintWidget[] constraintWidgetArr2 = this.f2247aR;
        int i2 = this.f2248aS;
        constraintWidgetArr2[i2] = constraintWidget;
        this.f2248aS = i2 + 1;
    }

    /* renamed from: e */
    public void m36774e() {
        this.f2248aS = 0;
    }
}
