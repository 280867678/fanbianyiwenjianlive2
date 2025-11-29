package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class WidgetContainer extends ConstraintWidget {

    /* renamed from: Ga */
    public ArrayList<ConstraintWidget> f2508Ga = new ArrayList<>();

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: H */
    public void mo40625H() {
        this.f2508Ga.clear();
        super.mo40625H();
    }

    /* renamed from: J */
    public ArrayList<ConstraintWidget> m40624J() {
        return this.f2508Ga;
    }

    /* renamed from: K */
    public void mo40623K() {
        ArrayList<ConstraintWidget> arrayList = this.f2508Ga;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = this.f2508Ga.get(i);
                if (constraintWidget instanceof WidgetContainer) {
                    ((WidgetContainer) constraintWidget).mo40623K();
                }
            }
        }
    }

    /* renamed from: L */
    public void m40622L() {
        this.f2508Ga.clear();
    }

    /* renamed from: a */
    public void m40620a(ConstraintWidget constraintWidget) {
        this.f2508Ga.add(constraintWidget);
        if (constraintWidget.m40750t() != null) {
            ((WidgetContainer) constraintWidget.m40750t()).m40619c(constraintWidget);
        }
        constraintWidget.m40790b(this);
    }

    /* renamed from: c */
    public void m40619c(ConstraintWidget constraintWidget) {
        this.f2508Ga.remove(constraintWidget);
        constraintWidget.m40790b((ConstraintWidget) null);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40621a(Cache cache) {
        super.mo40621a(cache);
        int size = this.f2508Ga.size();
        for (int i = 0; i < size; i++) {
            this.f2508Ga.get(i).mo40621a(cache);
        }
    }
}
