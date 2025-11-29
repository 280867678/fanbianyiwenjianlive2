package android.support.constraint.solver.widgets;

import java.util.Arrays;

/* renamed from: android.support.constraint.solver.widgets.g */
/* loaded from: classes3.dex */
public class C0292g extends ConstraintWidget {

    /* renamed from: aL */
    protected ConstraintWidget[] f909aL = new ConstraintWidget[4];

    /* renamed from: aM */
    protected int f910aM = 0;

    /* renamed from: f */
    public void m71728f(ConstraintWidget constraintWidget) {
        int i = this.f910aM + 1;
        ConstraintWidget[] constraintWidgetArr = this.f909aL;
        if (i > constraintWidgetArr.length) {
            this.f909aL = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
        }
        ConstraintWidget[] constraintWidgetArr2 = this.f909aL;
        int i2 = this.f910aM;
        constraintWidgetArr2[i2] = constraintWidget;
        this.f910aM = i2 + 1;
    }

    /* renamed from: e */
    public void m71729e() {
        this.f910aM = 0;
    }
}
