package p006b.p045j.p046a;

import p006b.p045j.p046a.AbstractC1176b;

/* renamed from: b.j.a.d */
/* loaded from: classes.dex */
public final class C1196d extends AbstractC1176b<C1196d> {

    /* renamed from: A */
    private C1197e f5901A = null;

    /* renamed from: B */
    private float f5902B = Float.MAX_VALUE;

    /* renamed from: C */
    private boolean f5903C = false;

    public <K> C1196d(K k, AbstractC1195c<K> abstractC1195c) {
        super(k, abstractC1195c);
    }

    /* renamed from: o */
    private void m6623o() {
        C1197e c1197e = this.f5901A;
        if (c1197e != null) {
            double mo6249a = c1197e.mo6249a();
            if (mo6249a > this.f5892u) {
                throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
            }
            if (mo6249a < this.f5893v) {
                throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
            }
            return;
        }
        throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    @Override // p006b.p045j.p046a.AbstractC1176b
    /* renamed from: j */
    public void mo6212j() {
        m6623o();
        this.f5901A.mo6254g(mo6208e());
        super.mo6212j();
    }

    @Override // p006b.p045j.p046a.AbstractC1176b
    /* renamed from: l */
    boolean mo6213l(long j) {
        C1197e c1197e;
        double d;
        double d2;
        long j2;
        if (this.f5903C) {
            float f = this.f5902B;
            if (f != Float.MAX_VALUE) {
                this.f5901A.mo6252e(f);
                this.f5902B = Float.MAX_VALUE;
            }
            this.f5887p = this.f5901A.mo6249a();
            this.f5886o = 0.0f;
            this.f5903C = false;
            return true;
        }
        if (this.f5902B != Float.MAX_VALUE) {
            this.f5901A.mo6249a();
            j2 = j / 2;
            AbstractC1176b.C1191o mo6255h = this.f5901A.mo6255h(this.f5887p, this.f5886o, j2);
            this.f5901A.mo6252e(this.f5902B);
            this.f5902B = Float.MAX_VALUE;
            c1197e = this.f5901A;
            d = mo6255h.f5898a;
            d2 = mo6255h.f5899b;
        } else {
            c1197e = this.f5901A;
            d = this.f5887p;
            d2 = this.f5886o;
            j2 = j;
        }
        AbstractC1176b.C1191o mo6255h2 = c1197e.mo6255h(d, d2, j2);
        this.f5887p = mo6255h2.f5898a;
        this.f5886o = mo6255h2.f5899b;
        float max = Math.max(this.f5887p, this.f5893v);
        this.f5887p = max;
        float min = Math.min(max, this.f5892u);
        this.f5887p = min;
        if (!mo6247n(min, this.f5886o)) {
            return false;
        }
        this.f5887p = this.f5901A.mo6249a();
        this.f5886o = 0.0f;
        return true;
    }

    /* renamed from: m */
    public void mo6246m(float f) {
        if (mo6209f()) {
            this.f5902B = f;
            return;
        }
        if (this.f5901A == null) {
            this.f5901A = new C1197e(f);
        }
        this.f5901A.mo6252e(f);
        mo6212j();
    }

    /* renamed from: n */
    boolean mo6247n(float f, float f2) {
        return this.f5901A.mo6250c(f, f2);
    }

    /* renamed from: p */
    public C1196d mo6248p(C1197e c1197e) {
        this.f5901A = c1197e;
        return this;
    }
}
