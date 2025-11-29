package android.support.constraint.p012a.p013a;

/* renamed from: android.support.constraint.a.a.n */
/* loaded from: classes.dex */
public class ResolutionDimension extends ResolutionNode {

    /* renamed from: a */
    float f446a = 0.0f;

    @Override // android.support.constraint.p012a.p013a.ResolutionNode
    /* renamed from: b */
    public void mo25929b() {
        super.mo25929b();
        this.f446a = 0.0f;
    }

    /* renamed from: a */
    public void m25933a(int i) {
        if (this.f448i == 0 || this.f446a != i) {
            this.f446a = i;
            if (this.f448i == 1) {
                m25928e();
            }
            m25927f();
        }
    }

    /* renamed from: c */
    public void m25932c() {
        this.f448i = 2;
    }
}
