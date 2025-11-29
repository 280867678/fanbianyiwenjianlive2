package android.support.constraint.solver.widgets;

import android.support.constraint.solver.C0273c;
import java.util.ArrayList;

/* renamed from: android.support.constraint.solver.widgets.n */
/* loaded from: classes3.dex */
public class C0300n extends ConstraintWidget {

    /* renamed from: aV */
    protected ArrayList<ConstraintWidget> f961aV = new ArrayList<>();

    public C0300n() {
    }

    public C0300n(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
    }

    public C0300n(int i, int i2) {
        super(i, i2);
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: s */
    public void mo71680s() {
        this.f961aV.clear();
        super.mo71680s();
    }

    /* renamed from: f */
    public void m71682f(ConstraintWidget constraintWidget) {
        this.f961aV.add(constraintWidget);
        if (constraintWidget.m71938B() != null) {
            ((C0300n) constraintWidget.m71938B()).m71681g(constraintWidget);
        }
        constraintWidget.m71864b(this);
    }

    /* renamed from: g */
    public void m71681g(ConstraintWidget constraintWidget) {
        this.f961aV.remove(constraintWidget);
        constraintWidget.m71864b((ConstraintWidget) null);
    }

    /* renamed from: aM */
    public ArrayList<ConstraintWidget> m71688aM() {
        return this.f961aV;
    }

    /* renamed from: aN */
    public C0289e m71687aN() {
        ConstraintWidget B = m71938B();
        C0289e eVar = this instanceof C0289e ? (C0289e) this : null;
        while (B != null) {
            ConstraintWidget B2 = B.m71938B();
            if (B instanceof C0289e) {
                eVar = (C0289e) B;
            }
            B = B2;
        }
        return eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* renamed from: a */
    public ConstraintWidget m71692a(float f, float f2) {
        int S = m71921S();
        int T = m71920T();
        C0300n nVar = (f < ((float) S) || f > ((float) (m71927M() + S)) || f2 < ((float) T) || f2 > ((float) (m71923Q() + T))) ? null : this;
        int size = this.f961aV.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f961aV.get(i);
            if (constraintWidget instanceof C0300n) {
                constraintWidget = ((C0300n) constraintWidget).m71692a(f, f2);
                if (constraintWidget == null) {
                }
                nVar = constraintWidget;
            } else {
                int S2 = constraintWidget.m71921S();
                int T2 = constraintWidget.m71920T();
                int M = constraintWidget.m71927M() + S2;
                int Q = constraintWidget.m71923Q() + T2;
                if (f >= S2) {
                    if (f <= M) {
                        if (f2 >= T2) {
                            if (f2 > Q) {
                            }
                            nVar = constraintWidget;
                        }
                    }
                }
            }
        }
        return nVar;
    }

    /* renamed from: c */
    public ArrayList<ConstraintWidget> m71683c(int i, int i2, int i3, int i4) {
        ArrayList<ConstraintWidget> arrayList = new ArrayList<>();
        C0294i iVar = new C0294i();
        iVar.m71721a(i, i2, i3, i4);
        int size = this.f961aV.size();
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget constraintWidget = this.f961aV.get(i5);
            C0294i iVar2 = new C0294i();
            iVar2.m71721a(constraintWidget.m71921S(), constraintWidget.m71920T(), constraintWidget.m71927M(), constraintWidget.m71923Q());
            if (iVar.m71720a(iVar2)) {
                arrayList.add(constraintWidget);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static C0294i m71690a(ArrayList<ConstraintWidget> arrayList) {
        C0294i iVar = new C0294i();
        if (arrayList.size() == 0) {
            return iVar;
        }
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MAX_VALUE;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget constraintWidget = arrayList.get(i5);
            if (constraintWidget.m71929K() < i) {
                i = constraintWidget.m71929K();
            }
            if (constraintWidget.m71928L() < i2) {
                i2 = constraintWidget.m71928L();
            }
            if (constraintWidget.m71888ae() > i3) {
                i3 = constraintWidget.m71888ae();
            }
            if (constraintWidget.m71887af() > i4) {
                i4 = constraintWidget.m71887af();
            }
        }
        iVar.m71721a(i, i2, i3 - i, i4 - i2);
        return iVar;
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: c */
    public void mo71684c(int i, int i2) {
        super.mo71684c(i, i2);
        int size = this.f961aV.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f961aV.get(i3).mo71684c(m71915Y(), m71914Z());
        }
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: am */
    public void mo71685am() {
        super.mo71685am();
        ArrayList<ConstraintWidget> arrayList = this.f961aV;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = this.f961aV.get(i);
                constraintWidget.mo71684c(m71921S(), m71920T());
                if (!(constraintWidget instanceof C0289e)) {
                    constraintWidget.mo71685am();
                }
            }
        }
    }

    /* renamed from: aF */
    public void mo71689aF() {
        mo71685am();
        ArrayList<ConstraintWidget> arrayList = this.f961aV;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = this.f961aV.get(i);
                if (constraintWidget instanceof C0300n) {
                    ((C0300n) constraintWidget).mo71689aF();
                }
            }
        }
    }

    @Override // android.support.constraint.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo71691a(C0273c cVar) {
        super.mo71691a(cVar);
        int size = this.f961aV.size();
        for (int i = 0; i < size; i++) {
            this.f961aV.get(i).mo71691a(cVar);
        }
    }

    /* renamed from: aO */
    public void m71686aO() {
        this.f961aV.clear();
    }
}
