package master.flame.danmaku.danmaku.model;

/* renamed from: master.flame.danmaku.danmaku.model.p */
/* loaded from: classes.dex */
public class C19912p extends C19913q {
    @Override // master.flame.danmaku.danmaku.model.C19913q, master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: o */
    public int mo8812o() {
        return 6;
    }

    public C19912p(C19897g gVar) {
        super(gVar);
    }

    @Override // master.flame.danmaku.danmaku.model.C19913q, master.flame.danmaku.danmaku.model.AbstractC19894d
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

    @Override // master.flame.danmaku.danmaku.model.C19913q, master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: a */
    public float[] mo8820a(AbstractC19910n nVar, long j) {
        if (!m8916b()) {
            return null;
        }
        float b = mo8825b(nVar, j);
        if (this.f60936Z == null) {
            this.f60936Z = new float[4];
        }
        this.f60936Z[0] = b;
        this.f60936Z[1] = this.f60934X;
        this.f60936Z[2] = b + this.f60899z;
        this.f60936Z[3] = this.f60934X + this.f60862A;
        return this.f60936Z;
    }

    @Override // master.flame.danmaku.danmaku.model.C19913q
    /* renamed from: b */
    protected float mo8825b(AbstractC19910n nVar, long j) {
        long s = j - m8900s();
        if (s >= this.f60863B.f60902a) {
            return nVar.mo8846e();
        }
        return (this.f60937aa * ((float) s)) - this.f60899z;
    }

    @Override // master.flame.danmaku.danmaku.model.C19913q, master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: k */
    public float mo8816k() {
        return this.f60933W;
    }

    @Override // master.flame.danmaku.danmaku.model.C19913q, master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: l */
    public float mo8815l() {
        return this.f60934X;
    }

    @Override // master.flame.danmaku.danmaku.model.C19913q, master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: m */
    public float mo8814m() {
        return this.f60933W + this.f60899z;
    }

    @Override // master.flame.danmaku.danmaku.model.C19913q, master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: n */
    public float mo8813n() {
        return this.f60934X + this.f60862A;
    }
}
