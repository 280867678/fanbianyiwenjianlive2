package master.flame.danmaku.danmaku.model;

/* renamed from: master.flame.danmaku.danmaku.model.i */
/* loaded from: classes.dex */
public class C19899i extends AbstractC19894d {

    /* renamed from: X */
    private float f60908X;

    /* renamed from: Y */
    private float f60909Y;

    /* renamed from: Z */
    private int f60910Z;

    /* renamed from: V */
    private float f60906V = 0.0f;

    /* renamed from: U */
    protected float f60905U = -1.0f;

    /* renamed from: W */
    private float[] f60907W = null;

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: o */
    public int mo8812o() {
        return 5;
    }

    public C19899i(C19897g gVar) {
        this.f60863B = gVar;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: a */
    public void mo8821a(AbstractC19910n nVar, float f, float f2) {
        if (this.f60875N != null) {
            long s = this.f60875N.f60900a - m8900s();
            if (s <= 0 || s >= this.f60863B.f60902a) {
                m8917a(false);
                this.f60905U = -1.0f;
                this.f60906V = nVar.mo8846e();
            } else if (!mo8898e()) {
                this.f60906V = m8892b(nVar);
                this.f60905U = f2;
                m8917a(true);
            }
        }
    }

    /* renamed from: b */
    protected float m8892b(AbstractC19910n nVar) {
        if (this.f60910Z == nVar.mo8846e() && this.f60909Y == this.f60899z) {
            return this.f60908X;
        }
        float e = (nVar.mo8846e() - this.f60899z) / 2.0f;
        this.f60910Z = nVar.mo8846e();
        this.f60909Y = this.f60899z;
        this.f60908X = e;
        return e;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: a */
    public float[] mo8820a(AbstractC19910n nVar, long j) {
        if (!m8916b()) {
            return null;
        }
        float b = m8892b(nVar);
        if (this.f60907W == null) {
            this.f60907W = new float[4];
        }
        float[] fArr = this.f60907W;
        fArr[0] = b;
        fArr[1] = this.f60905U;
        fArr[2] = b + this.f60899z;
        this.f60907W[3] = this.f60905U + this.f60862A;
        return this.f60907W;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: k */
    public float mo8816k() {
        return this.f60906V;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: l */
    public float mo8815l() {
        return this.f60905U;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: m */
    public float mo8814m() {
        return this.f60906V + this.f60899z;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: n */
    public float mo8813n() {
        return this.f60905U + this.f60862A;
    }
}
