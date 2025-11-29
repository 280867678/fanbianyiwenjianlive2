package android.support.constraint.solver.widgets;

/* renamed from: android.support.constraint.solver.widgets.k */
/* loaded from: classes3.dex */
public class C0296k extends C0297l {

    /* renamed from: a */
    float f945a = 0.0f;

    @Override // android.support.constraint.solver.widgets.C0297l
    /* renamed from: b */
    public void mo71701b() {
        super.mo71701b();
        this.f945a = 0.0f;
    }

    /* renamed from: a */
    public void m71706a(int i) {
        if (this.f950r == 0 || this.f945a != i) {
            this.f945a = i;
            if (this.f950r == 1) {
                m71700e();
            }
            m71698g();
        }
    }

    /* renamed from: c */
    public void m71705c() {
        this.f950r = 2;
    }
}
