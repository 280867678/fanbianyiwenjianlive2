package e.a.a.d.b;

import com.yalantis.ucrop.view.CropImageView;

/* compiled from: R2LDanmaku.java */
/* loaded from: classes.dex */
public class q extends d {
    protected static final long S = 100;
    protected static final long T = 40;
    protected int O;
    protected float Q;
    protected long R;
    protected float M = CropImageView.DEFAULT_ASPECT_RATIO;
    protected float N = -1.0f;
    protected float[] P = null;

    public q(g gVar) {
        this.r = gVar;
    }

    @Override // e.a.a.d.b.d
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

    protected float b(n nVar, long j2) {
        long a2 = j2 - a();
        if (a2 >= this.r.f11224c) {
            return -this.p;
        }
        return nVar.getWidth() - (((float) a2) * this.Q);
    }

    @Override // e.a.a.d.b.d
    public float c() {
        return this.N + this.q;
    }

    @Override // e.a.a.d.b.d
    public float f() {
        return this.M;
    }

    @Override // e.a.a.d.b.d
    public float g() {
        return this.M + this.p;
    }

    @Override // e.a.a.d.b.d
    public float j() {
        return this.N;
    }

    @Override // e.a.a.d.b.d
    public int k() {
        return 1;
    }

    @Override // e.a.a.d.b.d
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

    @Override // e.a.a.d.b.d
    public void a(n nVar, boolean z) {
        super.a(nVar, z);
        this.O = (int) (nVar.getWidth() + this.p);
        this.Q = this.O / ((float) this.r.f11224c);
    }
}
