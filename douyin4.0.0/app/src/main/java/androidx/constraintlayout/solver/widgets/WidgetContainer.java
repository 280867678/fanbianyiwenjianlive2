package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.l */
/* loaded from: classes.dex */
public class WidgetContainer extends ConstraintWidget {

    /* renamed from: bq */
    public ArrayList<ConstraintWidget> f3381bq = new ArrayList<>();

    public WidgetContainer() {
    }

    public WidgetContainer(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
    }

    public WidgetContainer(int i, int i2) {
        super(i, i2);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: w */
    public void mo40743w() {
        this.f3381bq.clear();
        super.mo40743w();
    }

    /* renamed from: b */
    public void m40746b(ConstraintWidget constraintWidget) {
        this.f3381bq.add(constraintWidget);
        if (constraintWidget.m41150A() != null) {
            ((WidgetContainer) constraintWidget.m41150A()).m40745c(constraintWidget);
        }
        constraintWidget.m41100a_(this);
    }

    /* renamed from: a */
    public void m40751a(ConstraintWidget... constraintWidgetArr) {
        for (ConstraintWidget constraintWidget : constraintWidgetArr) {
            m40746b(constraintWidget);
        }
    }

    /* renamed from: c */
    public void m40745c(ConstraintWidget constraintWidget) {
        this.f3381bq.remove(constraintWidget);
        constraintWidget.mo40743w();
    }

    /* renamed from: ay */
    public ArrayList<ConstraintWidget> m40748ay() {
        return this.f3381bq;
    }

    /* renamed from: az */
    public ConstraintWidgetContainer m40747az() {
        ConstraintWidget A = m41150A();
        ConstraintWidgetContainer dVar = this instanceof ConstraintWidgetContainer ? (ConstraintWidgetContainer) this : null;
        while (A != null) {
            ConstraintWidget A2 = A.m41150A();
            if (A instanceof ConstraintWidgetContainer) {
                dVar = (ConstraintWidgetContainer) A;
                A = A2;
            } else {
                A = A2;
            }
        }
        return dVar;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: e */
    public void mo40744e(int i, int i2) {
        super.mo40744e(i, i2);
        int size = this.f3381bq.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f3381bq.get(i3).mo40744e(m41138M(), m41137N());
        }
    }

    /* renamed from: at */
    public void mo40749at() {
        ArrayList<ConstraintWidget> arrayList = this.f3381bq;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = this.f3381bq.get(i);
                if (constraintWidget instanceof WidgetContainer) {
                    ((WidgetContainer) constraintWidget).mo40749at();
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40752a(Cache cVar) {
        super.mo40752a(cVar);
        int size = this.f3381bq.size();
        for (int i = 0; i < size; i++) {
            this.f3381bq.get(i).mo40752a(cVar);
        }
    }

    /* renamed from: aA */
    public void m40750aA() {
        this.f3381bq.clear();
    }
}
