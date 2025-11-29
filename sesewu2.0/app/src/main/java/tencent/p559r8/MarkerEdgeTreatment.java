package tencent.p559r8;

/* renamed from: tencent.r8.g */
/* loaded from: classes.dex */
public final class MarkerEdgeTreatment extends EdgeTreatment {

    /* renamed from: a */
    public final float f19612a;

    public MarkerEdgeTreatment(float f) {
        this.f19612a = f - 0.001f;
    }

    @Override // tencent.p559r8.EdgeTreatment
    /* renamed from: a */
    public boolean mo3852a() {
        return true;
    }

    @Override // tencent.p559r8.EdgeTreatment
    /* renamed from: b */
    public void mo116b(float f, float f2, float f3, C5082o oVar) {
        float sqrt = (float) ((Math.sqrt(2.0d) * this.f19612a) / 2.0d);
        float sqrt2 = (float) Math.sqrt(Math.pow(this.f19612a, 2.0d) - Math.pow(sqrt, 2.0d));
        oVar.m3830e(f2 - sqrt, ((float) (-((Math.sqrt(2.0d) * this.f19612a) - this.f19612a))) + sqrt2);
        oVar.m3831d(f2, (float) (-((Math.sqrt(2.0d) * this.f19612a) - this.f19612a)));
        oVar.m3831d(f2 + sqrt, ((float) (-((Math.sqrt(2.0d) * this.f19612a) - this.f19612a))) + sqrt2);
    }
}
