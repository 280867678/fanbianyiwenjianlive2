package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.o */
/* loaded from: classes2.dex */
public class L2RDanmaku extends R2LDanmaku {
    public L2RDanmaku(Duration gVar) {
        super(gVar);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.R2LDanmaku, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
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

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.R2LDanmaku
    /* renamed from: b */
    public float mo2433b(IDisplayer mVar, long j) {
        long a = j - m2474a();
        if (a >= this.f19338q.f19352d) {
            return mVar.getWidth();
        }
        return (this.f19370O * ((float) a)) - this.f19336o;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.R2LDanmaku, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: c */
    public float mo2424c() {
        return this.f19367L + this.f19337p;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.R2LDanmaku, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: f */
    public float mo2423f() {
        return this.f19366K;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.R2LDanmaku, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: g */
    public float mo2422g() {
        return this.f19366K + this.f19336o;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.R2LDanmaku, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: j */
    public float mo2421j() {
        return this.f19367L;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.R2LDanmaku, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: k */
    public int mo2420k() {
        return 6;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.R2LDanmaku, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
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
}
