package tencent.p559r8;

/* renamed from: tencent.r8.i */
/* loaded from: classes.dex */
public final class OffsetEdgeTreatment extends EdgeTreatment {

    /* renamed from: a */
    public final EdgeTreatment f19659a;

    /* renamed from: b */
    public final float f19660b;

    public OffsetEdgeTreatment(EdgeTreatment fVar, float f) {
        this.f19659a = fVar;
        this.f19660b = f;
    }

    @Override // tencent.p559r8.EdgeTreatment
    /* renamed from: a */
    public boolean mo3852a() {
        return this.f19659a.mo3852a();
    }

    @Override // tencent.p559r8.EdgeTreatment
    /* renamed from: b */
    public void mo116b(float f, float f2, float f3, C5082o oVar) {
        this.f19659a.mo116b(f, f2 - this.f19660b, f3, oVar);
    }
}
