package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;

/* loaded from: classes.dex */
public class HelperReferences extends WidgetRun {
    public HelperReferences(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    /* renamed from: a */
    public final void m40592a(DependencyNode dependencyNode) {
        this.f2576h.f2544k.add(dependencyNode);
        dependencyNode.f2545l.add(this.f2576h);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: b */
    public void mo40576b() {
        ConstraintWidget constraintWidget = this.f2570b;
        if (constraintWidget instanceof Barrier) {
            int K = ((Barrier) constraintWidget).m40846K();
            if (K == 0 || K == 1) {
                this.f2570b.m40753r(this.f2576h.f2540g);
            } else {
                this.f2570b.m40751s(this.f2576h.f2540g);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: c */
    public void mo40573c() {
        this.f2571c = null;
        this.f2576h.m40596a();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: f */
    public boolean mo40569f() {
        return false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: a */
    public void mo40584a() {
        ConstraintWidget constraintWidget = this.f2570b;
        if (constraintWidget instanceof Barrier) {
            this.f2576h.f2535b = true;
            Barrier barrier = (Barrier) constraintWidget;
            int K = barrier.m40846K();
            boolean J = barrier.m40847J();
            int i = 0;
            if (K == 0) {
                this.f2576h.f2538e = DependencyNode.Type.LEFT;
                while (i < barrier.f2493Ha) {
                    ConstraintWidget constraintWidget2 = barrier.f2492Ga[i];
                    if (J || constraintWidget2.m40744z() != 8) {
                        DependencyNode dependencyNode = constraintWidget2.f2370f.f2576h;
                        dependencyNode.f2544k.add(this.f2576h);
                        this.f2576h.f2545l.add(dependencyNode);
                    }
                    i++;
                }
                m40592a(this.f2570b.f2370f.f2576h);
                m40592a(this.f2570b.f2370f.f2577i);
            } else if (K == 1) {
                this.f2576h.f2538e = DependencyNode.Type.RIGHT;
                while (i < barrier.f2493Ha) {
                    ConstraintWidget constraintWidget3 = barrier.f2492Ga[i];
                    if (J || constraintWidget3.m40744z() != 8) {
                        DependencyNode dependencyNode2 = constraintWidget3.f2370f.f2577i;
                        dependencyNode2.f2544k.add(this.f2576h);
                        this.f2576h.f2545l.add(dependencyNode2);
                    }
                    i++;
                }
                m40592a(this.f2570b.f2370f.f2576h);
                m40592a(this.f2570b.f2370f.f2577i);
            } else if (K == 2) {
                this.f2576h.f2538e = DependencyNode.Type.TOP;
                while (i < barrier.f2493Ha) {
                    ConstraintWidget constraintWidget4 = barrier.f2492Ga[i];
                    if (J || constraintWidget4.m40744z() != 8) {
                        DependencyNode dependencyNode3 = constraintWidget4.f2372g.f2576h;
                        dependencyNode3.f2544k.add(this.f2576h);
                        this.f2576h.f2545l.add(dependencyNode3);
                    }
                    i++;
                }
                m40592a(this.f2570b.f2372g.f2576h);
                m40592a(this.f2570b.f2372g.f2577i);
            } else if (K == 3) {
                this.f2576h.f2538e = DependencyNode.Type.BOTTOM;
                while (i < barrier.f2493Ha) {
                    ConstraintWidget constraintWidget5 = barrier.f2492Ga[i];
                    if (J || constraintWidget5.m40744z() != 8) {
                        DependencyNode dependencyNode4 = constraintWidget5.f2372g.f2577i;
                        dependencyNode4.f2544k.add(this.f2576h);
                        this.f2576h.f2545l.add(dependencyNode4);
                    }
                    i++;
                }
                m40592a(this.f2570b.f2372g.f2576h);
                m40592a(this.f2570b.f2372g.f2577i);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.Dependency
    /* renamed from: a */
    public void mo40580a(Dependency dependency) {
        Barrier barrier = (Barrier) this.f2570b;
        int K = barrier.m40846K();
        int i = -1;
        int i2 = 0;
        for (DependencyNode dependencyNode : this.f2576h.f2545l) {
            int i3 = dependencyNode.f2540g;
            if (i == -1 || i3 < i) {
                i = i3;
            }
            if (i2 < i3) {
                i2 = i3;
            }
        }
        if (K == 0 || K == 2) {
            this.f2576h.mo40594a(i + barrier.m40845L());
        } else {
            this.f2576h.mo40594a(i2 + barrier.m40845L());
        }
    }
}
