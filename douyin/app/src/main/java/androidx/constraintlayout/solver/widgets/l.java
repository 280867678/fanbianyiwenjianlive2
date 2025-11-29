package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.c;
import java.util.ArrayList;

/* compiled from: WidgetContainer.java */
/* loaded from: classes.dex */
public class l extends ConstraintWidget {
    public ArrayList<ConstraintWidget> o1 = new ArrayList<>();

    public l() {
    }

    public void a(ConstraintWidget constraintWidget) {
        this.o1.add(constraintWidget);
        if (constraintWidget.D() != null) {
            ((l) constraintWidget.D()).c(constraintWidget);
        }
        constraintWidget.b(this);
    }

    public void c(ConstraintWidget constraintWidget) {
        this.o1.remove(constraintWidget);
        constraintWidget.h0();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void g(int i, int i2) {
        super.g(i, i2);
        int size = this.o1.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.o1.get(i3).g(F(), G());
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void h0() {
        this.o1.clear();
        super.h0();
    }

    public ArrayList<ConstraintWidget> l0() {
        return this.o1;
    }

    public d m0() {
        ConstraintWidget D = D();
        d dVar = this instanceof d ? (d) this : null;
        while (D != null) {
            ConstraintWidget D2 = D.D();
            if (D instanceof d) {
                dVar = (d) D;
            }
            D = D2;
        }
        return dVar;
    }

    public void n0() {
        ArrayList<ConstraintWidget> arrayList = this.o1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = this.o1.get(i);
                if (constraintWidget instanceof l) {
                    ((l) constraintWidget).n0();
                }
            }
        }
    }

    public void o0() {
        this.o1.clear();
    }

    public l(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
    }

    public l(int i, int i2) {
        super(i, i2);
    }

    public void a(ConstraintWidget... constraintWidgetArr) {
        for (ConstraintWidget constraintWidget : constraintWidgetArr) {
            a(constraintWidget);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void a(c cVar) {
        super.a(cVar);
        int size = this.o1.size();
        for (int i = 0; i < size; i++) {
            this.o1.get(i).a(cVar);
        }
    }
}
