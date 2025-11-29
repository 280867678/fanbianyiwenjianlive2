package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.p018a.Grouping;
import androidx.constraintlayout.solver.widgets.p018a.WidgetGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: androidx.constraintlayout.solver.widgets.h */
/* loaded from: classes.dex */
public class HelperWidget extends ConstraintWidget implements Helper {

    /* renamed from: bd */
    public ConstraintWidget[] f3345bd = new ConstraintWidget[4];

    /* renamed from: be */
    public int f3346be = 0;

    @Override // androidx.constraintlayout.solver.widgets.Helper
    /* renamed from: a */
    public void mo40766a(ConstraintWidgetContainer dVar) {
    }

    @Override // androidx.constraintlayout.solver.widgets.Helper
    /* renamed from: a */
    public void mo40786a(ConstraintWidget constraintWidget) {
        if (constraintWidget != this && constraintWidget != null) {
            int i = this.f3346be + 1;
            ConstraintWidget[] constraintWidgetArr = this.f3345bd;
            if (i > constraintWidgetArr.length) {
                this.f3345bd = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
            }
            ConstraintWidget[] constraintWidgetArr2 = this.f3345bd;
            int i2 = this.f3346be;
            constraintWidgetArr2[i2] = constraintWidget;
            this.f3346be = i2 + 1;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40785a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo40785a(constraintWidget, hashMap);
        HelperWidget hVar = (HelperWidget) constraintWidget;
        this.f3346be = 0;
        int i = hVar.f3346be;
        for (int i2 = 0; i2 < i; i2++) {
            mo40786a(hashMap.get(hVar.f3345bd[i2]));
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.Helper
    /* renamed from: j */
    public void mo40783j() {
        this.f3346be = 0;
        Arrays.fill(this.f3345bd, (Object) null);
    }

    /* renamed from: a */
    public void m40784a(ArrayList<WidgetGroup> arrayList, int i, WidgetGroup oVar) {
        for (int i2 = 0; i2 < this.f3346be; i2++) {
            oVar.m40949a(this.f3345bd[i2]);
        }
        for (int i3 = 0; i3 < this.f3346be; i3++) {
            Grouping.m40967a(this.f3345bd[i3], i, arrayList, oVar);
        }
    }

    /* renamed from: M */
    public int m40787M(int i) {
        for (int i2 = 0; i2 < this.f3346be; i2++) {
            ConstraintWidget constraintWidget = this.f3345bd[i2];
            if (i == 0 && constraintWidget.f3050aW != -1) {
                return constraintWidget.f3050aW;
            }
            if (i == 1 && constraintWidget.f3051aX != -1) {
                return constraintWidget.f3051aX;
            }
        }
        return -1;
    }
}
