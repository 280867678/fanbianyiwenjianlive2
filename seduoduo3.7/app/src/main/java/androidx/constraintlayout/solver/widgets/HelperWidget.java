package androidx.constraintlayout.solver.widgets;

import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class HelperWidget extends ConstraintWidget implements Helper {

    /* renamed from: Ga */
    public ConstraintWidget[] f2492Ga = new ConstraintWidget[4];

    /* renamed from: Ha */
    public int f2493Ha = 0;

    @Override // androidx.constraintlayout.solver.widgets.Helper
    /* renamed from: a */
    public void mo40651a(ConstraintWidget constraintWidget) {
        if (constraintWidget != this && constraintWidget != null) {
            int i = this.f2493Ha + 1;
            ConstraintWidget[] constraintWidgetArr = this.f2492Ga;
            if (i > constraintWidgetArr.length) {
                this.f2492Ga = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
            }
            ConstraintWidget[] constraintWidgetArr2 = this.f2492Ga;
            int i2 = this.f2493Ha;
            constraintWidgetArr2[i2] = constraintWidget;
            this.f2493Ha = i2 + 1;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.Helper
    /* renamed from: a */
    public void mo40637a(ConstraintWidgetContainer constraintWidgetContainer) {
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40650a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo40650a(constraintWidget, hashMap);
        HelperWidget helperWidget = (HelperWidget) constraintWidget;
        this.f2493Ha = 0;
        int i = helperWidget.f2493Ha;
        for (int i2 = 0; i2 < i; i2++) {
            mo40651a(hashMap.get(helperWidget.f2492Ga[i2]));
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.Helper
    /* renamed from: a */
    public void mo40652a() {
        this.f2493Ha = 0;
        Arrays.fill(this.f2492Ga, (Object) null);
    }
}
