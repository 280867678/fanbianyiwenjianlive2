package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;

/* loaded from: classes.dex */
public class HorizontalWidgetRun extends WidgetRun {

    /* renamed from: k */
    public static int[] f2556k = new int[2];

    /* renamed from: androidx.constraintlayout.solver.widgets.analyzer.HorizontalWidgetRun$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C02111 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2557a = new int[WidgetRun.RunType.values().length];

        static {
            try {
                f2557a[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2557a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2557a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public HorizontalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f2576h.f2538e = DependencyNode.Type.LEFT;
        this.f2577i.f2538e = DependencyNode.Type.RIGHT;
        this.f2574f = 0;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: a */
    public void mo40584a() {
        ConstraintWidget t;
        ConstraintWidget t2;
        ConstraintWidget constraintWidget = this.f2570b;
        if (constraintWidget.f2362b) {
            this.f2573e.mo40594a(constraintWidget.m40821A());
        }
        if (!this.f2573e.f2543j) {
            this.f2572d = this.f2570b.m40762n();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f2572d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (((t2 = this.f2570b.m40750t()) != null && t2.m40762n() == ConstraintWidget.DimensionBehaviour.FIXED) || t2.m40762n() == ConstraintWidget.DimensionBehaviour.MATCH_PARENT)) {
                    int A = (t2.m40821A() - this.f2570b.f2337E.m40835a()) - this.f2570b.f2341G.m40835a();
                    m40578a(this.f2576h, t2.f2370f.f2576h, this.f2570b.f2337E.m40835a());
                    m40578a(this.f2577i, t2.f2370f.f2577i, -this.f2570b.f2341G.m40835a());
                    this.f2573e.mo40594a(A);
                    return;
                } else if (this.f2572d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f2573e.mo40594a(this.f2570b.m40821A());
                }
            }
        } else if (this.f2572d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (((t = this.f2570b.m40750t()) != null && t.m40762n() == ConstraintWidget.DimensionBehaviour.FIXED) || t.m40762n() == ConstraintWidget.DimensionBehaviour.MATCH_PARENT)) {
            m40578a(this.f2576h, t.f2370f.f2576h, this.f2570b.f2337E.m40835a());
            m40578a(this.f2577i, t.f2370f.f2577i, -this.f2570b.f2341G.m40835a());
            return;
        }
        if (this.f2573e.f2543j) {
            ConstraintWidget constraintWidget2 = this.f2570b;
            if (constraintWidget2.f2362b) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.f2347M;
                if (constraintAnchorArr[0].f2313d == null || constraintAnchorArr[1].f2313d == null) {
                    ConstraintWidget constraintWidget3 = this.f2570b;
                    ConstraintAnchor[] constraintAnchorArr2 = constraintWidget3.f2347M;
                    if (constraintAnchorArr2[0].f2313d != null) {
                        DependencyNode a = m40582a(constraintAnchorArr2[0]);
                        if (a != null) {
                            m40578a(this.f2576h, a, this.f2570b.f2347M[0].m40835a());
                            m40578a(this.f2577i, this.f2576h, this.f2573e.f2540g);
                            return;
                        }
                        return;
                    } else if (constraintAnchorArr2[1].f2313d != null) {
                        DependencyNode a2 = m40582a(constraintAnchorArr2[1]);
                        if (a2 != null) {
                            m40578a(this.f2577i, a2, -this.f2570b.f2347M[1].m40835a());
                            m40578a(this.f2576h, this.f2577i, -this.f2573e.f2540g);
                            return;
                        }
                        return;
                    } else if (!(constraintWidget3 instanceof Helper) && constraintWidget3.m40750t() != null && this.f2570b.mo40659a(ConstraintAnchor.Type.CENTER).f2313d == null) {
                        m40578a(this.f2576h, this.f2570b.m40750t().f2370f.f2576h, this.f2570b.m40820B());
                        m40578a(this.f2577i, this.f2576h, this.f2573e.f2540g);
                        return;
                    } else {
                        return;
                    }
                } else if (constraintWidget2.m40817E()) {
                    this.f2576h.f2539f = this.f2570b.f2347M[0].m40835a();
                    this.f2577i.f2539f = -this.f2570b.f2347M[1].m40835a();
                    return;
                } else {
                    DependencyNode a3 = m40582a(this.f2570b.f2347M[0]);
                    if (a3 != null) {
                        m40578a(this.f2576h, a3, this.f2570b.f2347M[0].m40835a());
                    }
                    DependencyNode a4 = m40582a(this.f2570b.f2347M[1]);
                    if (a4 != null) {
                        m40578a(this.f2577i, a4, -this.f2570b.f2347M[1].m40835a());
                    }
                    this.f2576h.f2535b = true;
                    this.f2577i.f2535b = true;
                    return;
                }
            }
        }
        if (this.f2572d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget4 = this.f2570b;
            int i = constraintWidget4.f2384m;
            if (i == 2) {
                ConstraintWidget t3 = constraintWidget4.m40750t();
                if (t3 != null) {
                    DimensionDependency dimensionDependency = t3.f2372g.f2573e;
                    this.f2573e.f2545l.add(dimensionDependency);
                    dimensionDependency.f2544k.add(this.f2573e);
                    DimensionDependency dimensionDependency2 = this.f2573e;
                    dimensionDependency2.f2535b = true;
                    dimensionDependency2.f2544k.add(this.f2576h);
                    this.f2573e.f2544k.add(this.f2577i);
                }
            } else if (i == 3) {
                if (constraintWidget4.f2386n == 3) {
                    this.f2576h.f2534a = this;
                    this.f2577i.f2534a = this;
                    VerticalWidgetRun verticalWidgetRun = constraintWidget4.f2372g;
                    verticalWidgetRun.f2576h.f2534a = this;
                    verticalWidgetRun.f2577i.f2534a = this;
                    this.f2573e.f2534a = this;
                    if (constraintWidget4.m40815G()) {
                        this.f2573e.f2545l.add(this.f2570b.f2372g.f2573e);
                        this.f2570b.f2372g.f2573e.f2544k.add(this.f2573e);
                        VerticalWidgetRun verticalWidgetRun2 = this.f2570b.f2372g;
                        verticalWidgetRun2.f2573e.f2534a = this;
                        this.f2573e.f2545l.add(verticalWidgetRun2.f2576h);
                        this.f2573e.f2545l.add(this.f2570b.f2372g.f2577i);
                        this.f2570b.f2372g.f2576h.f2544k.add(this.f2573e);
                        this.f2570b.f2372g.f2577i.f2544k.add(this.f2573e);
                    } else if (this.f2570b.m40817E()) {
                        this.f2570b.f2372g.f2573e.f2545l.add(this.f2573e);
                        this.f2573e.f2544k.add(this.f2570b.f2372g.f2573e);
                    } else {
                        this.f2570b.f2372g.f2573e.f2545l.add(this.f2573e);
                    }
                } else {
                    DimensionDependency dimensionDependency3 = constraintWidget4.f2372g.f2573e;
                    this.f2573e.f2545l.add(dimensionDependency3);
                    dimensionDependency3.f2544k.add(this.f2573e);
                    this.f2570b.f2372g.f2576h.f2544k.add(this.f2573e);
                    this.f2570b.f2372g.f2577i.f2544k.add(this.f2573e);
                    DimensionDependency dimensionDependency4 = this.f2573e;
                    dimensionDependency4.f2535b = true;
                    dimensionDependency4.f2544k.add(this.f2576h);
                    this.f2573e.f2544k.add(this.f2577i);
                    this.f2576h.f2545l.add(this.f2573e);
                    this.f2577i.f2545l.add(this.f2573e);
                }
            }
        }
        ConstraintWidget constraintWidget5 = this.f2570b;
        ConstraintAnchor[] constraintAnchorArr3 = constraintWidget5.f2347M;
        if (constraintAnchorArr3[0].f2313d == null || constraintAnchorArr3[1].f2313d == null) {
            ConstraintWidget constraintWidget6 = this.f2570b;
            ConstraintAnchor[] constraintAnchorArr4 = constraintWidget6.f2347M;
            if (constraintAnchorArr4[0].f2313d != null) {
                DependencyNode a5 = m40582a(constraintAnchorArr4[0]);
                if (a5 != null) {
                    m40578a(this.f2576h, a5, this.f2570b.f2347M[0].m40835a());
                    m40577a(this.f2577i, this.f2576h, 1, this.f2573e);
                }
            } else if (constraintAnchorArr4[1].f2313d != null) {
                DependencyNode a6 = m40582a(constraintAnchorArr4[1]);
                if (a6 != null) {
                    m40578a(this.f2577i, a6, -this.f2570b.f2347M[1].m40835a());
                    m40577a(this.f2576h, this.f2577i, -1, this.f2573e);
                }
            } else if (!(constraintWidget6 instanceof Helper) && constraintWidget6.m40750t() != null) {
                m40578a(this.f2576h, this.f2570b.m40750t().f2370f.f2576h, this.f2570b.m40820B());
                m40577a(this.f2577i, this.f2576h, 1, this.f2573e);
            }
        } else if (constraintWidget5.m40817E()) {
            this.f2576h.f2539f = this.f2570b.f2347M[0].m40835a();
            this.f2577i.f2539f = -this.f2570b.f2347M[1].m40835a();
        } else {
            DependencyNode a7 = m40582a(this.f2570b.f2347M[0]);
            DependencyNode a8 = m40582a(this.f2570b.f2347M[1]);
            a7.m40595b(this);
            a8.m40595b(this);
            this.f2578j = WidgetRun.RunType.CENTER;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: b */
    public void mo40576b() {
        DependencyNode dependencyNode = this.f2576h;
        if (dependencyNode.f2543j) {
            this.f2570b.m40753r(dependencyNode.f2540g);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: c */
    public void mo40573c() {
        this.f2571c = null;
        this.f2576h.m40596a();
        this.f2577i.m40596a();
        this.f2573e.m40596a();
        this.f2575g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: f */
    public boolean mo40569f() {
        return this.f2572d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f2570b.f2384m == 0;
    }

    /* renamed from: g */
    public void m40590g() {
        this.f2575g = false;
        this.f2576h.m40596a();
        this.f2576h.f2543j = false;
        this.f2577i.m40596a();
        this.f2577i.f2543j = false;
        this.f2573e.f2543j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f2570b.m40774h();
    }

    /* renamed from: a */
    public final void m40591a(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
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
        if (r14 != 1) goto L125;
     */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.Dependency
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo40580a(androidx.constraintlayout.solver.widgets.analyzer.Dependency r17) {
        /*
            Method dump skipped, instructions count: 1105
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.HorizontalWidgetRun.mo40580a(androidx.constraintlayout.solver.widgets.analyzer.Dependency):void");
    }
}
