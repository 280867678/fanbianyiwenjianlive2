package e.a.a.d.b;

/* compiled from: L2RDanmaku.java */
/* loaded from: classes.dex */
public class p extends q {
    public p(g gVar) {
        super(gVar);
    }

    @Override // e.a.a.d.b.q, e.a.a.d.b.d
    public void a(n nVar, float f2, float f3) {
        f fVar = this.E;
        if (fVar != null) {
            long j2 = fVar.f11220a;
            long a2 = j2 - a();
            if (a2 <= 0 || a2 >= this.r.f11224c) {
                this.R = j2;
            } else {
                this.M = b(nVar, j2);
                if (!s()) {
                    this.N = f3;
                    a(true);
                }
                this.R = j2;
                return;
            }
        }
        a(false);
    }

    @Override // e.a.a.d.b.q
    protected float b(n nVar, long j2) {
        long a2 = j2 - a();
        if (a2 >= this.r.f11224c) {
            return nVar.getWidth();
        }
        return (this.Q * ((float) a2)) - this.p;
    }

    @Override // e.a.a.d.b.q, e.a.a.d.b.d
    public float c() {
        return this.N + this.q;
    }

    @Override // e.a.a.d.b.q, e.a.a.d.b.d
    public float f() {
        return this.M;
    }

    @Override // e.a.a.d.b.q, e.a.a.d.b.d
    public float g() {
        return this.M + this.p;
    }

    @Override // e.a.a.d.b.q, e.a.a.d.b.d
    public float j() {
        return this.N;
    }

    @Override // e.a.a.d.b.q, e.a.a.d.b.d
    public int k() {
        return 6;
    }

    @Override // e.a.a.d.b.q, e.a.a.d.b.d
    public float[] a(n nVar, long j2) {
        if (!o()) {
            return null;
        }
        float b2 = b(nVar, j2);
        if (this.P == null) {
            this.P = new float[4];
        }
        float[] fArr = this.P;
        fArr[0] = b2;
        float f2 = this.N;
        fArr[1] = f2;
        fArr[2] = b2 + this.p;
        fArr[3] = f2 + this.q;
        return fArr;
    }
}
