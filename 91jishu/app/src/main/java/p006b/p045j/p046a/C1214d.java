package p006b.p045j.p046a;

import p006b.p045j.p046a.AbstractC1194b;

/* renamed from: b.j.a.d */
/* loaded from: classes.dex */
public final class C1214d extends AbstractC1194b<C1214d> {

    /* renamed from: A */
    private C1215e f5907A = null;

    /* renamed from: B */
    private float f5908B = Float.MAX_VALUE;

    /* renamed from: C */
    private boolean f5909C = false;

    public <K> C1214d(K k, AbstractC1213c<K> abstractC1213c) {
        super(k, abstractC1213c);
    }

    /* renamed from: o */
    private void m21290o() {
        C1215e c1215e = this.f5907A;
        if (c1215e != null) {
            double m21288a = c1215e.m21288a();
            if (m21288a > this.f5898u) {
                throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
            }
            if (m21288a < this.f5899v) {
                throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
            }
            return;
        }
        throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    @Override // p006b.p045j.p046a.AbstractC1194b
    /* renamed from: j */
    public void mo21294j() {
        m21290o();
        this.f5907A.m21282g(m21330e());
        super.mo21294j();
    }

    @Override // p006b.p045j.p046a.AbstractC1194b
    /* renamed from: l */
    boolean mo21293l(long j) {
        C1215e c1215e;
        double d;
        double d2;
        long j2;
        if (this.f5909C) {
            float f = this.f5908B;
            if (f != Float.MAX_VALUE) {
                this.f5907A.m21284e(f);
                this.f5908B = Float.MAX_VALUE;
            }
            this.f5893p = this.f5907A.m21288a();
            this.f5892o = 0.0f;
            this.f5909C = false;
            return true;
        }
        if (this.f5908B != Float.MAX_VALUE) {
            this.f5907A.m21288a();
            j2 = j / 2;
            AbstractC1194b.C1209o m21281h = this.f5907A.m21281h(this.f5893p, this.f5892o, j2);
            this.f5907A.m21284e(this.f5908B);
            this.f5908B = Float.MAX_VALUE;
            c1215e = this.f5907A;
            d = m21281h.f5904a;
            d2 = m21281h.f5905b;
        } else {
            c1215e = this.f5907A;
            d = this.f5893p;
            d2 = this.f5892o;
            j2 = j;
        }
        AbstractC1194b.C1209o m21281h2 = c1215e.m21281h(d, d2, j2);
        this.f5893p = m21281h2.f5904a;
        this.f5892o = m21281h2.f5905b;
        float max = Math.max(this.f5893p, this.f5899v);
        this.f5893p = max;
        float min = Math.min(max, this.f5898u);
        this.f5893p = min;
        if (!m21291n(min, this.f5892o)) {
            return false;
        }
        this.f5893p = this.f5907A.m21288a();
        this.f5892o = 0.0f;
        return true;
    }

    /* renamed from: m */
    public void m21292m(float f) {
        if (m21329f()) {
            this.f5908B = f;
            return;
        }
        if (this.f5907A == null) {
            this.f5907A = new C1215e(f);
        }
        this.f5907A.m21284e(f);
        mo21294j();
    }

    /* renamed from: n */
    boolean m21291n(float f, float f2) {
        return this.f5907A.m21286c(f, f2);
    }

    /* renamed from: p */
    public C1214d m21289p(C1215e c1215e) {
        this.f5907A = c1215e;
        return this;
    }
}
