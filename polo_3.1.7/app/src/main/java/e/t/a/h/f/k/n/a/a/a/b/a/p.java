package e.t.a.h.f.k.n.a.a.a.b.a;

/* compiled from: R2LDanmaku.java */
/* loaded from: classes2.dex */
public class p extends d {
    public int M;
    public float O;
    public float K = 0.0f;
    public float L = -1.0f;
    public float[] N = null;

    public p(g gVar) {
        this.q = gVar;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public void a(m mVar, float f2, float f3) {
        f fVar = this.D;
        if (fVar != null) {
            long j = fVar.f13360a;
            long a2 = j - a();
            if (a2 > 0 && a2 < this.q.f13364d) {
                this.K = b(mVar, j);
                if (!s()) {
                    this.L = f3;
                    a(true);
                    return;
                }
                return;
            }
        }
        a(false);
    }

    public float b(m mVar, long j) {
        long a2 = j - a();
        if (a2 >= this.q.f13364d) {
            return -this.o;
        }
        return mVar.getWidth() - (((float) a2) * this.O);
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
        return 1;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public float[] a(m mVar, long j) {
        if (!o()) {
            return null;
        }
        float b2 = b(mVar, j);
        if (this.N == null) {
            this.N = new float[4];
        }
        float[] fArr = this.N;
        fArr[0] = b2;
        float f2 = this.L;
        fArr[1] = f2;
        fArr[2] = b2 + this.o;
        fArr[3] = f2 + this.p;
        return fArr;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public void a(m mVar, boolean z) {
        super.a(mVar, z);
        this.M = (int) (mVar.getWidth() + this.o);
        this.O = this.M / ((float) this.q.f13364d);
    }
}
