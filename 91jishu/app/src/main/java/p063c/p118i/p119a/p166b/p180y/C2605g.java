package p063c.p118i.p119a.p166b.p180y;

/* renamed from: c.i.a.b.y.g */
/* loaded from: classes.dex */
public final class C2605g extends C2604f {

    /* renamed from: a */
    private final float f11855a;

    public C2605g(float f) {
        this.f11855a = f - 0.001f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p063c.p118i.p119a.p166b.p180y.C2604f
    /* renamed from: a */
    public boolean mo16538a() {
        return true;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2604f
    /* renamed from: b */
    public void mo10321b(float f, float f2, float f3, C2622o c2622o) {
        float sqrt = (float) ((this.f11855a * Math.sqrt(2.0d)) / 2.0d);
        float sqrt2 = (float) Math.sqrt(Math.pow(this.f11855a, 2.0d) - Math.pow(sqrt, 2.0d));
        c2622o.m16444n(f2 - sqrt, ((float) (-((this.f11855a * Math.sqrt(2.0d)) - this.f11855a))) + sqrt2);
        c2622o.m16445m(f2, (float) (-((this.f11855a * Math.sqrt(2.0d)) - this.f11855a)));
        c2622o.m16445m(f2 + sqrt, ((float) (-((this.f11855a * Math.sqrt(2.0d)) - this.f11855a))) + sqrt2);
    }
}
