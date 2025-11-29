package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.Guideline;

/* loaded from: classes.dex */
public class GuidelineReference extends WidgetRun {
    public GuidelineReference(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.f2370f.mo40573c();
        constraintWidget.f2372g.mo40573c();
        this.f2574f = ((Guideline) constraintWidget).m40664J();
    }

    /* renamed from: a */
    public final void m40593a(DependencyNode dependencyNode) {
        this.f2576h.f2544k.add(dependencyNode);
        dependencyNode.f2545l.add(this.f2576h);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: b */
    public void mo40576b() {
        if (((Guideline) this.f2570b).m40664J() == 1) {
            this.f2570b.m40753r(this.f2576h.f2540g);
        } else {
            this.f2570b.m40751s(this.f2576h.f2540g);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: c */
    public void mo40573c() {
        this.f2576h.m40596a();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: f */
    public boolean mo40569f() {
        return false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.Dependency
    /* renamed from: a */
    public void mo40580a(Dependency dependency) {
        DependencyNode dependencyNode = this.f2576h;
        if (dependencyNode.f2536c && !dependencyNode.f2543j) {
            this.f2576h.mo40594a((int) ((dependencyNode.f2545l.get(0).f2540g * ((Guideline) this.f2570b).m40661M()) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: a */
    public void mo40584a() {
        Guideline guideline = (Guideline) this.f2570b;
        int K = guideline.m40663K();
        int L = guideline.m40662L();
        guideline.m40661M();
        if (guideline.m40664J() == 1) {
            if (K != -1) {
                this.f2576h.f2545l.add(this.f2570b.f2351Q.f2370f.f2576h);
                this.f2570b.f2351Q.f2370f.f2576h.f2544k.add(this.f2576h);
                this.f2576h.f2539f = K;
            } else if (L != -1) {
                this.f2576h.f2545l.add(this.f2570b.f2351Q.f2370f.f2577i);
                this.f2570b.f2351Q.f2370f.f2577i.f2544k.add(this.f2576h);
                this.f2576h.f2539f = -L;
            } else {
                DependencyNode dependencyNode = this.f2576h;
                dependencyNode.f2535b = true;
                dependencyNode.f2545l.add(this.f2570b.f2351Q.f2370f.f2577i);
                this.f2570b.f2351Q.f2370f.f2577i.f2544k.add(this.f2576h);
            }
            m40593a(this.f2570b.f2370f.f2576h);
            m40593a(this.f2570b.f2370f.f2577i);
            return;
        }
        if (K != -1) {
            this.f2576h.f2545l.add(this.f2570b.f2351Q.f2372g.f2576h);
            this.f2570b.f2351Q.f2372g.f2576h.f2544k.add(this.f2576h);
            this.f2576h.f2539f = K;
        } else if (L != -1) {
            this.f2576h.f2545l.add(this.f2570b.f2351Q.f2372g.f2577i);
            this.f2570b.f2351Q.f2372g.f2577i.f2544k.add(this.f2576h);
            this.f2576h.f2539f = -L;
        } else {
            DependencyNode dependencyNode2 = this.f2576h;
            dependencyNode2.f2535b = true;
            dependencyNode2.f2545l.add(this.f2570b.f2351Q.f2372g.f2577i);
            this.f2570b.f2351Q.f2372g.f2577i.f2544k.add(this.f2576h);
        }
        m40593a(this.f2570b.f2372g.f2576h);
        m40593a(this.f2570b.f2372g.f2577i);
    }
}
