package androidx.constraintlayout.solver.widgets.m;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.g;
import androidx.constraintlayout.solver.widgets.m.f;
import androidx.constraintlayout.solver.widgets.m.p;

/* compiled from: VerticalWidgetRun.java */
/* loaded from: classes.dex */
public class n extends p {
    public f k = new f(this);
    g l = null;

    /* compiled from: VerticalWidgetRun.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f537a = new int[p.b.values().length];

        static {
            try {
                f537a[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f537a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f537a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public n(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.h.e = f.a.TOP;
        this.i.e = f.a.BOTTOM;
        this.k.e = f.a.BASELINE;
        this.f = 1;
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p, androidx.constraintlayout.solver.widgets.m.d
    public void a(d dVar) {
        g gVar;
        int i;
        float f;
        float f2;
        float f3;
        ConstraintWidget constraintWidget;
        int i2 = a.f537a[this.j.ordinal()];
        if (i2 == 1) {
            c(dVar);
        } else if (i2 == 2) {
            b(dVar);
        } else if (i2 == 3) {
            ConstraintWidget constraintWidget2 = this.f547b;
            a(dVar, constraintWidget2.K, constraintWidget2.M, 1);
            return;
        }
        g gVar2 = this.e;
        if (gVar2.f525c && !gVar2.j && this.f549d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f547b;
            int i3 = constraintWidget3.q;
            if (i3 == 2) {
                ConstraintWidget D = constraintWidget3.D();
                if (D != null) {
                    if (D.f.e.j) {
                        this.e.a((int) ((gVar.g * this.f547b.x) + 0.5f));
                    }
                }
            } else if (i3 == 3 && constraintWidget3.e.e.j) {
                int m = constraintWidget3.m();
                if (m == -1) {
                    ConstraintWidget constraintWidget4 = this.f547b;
                    f3 = constraintWidget4.e.e.g;
                    f2 = constraintWidget4.l();
                } else if (m == 0) {
                    f = constraintWidget.e.e.g * this.f547b.l();
                    i = (int) (f + 0.5f);
                    this.e.a(i);
                } else if (m != 1) {
                    i = 0;
                    this.e.a(i);
                } else {
                    ConstraintWidget constraintWidget5 = this.f547b;
                    f3 = constraintWidget5.e.e.g;
                    f2 = constraintWidget5.l();
                }
                f = f3 / f2;
                i = (int) (f + 0.5f);
                this.e.a(i);
            }
        }
        f fVar = this.h;
        if (fVar.f525c) {
            f fVar2 = this.i;
            if (fVar2.f525c) {
                if (!fVar.j || !fVar2.j || !this.e.j) {
                    if (!this.e.j && this.f549d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        ConstraintWidget constraintWidget6 = this.f547b;
                        if (constraintWidget6.p == 0 && !constraintWidget6.X()) {
                            int i4 = this.h.l.get(0).g;
                            f fVar3 = this.h;
                            int i5 = i4 + fVar3.f;
                            int i6 = this.i.l.get(0).g + this.i.f;
                            fVar3.a(i5);
                            this.i.a(i6);
                            this.e.a(i6 - i5);
                            return;
                        }
                    }
                    if (!this.e.j && this.f549d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f546a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                        int i7 = (this.i.l.get(0).g + this.i.f) - (this.h.l.get(0).g + this.h.f);
                        g gVar3 = this.e;
                        int i8 = gVar3.m;
                        if (i7 < i8) {
                            gVar3.a(i7);
                        } else {
                            gVar3.a(i8);
                        }
                    }
                    if (this.e.j && this.h.l.size() > 0 && this.i.l.size() > 0) {
                        f fVar4 = this.h.l.get(0);
                        f fVar5 = this.i.l.get(0);
                        int i9 = fVar4.g + this.h.f;
                        int i10 = fVar5.g + this.i.f;
                        float J = this.f547b.J();
                        if (fVar4 == fVar5) {
                            i9 = fVar4.g;
                            i10 = fVar5.g;
                            J = 0.5f;
                        }
                        this.h.a((int) (i9 + 0.5f + (((i10 - i9) - this.e.g) * J)));
                        this.i.a(this.h.g + this.e.g);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    public void b() {
        f fVar = this.h;
        if (fVar.j) {
            this.f547b.y(fVar.g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.m.p
    public void c() {
        this.f548c = null;
        this.h.a();
        this.i.a();
        this.k.a();
        this.e.a();
        this.g = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.m.p
    public void h() {
        this.g = false;
        this.h.a();
        this.h.j = false;
        this.i.a();
        this.i.j = false;
        this.k.a();
        this.k.j = false;
        this.e.j = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    boolean i() {
        return this.f549d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f547b.q == 0;
    }

    public String toString() {
        return "VerticalRun " + this.f547b.k();
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    void a() {
        ConstraintWidget D;
        ConstraintWidget D2;
        ConstraintWidget constraintWidget = this.f547b;
        if (constraintWidget.f486a) {
            this.e.a(constraintWidget.o());
        }
        if (!this.e.j) {
            this.f549d = this.f547b.M();
            if (this.f547b.S()) {
                this.l = new androidx.constraintlayout.solver.widgets.m.a(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f549d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (D2 = this.f547b.D()) != null && D2.M() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int o = (D2.o() - this.f547b.K.c()) - this.f547b.M.c();
                    a(this.h, D2.f.h, this.f547b.K.c());
                    a(this.i, D2.f.i, -this.f547b.M.c());
                    this.e.a(o);
                    return;
                } else if (this.f549d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.e.a(this.f547b.o());
                }
            }
        } else if (this.f549d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (D = this.f547b.D()) != null && D.M() == ConstraintWidget.DimensionBehaviour.FIXED) {
            a(this.h, D.f.h, this.f547b.K.c());
            a(this.i, D.f.i, -this.f547b.M.c());
            return;
        }
        if (this.e.j) {
            ConstraintWidget constraintWidget2 = this.f547b;
            if (constraintWidget2.f486a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.R;
                if (constraintAnchorArr[2].f == null || constraintAnchorArr[3].f == null) {
                    ConstraintWidget constraintWidget3 = this.f547b;
                    ConstraintAnchor[] constraintAnchorArr2 = constraintWidget3.R;
                    if (constraintAnchorArr2[2].f != null) {
                        f a2 = a(constraintAnchorArr2[2]);
                        if (a2 != null) {
                            a(this.h, a2, this.f547b.R[2].c());
                            a(this.i, this.h, this.e.g);
                            if (this.f547b.S()) {
                                a(this.k, this.h, this.f547b.g());
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (constraintAnchorArr2[3].f != null) {
                        f a3 = a(constraintAnchorArr2[3]);
                        if (a3 != null) {
                            a(this.i, a3, -this.f547b.R[3].c());
                            a(this.h, this.i, -this.e.g);
                        }
                        if (this.f547b.S()) {
                            a(this.k, this.h, this.f547b.g());
                            return;
                        }
                        return;
                    } else if (constraintAnchorArr2[4].f != null) {
                        f a4 = a(constraintAnchorArr2[4]);
                        if (a4 != null) {
                            a(this.k, a4, 0);
                            a(this.h, this.k, -this.f547b.g());
                            a(this.i, this.h, this.e.g);
                            return;
                        }
                        return;
                    } else if (!(constraintWidget3 instanceof g) && constraintWidget3.D() != null && this.f547b.a(ConstraintAnchor.Type.CENTER).f == null) {
                        a(this.h, this.f547b.D().f.h, this.f547b.R());
                        a(this.i, this.h, this.e.g);
                        if (this.f547b.S()) {
                            a(this.k, this.h, this.f547b.g());
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else {
                    if (constraintWidget2.X()) {
                        this.h.f = this.f547b.R[2].c();
                        this.i.f = -this.f547b.R[3].c();
                    } else {
                        f a5 = a(this.f547b.R[2]);
                        if (a5 != null) {
                            a(this.h, a5, this.f547b.R[2].c());
                        }
                        f a6 = a(this.f547b.R[3]);
                        if (a6 != null) {
                            a(this.i, a6, -this.f547b.R[3].c());
                        }
                        this.h.f524b = true;
                        this.i.f524b = true;
                    }
                    if (this.f547b.S()) {
                        a(this.k, this.h, this.f547b.g());
                        return;
                    }
                    return;
                }
            }
        }
        if (this.e.j || this.f549d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            this.e.b(this);
        } else {
            ConstraintWidget constraintWidget4 = this.f547b;
            int i = constraintWidget4.q;
            if (i == 2) {
                ConstraintWidget D3 = constraintWidget4.D();
                if (D3 != null) {
                    g gVar = D3.f.e;
                    this.e.l.add(gVar);
                    gVar.k.add(this.e);
                    g gVar2 = this.e;
                    gVar2.f524b = true;
                    gVar2.k.add(this.h);
                    this.e.k.add(this.i);
                }
            } else if (i == 3 && !constraintWidget4.X()) {
                ConstraintWidget constraintWidget5 = this.f547b;
                if (constraintWidget5.p != 3) {
                    g gVar3 = constraintWidget5.e.e;
                    this.e.l.add(gVar3);
                    gVar3.k.add(this.e);
                    g gVar4 = this.e;
                    gVar4.f524b = true;
                    gVar4.k.add(this.h);
                    this.e.k.add(this.i);
                }
            }
        }
        ConstraintWidget constraintWidget6 = this.f547b;
        ConstraintAnchor[] constraintAnchorArr3 = constraintWidget6.R;
        if (constraintAnchorArr3[2].f == null || constraintAnchorArr3[3].f == null) {
            ConstraintWidget constraintWidget7 = this.f547b;
            ConstraintAnchor[] constraintAnchorArr4 = constraintWidget7.R;
            if (constraintAnchorArr4[2].f != null) {
                f a7 = a(constraintAnchorArr4[2]);
                if (a7 != null) {
                    a(this.h, a7, this.f547b.R[2].c());
                    a(this.i, this.h, 1, this.e);
                    if (this.f547b.S()) {
                        a(this.k, this.h, 1, this.l);
                    }
                    if (this.f549d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f547b.l() > 0.0f) {
                        l lVar = this.f547b.e;
                        if (lVar.f549d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                            lVar.e.k.add(this.e);
                            this.e.l.add(this.f547b.e.e);
                            this.e.f523a = this;
                        }
                    }
                }
            } else if (constraintAnchorArr4[3].f != null) {
                f a8 = a(constraintAnchorArr4[3]);
                if (a8 != null) {
                    a(this.i, a8, -this.f547b.R[3].c());
                    a(this.h, this.i, -1, this.e);
                    if (this.f547b.S()) {
                        a(this.k, this.h, 1, this.l);
                    }
                }
            } else if (constraintAnchorArr4[4].f != null) {
                f a9 = a(constraintAnchorArr4[4]);
                if (a9 != null) {
                    a(this.k, a9, 0);
                    a(this.h, this.k, -1, this.l);
                    a(this.i, this.h, 1, this.e);
                }
            } else if (!(constraintWidget7 instanceof g) && constraintWidget7.D() != null) {
                a(this.h, this.f547b.D().f.h, this.f547b.R());
                a(this.i, this.h, 1, this.e);
                if (this.f547b.S()) {
                    a(this.k, this.h, 1, this.l);
                }
                if (this.f549d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f547b.l() > 0.0f) {
                    l lVar2 = this.f547b.e;
                    if (lVar2.f549d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        lVar2.e.k.add(this.e);
                        this.e.l.add(this.f547b.e.e);
                        this.e.f523a = this;
                    }
                }
            }
        } else {
            if (constraintWidget6.X()) {
                this.h.f = this.f547b.R[2].c();
                this.i.f = -this.f547b.R[3].c();
            } else {
                f a10 = a(this.f547b.R[2]);
                f a11 = a(this.f547b.R[3]);
                a10.b(this);
                a11.b(this);
                this.j = p.b.CENTER;
            }
            if (this.f547b.S()) {
                a(this.k, this.h, 1, this.l);
            }
        }
        if (this.e.l.size() == 0) {
            this.e.f525c = true;
        }
    }
}
