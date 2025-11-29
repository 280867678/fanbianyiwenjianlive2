package p006b.p045j.p046a;

import p006b.p045j.p046a.AbstractC1202b;

/* renamed from: b.j.a.e */
/* loaded from: classes.dex */
public final class C1223e {

    /* renamed from: a */
    double f5895a;

    /* renamed from: b */
    double f5896b;

    /* renamed from: c */
    private boolean f5897c;

    /* renamed from: d */
    private double f5898d;

    /* renamed from: e */
    private double f5899e;

    /* renamed from: f */
    private double f5900f;

    /* renamed from: g */
    private double f5901g;

    /* renamed from: h */
    private double f5902h;

    /* renamed from: i */
    private double f5903i;

    /* renamed from: j */
    private final AbstractC1202b.C1217o f5904j;

    public C1223e() {
        this.f5895a = Math.sqrt(1500.0d);
        this.f5896b = 0.5d;
        this.f5897c = false;
        this.f5903i = Double.MAX_VALUE;
        this.f5904j = new AbstractC1202b.C1217o();
    }

    public C1223e(float f) {
        this.f5895a = Math.sqrt(1500.0d);
        this.f5896b = 0.5d;
        this.f5897c = false;
        this.f5903i = Double.MAX_VALUE;
        this.f5904j = new AbstractC1202b.C1217o();
        this.f5903i = f;
    }

    /* renamed from: b */
    private void m22332b() {
        if (this.f5897c) {
            return;
        }
        if (this.f5903i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d = this.f5896b;
        if (d > 1.0d) {
            double d2 = this.f5895a;
            this.f5900f = ((-d) * d2) + (d2 * Math.sqrt((d * d) - 1.0d));
            double d3 = this.f5896b;
            double d4 = this.f5895a;
            this.f5901g = ((-d3) * d4) - (d4 * Math.sqrt((d3 * d3) - 1.0d));
        } else if (d >= 0.0d && d < 1.0d) {
            this.f5902h = this.f5895a * Math.sqrt(1.0d - (d * d));
        }
        this.f5897c = true;
    }

    /* renamed from: a */
    public float m22333a() {
        return (float) this.f5903i;
    }

    /* renamed from: c */
    public boolean m22331c(float f, float f2) {
        return ((double) Math.abs(f2)) < this.f5899e && ((double) Math.abs(f - m22333a())) < this.f5898d;
    }

    /* renamed from: d */
    public C1223e m22330d(float f) {
        if (f >= 0.0f) {
            this.f5896b = f;
            this.f5897c = false;
            return this;
        }
        throw new IllegalArgumentException("Damping ratio must be non-negative");
    }

    /* renamed from: e */
    public C1223e m22329e(float f) {
        this.f5903i = f;
        return this;
    }

    /* renamed from: f */
    public C1223e m22328f(float f) {
        if (f > 0.0f) {
            this.f5895a = Math.sqrt(f);
            this.f5897c = false;
            return this;
        }
        throw new IllegalArgumentException("Spring stiffness constant must be positive.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m22327g(double d) {
        double abs = Math.abs(d);
        this.f5898d = abs;
        this.f5899e = abs * 62.5d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public AbstractC1202b.C1217o m22326h(double d, double d2, long j) {
        double cos;
        double d3;
        m22332b();
        double d4 = j / 1000.0d;
        double d5 = d - this.f5903i;
        double d6 = this.f5896b;
        if (d6 > 1.0d) {
            double d7 = this.f5901g;
            double d8 = this.f5900f;
            double d9 = d5 - (((d7 * d5) - d2) / (d7 - d8));
            double d10 = ((d5 * d7) - d2) / (d7 - d8);
            d3 = (Math.pow(2.718281828459045d, d7 * d4) * d9) + (Math.pow(2.718281828459045d, this.f5900f * d4) * d10);
            double d11 = this.f5901g;
            double pow = d9 * d11 * Math.pow(2.718281828459045d, d11 * d4);
            double d12 = this.f5900f;
            cos = pow + (d10 * d12 * Math.pow(2.718281828459045d, d12 * d4));
        } else if (d6 == 1.0d) {
            double d13 = this.f5895a;
            double d14 = d2 + (d13 * d5);
            double d15 = d5 + (d14 * d4);
            d3 = Math.pow(2.718281828459045d, (-d13) * d4) * d15;
            double pow2 = d15 * Math.pow(2.718281828459045d, (-this.f5895a) * d4);
            double d16 = this.f5895a;
            cos = (d14 * Math.pow(2.718281828459045d, (-d16) * d4)) + (pow2 * (-d16));
        } else {
            double d17 = 1.0d / this.f5902h;
            double d18 = this.f5895a;
            double d19 = d17 * ((d6 * d18 * d5) + d2);
            double pow3 = Math.pow(2.718281828459045d, (-d6) * d18 * d4) * ((Math.cos(this.f5902h * d4) * d5) + (Math.sin(this.f5902h * d4) * d19));
            double d20 = this.f5895a;
            double d21 = this.f5896b;
            double d22 = (-d20) * pow3 * d21;
            double pow4 = Math.pow(2.718281828459045d, (-d21) * d20 * d4);
            double d23 = this.f5902h;
            double sin = (-d23) * d5 * Math.sin(d23 * d4);
            double d24 = this.f5902h;
            cos = d22 + (pow4 * (sin + (d19 * d24 * Math.cos(d24 * d4))));
            d3 = pow3;
        }
        AbstractC1202b.C1217o c1217o = this.f5904j;
        c1217o.f5889a = (float) (d3 + this.f5903i);
        c1217o.f5890b = (float) cos;
        return c1217o;
    }
}
