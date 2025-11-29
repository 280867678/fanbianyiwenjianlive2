package androidx.constraintlayout.solver.widgets.m;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.f;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GuidelineReference.java */
/* loaded from: classes.dex */
public class j extends p {
    public j(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.e.c();
        constraintWidget.f.c();
        this.f = ((f) constraintWidget).n0();
    }

    private void a(f fVar) {
        this.h.k.add(fVar);
        fVar.l.add(this.h);
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    public void b() {
        if (((f) this.f547b).n0() == 1) {
            this.f547b.x(this.h.g);
        } else {
            this.f547b.y(this.h.g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.m.p
    public void c() {
        this.h.a();
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    void h() {
        this.h.j = false;
        this.i.j = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.m.p
    public boolean i() {
        return false;
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p, androidx.constraintlayout.solver.widgets.m.d
    public void a(d dVar) {
        f fVar = this.h;
        if (fVar.f525c && !fVar.j) {
            this.h.a((int) ((fVar.l.get(0).g * ((f) this.f547b).r0()) + 0.5f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.m.p
    public void a() {
        f fVar = (f) this.f547b;
        int o0 = fVar.o0();
        int q0 = fVar.q0();
        fVar.r0();
        if (fVar.n0() == 1) {
            if (o0 != -1) {
                this.h.l.add(this.f547b.V.e.h);
                this.f547b.V.e.h.k.add(this.h);
                this.h.f = o0;
            } else if (q0 != -1) {
                this.h.l.add(this.f547b.V.e.i);
                this.f547b.V.e.i.k.add(this.h);
                this.h.f = -q0;
            } else {
                f fVar2 = this.h;
                fVar2.f524b = true;
                fVar2.l.add(this.f547b.V.e.i);
                this.f547b.V.e.i.k.add(this.h);
            }
            a(this.f547b.e.h);
            a(this.f547b.e.i);
            return;
        }
        if (o0 != -1) {
            this.h.l.add(this.f547b.V.f.h);
            this.f547b.V.f.h.k.add(this.h);
            this.h.f = o0;
        } else if (q0 != -1) {
            this.h.l.add(this.f547b.V.f.i);
            this.f547b.V.f.i.k.add(this.h);
            this.h.f = -q0;
        } else {
            f fVar3 = this.h;
            fVar3.f524b = true;
            fVar3.l.add(this.f547b.V.f.i);
            this.f547b.V.f.i.k.add(this.h);
        }
        a(this.f547b.f.h);
        a(this.f547b.f.i);
    }
}
