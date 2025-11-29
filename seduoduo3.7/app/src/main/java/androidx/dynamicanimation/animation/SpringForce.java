package androidx.dynamicanimation.animation;

import androidx.annotation.FloatRange;
import androidx.dynamicanimation.animation.DynamicAnimation;

/* loaded from: classes.dex */
public final class SpringForce implements Force {

    /* renamed from: a */
    public double f4016a;

    /* renamed from: b */
    public double f4017b;

    /* renamed from: c */
    public boolean f4018c;

    /* renamed from: d */
    public double f4019d;

    /* renamed from: e */
    public double f4020e;

    /* renamed from: f */
    public double f4021f;

    /* renamed from: g */
    public double f4022g;

    /* renamed from: h */
    public double f4023h;

    /* renamed from: i */
    public double f4024i;

    /* renamed from: j */
    public final DynamicAnimation.MassState f4025j;

    public SpringForce() {
        this.f4016a = Math.sqrt(1500.0d);
        this.f4017b = 0.5d;
        this.f4018c = false;
        this.f4024i = Double.MAX_VALUE;
        this.f4025j = new DynamicAnimation.MassState();
    }

    /* renamed from: a */
    public SpringForce m38931a(@FloatRange(from = 0.0d) float f) {
        if (f >= 0.0f) {
            this.f4017b = f;
            this.f4018c = false;
            return this;
        }
        throw new IllegalArgumentException("Damping ratio must be non-negative");
    }

    /* renamed from: b */
    public SpringForce m38928b(float f) {
        this.f4024i = f;
        return this;
    }

    /* renamed from: c */
    public SpringForce m38927c(@FloatRange(from = 0.0d, fromInclusive = false) float f) {
        if (f > 0.0f) {
            this.f4016a = Math.sqrt(f);
            this.f4018c = false;
            return this;
        }
        throw new IllegalArgumentException("Spring stiffness constant must be positive.");
    }

    /* renamed from: b */
    public final void m38929b() {
        if (!this.f4018c) {
            if (this.f4024i != Double.MAX_VALUE) {
                double d = this.f4017b;
                if (d > 1.0d) {
                    double d2 = this.f4016a;
                    this.f4021f = ((-d) * d2) + (d2 * Math.sqrt((d * d) - 1.0d));
                    double d3 = this.f4017b;
                    double d4 = this.f4016a;
                    this.f4022g = ((-d3) * d4) - (d4 * Math.sqrt((d3 * d3) - 1.0d));
                } else if (d >= 0.0d && d < 1.0d) {
                    this.f4023h = this.f4016a * Math.sqrt(1.0d - (d * d));
                }
                this.f4018c = true;
                return;
            }
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
    }

    /* renamed from: a */
    public float m38934a() {
        return (float) this.f4024i;
    }

    /* renamed from: a */
    public boolean m38930a(float f, float f2) {
        return ((double) Math.abs(f2)) < this.f4020e && ((double) Math.abs(f - m38934a())) < this.f4019d;
    }

    public SpringForce(float f) {
        this.f4016a = Math.sqrt(1500.0d);
        this.f4017b = 0.5d;
        this.f4018c = false;
        this.f4024i = Double.MAX_VALUE;
        this.f4025j = new DynamicAnimation.MassState();
        this.f4024i = f;
    }

    /* renamed from: a */
    public DynamicAnimation.MassState m38932a(double d, double d2, long j) {
        double d3;
        double d4;
        m38929b();
        double d5 = j / 1000.0d;
        double d6 = d - this.f4024i;
        double d7 = this.f4017b;
        if (d7 > 1.0d) {
            double d8 = this.f4022g;
            double d9 = this.f4021f;
            double d10 = d6 - (((d8 * d6) - d2) / (d8 - d9));
            double d11 = ((d6 * d8) - d2) / (d8 - d9);
            d4 = (Math.pow(2.718281828459045d, d8 * d5) * d10) + (Math.pow(2.718281828459045d, this.f4021f * d5) * d11);
            double d12 = this.f4022g;
            double pow = d10 * d12 * Math.pow(2.718281828459045d, d12 * d5);
            double d13 = this.f4021f;
            d3 = pow + (d11 * d13 * Math.pow(2.718281828459045d, d13 * d5));
        } else if (d7 == 1.0d) {
            double d14 = this.f4016a;
            double d15 = d2 + (d14 * d6);
            double d16 = d6 + (d15 * d5);
            d4 = Math.pow(2.718281828459045d, (-d14) * d5) * d16;
            double pow2 = d16 * Math.pow(2.718281828459045d, (-this.f4016a) * d5);
            double d17 = this.f4016a;
            d3 = (d15 * Math.pow(2.718281828459045d, (-d17) * d5)) + (pow2 * (-d17));
        } else {
            double d18 = 1.0d / this.f4023h;
            double d19 = this.f4016a;
            double d20 = d18 * ((d7 * d19 * d6) + d2);
            double pow3 = Math.pow(2.718281828459045d, (-d7) * d19 * d5) * ((Math.cos(this.f4023h * d5) * d6) + (Math.sin(this.f4023h * d5) * d20));
            double d21 = this.f4016a;
            double d22 = this.f4017b;
            double d23 = (-d21) * pow3 * d22;
            double pow4 = Math.pow(2.718281828459045d, (-d22) * d21 * d5);
            double d24 = this.f4023h;
            double sin = (-d24) * d6 * Math.sin(d24 * d5);
            double d25 = this.f4023h;
            d3 = d23 + (pow4 * (sin + (d20 * d25 * Math.cos(d25 * d5))));
            d4 = pow3;
        }
        DynamicAnimation.MassState massState = this.f4025j;
        massState.f4004a = (float) (d4 + this.f4024i);
        massState.f4005b = (float) d3;
        return massState;
    }

    /* renamed from: a */
    public void m38933a(double d) {
        this.f4019d = Math.abs(d);
        this.f4020e = this.f4019d * 62.5d;
    }
}
