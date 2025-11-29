package p063c.p120j.p121a.p168b.p182y;

/* renamed from: c.j.a.b.y.g */
/* loaded from: classes.dex */
public final class C2629g extends C2628f {

    /* renamed from: a */
    private final float f11883a;

    public C2629g(float f) {
        this.f11883a = f - 0.001f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p063c.p120j.p121a.p168b.p182y.C2628f
    /* renamed from: a */
    public boolean mo17545a() {
        return true;
    }

    @Override // p063c.p120j.p121a.p168b.p182y.C2628f
    /* renamed from: b */
    public void mo11231b(float f, float f2, float f3, C2646o c2646o) {
        float sqrt = (float) ((this.f11883a * Math.sqrt(2.0d)) / 2.0d);
        float sqrt2 = (float) Math.sqrt(Math.pow(this.f11883a, 2.0d) - Math.pow(sqrt, 2.0d));
        c2646o.m17451n(f2 - sqrt, ((float) (-((this.f11883a * Math.sqrt(2.0d)) - this.f11883a))) + sqrt2);
        c2646o.m17452m(f2, (float) (-((this.f11883a * Math.sqrt(2.0d)) - this.f11883a)));
        c2646o.m17452m(f2 + sqrt, ((float) (-((this.f11883a * Math.sqrt(2.0d)) - this.f11883a))) + sqrt2);
    }
}
