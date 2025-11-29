package p006b.p021e.p022a.p023a;

import androidx.constraintlayout.motion.widget.AbstractanimationInterpolatorC0351o;

/* renamed from: b.e.a.a.g */
/* loaded from: classes.dex */
public class C0950g extends AbstractanimationInterpolatorC0351o {

    /* renamed from: a */
    private float f4988a;

    /* renamed from: b */
    private float f4989b;

    /* renamed from: c */
    private float f4990c;

    /* renamed from: d */
    private float f4991d;

    /* renamed from: e */
    private float f4992e;

    /* renamed from: f */
    private float f4993f;

    /* renamed from: g */
    private float f4994g;

    /* renamed from: h */
    private float f4995h;

    /* renamed from: i */
    private float f4996i;

    /* renamed from: j */
    private int f4997j;

    /* renamed from: k */
    private String f4998k;

    /* renamed from: l */
    private boolean f4999l = false;

    /* renamed from: m */
    private float f5000m;

    /* renamed from: n */
    private float f5001n;

    /* renamed from: b */
    private float m22479b(float f) {
        float f2 = this.f4991d;
        if (f <= f2) {
            float f3 = this.f4988a;
            return (f3 * f) + ((((this.f4989b - f3) * f) * f) / (f2 * 2.0f));
        }
        int i = this.f4997j;
        if (i == 1) {
            return this.f4994g;
        }
        float f4 = f - f2;
        float f5 = this.f4992e;
        if (f4 < f5) {
            float f6 = this.f4994g;
            float f7 = this.f4989b;
            return f6 + (f7 * f4) + ((((this.f4990c - f7) * f4) * f4) / (f5 * 2.0f));
        } else if (i == 2) {
            return this.f4995h;
        } else {
            float f8 = f4 - f5;
            float f9 = this.f4993f;
            if (f8 >= f9) {
                return this.f4996i;
            }
            float f10 = this.f4995h;
            float f11 = this.f4990c;
            return (f10 + (f11 * f8)) - (((f11 * f8) * f8) / (f9 * 2.0f));
        }
    }

    /* renamed from: e */
    private void m22476e(float f, float f2, float f3, float f4, float f5) {
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        this.f4988a = f;
        float f6 = f / f3;
        float f7 = (f6 * f) / 2.0f;
        if (f < 0.0f) {
            float sqrt = (float) Math.sqrt((f2 - ((((-f) / f3) * f) / 2.0f)) * f3);
            if (sqrt < f4) {
                this.f4998k = "backward accelerate, decelerate";
                this.f4997j = 2;
                this.f4988a = f;
                this.f4989b = sqrt;
                this.f4990c = 0.0f;
                float f8 = (sqrt - f) / f3;
                this.f4991d = f8;
                this.f4992e = sqrt / f3;
                this.f4994g = ((f + sqrt) * f8) / 2.0f;
                this.f4995h = f2;
                this.f4996i = f2;
                return;
            }
            this.f4998k = "backward accelerate cruse decelerate";
            this.f4997j = 3;
            this.f4988a = f;
            this.f4989b = f4;
            this.f4990c = f4;
            float f9 = (f4 - f) / f3;
            this.f4991d = f9;
            float f10 = f4 / f3;
            this.f4993f = f10;
            float f11 = ((f + f4) * f9) / 2.0f;
            float f12 = (f10 * f4) / 2.0f;
            this.f4992e = ((f2 - f11) - f12) / f4;
            this.f4994g = f11;
            this.f4995h = f2 - f12;
            this.f4996i = f2;
        } else if (f7 >= f2) {
            this.f4998k = "hard stop";
            this.f4997j = 1;
            this.f4988a = f;
            this.f4989b = 0.0f;
            this.f4994g = f2;
            this.f4991d = (2.0f * f2) / f;
        } else {
            float f13 = f2 - f7;
            float f14 = f13 / f;
            if (f14 + f6 < f5) {
                this.f4998k = "cruse decelerate";
                this.f4997j = 2;
                this.f4988a = f;
                this.f4989b = f;
                this.f4990c = 0.0f;
                this.f4994g = f13;
                this.f4995h = f2;
                this.f4991d = f14;
                this.f4992e = f6;
                return;
            }
            float sqrt2 = (float) Math.sqrt((f3 * f2) + ((f * f) / 2.0f));
            float f15 = (sqrt2 - f) / f3;
            this.f4991d = f15;
            float f16 = sqrt2 / f3;
            this.f4992e = f16;
            if (sqrt2 < f4) {
                this.f4998k = "accelerate decelerate";
                this.f4997j = 2;
                this.f4988a = f;
                this.f4989b = sqrt2;
                this.f4990c = 0.0f;
                this.f4991d = f15;
                this.f4992e = f16;
                this.f4994g = ((f + sqrt2) * f15) / 2.0f;
                this.f4995h = f2;
                return;
            }
            this.f4998k = "accelerate cruse decelerate";
            this.f4997j = 3;
            this.f4988a = f;
            this.f4989b = f4;
            this.f4990c = f4;
            float f17 = (f4 - f) / f3;
            this.f4991d = f17;
            float f18 = f4 / f3;
            this.f4993f = f18;
            float f19 = ((f + f4) * f17) / 2.0f;
            float f20 = (f18 * f4) / 2.0f;
            this.f4992e = ((f2 - f19) - f20) / f4;
            this.f4994g = f19;
            this.f4995h = f2 - f20;
            this.f4996i = f2;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractanimationInterpolatorC0351o
    /* renamed from: a */
    public float mo22480a() {
        return this.f4999l ? -m22477d(this.f5001n) : m22477d(this.f5001n);
    }

    /* renamed from: c */
    public void m22478c(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        C0950g c0950g;
        float f8;
        this.f5000m = f;
        boolean z = f > f2;
        this.f4999l = z;
        if (z) {
            f8 = -f3;
            f7 = f - f2;
            c0950g = this;
        } else {
            f7 = f2 - f;
            c0950g = this;
            f8 = f3;
        }
        c0950g.m22476e(f8, f7, f5, f6, f4);
    }

    /* renamed from: d */
    public float m22477d(float f) {
        float f2 = this.f4991d;
        if (f <= f2) {
            float f3 = this.f4988a;
            return f3 + (((this.f4989b - f3) * f) / f2);
        }
        int i = this.f4997j;
        if (i == 1) {
            return 0.0f;
        }
        float f4 = f - f2;
        float f5 = this.f4992e;
        if (f4 < f5) {
            float f6 = this.f4989b;
            return f6 + (((this.f4990c - f6) * f4) / f5);
        } else if (i == 2) {
            return this.f4995h;
        } else {
            float f7 = f4 - f5;
            float f8 = this.f4993f;
            if (f7 >= f8) {
                return this.f4996i;
            }
            float f9 = this.f4990c;
            return f9 - ((f7 * f9) / f8);
        }
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float m22479b = m22479b(f);
        this.f5001n = f;
        return this.f4999l ? this.f5000m - m22479b : this.f5000m + m22479b;
    }
}
