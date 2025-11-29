package p063c.p118i.p119a.p166b.p180y;

/* renamed from: c.i.a.b.y.g */
/* loaded from: classes.dex */
public final class C2587g extends C2586f {

    /* renamed from: a */
    private final float f11849a;

    public C2587g(float f) {
        this.f11849a = f - 0.001f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p063c.p118i.p119a.p166b.p180y.C2586f
    /* renamed from: a */
    public boolean mo9283a() {
        return true;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2586f
    /* renamed from: b */
    public void mo9284b(float f, float f2, float f3, C2604o c2604o) {
        float sqrt = (float) ((this.f11849a * Math.sqrt(2.0d)) / 2.0d);
        float sqrt2 = (float) Math.sqrt(Math.pow(this.f11849a, 2.0d) - Math.pow(sqrt, 2.0d));
        c2604o.mo9394n(f2 - sqrt, ((float) (-((this.f11849a * Math.sqrt(2.0d)) - this.f11849a))) + sqrt2);
        c2604o.mo9393m(f2, (float) (-((this.f11849a * Math.sqrt(2.0d)) - this.f11849a)));
        c2604o.mo9393m(f2 + sqrt, ((float) (-((this.f11849a * Math.sqrt(2.0d)) - this.f11849a))) + sqrt2);
    }
}
