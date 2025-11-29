package defpackage;

/* compiled from: R2LDanmaku.java */
/* renamed from: sv  reason: default package */
/* loaded from: classes2.dex */
public class sv extends gv {
    protected int M;
    protected float O;
    protected float K = 0.0f;
    protected float L = -1.0f;
    protected float[] N = null;

    public sv(jv jvVar) {
        this.f273q = jvVar;
    }

    @Override // defpackage.gv
    public void a(pv pvVar, float f, float f2) {
        iv ivVar = this.D;
        if (ivVar != null) {
            long j = ivVar.a;
            long a = j - a();
            if (a > 0 && a < this.f273q.c) {
                this.K = b(pvVar, j);
                if (!s()) {
                    this.L = f2;
                    a(true);
                    return;
                }
                return;
            }
        }
        a(false);
    }

    protected float b(pv pvVar, long j) {
        long a = j - a();
        if (a >= this.f273q.c) {
            return -this.o;
        }
        return pvVar.getWidth() - (((float) a) * this.O);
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
        return 1;
    }

    @Override // defpackage.gv
    public float[] a(pv pvVar, long j) {
        if (!o()) {
            return null;
        }
        float b = b(pvVar, j);
        if (this.N == null) {
            this.N = new float[4];
        }
        float[] fArr = this.N;
        fArr[0] = b;
        float f = this.L;
        fArr[1] = f;
        fArr[2] = b + this.o;
        fArr[3] = f + this.p;
        return fArr;
    }

    @Override // defpackage.gv
    public void a(pv pvVar, boolean z) {
        super.a(pvVar, z);
        this.M = (int) (pvVar.getWidth() + this.o);
        this.O = this.M / ((float) this.f273q.c);
    }
}
