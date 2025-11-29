package e.a.a.d.b;

import com.yalantis.ucrop.view.CropImageView;

/* compiled from: FTDanmaku.java */
/* loaded from: classes.dex */
public class i extends d {
    private float M = CropImageView.DEFAULT_ASPECT_RATIO;
    protected float N = -1.0f;
    private float[] O = null;
    private float P;
    private float Q;
    private int R;

    public i(g gVar) {
        this.r = gVar;
    }

    @Override // e.a.a.d.b.d
    public void a(n nVar, float f2, float f3) {
        f fVar = this.E;
        if (fVar != null) {
            long a2 = fVar.f11220a - a();
            if (a2 <= 0 || a2 >= this.r.f11224c) {
                a(false);
                this.N = -1.0f;
                this.M = nVar.getWidth();
            } else if (!s()) {
                this.M = b(nVar);
                this.N = f3;
                a(true);
            }
        }
    }

    protected float b(n nVar) {
        if (this.R == nVar.getWidth() && this.Q == this.p) {
            return this.P;
        }
        float width = (nVar.getWidth() - this.p) / 2.0f;
        this.R = nVar.getWidth();
        this.Q = this.p;
        this.P = width;
        return width;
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
        return 5;
    }

    @Override // e.a.a.d.b.d
    public float[] a(n nVar, long j2) {
        if (!o()) {
            return null;
        }
        float b2 = b(nVar);
        if (this.O == null) {
            this.O = new float[4];
        }
        float[] fArr = this.O;
        fArr[0] = b2;
        float f2 = this.N;
        fArr[1] = f2;
        fArr[2] = b2 + this.p;
        fArr[3] = f2 + this.q;
        return fArr;
    }
}
