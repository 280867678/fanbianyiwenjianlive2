package p006b.p021e.p022a.p023a;

import androidx.constraintlayout.motion.widget.AbstractanimationInterpolatorC0351o;

/* renamed from: b.e.a.a.g */
/* loaded from: classes.dex */
public class C0958g extends AbstractanimationInterpolatorC0351o {

    /* renamed from: a */
    private float f4973a;

    /* renamed from: b */
    private float f4974b;

    /* renamed from: c */
    private float f4975c;

    /* renamed from: d */
    private float f4976d;

    /* renamed from: e */
    private float f4977e;

    /* renamed from: f */
    private float f4978f;

    /* renamed from: g */
    private float f4979g;

    /* renamed from: h */
    private float f4980h;

    /* renamed from: i */
    private float f4981i;

    /* renamed from: j */
    private int f4982j;

    /* renamed from: k */
    private String f4983k;

    /* renamed from: l */
    private boolean f4984l = false;

    /* renamed from: m */
    private float f4985m;

    /* renamed from: n */
    private float f4986n;

    /* renamed from: b */
    private float m23524b(float f) {
        float f2 = this.f4976d;
        if (f <= f2) {
            float f3 = this.f4973a;
            return (f3 * f) + ((((this.f4974b - f3) * f) * f) / (f2 * 2.0f));
        }
        int i = this.f4982j;
        if (i == 1) {
            return this.f4979g;
        }
        float f4 = f - f2;
        float f5 = this.f4977e;
        if (f4 < f5) {
            float f6 = this.f4979g;
            float f7 = this.f4974b;
            return f6 + (f7 * f4) + ((((this.f4975c - f7) * f4) * f4) / (f5 * 2.0f));
        } else if (i == 2) {
            return this.f4980h;
        } else {
            float f8 = f4 - f5;
            float f9 = this.f4978f;
            if (f8 >= f9) {
                return this.f4981i;
            }
            float f10 = this.f4980h;
            float f11 = this.f4975c;
            return (f10 + (f11 * f8)) - (((f11 * f8) * f8) / (f9 * 2.0f));
        }
    }

    /* renamed from: e */
    private void m23521e(float f, float f2, float f3, float f4, float f5) {
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        this.f4973a = f;
        float f6 = f / f3;
        float f7 = (f6 * f) / 2.0f;
        if (f < 0.0f) {
            float sqrt = (float) Math.sqrt((f2 - ((((-f) / f3) * f) / 2.0f)) * f3);
            if (sqrt < f4) {
                this.f4983k = "backward accelerate, decelerate";
                this.f4982j = 2;
                this.f4973a = f;
                this.f4974b = sqrt;
                this.f4975c = 0.0f;
                float f8 = (sqrt - f) / f3;
                this.f4976d = f8;
                this.f4977e = sqrt / f3;
                this.f4979g = ((f + sqrt) * f8) / 2.0f;
                this.f4980h = f2;
                this.f4981i = f2;
                return;
            }
            this.f4983k = "backward accelerate cruse decelerate";
            this.f4982j = 3;
            this.f4973a = f;
            this.f4974b = f4;
            this.f4975c = f4;
            float f9 = (f4 - f) / f3;
            this.f4976d = f9;
            float f10 = f4 / f3;
            this.f4978f = f10;
            float f11 = ((f + f4) * f9) / 2.0f;
            float f12 = (f10 * f4) / 2.0f;
            this.f4977e = ((f2 - f11) - f12) / f4;
            this.f4979g = f11;
            this.f4980h = f2 - f12;
            this.f4981i = f2;
        } else if (f7 >= f2) {
            this.f4983k = "hard stop";
            this.f4982j = 1;
            this.f4973a = f;
            this.f4974b = 0.0f;
            this.f4979g = f2;
            this.f4976d = (2.0f * f2) / f;
        } else {
            float f13 = f2 - f7;
            float f14 = f13 / f;
            if (f14 + f6 < f5) {
                this.f4983k = "cruse decelerate";
                this.f4982j = 2;
                this.f4973a = f;
                this.f4974b = f;
                this.f4975c = 0.0f;
                this.f4979g = f13;
                this.f4980h = f2;
                this.f4976d = f14;
                this.f4977e = f6;
                return;
            }
            float sqrt2 = (float) Math.sqrt((f3 * f2) + ((f * f) / 2.0f));
            float f15 = (sqrt2 - f) / f3;
            this.f4976d = f15;
            float f16 = sqrt2 / f3;
            this.f4977e = f16;
            if (sqrt2 < f4) {
                this.f4983k = "accelerate decelerate";
                this.f4982j = 2;
                this.f4973a = f;
                this.f4974b = sqrt2;
                this.f4975c = 0.0f;
                this.f4976d = f15;
                this.f4977e = f16;
                this.f4979g = ((f + sqrt2) * f15) / 2.0f;
                this.f4980h = f2;
                return;
            }
            this.f4983k = "accelerate cruse decelerate";
            this.f4982j = 3;
            this.f4973a = f;
            this.f4974b = f4;
            this.f4975c = f4;
            float f17 = (f4 - f) / f3;
            this.f4976d = f17;
            float f18 = f4 / f3;
            this.f4978f = f18;
            float f19 = ((f + f4) * f17) / 2.0f;
            float f20 = (f18 * f4) / 2.0f;
            this.f4977e = ((f2 - f19) - f20) / f4;
            this.f4979g = f19;
            this.f4980h = f2 - f20;
            this.f4981i = f2;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractanimationInterpolatorC0351o
    /* renamed from: a */
    public float mo23525a() {
        return this.f4984l ? -m23522d(this.f4986n) : m23522d(this.f4986n);
    }

    /* renamed from: c */
    public void m23523c(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        C0958g c0958g;
        float f8;
        this.f4985m = f;
        boolean z = f > f2;
        this.f4984l = z;
        if (z) {
            f8 = -f3;
            f7 = f - f2;
            c0958g = this;
        } else {
            f7 = f2 - f;
            c0958g = this;
            f8 = f3;
        }
        c0958g.m23521e(f8, f7, f5, f6, f4);
    }

    /* renamed from: d */
    public float m23522d(float f) {
        float f2 = this.f4976d;
        if (f <= f2) {
            float f3 = this.f4973a;
            return f3 + (((this.f4974b - f3) * f) / f2);
        }
        int i = this.f4982j;
        if (i == 1) {
            return 0.0f;
        }
        float f4 = f - f2;
        float f5 = this.f4977e;
        if (f4 < f5) {
            float f6 = this.f4974b;
            return f6 + (((this.f4975c - f6) * f4) / f5);
        } else if (i == 2) {
            return this.f4980h;
        } else {
            float f7 = f4 - f5;
            float f8 = this.f4978f;
            if (f7 >= f8) {
                return this.f4981i;
            }
            float f9 = this.f4975c;
            return f9 - ((f7 * f9) / f8);
        }
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float m23524b = m23524b(f);
        this.f4986n = f;
        return this.f4984l ? this.f4985m - m23524b : this.f4985m + m23524b;
    }
}
