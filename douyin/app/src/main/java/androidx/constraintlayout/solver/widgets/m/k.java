package androidx.constraintlayout.solver.widgets.m;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.a;
import androidx.constraintlayout.solver.widgets.m.f;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HelperReferences.java */
/* loaded from: classes.dex */
public class k extends p {
    public k(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    private void a(f fVar) {
        this.h.k.add(fVar);
        fVar.l.add(this.h);
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    public void b() {
        ConstraintWidget constraintWidget = this.f547b;
        if (constraintWidget instanceof a) {
            int n0 = ((a) constraintWidget).n0();
            if (n0 == 0 || n0 == 1) {
                this.f547b.x(this.h.g);
            } else {
                this.f547b.y(this.h.g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.m.p
    public void c() {
        this.f548c = null;
        this.h.a();
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    void h() {
        this.h.j = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.m.p
    public boolean i() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.m.p
    public void a() {
        ConstraintWidget constraintWidget = this.f547b;
        if (constraintWidget instanceof a) {
            this.h.f524b = true;
            a aVar = (a) constraintWidget;
            int n0 = aVar.n0();
            boolean m0 = aVar.m0();
            int i = 0;
            if (n0 == 0) {
                this.h.e = f.a.LEFT;
                while (i < aVar.p1) {
                    ConstraintWidget constraintWidget2 = aVar.o1[i];
                    if (m0 || constraintWidget2.O() != 8) {
                        f fVar = constraintWidget2.e.h;
                        fVar.k.add(this.h);
                        this.h.l.add(fVar);
                    }
                    i++;
                }
                a(this.f547b.e.h);
                a(this.f547b.e.i);
            } else if (n0 == 1) {
                this.h.e = f.a.RIGHT;
                while (i < aVar.p1) {
                    ConstraintWidget constraintWidget3 = aVar.o1[i];
                    if (m0 || constraintWidget3.O() != 8) {
                        f fVar2 = constraintWidget3.e.i;
                        fVar2.k.add(this.h);
                        this.h.l.add(fVar2);
                    }
                    i++;
                }
                a(this.f547b.e.h);
                a(this.f547b.e.i);
            } else if (n0 == 2) {
                this.h.e = f.a.TOP;
                while (i < aVar.p1) {
                    ConstraintWidget constraintWidget4 = aVar.o1[i];
                    if (m0 || constraintWidget4.O() != 8) {
                        f fVar3 = constraintWidget4.f.h;
                        fVar3.k.add(this.h);
                        this.h.l.add(fVar3);
                    }
                    i++;
                }
                a(this.f547b.f.h);
                a(this.f547b.f.i);
            } else if (n0 == 3) {
                this.h.e = f.a.BOTTOM;
                while (i < aVar.p1) {
                    ConstraintWidget constraintWidget5 = aVar.o1[i];
                    if (m0 || constraintWidget5.O() != 8) {
                        f fVar4 = constraintWidget5.f.i;
                        fVar4.k.add(this.h);
                        this.h.l.add(fVar4);
                    }
                    i++;
                }
                a(this.f547b.f.h);
                a(this.f547b.f.i);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p, androidx.constraintlayout.solver.widgets.m.d
    public void a(d dVar) {
        a aVar = (a) this.f547b;
        int n0 = aVar.n0();
        int i = -1;
        int i2 = 0;
        for (f fVar : this.h.l) {
            int i3 = fVar.g;
            if (i == -1 || i3 < i) {
                i = i3;
            }
            if (i2 < i3) {
                i2 = i3;
            }
        }
        if (n0 == 0 || n0 == 2) {
            this.h.a(i + aVar.o0());
        } else {
            this.h.a(i2 + aVar.o0());
        }
    }
}
