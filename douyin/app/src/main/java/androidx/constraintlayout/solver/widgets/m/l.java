package androidx.constraintlayout.solver.widgets.m;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.g;
import androidx.constraintlayout.solver.widgets.m.f;
import androidx.constraintlayout.solver.widgets.m.p;

/* compiled from: HorizontalWidgetRun.java */
/* loaded from: classes.dex */
public class l extends p {
    private static int[] k = new int[2];

    /* compiled from: HorizontalWidgetRun.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f532a = new int[p.b.values().length];

        static {
            try {
                f532a[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f532a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f532a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.h.e = f.a.LEFT;
        this.i.e = f.a.RIGHT;
        this.f = 0;
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    void a() {
        ConstraintWidget D;
        ConstraintWidget D2;
        ConstraintWidget constraintWidget = this.f547b;
        if (constraintWidget.f486a) {
            this.e.a(constraintWidget.P());
        }
        if (!this.e.j) {
            this.f549d = this.f547b.s();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f549d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (((D2 = this.f547b.D()) != null && D2.s() == ConstraintWidget.DimensionBehaviour.FIXED) || D2.s() == ConstraintWidget.DimensionBehaviour.MATCH_PARENT)) {
                    int P = (D2.P() - this.f547b.J.c()) - this.f547b.L.c();
                    a(this.h, D2.e.h, this.f547b.J.c());
                    a(this.i, D2.e.i, -this.f547b.L.c());
                    this.e.a(P);
                    return;
                } else if (this.f549d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.e.a(this.f547b.P());
                }
            }
        } else if (this.f549d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (((D = this.f547b.D()) != null && D.s() == ConstraintWidget.DimensionBehaviour.FIXED) || D.s() == ConstraintWidget.DimensionBehaviour.MATCH_PARENT)) {
            a(this.h, D.e.h, this.f547b.J.c());
            a(this.i, D.e.i, -this.f547b.L.c());
            return;
        }
        if (this.e.j) {
            ConstraintWidget constraintWidget2 = this.f547b;
            if (constraintWidget2.f486a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.R;
                if (constraintAnchorArr[0].f == null || constraintAnchorArr[1].f == null) {
                    ConstraintWidget constraintWidget3 = this.f547b;
                    ConstraintAnchor[] constraintAnchorArr2 = constraintWidget3.R;
                    if (constraintAnchorArr2[0].f != null) {
                        f a2 = a(constraintAnchorArr2[0]);
                        if (a2 != null) {
                            a(this.h, a2, this.f547b.R[0].c());
                            a(this.i, this.h, this.e.g);
                            return;
                        }
                        return;
                    } else if (constraintAnchorArr2[1].f != null) {
                        f a3 = a(constraintAnchorArr2[1]);
                        if (a3 != null) {
                            a(this.i, a3, -this.f547b.R[1].c());
                            a(this.h, this.i, -this.e.g);
                            return;
                        }
                        return;
                    } else if (!(constraintWidget3 instanceof g) && constraintWidget3.D() != null && this.f547b.a(ConstraintAnchor.Type.CENTER).f == null) {
                        a(this.h, this.f547b.D().e.h, this.f547b.Q());
                        a(this.i, this.h, this.e.g);
                        return;
                    } else {
                        return;
                    }
                } else if (constraintWidget2.V()) {
                    this.h.f = this.f547b.R[0].c();
                    this.i.f = -this.f547b.R[1].c();
                    return;
                } else {
                    f a4 = a(this.f547b.R[0]);
                    if (a4 != null) {
                        a(this.h, a4, this.f547b.R[0].c());
                    }
                    f a5 = a(this.f547b.R[1]);
                    if (a5 != null) {
                        a(this.i, a5, -this.f547b.R[1].c());
                    }
                    this.h.f524b = true;
                    this.i.f524b = true;
                    return;
                }
            }
        }
        if (this.f549d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget4 = this.f547b;
            int i = constraintWidget4.p;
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
            } else if (i == 3) {
                if (constraintWidget4.q == 3) {
                    this.h.f523a = this;
                    this.i.f523a = this;
                    n nVar = constraintWidget4.f;
                    nVar.h.f523a = this;
                    nVar.i.f523a = this;
                    this.e.f523a = this;
                    if (constraintWidget4.X()) {
                        this.e.l.add(this.f547b.f.e);
                        this.f547b.f.e.k.add(this.e);
                        n nVar2 = this.f547b.f;
                        nVar2.e.f523a = this;
                        this.e.l.add(nVar2.h);
                        this.e.l.add(this.f547b.f.i);
                        this.f547b.f.h.k.add(this.e);
                        this.f547b.f.i.k.add(this.e);
                    } else if (this.f547b.V()) {
                        this.f547b.f.e.l.add(this.e);
                        this.e.k.add(this.f547b.f.e);
                    } else {
                        this.f547b.f.e.l.add(this.e);
                    }
                } else {
                    g gVar3 = constraintWidget4.f.e;
                    this.e.l.add(gVar3);
                    gVar3.k.add(this.e);
                    this.f547b.f.h.k.add(this.e);
                    this.f547b.f.i.k.add(this.e);
                    g gVar4 = this.e;
                    gVar4.f524b = true;
                    gVar4.k.add(this.h);
                    this.e.k.add(this.i);
                    this.h.l.add(this.e);
                    this.i.l.add(this.e);
                }
            }
        }
        ConstraintWidget constraintWidget5 = this.f547b;
        ConstraintAnchor[] constraintAnchorArr3 = constraintWidget5.R;
        if (constraintAnchorArr3[0].f == null || constraintAnchorArr3[1].f == null) {
            ConstraintWidget constraintWidget6 = this.f547b;
            ConstraintAnchor[] constraintAnchorArr4 = constraintWidget6.R;
            if (constraintAnchorArr4[0].f != null) {
                f a6 = a(constraintAnchorArr4[0]);
                if (a6 != null) {
                    a(this.h, a6, this.f547b.R[0].c());
                    a(this.i, this.h, 1, this.e);
                }
            } else if (constraintAnchorArr4[1].f != null) {
                f a7 = a(constraintAnchorArr4[1]);
                if (a7 != null) {
                    a(this.i, a7, -this.f547b.R[1].c());
                    a(this.h, this.i, -1, this.e);
                }
            } else if (!(constraintWidget6 instanceof g) && constraintWidget6.D() != null) {
                a(this.h, this.f547b.D().e.h, this.f547b.Q());
                a(this.i, this.h, 1, this.e);
            }
        } else if (constraintWidget5.V()) {
            this.h.f = this.f547b.R[0].c();
            this.i.f = -this.f547b.R[1].c();
        } else {
            f a8 = a(this.f547b.R[0]);
            f a9 = a(this.f547b.R[1]);
            a8.b(this);
            a9.b(this);
            this.j = p.b.CENTER;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    public void b() {
        f fVar = this.h;
        if (fVar.j) {
            this.f547b.x(fVar.g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.solver.widgets.m.p
    public void c() {
        this.f548c = null;
        this.h.a();
        this.i.a();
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
        this.e.j = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.m.p
    boolean i() {
        return this.f549d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f547b.p == 0;
    }

    public String toString() {
        return "HorizontalRun " + this.f547b.k();
    }

    private void a(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 == -1) {
            int i8 = (int) ((i7 * f) + 0.5f);
            int i9 = (int) ((i6 / f) + 0.5f);
            if (i8 <= i6 && i7 <= i7) {
                iArr[0] = i8;
                iArr[1] = i7;
            } else if (i6 <= i6 && i9 <= i7) {
                iArr[0] = i6;
                iArr[1] = i9;
            }
        } else if (i5 == 0) {
            iArr[0] = (int) ((i7 * f) + 0.5f);
            iArr[1] = i7;
        } else if (i5 == 1) {
            iArr[0] = i6;
            iArr[1] = (int) ((i6 * f) + 0.5f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x02c6, code lost:
        if (r14 != 1) goto L_0x032e;
     */
    @Override // androidx.constraintlayout.solver.widgets.m.p, androidx.constraintlayout.solver.widgets.m.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(androidx.constraintlayout.solver.widgets.m.d r17) {
        /*
            Method dump skipped, instructions count: 1105
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.m.l.a(androidx.constraintlayout.solver.widgets.m.d):void");
    }
}
