package cd;

import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: cd.̗̖̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22749 extends ConstraintWidget {

    /* renamed from: ̙̙̖̙̖̖  reason: not valid java name and contains not printable characters */
    protected ArrayList<ConstraintWidget> f68860 = new ArrayList<>();

    public C22749() {
    }

    public C22749(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
    }

    public C22749(int i, int i2) {
        super(i, i2);
    }

    public void reset() {
        this.f68860.clear();
        super.reset();
    }

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    public void m73156(ConstraintWidget constraintWidget) {
        this.f68860.add(constraintWidget);
        if (constraintWidget.̗̙̙̙̖() != null) {
            ((C22749) constraintWidget.̗̙̙̙̖()).m73154(constraintWidget);
        }
        constraintWidget.̗̗(this);
    }

    /* renamed from: ̗ */
    public void m69116(ConstraintWidget... constraintWidgetArr) {
        for (ConstraintWidget constraintWidget : constraintWidgetArr) {
            m73156(constraintWidget);
        }
    }

    /* renamed from: ̗̙̖  reason: not valid java name and contains not printable characters */
    public void m73154(ConstraintWidget constraintWidget) {
        this.f68860.remove(constraintWidget);
        constraintWidget.̗̗(null);
    }

    /* renamed from: ̖̙̖̖̙  reason: not valid java name and contains not printable characters */
    public ArrayList<ConstraintWidget> m73152() {
        return this.f68860;
    }

    /* renamed from: ̖̙̖̙̙  reason: not valid java name and contains not printable characters */
    public C22695 m73153() {
        ConstraintWidget constraintWidget = ̗̙̙̙̖();
        C22695 r1 = this instanceof C22695 ? (C22695) this : null;
        while (constraintWidget != null) {
            ConstraintWidget constraintWidget2 = constraintWidget.̗̙̙̙̖();
            if (constraintWidget instanceof C22695) {
                r1 = (C22695) constraintWidget;
                constraintWidget = constraintWidget2;
            } else {
                constraintWidget = constraintWidget2;
            }
        }
        return r1;
    }

    /* renamed from: ̗ */
    public ConstraintWidget m69118(float f, float f2) {
        int i = ̗̙̖̗̙();
        int i2 = ̗̖̙̖̖();
        ConstraintWidget constraintWidget = (f < ((float) i) || f > ((float) (getWidth() + i)) || f2 < ((float) i2) || f2 > ((float) (getHeight() + i2))) ? null : this;
        int size = this.f68860.size();
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget2 = this.f68860.get(i3);
            if (constraintWidget2 instanceof C22749) {
                ConstraintWidget constraintWidget3 = ((C22749) constraintWidget2).m69118(f, f2);
                if (constraintWidget3 != null) {
                    constraintWidget = constraintWidget3;
                }
            } else {
                int i4 = constraintWidget2.̗̙̖̗̙();
                int i5 = constraintWidget2.̗̖̙̖̖();
                int width = constraintWidget2.getWidth() + i4;
                int height = constraintWidget2.getHeight() + i5;
                if (f >= i4 && f <= width && f2 >= i5 && f2 <= height) {
                    constraintWidget = constraintWidget2;
                }
            }
        }
        return constraintWidget;
    }

    /* renamed from: ̗̙ */
    public ArrayList<ConstraintWidget> m69115(int i, int i2, int i3, int i4) {
        ArrayList<ConstraintWidget> arrayList = new ArrayList<>();
        C22722 r1 = new C22722();
        r1.setBounds(i, i2, i3, i4);
        int size = this.f68860.size();
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget constraintWidget = this.f68860.get(i5);
            C22722 r10 = new C22722();
            r10.setBounds(constraintWidget.̗̙̖̗̙(), constraintWidget.̗̖̙̖̖(), constraintWidget.getWidth(), constraintWidget.getHeight());
            if (r1.m69155(r10)) {
                arrayList.add(constraintWidget);
            }
        }
        return arrayList;
    }

    /* renamed from: ̗ */
    public static C22722 m69117(ArrayList<ConstraintWidget> arrayList) {
        C22722 r0 = new C22722();
        if (arrayList.size() == 0) {
            return r0;
        }
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MAX_VALUE;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget constraintWidget = arrayList.get(i5);
            if (constraintWidget.getX() < i) {
                i = constraintWidget.getX();
            }
            if (constraintWidget.getY() < i2) {
                i2 = constraintWidget.getY();
            }
            if (constraintWidget.getRight() > i3) {
                i3 = constraintWidget.getRight();
            }
            if (constraintWidget.getBottom() > i4) {
                i4 = constraintWidget.getBottom();
            }
        }
        r0.setBounds(i, i2, i3 - i, i4 - i2);
        return r0;
    }

    /* renamed from: ̙̖̗  reason: not valid java name and contains not printable characters */
    public void m73157(int i, int i2) {
        super.̙̖̗(i, i2);
        int size = this.f68860.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f68860.get(i3).̙̖̗(̗̖̗̖̙(), ̗̙̙̗̗());
        }
    }

    /* renamed from: ̗̙̗̖̗  reason: not valid java name and contains not printable characters */
    public void m73155() {
        super.̗̙̗̖̗();
        ArrayList<ConstraintWidget> arrayList = this.f68860;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = this.f68860.get(i);
                constraintWidget.̙̖̗(̗̙̖̗̙(), ̗̖̙̖̖());
                if (!(constraintWidget instanceof C22695)) {
                    constraintWidget.̗̙̗̖̗();
                }
            }
        }
    }

    /* renamed from: ̗̖̗̖̖ */
    public void mo73063() {
        m73155();
        ArrayList<ConstraintWidget> arrayList = this.f68860;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = this.f68860.get(i);
                if (constraintWidget instanceof C22749) {
                    ((C22749) constraintWidget).mo73063();
                }
            }
        }
    }

    /* renamed from: ̖ */
    public void m69119(C22855 r4) {
        super.̖(r4);
        int size = this.f68860.size();
        for (int i = 0; i < size; i++) {
            this.f68860.get(i).̖(r4);
        }
    }

    /* renamed from: ̙̙̙̖̙  reason: not valid java name and contains not printable characters */
    public void m73158() {
        this.f68860.clear();
    }
}
