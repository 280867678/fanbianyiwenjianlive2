package tencent.p675v0;

import tencent.p675v0.DynamicAnimation;

/* renamed from: tencent.v0.e */
/* loaded from: classes.dex */
public final class SpringForce {

    /* renamed from: a */
    public double f21673a;

    /* renamed from: b */
    public double f21674b;

    /* renamed from: c */
    public boolean f21675c;

    /* renamed from: d */
    public double f21676d;

    /* renamed from: e */
    public double f21677e;

    /* renamed from: f */
    public double f21678f;

    /* renamed from: g */
    public double f21679g;

    /* renamed from: h */
    public double f21680h;

    /* renamed from: i */
    public double f21681i;

    /* renamed from: j */
    public final DynamicAnimation.C5704h f21682j;

    public SpringForce() {
        this.f21673a = Math.sqrt(1500.0d);
        this.f21674b = 0.5d;
        this.f21675c = false;
        this.f21681i = Double.MAX_VALUE;
        this.f21682j = new DynamicAnimation.C5704h();
    }

    /* renamed from: a */
    public SpringForce m2940a(float f) {
        if (f > 0.0f) {
            this.f21673a = Math.sqrt(f);
            this.f21675c = false;
            return this;
        }
        throw new IllegalArgumentException("Spring stiffness constant must be positive.");
    }

    /* renamed from: b */
    public DynamicAnimation.C5704h m2939b(double d, double d2, long j) {
        double d3;
        double d4;
        if (!this.f21675c) {
            if (this.f21681i != Double.MAX_VALUE) {
                double d5 = this.f21674b;
                if (d5 > 1.0d) {
                    double d6 = this.f21673a;
                    this.f21678f = (Math.sqrt((d5 * d5) - 1.0d) * d6) + ((-d5) * d6);
                    double d7 = this.f21674b;
                    double d8 = this.f21673a;
                    this.f21679g = ((-d7) * d8) - (Math.sqrt((d7 * d7) - 1.0d) * d8);
                } else if (d5 >= 0.0d && d5 < 1.0d) {
                    this.f21680h = Math.sqrt(1.0d - (d5 * d5)) * this.f21673a;
                }
                this.f21675c = true;
            } else {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
        }
        double d9 = j / 1000.0d;
        double d10 = d - this.f21681i;
        double d11 = this.f21674b;
        if (d11 > 1.0d) {
            double d12 = this.f21679g;
            double d13 = this.f21678f;
            double d14 = d10 - (((d12 * d10) - d2) / (d12 - d13));
            double d15 = ((d10 * d12) - d2) / (d12 - d13);
            d3 = (Math.pow(2.718281828459045d, this.f21678f * d9) * d15) + (Math.pow(2.718281828459045d, d12 * d9) * d14);
            double d16 = this.f21679g;
            double pow = Math.pow(2.718281828459045d, d16 * d9) * d14 * d16;
            double d17 = this.f21678f;
            d4 = (Math.pow(2.718281828459045d, d17 * d9) * d15 * d17) + pow;
        } else if (d11 == 1.0d) {
            double d18 = this.f21673a;
            double d19 = (d18 * d10) + d2;
            double d20 = (d19 * d9) + d10;
            d3 = Math.pow(2.718281828459045d, (-d18) * d9) * d20;
            double pow2 = Math.pow(2.718281828459045d, (-this.f21673a) * d9) * d20;
            double d21 = this.f21673a;
            d4 = (Math.pow(2.718281828459045d, (-d21) * d9) * d19) + (pow2 * (-d21));
        } else {
            double d22 = 1.0d / this.f21680h;
            double d23 = this.f21673a;
            double d24 = ((d11 * d23 * d10) + d2) * d22;
            double sin = ((Math.sin(this.f21680h * d9) * d24) + (Math.cos(this.f21680h * d9) * d10)) * Math.pow(2.718281828459045d, (-d11) * d23 * d9);
            double d25 = this.f21673a;
            double d26 = this.f21674b;
            double d27 = (-d25) * sin * d26;
            double pow3 = Math.pow(2.718281828459045d, (-d26) * d25 * d9);
            double d28 = this.f21680h;
            double d29 = (-d28) * d10;
            double d30 = this.f21680h;
            d4 = (((Math.cos(d30 * d9) * d24 * d30) + (Math.sin(d28 * d9) * d29)) * pow3) + d27;
            d3 = sin;
        }
        DynamicAnimation.C5704h hVar = this.f21682j;
        hVar.f21669a = (float) (d3 + this.f21681i);
        hVar.f21670b = (float) d4;
        return hVar;
    }

    public SpringForce(float f) {
        this.f21673a = Math.sqrt(1500.0d);
        this.f21674b = 0.5d;
        this.f21675c = false;
        this.f21681i = Double.MAX_VALUE;
        this.f21682j = new DynamicAnimation.C5704h();
        this.f21681i = f;
    }
}
