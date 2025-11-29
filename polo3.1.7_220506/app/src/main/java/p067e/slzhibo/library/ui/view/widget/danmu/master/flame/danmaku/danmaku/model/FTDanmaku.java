package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.i */
/* loaded from: classes2.dex */
public class FTDanmaku extends BaseDanmaku {

    /* renamed from: K */
    public float f19353K = 0.0f;

    /* renamed from: L */
    public float f19354L = -1.0f;

    /* renamed from: M */
    public float[] f19355M = null;

    /* renamed from: N */
    public float f19356N;

    /* renamed from: O */
    public float f19357O;

    /* renamed from: P */
    public int f19358P;

    public FTDanmaku(Duration gVar) {
        this.f19338q = gVar;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: a */
    public void mo2429a(IDisplayer mVar, float f, float f2) {
        DanmakuTimer fVar = this.f19315D;
        if (fVar != null) {
            long a = fVar.f19348a - m2474a();
            if (a <= 0 || a >= this.f19338q.f19352d) {
                m2469a(false);
                this.f19354L = -1.0f;
                this.f19353K = mVar.getWidth();
            } else if (!mo2451s()) {
                this.f19353K = m2445b(mVar);
                this.f19354L = f2;
                m2469a(true);
            }
        }
    }

    /* renamed from: b */
    public float m2445b(IDisplayer mVar) {
        if (this.f19358P == mVar.getWidth() && this.f19357O == this.f19336o) {
            return this.f19356N;
        }
        float width = (mVar.getWidth() - this.f19336o) / 2.0f;
        this.f19358P = mVar.getWidth();
        this.f19357O = this.f19336o;
        this.f19356N = width;
        return width;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: c */
    public float mo2424c() {
        return this.f19354L + this.f19337p;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: f */
    public float mo2423f() {
        return this.f19353K;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: g */
    public float mo2422g() {
        return this.f19353K + this.f19336o;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: j */
    public float mo2421j() {
        return this.f19354L;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: k */
    public int mo2420k() {
        return 5;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: a */
    public float[] mo2428a(IDisplayer mVar, long j) {
        if (!m2456o()) {
            return null;
        }
        float b = m2445b(mVar);
        if (this.f19355M == null) {
            this.f19355M = new float[4];
        }
        float[] fArr = this.f19355M;
        fArr[0] = b;
        float f = this.f19354L;
        fArr[1] = f;
        fArr[2] = b + this.f19336o;
        fArr[3] = f + this.f19337p;
        return fArr;
    }
}
