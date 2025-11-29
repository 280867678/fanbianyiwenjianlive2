package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class DependencyNode implements Dependency {

    /* renamed from: d */
    public WidgetRun f2537d;

    /* renamed from: f */
    public int f2539f;

    /* renamed from: g */
    public int f2540g;

    /* renamed from: a */
    public Dependency f2534a = null;

    /* renamed from: b */
    public boolean f2535b = false;

    /* renamed from: c */
    public boolean f2536c = false;

    /* renamed from: e */
    public Type f2538e = Type.UNKNOWN;

    /* renamed from: h */
    public int f2541h = 1;

    /* renamed from: i */
    public DimensionDependency f2542i = null;

    /* renamed from: j */
    public boolean f2543j = false;

    /* renamed from: k */
    public List<Dependency> f2544k = new ArrayList();

    /* renamed from: l */
    public List<DependencyNode> f2545l = new ArrayList();

    /* loaded from: classes.dex */
    enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.f2537d = widgetRun;
    }

    /* renamed from: a */
    public void mo40594a(int i) {
        if (!this.f2543j) {
            this.f2543j = true;
            this.f2540g = i;
            for (Dependency dependency : this.f2544k) {
                dependency.mo40580a(dependency);
            }
        }
    }

    /* renamed from: b */
    public void m40595b(Dependency dependency) {
        this.f2544k.add(dependency);
        if (this.f2543j) {
            dependency.mo40580a(dependency);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2537d.f2570b.m40774h());
        sb.append(":");
        sb.append(this.f2538e);
        sb.append("(");
        sb.append(this.f2543j ? Integer.valueOf(this.f2540g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f2545l.size());
        sb.append(":d=");
        sb.append(this.f2544k.size());
        sb.append(">");
        return sb.toString();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.Dependency
    /* renamed from: a */
    public void mo40580a(Dependency dependency) {
        for (DependencyNode dependencyNode : this.f2545l) {
            if (!dependencyNode.f2543j) {
                return;
            }
        }
        this.f2536c = true;
        Dependency dependency2 = this.f2534a;
        if (dependency2 != null) {
            dependency2.mo40580a(this);
        }
        if (this.f2535b) {
            this.f2537d.mo40580a(this);
            return;
        }
        DependencyNode dependencyNode2 = null;
        int i = 0;
        for (DependencyNode dependencyNode3 : this.f2545l) {
            if (!(dependencyNode3 instanceof DimensionDependency)) {
                i++;
                dependencyNode2 = dependencyNode3;
            }
        }
        if (dependencyNode2 != null && i == 1 && dependencyNode2.f2543j) {
            DimensionDependency dimensionDependency = this.f2542i;
            if (dimensionDependency != null) {
                if (dimensionDependency.f2543j) {
                    this.f2539f = this.f2541h * dimensionDependency.f2540g;
                } else {
                    return;
                }
            }
            mo40594a(dependencyNode2.f2540g + this.f2539f);
        }
        Dependency dependency3 = this.f2534a;
        if (dependency3 != null) {
            dependency3.mo40580a(this);
        }
    }

    /* renamed from: a */
    public void m40596a() {
        this.f2545l.clear();
        this.f2544k.clear();
        this.f2543j = false;
        this.f2540g = 0;
        this.f2536c = false;
        this.f2535b = false;
    }
}
