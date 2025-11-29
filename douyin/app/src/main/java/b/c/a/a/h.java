package b.c.a.a;

import android.util.Log;
import androidx.constraintlayout.motion.widget.q;

/* compiled from: StopLogic.java */
/* loaded from: classes.dex */
public class h extends q {

    /* renamed from: a  reason: collision with root package name */
    private float f2478a;

    /* renamed from: b  reason: collision with root package name */
    private float f2479b;

    /* renamed from: c  reason: collision with root package name */
    private float f2480c;

    /* renamed from: d  reason: collision with root package name */
    private float f2481d;
    private float e;
    private float f;
    private float g;
    private float h;
    private float i;
    private int j;
    private String k;
    private boolean l = false;
    private float m;
    private float n;

    private float b(float f) {
        float f2 = this.f2481d;
        if (f <= f2) {
            float f3 = this.f2478a;
            return (f3 * f) + ((((this.f2479b - f3) * f) * f) / (f2 * 2.0f));
        }
        int i = this.j;
        if (i == 1) {
            return this.g;
        }
        float f4 = f - f2;
        float f5 = this.e;
        if (f4 < f5) {
            float f6 = this.g;
            float f7 = this.f2479b;
            return f6 + (f7 * f4) + ((((this.f2480c - f7) * f4) * f4) / (f5 * 2.0f));
        } else if (i == 2) {
            return this.h;
        } else {
            float f8 = f4 - f5;
            float f9 = this.f;
            if (f8 >= f9) {
                return this.i;
            }
            float f10 = this.h;
            float f11 = this.f2480c;
            return (f10 + (f11 * f8)) - (((f11 * f8) * f8) / (f9 * 2.0f));
        }
    }

    public void a(String str, String str2, float f) {
        Log.v(str, str2 + " ===== " + this.k);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(this.l ? "backwards" : "forward ");
        sb.append(" time = ");
        sb.append(f);
        sb.append("  stages ");
        sb.append(this.j);
        Log.v(str, sb.toString());
        Log.v(str, str2 + " dur " + this.f2481d + " vel " + this.f2478a + " pos " + this.g);
        if (this.j > 1) {
            Log.v(str, str2 + " dur " + this.e + " vel " + this.f2479b + " pos " + this.h);
        }
        if (this.j > 2) {
            Log.v(str, str2 + " dur " + this.f + " vel " + this.f2480c + " pos " + this.i);
        }
        float f2 = this.f2481d;
        if (f <= f2) {
            Log.v(str, str2 + "stage 0");
            return;
        }
        int i = this.j;
        if (i == 1) {
            Log.v(str, str2 + "end stage 0");
            return;
        }
        float f3 = f - f2;
        float f4 = this.e;
        if (f3 < f4) {
            Log.v(str, str2 + " stage 1");
        } else if (i == 2) {
            Log.v(str, str2 + "end stage 1");
        } else if (f3 - f4 < this.f) {
            Log.v(str, str2 + " stage 2");
        } else {
            Log.v(str, str2 + " end stage 2");
        }
    }

    @Override // androidx.constraintlayout.motion.widget.q, android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float b2 = b(f);
        this.n = f;
        return this.l ? this.m - b2 : this.m + b2;
    }

    public float a(float f) {
        float f2 = this.f2481d;
        if (f <= f2) {
            float f3 = this.f2478a;
            return f3 + (((this.f2479b - f3) * f) / f2);
        }
        int i = this.j;
        if (i == 1) {
            return 0.0f;
        }
        float f4 = f - f2;
        float f5 = this.e;
        if (f4 < f5) {
            float f6 = this.f2479b;
            return f6 + (((this.f2480c - f6) * f4) / f5);
        } else if (i == 2) {
            return this.h;
        } else {
            float f7 = f4 - f5;
            float f8 = this.f;
            if (f7 >= f8) {
                return this.i;
            }
            float f9 = this.f2480c;
            return f9 - ((f7 * f9) / f8);
        }
    }

    public void a(float f, float f2, float f3, float f4, float f5, float f6) {
        this.m = f;
        this.l = f > f2;
        if (this.l) {
            a(-f3, f - f2, f5, f6, f4);
        } else {
            a(f3, f2 - f, f5, f6, f4);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.q
    public float a() {
        return this.l ? -a(this.n) : a(this.n);
    }

    private void a(float f, float f2, float f3, float f4, float f5) {
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        this.f2478a = f;
        float f6 = f / f3;
        float f7 = (f6 * f) / 2.0f;
        if (f < 0.0f) {
            float sqrt = (float) Math.sqrt((f2 - ((((-f) / f3) * f) / 2.0f)) * f3);
            if (sqrt < f4) {
                this.k = "backward accelerate, decelerate";
                this.j = 2;
                this.f2478a = f;
                this.f2479b = sqrt;
                this.f2480c = 0.0f;
                this.f2481d = (sqrt - f) / f3;
                this.e = sqrt / f3;
                this.g = ((f + sqrt) * this.f2481d) / 2.0f;
                this.h = f2;
                this.i = f2;
                return;
            }
            this.k = "backward accelerate cruse decelerate";
            this.j = 3;
            this.f2478a = f;
            this.f2479b = f4;
            this.f2480c = f4;
            this.f2481d = (f4 - f) / f3;
            this.f = f4 / f3;
            float f8 = ((f + f4) * this.f2481d) / 2.0f;
            float f9 = (this.f * f4) / 2.0f;
            this.e = ((f2 - f8) - f9) / f4;
            this.g = f8;
            this.h = f2 - f9;
            this.i = f2;
        } else if (f7 >= f2) {
            this.k = "hard stop";
            this.j = 1;
            this.f2478a = f;
            this.f2479b = 0.0f;
            this.g = f2;
            this.f2481d = (2.0f * f2) / f;
        } else {
            float f10 = f2 - f7;
            float f11 = f10 / f;
            if (f11 + f6 < f5) {
                this.k = "cruse decelerate";
                this.j = 2;
                this.f2478a = f;
                this.f2479b = f;
                this.f2480c = 0.0f;
                this.g = f10;
                this.h = f2;
                this.f2481d = f11;
                this.e = f6;
                return;
            }
            float sqrt2 = (float) Math.sqrt((f3 * f2) + ((f * f) / 2.0f));
            float f12 = (sqrt2 - f) / f3;
            this.f2481d = f12;
            float f13 = sqrt2 / f3;
            this.e = f13;
            if (sqrt2 < f4) {
                this.k = "accelerate decelerate";
                this.j = 2;
                this.f2478a = f;
                this.f2479b = sqrt2;
                this.f2480c = 0.0f;
                this.f2481d = f12;
                this.e = f13;
                this.g = ((f + sqrt2) * this.f2481d) / 2.0f;
                this.h = f2;
                return;
            }
            this.k = "accelerate cruse decelerate";
            this.j = 3;
            this.f2478a = f;
            this.f2479b = f4;
            this.f2480c = f4;
            this.f2481d = (f4 - f) / f3;
            this.f = f4 / f3;
            float f14 = ((f + f4) * this.f2481d) / 2.0f;
            float f15 = (this.f * f4) / 2.0f;
            this.e = ((f2 - f14) - f15) / f4;
            this.g = f14;
            this.h = f2 - f15;
            this.i = f2;
        }
    }
}
