package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.p */
/* loaded from: classes.dex */
public class WidgetContainer extends ConstraintWidget {

    /* renamed from: bi */
    protected ArrayList<ConstraintWidget> f2300bi = new ArrayList<>();

    public WidgetContainer() {
    }

    public WidgetContainer(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
    }

    public WidgetContainer(int i, int i2) {
        super(i, i2);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: s */
    public void mo36723s() {
        this.f2300bi.clear();
        super.mo36723s();
    }

    /* renamed from: f */
    public void m36725f(ConstraintWidget constraintWidget) {
        this.f2300bi.add(constraintWidget);
        if (constraintWidget.m37011B() != null) {
            ((WidgetContainer) constraintWidget.m37011B()).m36724g(constraintWidget);
        }
        constraintWidget.m36932b(this);
    }

    /* renamed from: a */
    public void m36733a(ConstraintWidget... constraintWidgetArr) {
        for (ConstraintWidget constraintWidget : constraintWidgetArr) {
            m36725f(constraintWidget);
        }
    }

    /* renamed from: g */
    public void m36724g(ConstraintWidget constraintWidget) {
        this.f2300bi.remove(constraintWidget);
        constraintWidget.m36932b((ConstraintWidget) null);
    }

    /* renamed from: aN */
    public ArrayList<ConstraintWidget> m36731aN() {
        return this.f2300bi;
    }

    /* renamed from: aO */
    public ConstraintWidgetContainer m36730aO() {
        ConstraintWidget B = m37011B();
        ConstraintWidgetContainer fVar = this instanceof ConstraintWidgetContainer ? (ConstraintWidgetContainer) this : null;
        while (B != null) {
            ConstraintWidget B2 = B.m37011B();
            if (B instanceof ConstraintWidgetContainer) {
                fVar = (ConstraintWidgetContainer) B;
                B = B2;
            } else {
                B = B2;
            }
        }
        return fVar;
    }

    /* renamed from: a */
    public ConstraintWidget m36736a(float f, float f2) {
        int S = m36991S();
        int T = m36990T();
        ConstraintWidget constraintWidget = (f < ((float) S) || f > ((float) (m36997M() + S)) || f2 < ((float) T) || f2 > ((float) (m36993Q() + T))) ? null : this;
        int size = this.f2300bi.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget2 = this.f2300bi.get(i);
            if (constraintWidget2 instanceof WidgetContainer) {
                ConstraintWidget a = ((WidgetContainer) constraintWidget2).m36736a(f, f2);
                if (a != null) {
                    constraintWidget = a;
                }
            } else {
                int S2 = constraintWidget2.m36991S();
                int T2 = constraintWidget2.m36990T();
                int M = constraintWidget2.m36997M() + S2;
                int Q = constraintWidget2.m36993Q() + T2;
                if (f >= S2 && f <= M && f2 >= T2 && f2 <= Q) {
                    constraintWidget = constraintWidget2;
                }
            }
        }
        return constraintWidget;
    }

    /* renamed from: c */
    public ArrayList<ConstraintWidget> m36726c(int i, int i2, int i3, int i4) {
        ArrayList<ConstraintWidget> arrayList = new ArrayList<>();
        Rectangle kVar = new Rectangle();
        kVar.m36765a(i, i2, i3, i4);
        int size = this.f2300bi.size();
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget constraintWidget = this.f2300bi.get(i5);
            Rectangle kVar2 = new Rectangle();
            kVar2.m36765a(constraintWidget.m36991S(), constraintWidget.m36990T(), constraintWidget.m36997M(), constraintWidget.m36993Q());
            if (kVar.m36764a(kVar2)) {
                arrayList.add(constraintWidget);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static Rectangle m36734a(ArrayList<ConstraintWidget> arrayList) {
        Rectangle kVar = new Rectangle();
        if (arrayList.size() == 0) {
            return kVar;
        }
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MAX_VALUE;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget constraintWidget = arrayList.get(i5);
            if (constraintWidget.m36999K() < i) {
                i = constraintWidget.m36999K();
            }
            if (constraintWidget.m36998L() < i2) {
                i2 = constraintWidget.m36998L();
            }
            if (constraintWidget.m36956ae() > i3) {
                i3 = constraintWidget.m36956ae();
            }
            if (constraintWidget.m36955af() > i4) {
                i4 = constraintWidget.m36955af();
            }
        }
        kVar.m36765a(i, i2, i3 - i, i4 - i2);
        return kVar;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: c */
    public void mo36727c(int i, int i2) {
        super.mo36727c(i, i2);
        int size = this.f2300bi.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f2300bi.get(i3).mo36727c(m36985Y(), m36984Z());
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: am */
    public void mo36728am() {
        super.mo36728am();
        ArrayList<ConstraintWidget> arrayList = this.f2300bi;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = this.f2300bi.get(i);
                constraintWidget.mo36727c(m36991S(), m36990T());
                if (!(constraintWidget instanceof ConstraintWidgetContainer)) {
                    constraintWidget.mo36728am();
                }
            }
        }
    }

    /* renamed from: aF */
    public void mo36732aF() {
        mo36728am();
        ArrayList<ConstraintWidget> arrayList = this.f2300bi;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = this.f2300bi.get(i);
                if (constraintWidget instanceof WidgetContainer) {
                    ((WidgetContainer) constraintWidget).mo36732aF();
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo36735a(Cache cVar) {
        super.mo36735a(cVar);
        int size = this.f2300bi.size();
        for (int i = 0; i < size; i++) {
            this.f2300bi.get(i).mo36735a(cVar);
        }
    }

    /* renamed from: aP */
    public void m36729aP() {
        this.f2300bi.clear();
    }
}
