package e.t.a.h.f.k.n.a.a.a.b.a;

/* compiled from: FTDanmaku.java */
/* loaded from: classes2.dex */
public class i extends d {
    public float K = 0.0f;
    public float L = -1.0f;
    public float[] M = null;
    public float N;
    public float O;
    public int P;

    public i(g gVar) {
        this.q = gVar;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public void a(m mVar, float f2, float f3) {
        f fVar = this.D;
        if (fVar != null) {
            long a2 = fVar.f13360a - a();
            if (a2 <= 0 || a2 >= this.q.f13364d) {
                a(false);
                this.L = -1.0f;
                this.K = mVar.getWidth();
            } else if (!s()) {
                this.K = b(mVar);
                this.L = f3;
                a(true);
            }
        }
    }

    public float b(m mVar) {
        if (this.P == mVar.getWidth() && this.O == this.o) {
            return this.N;
        }
        float width = (mVar.getWidth() - this.o) / 2.0f;
        this.P = mVar.getWidth();
        this.O = this.o;
        this.N = width;
        return width;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public float c() {
        return this.L + this.p;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public float f() {
        return this.K;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public float g() {
        return this.K + this.o;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public float j() {
        return this.L;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public int k() {
        return 5;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public float[] a(m mVar, long j) {
        if (!o()) {
            return null;
        }
        float b2 = b(mVar);
        if (this.M == null) {
            this.M = new float[4];
        }
        float[] fArr = this.M;
        fArr[0] = b2;
        float f2 = this.L;
        fArr[1] = f2;
        fArr[2] = b2 + this.o;
        fArr[3] = f2 + this.p;
        return fArr;
    }
}
