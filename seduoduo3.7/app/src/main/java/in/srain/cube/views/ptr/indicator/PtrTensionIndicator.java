package in.srain.cube.views.ptr.indicator;

/* loaded from: classes2.dex */
public class PtrTensionIndicator extends PtrIndicator {

    /* renamed from: o */
    public float f35496o;

    /* renamed from: p */
    public float f35497p;

    /* renamed from: r */
    public float f35499r;

    /* renamed from: s */
    public int f35500s;

    /* renamed from: n */
    public float f35495n = 0.5f;

    /* renamed from: q */
    public float f35498q = 0.0f;

    /* renamed from: t */
    public float f35501t = -1.0f;

    @Override // in.srain.cube.views.ptr.indicator.PtrIndicator
    /* renamed from: a */
    public void mo5774a(float f, float f2, float f3, float f4) {
        float f5 = this.f35496o;
        if (f2 < f5) {
            super.mo5774a(f, f2, f3, f4);
            return;
        }
        float f6 = ((f2 - f5) * this.f35495n) + this.f35497p;
        float f7 = f6 / this.f35498q;
        if (f7 < 0.0f) {
            m5794c(f3, 0.0f);
            return;
        }
        this.f35499r = f7;
        float min = Math.min(1.0f, Math.abs(f7));
        float f8 = this.f35498q;
        double max = Math.max(0.0f, Math.min(f6 - f8, f8 * 2.0f) / this.f35498q) / 4.0f;
        float f9 = this.f35498q;
        m5794c(f, ((int) ((f9 * min) + (((((float) (max - Math.pow(max, 2.0d))) * 2.0f) * f9) / 2.0f))) - m5795c());
    }

    @Override // in.srain.cube.views.ptr.indicator.PtrIndicator
    /* renamed from: b */
    public void mo5773b(float f, float f2) {
        super.mo5773b(f, f2);
        this.f35496o = f2;
        this.f35497p = m5795c();
    }

    @Override // in.srain.cube.views.ptr.indicator.PtrIndicator
    /* renamed from: c */
    public void mo5772c(int i) {
        super.mo5772c(i);
        this.f35498q = (i * 4.0f) / 5.0f;
    }

    @Override // in.srain.cube.views.ptr.indicator.PtrIndicator
    /* renamed from: e */
    public int mo5771e() {
        return mo5770f();
    }

    @Override // in.srain.cube.views.ptr.indicator.PtrIndicator
    /* renamed from: f */
    public int mo5770f() {
        return (int) this.f35498q;
    }

    @Override // in.srain.cube.views.ptr.indicator.PtrIndicator
    /* renamed from: u */
    public void mo5769u() {
        super.mo5769u();
        this.f35500s = m5795c();
        this.f35501t = this.f35499r;
    }

    @Override // in.srain.cube.views.ptr.indicator.PtrIndicator
    /* renamed from: v */
    public void mo5768v() {
        this.f35500s = m5795c();
        this.f35501t = m5767x();
    }

    /* renamed from: x */
    public float m5767x() {
        if (m5776t()) {
            return this.f35499r;
        }
        float f = this.f35501t;
        if (f <= 0.0f) {
            return (m5795c() * 1.0f) / mo5771e();
        }
        return (f * m5795c()) / this.f35500s;
    }
}
