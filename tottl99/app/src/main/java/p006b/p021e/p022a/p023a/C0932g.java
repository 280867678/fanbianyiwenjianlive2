package p006b.p021e.p022a.p023a;

import androidx.constraintlayout.motion.widget.AbstractanimationInterpolatorC0340o;

/* renamed from: b.e.a.a.g */
/* loaded from: classes.dex */
public class C0932g extends AbstractanimationInterpolatorC0340o {

    /* renamed from: a */
    private float f4982a;

    /* renamed from: b */
    private float f4983b;

    /* renamed from: c */
    private float f4984c;

    /* renamed from: d */
    private float f4985d;

    /* renamed from: e */
    private float f4986e;

    /* renamed from: f */
    private float f4987f;

    /* renamed from: g */
    private float f4988g;

    /* renamed from: h */
    private float f4989h;

    /* renamed from: i */
    private float f4990i;

    /* renamed from: j */
    private int f4991j;

    /* renamed from: k */
    private String f4992k;

    /* renamed from: l */
    private boolean f4993l = false;

    /* renamed from: m */
    private float f4994m;

    /* renamed from: n */
    private float f4995n;

    /* renamed from: b */
    private float m5220b(float f) {
        float f2 = this.f4985d;
        if (f <= f2) {
            float f3 = this.f4982a;
            return (f3 * f) + ((((this.f4983b - f3) * f) * f) / (f2 * 2.0f));
        }
        int i = this.f4991j;
        if (i == 1) {
            return this.f4988g;
        }
        float f4 = f - f2;
        float f5 = this.f4986e;
        if (f4 < f5) {
            float f6 = this.f4988g;
            float f7 = this.f4983b;
            return f6 + (f7 * f4) + ((((this.f4984c - f7) * f4) * f4) / (f5 * 2.0f));
        } else if (i == 2) {
            return this.f4989h;
        } else {
            float f8 = f4 - f5;
            float f9 = this.f4987f;
            if (f8 >= f9) {
                return this.f4990i;
            }
            float f10 = this.f4989h;
            float f11 = this.f4984c;
            return (f10 + (f11 * f8)) - (((f11 * f8) * f8) / (f9 * 2.0f));
        }
    }

    /* renamed from: e */
    private void m5221e(float f, float f2, float f3, float f4, float f5) {
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        this.f4982a = f;
        float f6 = f / f3;
        float f7 = (f6 * f) / 2.0f;
        if (f < 0.0f) {
            float sqrt = (float) Math.sqrt((f2 - ((((-f) / f3) * f) / 2.0f)) * f3);
            if (sqrt < f4) {
                this.f4992k = "backward accelerate, decelerate";
                this.f4991j = 2;
                this.f4982a = f;
                this.f4983b = sqrt;
                this.f4984c = 0.0f;
                float f8 = (sqrt - f) / f3;
                this.f4985d = f8;
                this.f4986e = sqrt / f3;
                this.f4988g = ((f + sqrt) * f8) / 2.0f;
                this.f4989h = f2;
                this.f4990i = f2;
                return;
            }
            this.f4992k = "backward accelerate cruse decelerate";
            this.f4991j = 3;
            this.f4982a = f;
            this.f4983b = f4;
            this.f4984c = f4;
            float f9 = (f4 - f) / f3;
            this.f4985d = f9;
            float f10 = f4 / f3;
            this.f4987f = f10;
            float f11 = ((f + f4) * f9) / 2.0f;
            float f12 = (f10 * f4) / 2.0f;
            this.f4986e = ((f2 - f11) - f12) / f4;
            this.f4988g = f11;
            this.f4989h = f2 - f12;
            this.f4990i = f2;
        } else if (f7 >= f2) {
            this.f4992k = "hard stop";
            this.f4991j = 1;
            this.f4982a = f;
            this.f4983b = 0.0f;
            this.f4988g = f2;
            this.f4985d = (2.0f * f2) / f;
        } else {
            float f13 = f2 - f7;
            float f14 = f13 / f;
            if (f14 + f6 < f5) {
                this.f4992k = "cruse decelerate";
                this.f4991j = 2;
                this.f4982a = f;
                this.f4983b = f;
                this.f4984c = 0.0f;
                this.f4988g = f13;
                this.f4989h = f2;
                this.f4985d = f14;
                this.f4986e = f6;
                return;
            }
            float sqrt2 = (float) Math.sqrt((f3 * f2) + ((f * f) / 2.0f));
            float f15 = (sqrt2 - f) / f3;
            this.f4985d = f15;
            float f16 = sqrt2 / f3;
            this.f4986e = f16;
            if (sqrt2 < f4) {
                this.f4992k = "accelerate decelerate";
                this.f4991j = 2;
                this.f4982a = f;
                this.f4983b = sqrt2;
                this.f4984c = 0.0f;
                this.f4985d = f15;
                this.f4986e = f16;
                this.f4988g = ((f + sqrt2) * f15) / 2.0f;
                this.f4989h = f2;
                return;
            }
            this.f4992k = "accelerate cruse decelerate";
            this.f4991j = 3;
            this.f4982a = f;
            this.f4983b = f4;
            this.f4984c = f4;
            float f17 = (f4 - f) / f3;
            this.f4985d = f17;
            float f18 = f4 / f3;
            this.f4987f = f18;
            float f19 = ((f + f4) * f17) / 2.0f;
            float f20 = (f18 * f4) / 2.0f;
            this.f4986e = ((f2 - f19) - f20) / f4;
            this.f4988g = f19;
            this.f4989h = f2 - f20;
            this.f4990i = f2;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractanimationInterpolatorC0340o
    /* renamed from: a */
    public float mo2137a() {
        return this.f4993l ? -mo5440d(this.f4995n) : mo5440d(this.f4995n);
    }

    /* renamed from: c */
    public void mo5439c(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        C0932g c0932g;
        float f8;
        this.f4994m = f;
        boolean z = f > f2;
        this.f4993l = z;
        if (z) {
            f8 = -f3;
            f7 = f - f2;
            c0932g = this;
        } else {
            f7 = f2 - f;
            c0932g = this;
            f8 = f3;
        }
        c0932g.m5221e(f8, f7, f5, f6, f4);
    }

    /* renamed from: d */
    public float mo5440d(float f) {
        float f2 = this.f4985d;
        if (f <= f2) {
            float f3 = this.f4982a;
            return f3 + (((this.f4983b - f3) * f) / f2);
        }
        int i = this.f4991j;
        if (i == 1) {
            return 0.0f;
        }
        float f4 = f - f2;
        float f5 = this.f4986e;
        if (f4 < f5) {
            float f6 = this.f4983b;
            return f6 + (((this.f4984c - f6) * f4) / f5);
        } else if (i == 2) {
            return this.f4989h;
        } else {
            float f7 = f4 - f5;
            float f8 = this.f4987f;
            if (f7 >= f8) {
                return this.f4990i;
            }
            float f9 = this.f4984c;
            return f9 - ((f7 * f9) / f8);
        }
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float m5220b = m5220b(f);
        this.f4995n = f;
        return this.f4993l ? this.f4994m - m5220b : this.f4994m + m5220b;
    }
}
