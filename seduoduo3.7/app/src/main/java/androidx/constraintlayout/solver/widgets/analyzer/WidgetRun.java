package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* loaded from: classes.dex */
public abstract class WidgetRun implements Dependency {

    /* renamed from: a */
    public int f2569a;

    /* renamed from: b */
    public ConstraintWidget f2570b;

    /* renamed from: c */
    public RunGroup f2571c;

    /* renamed from: d */
    public ConstraintWidget.DimensionBehaviour f2572d;

    /* renamed from: e */
    public DimensionDependency f2573e = new DimensionDependency(this);

    /* renamed from: f */
    public int f2574f = 0;

    /* renamed from: g */
    public boolean f2575g = false;

    /* renamed from: h */
    public DependencyNode f2576h = new DependencyNode(this);

    /* renamed from: i */
    public DependencyNode f2577i = new DependencyNode(this);

    /* renamed from: j */
    public RunType f2578j = RunType.NONE;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.solver.widgets.analyzer.WidgetRun$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C02131 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2579a = new int[ConstraintAnchor.Type.values().length];

        static {
            try {
                f2579a[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2579a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2579a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2579a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2579a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes.dex */
    enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f2570b = constraintWidget;
    }

    /* renamed from: a */
    public final DependencyNode m40582a(ConstraintAnchor constraintAnchor) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f2313d;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f2311b;
        int i = C02131.f2579a[constraintAnchor2.f2312c.ordinal()];
        if (i == 1) {
            return constraintWidget.f2370f.f2576h;
        }
        if (i == 2) {
            return constraintWidget.f2370f.f2577i;
        }
        if (i == 3) {
            return constraintWidget.f2372g.f2576h;
        }
        if (i == 4) {
            return constraintWidget.f2372g.f2566k;
        }
        if (i != 5) {
            return null;
        }
        return constraintWidget.f2372g.f2577i;
    }

    /* renamed from: a */
    public abstract void mo40584a();

    @Override // androidx.constraintlayout.solver.widgets.analyzer.Dependency
    /* renamed from: a */
    public void mo40580a(Dependency dependency) {
    }

    /* renamed from: b */
    public abstract void mo40576b();

    /* renamed from: b */
    public final void m40575b(int i, int i2) {
        int i3;
        int i4 = this.f2569a;
        if (i4 == 0) {
            this.f2573e.mo40594a(m40583a(i2, i));
        } else if (i4 == 1) {
            this.f2573e.mo40594a(Math.min(m40583a(this.f2573e.f2555m, i), i2));
        } else if (i4 == 2) {
            ConstraintWidget t = this.f2570b.m40750t();
            if (t != null) {
                WidgetRun widgetRun = i == 0 ? t.f2370f : t.f2372g;
                if (widgetRun.f2573e.f2543j) {
                    this.f2573e.mo40594a(m40583a((int) ((widgetRun.f2573e.f2540g * (i == 0 ? this.f2570b.f2394r : this.f2570b.f2400u)) + 0.5f), i));
                }
            }
        } else if (i4 == 3) {
            ConstraintWidget constraintWidget = this.f2570b;
            HorizontalWidgetRun horizontalWidgetRun = constraintWidget.f2370f;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = horizontalWidgetRun.f2572d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviour == dimensionBehaviour2 && horizontalWidgetRun.f2569a == 3) {
                VerticalWidgetRun verticalWidgetRun = constraintWidget.f2372g;
                if (verticalWidgetRun.f2572d == dimensionBehaviour2 && verticalWidgetRun.f2569a == 3) {
                    return;
                }
            }
            WidgetRun widgetRun2 = i == 0 ? this.f2570b.f2372g : this.f2570b.f2370f;
            if (widgetRun2.f2573e.f2543j) {
                float i5 = this.f2570b.m40772i();
                if (i == 1) {
                    i3 = (int) ((widgetRun2.f2573e.f2540g / i5) + 0.5f);
                } else {
                    i3 = (int) ((i5 * widgetRun2.f2573e.f2540g) + 0.5f);
                }
                this.f2573e.mo40594a(i3);
            }
        }
    }

