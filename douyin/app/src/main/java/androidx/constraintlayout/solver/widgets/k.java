package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.m.b;

/* compiled from: VirtualLayout.java */
/* loaded from: classes.dex */
public class k extends h {
    private int q1 = 0;
    private int r1 = 0;
    private int s1 = 0;
    private int t1 = 0;
    private int u1 = 0;
    private int v1 = 0;
    private int w1 = 0;
    private int x1 = 0;
    private boolean y1 = false;
    private int z1 = 0;
    private int A1 = 0;
    protected b.a B1 = new b.a();
    b.AbstractC0010b C1 = null;

    public void A(int i) {
        this.s1 = i;
        this.q1 = i;
        this.t1 = i;
        this.r1 = i;
        this.u1 = i;
        this.v1 = i;
    }

    public void B(int i) {
        this.r1 = i;
    }

    public void C(int i) {
        this.v1 = i;
    }

    public void D(int i) {
        this.s1 = i;
        this.w1 = i;
    }

    public void E(int i) {
        this.t1 = i;
        this.x1 = i;
    }

    public void F(int i) {
        this.u1 = i;
        this.w1 = i;
        this.x1 = i;
    }

    public void G(int i) {
        this.q1 = i;
    }

    @Override // androidx.constraintlayout.solver.widgets.h, androidx.constraintlayout.solver.widgets.g
    public void a(d dVar) {
        l0();
    }

    public void b(int i, int i2, int i3, int i4) {
    }

    public void g(boolean z) {
        if (this.u1 <= 0 && this.v1 <= 0) {
            return;
        }
        if (z) {
            this.w1 = this.v1;
            this.x1 = this.u1;
            return;
        }
        this.w1 = this.u1;
        this.x1 = this.v1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h(boolean z) {
        this.y1 = z;
    }

    public void k(int i, int i2) {
        this.z1 = i;
        this.A1 = i2;
    }

    public void l0() {
        for (int i = 0; i < this.p1; i++) {
            ConstraintWidget constraintWidget = this.o1[i];
            if (constraintWidget != null) {
                constraintWidget.d(true);
            }
        }
    }

    public int m0() {
        return this.A1;
    }

    public int n0() {
        return this.z1;
    }

    public int o0() {
        return this.r1;
    }

    public int p0() {
        return this.w1;
    }

    public int q0() {
        return this.x1;
    }

    public int r0() {
        return this.q1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean s0() {
        ConstraintWidget constraintWidget = this.V;
        b.AbstractC0010b r0 = constraintWidget != null ? ((d) constraintWidget).r0() : null;
        if (r0 == null) {
            return false;
        }
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= this.p1) {
                return true;
            }
            ConstraintWidget constraintWidget2 = this.o1[i];
            if (constraintWidget2 != null && !(constraintWidget2 instanceof f)) {
                ConstraintWidget.DimensionBehaviour b2 = constraintWidget2.b(0);
                ConstraintWidget.DimensionBehaviour b3 = constraintWidget2.b(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (b2 != dimensionBehaviour || constraintWidget2.p == 1 || b3 != dimensionBehaviour || constraintWidget2.q == 1) {
                    z = false;
                }
                if (!z) {
                    if (b2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        b2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    if (b3 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        b3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    b.a aVar = this.B1;
                    aVar.f515a = b2;
                    aVar.f516b = b3;
                    aVar.f517c = constraintWidget2.P();
                    this.B1.f518d = constraintWidget2.o();
                    r0.a(constraintWidget2, this.B1);
                    constraintWidget2.w(this.B1.e);
                    constraintWidget2.o(this.B1.f);
                    constraintWidget2.j(this.B1.g);
                }
            }
            i++;
        }
    }

    public boolean t0() {
        return this.y1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i2) {
        while (this.C1 == null && D() != null) {
            this.C1 = ((d) D()).r0();
        }
        b.a aVar = this.B1;
        aVar.f515a = dimensionBehaviour;
        aVar.f516b = dimensionBehaviour2;
        aVar.f517c = i;
        aVar.f518d = i2;
        this.C1.a(constraintWidget, aVar);
        constraintWidget.w(this.B1.e);
        constraintWidget.o(this.B1.f);
        constraintWidget.a(this.B1.h);
        constraintWidget.j(this.B1.g);
    }
}
