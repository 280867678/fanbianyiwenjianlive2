package p006b.p045j.p046a;

import p006b.p045j.p046a.AbstractC1194b;

/* renamed from: b.j.a.e */
/* loaded from: classes.dex */
public final class C1215e {

    /* renamed from: a */
    double f5910a;

    /* renamed from: b */
    double f5911b;

    /* renamed from: c */
    private boolean f5912c;

    /* renamed from: d */
    private double f5913d;

    /* renamed from: e */
    private double f5914e;

    /* renamed from: f */
    private double f5915f;

    /* renamed from: g */
    private double f5916g;

    /* renamed from: h */
    private double f5917h;

    /* renamed from: i */
    private double f5918i;

    /* renamed from: j */
    private final AbstractC1194b.C1209o f5919j;

    public C1215e() {
        this.f5910a = Math.sqrt(1500.0d);
        this.f5911b = 0.5d;
        this.f5912c = false;
        this.f5918i = Double.MAX_VALUE;
        this.f5919j = new AbstractC1194b.C1209o();
    }

    public C1215e(float f) {
        this.f5910a = Math.sqrt(1500.0d);
        this.f5911b = 0.5d;
        this.f5912c = false;
        this.f5918i = Double.MAX_VALUE;
        this.f5919j = new AbstractC1194b.C1209o();
        this.f5918i = f;
    }

    /* renamed from: b */
    private void m21287b() {
        if (this.f5912c) {
            return;
        }
        if (this.f5918i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d = this.f5911b;
        if (d > 1.0d) {
            double d2 = this.f5910a;
            this.f5915f = ((-d) * d2) + (d2 * Math.sqrt((d * d) - 1.0d));
            double d3 = this.f5911b;
            double d4 = this.f5910a;
            this.f5916g = ((-d3) * d4) - (d4 * Math.sqrt((d3 * d3) - 1.0d));
        } else if (d >= 0.0d && d < 1.0d) {
            this.f5917h = this.f5910a * Math.sqrt(1.0d - (d * d));
        }
        this.f5912c = true;
    }

    /* renamed from: a */
    public float m21288a() {
        return (float) this.f5918i;
    }

    /* renamed from: c */
    public boolean m21286c(float f, float f2) {
        return ((double) Math.abs(f2)) < this.f5914e && ((double) Math.abs(f - m21288a())) < this.f5913d;
    }

    /* renamed from: d */
    public C1215e m21285d(float f) {
        if (f >= 0.0f) {
            this.f5911b = f;
            this.f5912c = false;
            return this;
        }
        throw new IllegalArgumentException("Damping ratio must be non-negative");
    }

    /* renamed from: e */
    public C1215e m21284e(float f) {
        this.f5918i = f;
        return this;
    }

    /* renamed from: f */
    public C1215e m21283f(float f) {
        if (f > 0.0f) {
            this.f5910a = Math.sqrt(f);
            this.f5912c = false;
            return this;
        }
        throw new IllegalArgumentException("Spring stiffness constant must be positive.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m21282g(double d) {
        double abs = Math.abs(d);
        this.f5913d = abs;
        this.f5914e = abs * 62.5d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public AbstractC1194b.C1209o m21281h(double d, double d2, long j) {
        double cos;
        double d3;
        m21287b();
        double d4 = j / 1000.0d;
        double d5 = d - this.f5918i;
        double d6 = this.f5911b;
        if (d6 > 1.0d) {
            double d7 = this.f5916g;
            double d8 = this.f5915f;
            double d9 = d5 - (((d7 * d5) - d2) / (d7 - d8));
            double d10 = ((d5 * d7) - d2) / (d7 - d8);
            d3 = (Math.pow(2.718281828459045d, d7 * d4) * d9) + (Math.pow(2.718281828459045d, this.f5915f * d4) * d10);
            double d11 = this.f5916g;
            double pow = d9 * d11 * Math.pow(2.718281828459045d, d11 * d4);
            double d12 = this.f5915f;
            cos = pow + (d10 * d12 * Math.pow(2.718281828459045d, d12 * d4));
        } else if (d6 == 1.0d) {
            double d13 = this.f5910a;
            double d14 = d2 + (d13 * d5);
            double d15 = d5 + (d14 * d4);
            d3 = Math.pow(2.718281828459045d, (-d13) * d4) * d15;
            double pow2 = d15 * Math.pow(2.718281828459045d, (-this.f5910a) * d4);
            double d16 = this.f5910a;
            cos = (d14 * Math.pow(2.718281828459045d, (-d16) * d4)) + (pow2 * (-d16));
        } else {
            double d17 = 1.0d / this.f5917h;
            double d18 = this.f5910a;
            double d19 = d17 * ((d6 * d18 * d5) + d2);
            double pow3 = Math.pow(2.718281828459045d, (-d6) * d18 * d4) * ((Math.cos(this.f5917h * d4) * d5) + (Math.sin(this.f5917h * d4) * d19));
            double d20 = this.f5910a;
            double d21 = this.f5911b;
            double d22 = (-d20) * pow3 * d21;
            double pow4 = Math.pow(2.718281828459045d, (-d21) * d20 * d4);
            double d23 = this.f5917h;
            double sin = (-d23) * d5 * Math.sin(d23 * d4);
            double d24 = this.f5917h;
            cos = d22 + (pow4 * (sin + (d19 * d24 * Math.cos(d24 * d4))));
            d3 = pow3;
        }
        AbstractC1194b.C1209o c1209o = this.f5919j;
        c1209o.f5904a = (float) (d3 + this.f5918i);
        c1209o.f5905b = (float) cos;
        return c1209o;
    }
}