    /* renamed from: b */
    public void m40574b(Dependency dependency) {
    }

    /* renamed from: c */
    public abstract void mo40573c();

    /* renamed from: c */
    public void m40572c(Dependency dependency) {
    }

    /* renamed from: d */
    public long mo40571d() {
        DimensionDependency dimensionDependency = this.f2573e;
        if (dimensionDependency.f2543j) {
            return dimensionDependency.f2540g;
        }
        return 0L;
    }

    /* renamed from: e */
    public boolean m40570e() {
        return this.f2575g;
    }

    /* renamed from: f */
    public abstract boolean mo40569f();

    /* renamed from: a */
    public void m40579a(Dependency dependency, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        float f;
        DependencyNode a = m40582a(constraintAnchor);
        DependencyNode a2 = m40582a(constraintAnchor2);
        if (a.f2543j && a2.f2543j) {
            int a3 = a.f2540g + constraintAnchor.m40835a();
            int a4 = a2.f2540g - constraintAnchor2.m40835a();
            int i2 = a4 - a3;
            if (!this.f2573e.f2543j && this.f2572d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                m40575b(i, i2);
            }
            DimensionDependency dimensionDependency = this.f2573e;
            if (dimensionDependency.f2543j) {
                if (dimensionDependency.f2540g == i2) {
                    this.f2576h.mo40594a(a3);
                    this.f2577i.mo40594a(a4);
                    return;
                }
                if (i == 0) {
                    f = this.f2570b.m40766l();
                } else {
                    f = this.f2570b.m40748v();
                }
                if (a == a2) {
                    a3 = a.f2540g;
                    a4 = a2.f2540g;
                    f = 0.5f;
                }
                this.f2576h.mo40594a((int) (a3 + 0.5f + (((a4 - a3) - this.f2573e.f2540g) * f)));
                this.f2577i.mo40594a(this.f2576h.f2540g + this.f2573e.f2540g);
            }
        }
    }

    /* renamed from: a */
    public final int m40583a(int i, int i2) {
        int i3;
        if (i2 == 0) {
            ConstraintWidget constraintWidget = this.f2570b;
            int i4 = constraintWidget.f2392q;
            i3 = Math.max(constraintWidget.f2390p, i);
            if (i4 > 0) {
                i3 = Math.min(i4, i);
            }
            if (i3 == i) {
                return i;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f2570b;
            int i5 = constraintWidget2.f2398t;
            i3 = Math.max(constraintWidget2.f2396s, i);
            if (i5 > 0) {
                i3 = Math.min(i5, i);
            }
            if (i3 == i) {
                return i;
            }
        }
        return i3;
    }

    /* renamed from: a */
    public final DependencyNode m40581a(ConstraintAnchor constraintAnchor, int i) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f2313d;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f2311b;
        WidgetRun widgetRun = i == 0 ? constraintWidget.f2370f : constraintWidget.f2372g;
        int i2 = C02131.f2579a[constraintAnchor.f2313d.f2312c.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f2577i;
        }
        return widgetRun.f2576h;
    }

    /* renamed from: a */
    public final void m40578a(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i) {
        dependencyNode.f2545l.add(dependencyNode2);
        dependencyNode.f2539f = i;
        dependencyNode2.f2544k.add(dependencyNode);
    }

    /* renamed from: a */
    public final void m40577a(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i, DimensionDependency dimensionDependency) {
        dependencyNode.f2545l.add(dependencyNode2);
        dependencyNode.f2545l.add(this.f2573e);
        dependencyNode.f2541h = i;
        dependencyNode.f2542i = dimensionDependency;
        dependencyNode2.f2544k.add(dependencyNode);
        dimensionDependency.f2544k.add(dependencyNode);
    }
}
