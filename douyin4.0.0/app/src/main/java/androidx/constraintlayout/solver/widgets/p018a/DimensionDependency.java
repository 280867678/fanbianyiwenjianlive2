package androidx.constraintlayout.solver.widgets.p018a;

import androidx.constraintlayout.solver.widgets.p018a.DependencyNode;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.constraintlayout.solver.widgets.a.g */
/* loaded from: classes.dex */
public class DimensionDependency extends DependencyNode {

    /* renamed from: m */
    public int f3166m;

    public DimensionDependency(WidgetRun pVar) {
        super(pVar);
        if (pVar instanceof HorizontalWidgetRun) {
            this.f3149e = DependencyNode.EnumC0398a.HORIZONTAL_DIMENSION;
        } else {
            this.f3149e = DependencyNode.EnumC0398a.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.p018a.DependencyNode
    /* renamed from: a */
    public void mo40979a(int i) {
        if (!this.f3154j) {
            this.f3154j = true;
            this.f3151g = i;
            for (Dependency dVar : this.f3155k) {
                dVar.mo40932a(dVar);
            }
        }
    }
}
