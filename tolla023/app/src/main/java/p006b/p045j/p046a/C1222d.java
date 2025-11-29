package p006b.p045j.p046a;

import p006b.p045j.p046a.AbstractC1202b;

/* renamed from: b.j.a.d */
/* loaded from: classes.dex */
public final class C1222d extends AbstractC1202b<C1222d> {

    /* renamed from: A */
    private C1223e f5892A = null;

    /* renamed from: B */
    private float f5893B = Float.MAX_VALUE;

    /* renamed from: C */
    private boolean f5894C = false;

    public <K> C1222d(K k, AbstractC1221c<K> abstractC1221c) {
        super(k, abstractC1221c);
    }

    /* renamed from: o */
    private void m22335o() {
        C1223e c1223e = this.f5892A;
        if (c1223e != null) {
            double m22333a = c1223e.m22333a();
            if (m22333a > this.f5883u) {
                throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
            }
            if (m22333a < this.f5884v) {
                throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
            }
            return;
        }
        throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    @Override // p006b.p045j.p046a.AbstractC1202b
    /* renamed from: j */
    public void mo22339j() {
        m22335o();
        this.f5892A.m22327g(m22375e());
        super.mo22339j();
    }

    @Override // p006b.p045j.p046a.AbstractC1202b
    /* renamed from: l */
    boolean mo22338l(long j) {
        C1223e c1223e;
        double d;
        double d2;
        long j2;
        if (this.f5894C) {
            float f = this.f5893B;
            if (f != Float.MAX_VALUE) {
                this.f5892A.m22329e(f);
                this.f5893B = Float.MAX_VALUE;
            }
            this.f5878p = this.f5892A.m22333a();
            this.f5877o = 0.0f;
            this.f5894C = false;
            return true;
        }
        if (this.f5893B != Float.MAX_VALUE) {
            this.f5892A.m22333a();
            j2 = j / 2;
            AbstractC1202b.C1217o m22326h = this.f5892A.m22326h(this.f5878p, this.f5877o, j2);
            this.f5892A.m22329e(this.f5893B);
            this.f5893B = Float.MAX_VALUE;
            c1223e = this.f5892A;
            d = m22326h.f5889a;
            d2 = m22326h.f5890b;
        } else {
            c1223e = this.f5892A;
            d = this.f5878p;
            d2 = this.f5877o;
            j2 = j;
        }
        AbstractC1202b.C1217o m22326h2 = c1223e.m22326h(d, d2, j2);
        this.f5878p = m22326h2.f5889a;
        this.f5877o = m22326h2.f5890b;
        float max = Math.max(this.f5878p, this.f5884v);
        this.f5878p = max;
        float min = Math.min(max, this.f5883u);
        this.f5878p = min;
        if (!m22336n(min, this.f5877o)) {
            return false;
        }
        this.f5878p = this.f5892A.m22333a();
        this.f5877o = 0.0f;
        return true;
    }

    /* renamed from: m */
    public void m22337m(float f) {
        if (m22374f()) {
            this.f5893B = f;
            return;
        }
        if (this.f5892A == null) {
            this.f5892A = new C1223e(f);
        }
        this.f5892A.m22329e(f);
        mo22339j();
    }

    /* renamed from: n */
    boolean m22336n(float f, float f2) {
        return this.f5892A.m22331c(f, f2);
    }

    /* renamed from: p */
    public C1222d m22334p(C1223e c1223e) {
        this.f5892A = c1223e;
        return this;
    }
}
