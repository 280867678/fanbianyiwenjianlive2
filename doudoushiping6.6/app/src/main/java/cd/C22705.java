package cd;

import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.Arrays;

/* renamed from: cd.̗̖̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22705 extends ConstraintWidget {

    /* renamed from: ̙̙̙̙̖̙  reason: not valid java name and contains not printable characters */
    protected ConstraintWidget[] f68738 = new ConstraintWidget[4];

    /* renamed from: ̗̙̙̖̗̗  reason: not valid java name and contains not printable characters */
    protected int f68737 = 0;

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    public void m73091(ConstraintWidget constraintWidget) {
        int i = this.f68737 + 1;
        ConstraintWidget[] constraintWidgetArr = this.f68738;
        if (i > constraintWidgetArr.length) {
            this.f68738 = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
        }
        ConstraintWidget[] constraintWidgetArr2 = this.f68738;
        int i2 = this.f68737;
        constraintWidgetArr2[i2] = constraintWidget;
        this.f68737 = i2 + 1;
    }

    /* renamed from: ̗̗̗̙̖  reason: not valid java name and contains not printable characters */
    public void m73090() {
        this.f68737 = 0;
    }
}
