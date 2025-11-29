package tencent.p798z;

import tencent.p798z.DependencyNode;

/* renamed from: tencent.z.g */
/* loaded from: classes.dex */
public class DimensionDependency extends DependencyNode {

    /* renamed from: m */
    public int f26810m;

    public DimensionDependency(WidgetRun mVar) {
        super(mVar);
        if (mVar instanceof HorizontalWidgetRun) {
            this.f26793e = DependencyNode.EnumC7117a.HORIZONTAL_DIMENSION;
        } else {
            this.f26793e = DependencyNode.EnumC7117a.VERTICAL_DIMENSION;
        }
    }

    @Override // tencent.p798z.DependencyNode
    /* renamed from: c */
    public void mo461c(int i) {
        if (!this.f26798j) {
            this.f26798j = true;
            this.f26795g = i;
            for (AbstractC7116d dVar : this.f26799k) {
                dVar.mo453a(dVar);
            }
        }
    }
}
