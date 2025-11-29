package master.flame.danmaku.danmaku.model;

/* renamed from: master.flame.danmaku.danmaku.model.q */
/* loaded from: classes.dex */
public class C19913q extends AbstractC19894d {

    /* renamed from: U */
    protected static final long f60931U = 100;

    /* renamed from: V */
    protected static final long f60932V = 40;

    /* renamed from: Y */
    protected int f60935Y;

    /* renamed from: aa */
    protected float f60937aa;

    /* renamed from: ab */
    protected long f60938ab;

    /* renamed from: W */
    protected float f60933W = 0.0f;

    /* renamed from: X */
    protected float f60934X = -1.0f;

    /* renamed from: Z */
    protected float[] f60936Z = null;

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: o */
    public int mo8812o() {
        return 1;
    }

    public C19913q(C19897g gVar) {
        this.f60863B = gVar;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: a */
    public void mo8821a(AbstractC19910n nVar, float f, float f2) {
        if (this.f60875N != null) {
            long j = this.f60875N.f60900a;
            long s = j - m8900s();
            if (s <= 0 || s >= this.f60863B.f60902a) {
                this.f60938ab = j;
            } else {
                this.f60933W = mo8825b(nVar, j);
                if (!mo8898e()) {
                    this.f60934X = f2;
                    m8917a(true);
                }
                this.f60938ab = j;
                return;
            }
        }
        m8917a(false);
    }

    /* renamed from: b */
    protected float mo8825b(AbstractC19910n nVar, long j) {
        long s = j - m8900s();
        if (s >= this.f60863B.f60902a) {
            return -this.f60899z;
        }
        return nVar.mo8846e() - (((float) s) * this.f60937aa);
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: a */
    public float[] mo8820a(AbstractC19910n nVar, long j) {
        if (!m8916b()) {
            return null;
        }
        float b = mo8825b(nVar, j);
        if (this.f60936Z == null) {
            this.f60936Z = new float[4];
        }
        float[] fArr = this.f60936Z;
        fArr[0] = b;
        fArr[1] = this.f60934X;
        fArr[2] = b + this.f60899z;
        this.f60936Z[3] = this.f60934X + this.f60862A;
        return this.f60936Z;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: k */
    public float mo8816k() {
        return this.f60933W;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: l */
    public float mo8815l() {
        return this.f60934X;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: m */
    public float mo8814m() {
        return this.f60933W + this.f60899z;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: n */
    public float mo8813n() {
        return this.f60934X + this.f60862A;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: a */
    public void mo8819a(AbstractC19910n nVar, boolean z) {
        super.mo8819a(nVar, z);
        this.f60935Y = (int) (nVar.mo8846e() + this.f60899z);
        this.f60937aa = this.f60935Y / ((float) this.f60863B.f60902a);
    }
}
