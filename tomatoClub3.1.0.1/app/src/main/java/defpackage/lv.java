package defpackage;

/* compiled from: FTDanmaku.java */
/* renamed from: lv  reason: default package */
/* loaded from: classes2.dex */
public class lv extends gv {
    private float K = 0.0f;
    protected float L = -1.0f;
    private float[] M = null;
    private float N;
    private float O;
    private int P;

    public lv(jv jvVar) {
        this.f273q = jvVar;
    }

    @Override // defpackage.gv
    public void a(pv pvVar, float f, float f2) {
        iv ivVar = this.D;
        if (ivVar != null) {
            long a = ivVar.a - a();
            if (a <= 0 || a >= this.f273q.c) {
                a(false);
                this.L = -1.0f;
                this.K = pvVar.getWidth();
            } else if (!s()) {
                this.K = b(pvVar);
                this.L = f2;
                a(true);
            }
        }
    }

    protected float b(pv pvVar) {
        if (this.P == pvVar.getWidth() && this.O == this.o) {
            return this.N;
        }
        float width = (pvVar.getWidth() - this.o) / 2.0f;
        this.P = pvVar.getWidth();
        this.O = this.o;
        this.N = width;
        return width;
    }

    @Override // defpackage.gv
    public float c() {
        return this.L + this.p;
    }

    @Override // defpackage.gv
    public float f() {
        return this.K;
    }

    @Override // defpackage.gv
    public float g() {
        return this.K + this.o;
    }

    @Override // defpackage.gv
    public float j() {
        return this.L;
    }

    @Override // defpackage.gv
    public int k() {
        return 5;
    }

    @Override // defpackage.gv
    public float[] a(pv pvVar, long j) {
        if (!o()) {
            return null;
        }
        float b = b(pvVar);
        if (this.M == null) {
            this.M = new float[4];
        }
        float[] fArr = this.M;
        fArr[0] = b;
        float f = this.L;
        fArr[1] = f;
        fArr[2] = b + this.o;
        fArr[3] = f + this.p;
        return fArr;
    }
}
