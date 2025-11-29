package tencent.p674v;

import tencent.p705w.MotionInterpolator;

/* renamed from: tencent.v.g */
/* loaded from: classes.dex */
public class StopLogic extends MotionInterpolator {

    /* renamed from: a */
    public float f21623a;

    /* renamed from: b */
    public float f21624b;

    /* renamed from: c */
    public float f21625c;

    /* renamed from: d */
    public float f21626d;

    /* renamed from: e */
    public float f21627e;

    /* renamed from: f */
    public float f21628f;

    /* renamed from: g */
    public float f21629g;

    /* renamed from: h */
    public float f21630h;

    /* renamed from: i */
    public float f21631i;

    /* renamed from: j */
    public int f21632j;

    /* renamed from: k */
    public boolean f21633k = false;

    /* renamed from: l */
    public float f21634l;

    /* renamed from: m */
    public float f21635m;

    @Override // tencent.p705w.MotionInterpolator
    /* renamed from: a */
    public float mo2013a() {
        return this.f21633k ? -m2958c(this.f21635m) : m2958c(this.f21635m);
    }

    /* renamed from: b */
    public void m2959b(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f21634l = f;
        boolean z = f > f2;
        this.f21633k = z;
        if (z) {
            m2957d(-f3, f - f2, f5, f6, f4);
        } else {
            m2957d(f3, f2 - f, f5, f6, f4);
        }
    }

    /* renamed from: c */
    public float m2958c(float f) {
        float f2;
        float f3;
        float f4 = this.f21626d;
        if (f <= f4) {
            f2 = this.f21623a;
            f3 = this.f21624b;
        } else {
            int i = this.f21632j;
            if (i == 1) {
                return 0.0f;
            }
            f -= f4;
            f4 = this.f21627e;
            if (f < f4) {
                f2 = this.f21624b;
                f3 = this.f21625c;
            } else if (i == 2) {
                return this.f21630h;
            } else {
                float f5 = f - f4;
                float f6 = this.f21628f;
                if (f5 >= f6) {
                    return this.f21631i;
                }
                float f7 = this.f21625c;
                return f7 - ((f5 * f7) / f6);
            }
        }
        return (((f3 - f2) * f) / f4) + f2;
    }

    /* renamed from: d */
    public final void m2957d(float f, float f2, float f3, float f4, float f5) {
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        this.f21623a = f;
        float f6 = f / f3;
        float f7 = (f6 * f) / 2.0f;
        if (f < 0.0f) {
            float sqrt = (float) Math.sqrt((f2 - ((((-f) / f3) * f) / 2.0f)) * f3);
            if (sqrt < f4) {
                this.f21632j = 2;
                this.f21623a = f;
                this.f21624b = sqrt;
                this.f21625c = 0.0f;
                float f8 = (sqrt - f) / f3;
                this.f21626d = f8;
                this.f21627e = sqrt / f3;
                this.f21629g = ((f + sqrt) * f8) / 2.0f;
                this.f21630h = f2;
                this.f21631i = f2;
                return;
            }
            this.f21632j = 3;
            this.f21623a = f;
            this.f21624b = f4;
            this.f21625c = f4;
            float f9 = (f4 - f) / f3;
            this.f21626d = f9;
            float f10 = f4 / f3;
            this.f21628f = f10;
            float f11 = ((f + f4) * f9) / 2.0f;
            float f12 = (f10 * f4) / 2.0f;
            this.f21627e = ((f2 - f11) - f12) / f4;
            this.f21629g = f11;
            this.f21630h = f2 - f12;
            this.f21631i = f2;
        } else if (f7 >= f2) {
            this.f21632j = 1;
            this.f21623a = f;
            this.f21624b = 0.0f;
            this.f21629g = f2;
            this.f21626d = (2.0f * f2) / f;
        } else {
            float f13 = f2 - f7;
            float f14 = f13 / f;
            if (f14 + f6 < f5) {
                this.f21632j = 2;
                this.f21623a = f;
                this.f21624b = f;
                this.f21625c = 0.0f;
                this.f21629g = f13;
                this.f21630h = f2;
                this.f21626d = f14;
                this.f21627e = f6;
                return;
            }
            float sqrt2 = (float) Math.sqrt(((f * f) / 2.0f) + (f3 * f2));
            float f15 = (sqrt2 - f) / f3;
            this.f21626d = f15;
            float f16 = sqrt2 / f3;
            this.f21627e = f16;
            if (sqrt2 < f4) {
                this.f21632j = 2;
                this.f21623a = f;
                this.f21624b = sqrt2;
                this.f21625c = 0.0f;
                this.f21626d = f15;
                this.f21627e = f16;
                this.f21629g = ((f + sqrt2) * f15) / 2.0f;
                this.f21630h = f2;
                return;
            }
            this.f21632j = 3;
            this.f21623a = f;
            this.f21624b = f4;
            this.f21625c = f4;
            float f17 = (f4 - f) / f3;
            this.f21626d = f17;
            float f18 = f4 / f3;
            this.f21628f = f18;
            float f19 = ((f + f4) * f17) / 2.0f;
            float f20 = (f18 * f4) / 2.0f;
            this.f21627e = ((f2 - f19) - f20) / f4;
            this.f21629g = f19;
            this.f21630h = f2 - f20;
            this.f21631i = f2;
        }
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float f2;
        float f3 = this.f21626d;
        if (f <= f3) {
            float f4 = this.f21623a;
            f2 = ((((this.f21624b - f4) * f) * f) / (f3 * 2.0f)) + (f4 * f);
        } else {
            int i = this.f21632j;
            if (i == 1) {
                f2 = this.f21629g;
            } else {
                float f5 = f - f3;
                float f6 = this.f21627e;
                if (f5 < f6) {
                    float f7 = this.f21629g;
                    float f8 = this.f21624b;
                    f2 = ((((this.f21625c - f8) * f5) * f5) / (f6 * 2.0f)) + (f8 * f5) + f7;
                } else if (i == 2) {
                    f2 = this.f21630h;
                } else {
                    float f9 = f5 - f6;
                    float f10 = this.f21628f;
                    if (f9 < f10) {
                        float f11 = this.f21630h;
                        float f12 = this.f21625c * f9;
                        f2 = (f11 + f12) - ((f12 * f9) / (f10 * 2.0f));
                    } else {
                        f2 = this.f21631i;
                    }
                }
            }
        }
        this.f21635m = f;
        return this.f21633k ? this.f21634l - f2 : this.f21634l + f2;
    }
}
