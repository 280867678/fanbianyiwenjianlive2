package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;

/* loaded from: classes.dex */
public class DimensionDependency extends DependencyNode {

    /* renamed from: m */
    public int f2555m;

    public DimensionDependency(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof HorizontalWidgetRun) {
            this.f2538e = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.f2538e = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.DependencyNode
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
}
