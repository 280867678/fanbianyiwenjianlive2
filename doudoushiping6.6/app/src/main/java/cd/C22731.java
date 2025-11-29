package cd;

import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: cd.̗̖̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22731 {

    /* renamed from: ̖̖̖̖̙̗  reason: not valid java name and contains not printable characters */
    private ArrayList<C22753> f68822 = new ArrayList<>();

    /* renamed from: ̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    private int f68823;

    /* renamed from: ̗̖̗̙̖̖  reason: not valid java name and contains not printable characters */
    private int f68824;

    /* renamed from: ̗̖̗̙̗̖  reason: not valid java name and contains not printable characters */
    private int f68825;

    /* renamed from: ̙̗̖̗̖  reason: not valid java name and contains not printable characters */
    private int f68826;

    public C22731(ConstraintWidget constraintWidget) {
        this.f68825 = constraintWidget.getX();
        this.f68824 = constraintWidget.getY();
        this.f68823 = constraintWidget.getWidth();
        this.f68826 = constraintWidget.getHeight();
        ArrayList arrayList = constraintWidget.̗̙̗̖̙();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            this.f68822.add(new C22753((ConstraintAnchor) arrayList.get(i)));
        }
    }

    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    public void m73134(ConstraintWidget constraintWidget) {
        this.f68825 = constraintWidget.getX();
        this.f68824 = constraintWidget.getY();
        this.f68823 = constraintWidget.getWidth();
        this.f68826 = constraintWidget.getHeight();
        int size = this.f68822.size();
        for (int i = 0; i < size; i++) {
            this.f68822.get(i).m73164(constraintWidget);
        }
    }

    /* renamed from: ̙̖ */
    public void m69139(ConstraintWidget constraintWidget) {
        constraintWidget.setX(this.f68825);
        constraintWidget.setY(this.f68824);
        constraintWidget.setWidth(this.f68823);
        constraintWidget.setHeight(this.f68826);
        int size = this.f68822.size();
        for (int i = 0; i < size; i++) {
            this.f68822.get(i).m69113(constraintWidget);
        }
    }
}
