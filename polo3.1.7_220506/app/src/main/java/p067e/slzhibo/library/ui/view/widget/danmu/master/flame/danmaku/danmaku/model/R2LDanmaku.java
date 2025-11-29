package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.p */
/* loaded from: classes2.dex */
public class R2LDanmaku extends BaseDanmaku {

    /* renamed from: M */
    public int f19368M;

    /* renamed from: O */
    public float f19370O;

    /* renamed from: K */
    public float f19366K = 0.0f;

    /* renamed from: L */
    public float f19367L = -1.0f;

    /* renamed from: N */
    public float[] f19369N = null;

    public R2LDanmaku(Duration gVar) {
        this.f19338q = gVar;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: a */
    public void mo2429a(IDisplayer mVar, float f, float f2) {
        DanmakuTimer fVar = this.f19315D;
        if (fVar != null) {
            long j = fVar.f19348a;
            long a = j - m2474a();
            if (a > 0 && a < this.f19338q.f19352d) {
                this.f19366K = mo2433b(mVar, j);
                if (!mo2451s()) {
                    this.f19367L = f2;
                    m2469a(true);
                    return;
                }
                return;
            }
        }
        m2469a(false);
    }

    /* renamed from: b */
    public float mo2433b(IDisplayer mVar, long j) {
        long a = j - m2474a();
        if (a >= this.f19338q.f19352d) {
            return -this.f19336o;
        }
        return mVar.getWidth() - (((float) a) * this.f19370O);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: c */
    public float mo2424c() {
        return this.f19367L + this.f19337p;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: f */
    public float mo2423f() {
        return this.f19366K;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: g */
    public float mo2422g() {
        return this.f19366K + this.f19336o;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: j */
    public float mo2421j() {
        return this.f19367L;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: k */
    public int mo2420k() {
        return 1;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: a */
    public float[] mo2428a(IDisplayer mVar, long j) {
        if (!m2456o()) {
            return null;
        }
        float b = mo2433b(mVar, j);
        if (this.f19369N == null) {
            this.f19369N = new float[4];
        }
        float[] fArr = this.f19369N;
        fArr[0] = b;
        float f = this.f19367L;
        fArr[1] = f;
        fArr[2] = b + this.f19336o;
        fArr[3] = f + this.f19337p;
        return fArr;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: a */
    public void mo2427a(IDisplayer mVar, boolean z) {
        super.mo2427a(mVar, z);
        this.f19368M = (int) (mVar.getWidth() + this.f19336o);
        this.f19370O = this.f19368M / ((float) this.f19338q.f19352d);
    }
}
