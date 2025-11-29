package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;

/* loaded from: classes.dex */
public class VerticalWidgetRun extends WidgetRun {

    /* renamed from: k */
    public DependencyNode f2566k = new DependencyNode(this);

    /* renamed from: l */
    public DimensionDependency f2567l = null;

    /* renamed from: androidx.constraintlayout.solver.widgets.analyzer.VerticalWidgetRun$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C02121 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2568a = new int[WidgetRun.RunType.values().length];

        static {
            try {
                f2568a[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2568a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2568a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public VerticalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f2576h.f2538e = DependencyNode.Type.TOP;
        this.f2577i.f2538e = DependencyNode.Type.BOTTOM;
        this.f2566k.f2538e = DependencyNode.Type.BASELINE;
        this.f2574f = 1;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.Dependency
    /* renamed from: a */
    public void mo40580a(Dependency dependency) {
        DimensionDependency dimensionDependency;
        int i;
        float f;
        float f2;
        float f3;
        ConstraintWidget constraintWidget;
        int i2 = C02121.f2568a[this.f2578j.ordinal()];
        if (i2 == 1) {
            m40572c(dependency);
        } else if (i2 == 2) {
            m40574b(dependency);
        } else if (i2 == 3) {
            ConstraintWidget constraintWidget2 = this.f2570b;
            m40579a(dependency, constraintWidget2.f2339F, constraintWidget2.f2342H, 1);
            return;
        }
        DimensionDependency dimensionDependency2 = this.f2573e;
        if (dimensionDependency2.f2536c && !dimensionDependency2.f2543j && this.f2572d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f2570b;
            int i3 = constraintWidget3.f2386n;
            if (i3 == 2) {
                ConstraintWidget t = constraintWidget3.m40750t();
                if (t != null) {
                    if (t.f2372g.f2573e.f2543j) {
                        this.f2573e.mo40594a((int) ((dimensionDependency.f2540g * this.f2570b.f2400u) + 0.5f));
                    }
                }
            } else if (i3 == 3 && constraintWidget3.f2370f.f2573e.f2543j) {
                int j = constraintWidget3.m40770j();
                if (j == -1) {
                    ConstraintWidget constraintWidget4 = this.f2570b;
                    f3 = constraintWidget4.f2370f.f2573e.f2540g;
                    f2 = constraintWidget4.m40772i();
                } else if (j == 0) {
                    f = constraintWidget.f2370f.f2573e.f2540g * this.f2570b.m40772i();
                    i = (int) (f + 0.5f);
                    this.f2573e.mo40594a(i);
                } else if (j != 1) {
                    i = 0;
                    this.f2573e.mo40594a(i);
                } else {
                    ConstraintWidget constraintWidget5 = this.f2570b;
                    f3 = constraintWidget5.f2370f.f2573e.f2540g;
                    f2 = constraintWidget5.m40772i();
                }
                f = f3 / f2;
                i = (int) (f + 0.5f);
                this.f2573e.mo40594a(i);
            }
        }
        DependencyNode dependencyNode = this.f2576h;
        if (dependencyNode.f2536c) {
            DependencyNode dependencyNode2 = this.f2577i;
            if (dependencyNode2.f2536c) {
                if (!dependencyNode.f2543j || !dependencyNode2.f2543j || !this.f2573e.f2543j) {
                    if (!this.f2573e.f2543j && this.f2572d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        ConstraintWidget constraintWidget6 = this.f2570b;
                        if (constraintWidget6.f2384m == 0 && !constraintWidget6.m40815G()) {
                            int i4 = this.f2576h.f2545l.get(0).f2540g;
                            DependencyNode dependencyNode3 = this.f2576h;
                            int i5 = i4 + dependencyNode3.f2539f;
                            int i6 = this.f2577i.f2545l.get(0).f2540g + this.f2577i.f2539f;
                            dependencyNode3.mo40594a(i5);
                            this.f2577i.mo40594a(i6);
                            this.f2573e.mo40594a(i6 - i5);
                            return;
                        }
                    }
                    if (!this.f2573e.f2543j && this.f2572d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f2569a == 1 && this.f2576h.f2545l.size() > 0 && this.f2577i.f2545l.size() > 0) {
                        int i7 = (this.f2577i.f2545l.get(0).f2540g + this.f2577i.f2539f) - (this.f2576h.f2545l.get(0).f2540g + this.f2576h.f2539f);
                        DimensionDependency dimensionDependency3 = this.f2573e;
                        int i8 = dimensionDependency3.f2555m;
                        if (i7 < i8) {
                            dimensionDependency3.mo40594a(i7);
                        } else {
                            dimensionDependency3.mo40594a(i8);
                        }
                    }
                    if (this.f2573e.f2543j && this.f2576h.f2545l.size() > 0 && this.f2577i.f2545l.size() > 0) {
                        DependencyNode dependencyNode4 = this.f2576h.f2545l.get(0);
                        DependencyNode dependencyNode5 = this.f2577i.f2545l.get(0);
                        int i9 = dependencyNode4.f2540g + this.f2576h.f2539f;
                        int i10 = dependencyNode5.f2540g + this.f2577i.f2539f;
                        float v = this.f2570b.m40748v();
                        if (dependencyNode4 == dependencyNode5) {
                            i9 = dependencyNode4.f2540g;
                            i10 = dependencyNode5.f2540g;
                            v = 0.5f;
                        }
                        this.f2576h.mo40594a((int) (i9 + 0.5f + (((i10 - i9) - this.f2573e.f2540g) * v)));
                        this.f2577i.mo40594a(this.f2576h.f2540g + this.f2573e.f2540g);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: b */
    public void mo40576b() {
        DependencyNode dependencyNode = this.f2576h;
        if (dependencyNode.f2543j) {
            this.f2570b.m40751s(dependencyNode.f2540g);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: c */
    public void mo40573c() {
        this.f2571c = null;
        this.f2576h.m40596a();
        this.f2577i.m40596a();
        this.f2566k.m40596a();
        this.f2573e.m40596a();
        this.f2575g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: f */
    public boolean mo40569f() {
        return this.f2572d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f2570b.f2386n == 0;
    }

    /* renamed from: g */
    public void m40585g() {
        this.f2575g = false;
        this.f2576h.m40596a();
        this.f2576h.f2543j = false;
        this.f2577i.m40596a();
        this.f2577i.f2543j = false;
        this.f2566k.m40596a();
        this.f2566k.f2543j = false;
        this.f2573e.f2543j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f2570b.m40774h();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: a */
    public void mo40584a() {
        ConstraintWidget t;
        ConstraintWidget t2;
        ConstraintWidget constraintWidget = this.f2570b;
        if (constraintWidget.f2362b) {
            this.f2573e.mo40594a(constraintWidget.m40768k());
        }
        if (!this.f2573e.f2543j) {
            this.f2572d = this.f2570b.m40746x();
            if (this.f2570b.m40818D()) {
                this.f2567l = new BaselineDimensionDependency(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f2572d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (t2 = this.f2570b.m40750t()) != null && t2.m40746x() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int k = (t2.m40768k() - this.f2570b.f2339F.m40835a()) - this.f2570b.f2342H.m40835a();
                    m40578a(this.f2576h, t2.f2372g.f2576h, this.f2570b.f2339F.m40835a());
                    m40578a(this.f2577i, t2.f2372g.f2577i, -this.f2570b.f2342H.m40835a());
                    this.f2573e.mo40594a(k);
                    return;
                } else if (this.f2572d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f2573e.mo40594a(this.f2570b.m40768k());
                }
            }
        } else if (this.f2572d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (t = this.f2570b.m40750t()) != null && t.m40746x() == ConstraintWidget.DimensionBehaviour.FIXED) {
            m40578a(this.f2576h, t.f2372g.f2576h, this.f2570b.f2339F.m40835a());
            m40578a(this.f2577i, t.f2372g.f2577i, -this.f2570b.f2342H.m40835a());
            return;
        }
        if (this.f2573e.f2543j) {
            ConstraintWidget constraintWidget2 = this.f2570b;
            if (constraintWidget2.f2362b) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.f2347M;
                if (constraintAnchorArr[2].f2313d == null || constraintAnchorArr[3].f2313d == null) {
                    ConstraintWidget constraintWidget3 = this.f2570b;
                    ConstraintAnchor[] constraintAnchorArr2 = constraintWidget3.f2347M;
                    if (constraintAnchorArr2[2].f2313d != null) {
                        DependencyNode a = m40582a(constraintAnchorArr2[2]);
                        if (a != null) {
                            m40578a(this.f2576h, a, this.f2570b.f2347M[2].m40835a());
                            m40578a(this.f2577i, this.f2576h, this.f2573e.f2540g);
                            if (this.f2570b.m40818D()) {
                                m40578a(this.f2566k, this.f2576h, this.f2570b.m40780e());
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (constraintAnchorArr2[3].f2313d != null) {
                        DependencyNode a2 = m40582a(constraintAnchorArr2[3]);
                        if (a2 != null) {
                            m40578a(this.f2577i, a2, -this.f2570b.f2347M[3].m40835a());
                            m40578a(this.f2576h, this.f2577i, -this.f2573e.f2540g);
                        }
                        if (this.f2570b.m40818D()) {
                            m40578a(this.f2566k, this.f2576h, this.f2570b.m40780e());
                            return;
                        }
                        return;
                    } else if (constraintAnchorArr2[4].f2313d != null) {
                        DependencyNode a3 = m40582a(constraintAnchorArr2[4]);
                        if (a3 != null) {
                            m40578a(this.f2566k, a3, 0);
                            m40578a(this.f2576h, this.f2566k, -this.f2570b.m40780e());
                            m40578a(this.f2577i, this.f2576h, this.f2573e.f2540g);
                            return;
                        }
                        return;
                    } else if (!(constraintWidget3 instanceof Helper) && constraintWidget3.m40750t() != null && this.f2570b.mo40659a(ConstraintAnchor.Type.CENTER).f2313d == null) {
                        m40578a(this.f2576h, this.f2570b.m40750t().f2372g.f2576h, this.f2570b.m40819C());
                        m40578a(this.f2577i, this.f2576h, this.f2573e.f2540g);
                        if (this.f2570b.m40818D()) {
                            m40578a(this.f2566k, this.f2576h, this.f2570b.m40780e());
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else {
                    if (constraintWidget2.m40815G()) {
                        this.f2576h.f2539f = this.f2570b.f2347M[2].m40835a();
                        this.f2577i.f2539f = -this.f2570b.f2347M[3].m40835a();
                    } else {
                        DependencyNode a4 = m40582a(this.f2570b.f2347M[2]);
                        if (a4 != null) {
                            m40578a(this.f2576h, a4, this.f2570b.f2347M[2].m40835a());
                        }
                        DependencyNode a5 = m40582a(this.f2570b.f2347M[3]);
                        if (a5 != null) {
                            m40578a(this.f2577i, a5, -this.f2570b.f2347M[3].m40835a());
                        }
                        this.f2576h.f2535b = true;
                        this.f2577i.f2535b = true;
                    }
                    if (this.f2570b.m40818D()) {
                        m40578a(this.f2566k, this.f2576h, this.f2570b.m40780e());
                        return;
                    }
                    return;
                }
            }
        }
        if (this.f2573e.f2543j || this.f2572d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f2573e.m40595b(this);
        } else {
            ConstraintWidget constraintWidget4 = this.f2570b;
            int i = constraintWidget4.f2386n;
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
            } else if (i == 3 && !constraintWidget4.m40815G()) {
                ConstraintWidget constraintWidget5 = this.f2570b;
                if (constraintWidget5.f2384m != 3) {
                    DimensionDependency dimensionDependency3 = constraintWidget5.f2370f.f2573e;
                    this.f2573e.f2545l.add(dimensionDependency3);
                    dimensionDependency3.f2544k.add(this.f2573e);
                    DimensionDependency dimensionDependency4 = this.f2573e;
                    dimensionDependency4.f2535b = true;
                    dimensionDependency4.f2544k.add(this.f2576h);
                    this.f2573e.f2544k.add(this.f2577i);
                }
            }
        }
        ConstraintWidget constraintWidget6 = this.f2570b;
        ConstraintAnchor[] constraintAnchorArr3 = constraintWidget6.f2347M;
        if (constraintAnchorArr3[2].f2313d == null || constraintAnchorArr3[3].f2313d == null) {
            ConstraintWidget constraintWidget7 = this.f2570b;
            ConstraintAnchor[] constraintAnchorArr4 = constraintWidget7.f2347M;
            if (constraintAnchorArr4[2].f2313d != null) {
                DependencyNode a6 = m40582a(constraintAnchorArr4[2]);
                if (a6 != null) {
                    m40578a(this.f2576h, a6, this.f2570b.f2347M[2].m40835a());
                    m40577a(this.f2577i, this.f2576h, 1, this.f2573e);
                    if (this.f2570b.m40818D()) {
                        m40577a(this.f2566k, this.f2576h, 1, this.f2567l);
                    }
                    if (this.f2572d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f2570b.m40772i() > 0.0f) {
                        HorizontalWidgetRun horizontalWidgetRun = this.f2570b.f2370f;
                        if (horizontalWidgetRun.f2572d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                            horizontalWidgetRun.f2573e.f2544k.add(this.f2573e);
                            this.f2573e.f2545l.add(this.f2570b.f2370f.f2573e);
                            this.f2573e.f2534a = this;
                        }
                    }
                }
            } else if (constraintAnchorArr4[3].f2313d != null) {
                DependencyNode a7 = m40582a(constraintAnchorArr4[3]);
                if (a7 != null) {
                    m40578a(this.f2577i, a7, -this.f2570b.f2347M[3].m40835a());
                    m40577a(this.f2576h, this.f2577i, -1, this.f2573e);
                    if (this.f2570b.m40818D()) {
                        m40577a(this.f2566k, this.f2576h, 1, this.f2567l);
                    }
                }
            } else if (constraintAnchorArr4[4].f2313d != null) {
                DependencyNode a8 = m40582a(constraintAnchorArr4[4]);
                if (a8 != null) {
                    m40578a(this.f2566k, a8, 0);
                    m40577a(this.f2576h, this.f2566k, -1, this.f2567l);
                    m40577a(this.f2577i, this.f2576h, 1, this.f2573e);
                }
            } else if (!(constraintWidget7 instanceof Helper) && constraintWidget7.m40750t() != null) {
                m40578a(this.f2576h, this.f2570b.m40750t().f2372g.f2576h, this.f2570b.m40819C());
                m40577a(this.f2577i, this.f2576h, 1, this.f2573e);
                if (this.f2570b.m40818D()) {
                    m40577a(this.f2566k, this.f2576h, 1, this.f2567l);
                }
                if (this.f2572d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f2570b.m40772i() > 0.0f) {
                    HorizontalWidgetRun horizontalWidgetRun2 = this.f2570b.f2370f;
                    if (horizontalWidgetRun2.f2572d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        horizontalWidgetRun2.f2573e.f2544k.add(this.f2573e);
                        this.f2573e.f2545l.add(this.f2570b.f2370f.f2573e);
                        this.f2573e.f2534a = this;
                    }
                }
            }
        } else {
            if (constraintWidget6.m40815G()) {
                this.f2576h.f2539f = this.f2570b.f2347M[2].m40835a();
                this.f2577i.f2539f = -this.f2570b.f2347M[3].m40835a();
            } else {
                DependencyNode a9 = m40582a(this.f2570b.f2347M[2]);
                DependencyNode a10 = m40582a(this.f2570b.f2347M[3]);
                a9.m40595b(this);
                a10.m40595b(this);
                this.f2578j = WidgetRun.RunType.CENTER;
            }
            if (this.f2570b.m40818D()) {
                m40577a(this.f2566k, this.f2576h, 1, this.f2567l);
            }
        }
        if (this.f2573e.f2545l.size() == 0) {
            this.f2573e.f2536c = true;
        }
    }
}
