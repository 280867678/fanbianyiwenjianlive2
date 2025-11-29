package tencent.p559r8;

/* renamed from: tencent.r8.e */
/* loaded from: classes.dex */
public class CutCornerTreatment extends CornerTreatment {
    @Override // tencent.p559r8.CornerTreatment
    /* renamed from: a */
    public void mo3850a(C5082o oVar, float f, float f2, float f3) {
        oVar.m3829f(0.0f, f3 * f2, 180.0f, 180.0f - f);
        double d = f3;
        double d2 = f2;
        oVar.m3831d((float) (Math.sin(Math.toRadians(f)) * d * d2), (float) (Math.sin(Math.toRadians(90.0f - f)) * d * d2));
    }
}
