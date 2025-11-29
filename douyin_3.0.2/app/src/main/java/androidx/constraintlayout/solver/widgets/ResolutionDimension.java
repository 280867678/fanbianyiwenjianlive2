package androidx.constraintlayout.solver.widgets;

/* renamed from: androidx.constraintlayout.solver.widgets.m */
/* loaded from: classes.dex */
public class ResolutionDimension extends ResolutionNode {

    /* renamed from: a */
    float f2284a = 0.0f;

    @Override // androidx.constraintlayout.solver.widgets.ResolutionNode
    /* renamed from: b */
    public void mo36745b() {
        super.mo36745b();
        this.f2284a = 0.0f;
    }

    /* renamed from: a */
    public void m36750a(int i) {
        if (this.f2289r == 0 || this.f2284a != i) {
            this.f2284a = i;
            if (this.f2289r == 1) {
                m36744e();
            }
            m36742g();
        }
    }

    /* renamed from: c */
    public void m36749c() {
        this.f2289r = 2;
    }
}
