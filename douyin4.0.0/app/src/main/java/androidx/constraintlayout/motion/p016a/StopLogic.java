package androidx.constraintlayout.motion.p016a;

import android.util.Log;
import androidx.constraintlayout.motion.widget.MotionInterpolator;

/* renamed from: androidx.constraintlayout.motion.a.h */
/* loaded from: classes.dex */
public class StopLogic extends MotionInterpolator {

    /* renamed from: a */
    private float f2025a;

    /* renamed from: b */
    private float f2026b;

    /* renamed from: c */
    private float f2027c;

    /* renamed from: d */
    private float f2028d;

    /* renamed from: e */
    private float f2029e;

    /* renamed from: f */
    private float f2030f;

    /* renamed from: g */
    private float f2031g;

    /* renamed from: h */
    private float f2032h;

    /* renamed from: i */
    private float f2033i;

    /* renamed from: j */
    private int f2034j;

    /* renamed from: k */
    private String f2035k;

    /* renamed from: l */
    private boolean f2036l = false;

    /* renamed from: m */
    private float f2037m;

    /* renamed from: n */
    private float f2038n;

    /* renamed from: a */
    public void m42034a(String str, String str2, float f) {
        Log.v(str, str2 + " ===== " + this.f2035k);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(this.f2036l ? "backwards" : "forward ");
        sb.append(" time = ");
        sb.append(f);
        sb.append("  stages ");
        sb.append(this.f2034j);
        Log.v(str, sb.toString());
        Log.v(str, str2 + " dur " + this.f2028d + " vel " + this.f2025a + " pos " + this.f2031g);
        if (this.f2034j > 1) {
            Log.v(str, str2 + " dur " + this.f2029e + " vel " + this.f2026b + " pos " + this.f2032h);
        }
        if (this.f2034j > 2) {
            Log.v(str, str2 + " dur " + this.f2030f + " vel " + this.f2027c + " pos " + this.f2033i);
        }
        float f2 = this.f2028d;
        if (f <= f2) {
            Log.v(str, str2 + "stage 0");
            return;
        }
        int i = this.f2034j;
        if (i == 1) {
            Log.v(str, str2 + "end stage 0");
            return;
        }
        float f3 = f - f2;
        float f4 = this.f2029e;
        if (f3 < f4) {
            Log.v(str, str2 + " stage 1");
        } else if (i == 2) {
            Log.v(str, str2 + "end stage 1");
        } else if (f3 - f4 < this.f2030f) {
            Log.v(str, str2 + " stage 2");
        } else {
            Log.v(str, str2 + " end stage 2");
        }
    }

    /* renamed from: a */
    public float m42037a(float f) {
        float f2 = this.f2028d;
        if (f <= f2) {
            float f3 = this.f2025a;
            return f3 + (((this.f2026b - f3) * f) / f2);
        }
        int i = this.f2034j;
        if (i == 1) {
            return 0.0f;
        }
        float f4 = f - f2;
        float f5 = this.f2029e;
        if (f4 < f5) {
            float f6 = this.f2026b;
            return f6 + (((this.f2027c - f6) * f4) / f5);
        } else if (i == 2) {
            return this.f2032h;
        } else {
            float f7 = f4 - f5;
            float f8 = this.f2030f;
            if (f7 >= f8) {
                return this.f2033i;
            }
            float f9 = this.f2027c;
            return f9 - ((f7 * f9) / f8);
        }
    }

    /* renamed from: b */
    private float m42033b(float f) {
        float f2 = this.f2028d;
        if (f <= f2) {
            float f3 = this.f2025a;
            return (f3 * f) + ((((this.f2026b - f3) * f) * f) / (f2 * 2.0f));
        }
        int i = this.f2034j;
        if (i == 1) {
            return this.f2031g;
        }
        float f4 = f - f2;
        float f5 = this.f2029e;
        if (f4 < f5) {
            float f6 = this.f2031g;
            float f7 = this.f2026b;
            return f6 + (f7 * f4) + ((((this.f2027c - f7) * f4) * f4) / (f5 * 2.0f));
        } else if (i == 2) {
            return this.f2032h;
        } else {
            float f8 = f4 - f5;
            float f9 = this.f2030f;
            if (f8 >= f9) {
                return this.f2033i;
            }
            float f10 = this.f2032h;
            float f11 = this.f2027c;
            return (f10 + (f11 * f8)) - (((f11 * f8) * f8) / (f9 * 2.0f));
        }
    }

    /* renamed from: a */
    public void m42035a(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f2037m = f;
        this.f2036l = f > f2;
        if (this.f2036l) {
            m42036a(-f3, f - f2, f5, f6, f4);
        } else {
            m42036a(f3, f2 - f, f5, f6, f4);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionInterpolator, android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float b = m42033b(f);
        this.f2038n = f;
        return this.f2036l ? this.f2037m - b : this.f2037m + b;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
    /* renamed from: a */
    public float mo41650a() {
        return this.f2036l ? -m42037a(this.f2038n) : m42037a(this.f2038n);
    }

    /* renamed from: a */
    private void m42036a(float f, float f2, float f3, float f4, float f5) {
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        this.f2025a = f;
        float f6 = f / f3;
        float f7 = (f6 * f) / 2.0f;
        if (f < 0.0f) {
            float sqrt = (float) Math.sqrt((f2 - ((((-f) / f3) * f) / 2.0f)) * f3);
            if (sqrt < f4) {
                this.f2035k = "backward accelerate, decelerate";
                this.f2034j = 2;
                this.f2025a = f;
                this.f2026b = sqrt;
                this.f2027c = 0.0f;
                this.f2028d = (sqrt - f) / f3;
                this.f2029e = sqrt / f3;
                this.f2031g = ((f + sqrt) * this.f2028d) / 2.0f;
                this.f2032h = f2;
                this.f2033i = f2;
                return;
            }
            this.f2035k = "backward accelerate cruse decelerate";
            this.f2034j = 3;
            this.f2025a = f;
            this.f2026b = f4;
            this.f2027c = f4;
            this.f2028d = (f4 - f) / f3;
            this.f2030f = f4 / f3;
            float f8 = ((f + f4) * this.f2028d) / 2.0f;
            float f9 = (this.f2030f * f4) / 2.0f;
            this.f2029e = ((f2 - f8) - f9) / f4;
            this.f2031g = f8;
            this.f2032h = f2 - f9;
            this.f2033i = f2;
        } else if (f7 >= f2) {
            this.f2035k = "hard stop";
            this.f2034j = 1;
            this.f2025a = f;
            this.f2026b = 0.0f;
            this.f2031g = f2;
            this.f2028d = (2.0f * f2) / f;
        } else {
            float f10 = f2 - f7;
            float f11 = f10 / f;
            if (f11 + f6 < f5) {
                this.f2035k = "cruse decelerate";
                this.f2034j = 2;
                this.f2025a = f;
                this.f2026b = f;
                this.f2027c = 0.0f;
                this.f2031g = f10;
                this.f2032h = f2;
                this.f2028d = f11;
                this.f2029e = f6;
                return;
            }
            float sqrt2 = (float) Math.sqrt((f3 * f2) + ((f * f) / 2.0f));
            float f12 = (sqrt2 - f) / f3;
            this.f2028d = f12;
            float f13 = sqrt2 / f3;
            this.f2029e = f13;
            if (sqrt2 < f4) {
                this.f2035k = "accelerate decelerate";
                this.f2034j = 2;
                this.f2025a = f;
                this.f2026b = sqrt2;
                this.f2027c = 0.0f;
                this.f2028d = f12;
                this.f2029e = f13;
                this.f2031g = ((f + sqrt2) * this.f2028d) / 2.0f;
                this.f2032h = f2;
                return;
            }
            this.f2035k = "accelerate cruse decelerate";
            this.f2034j = 3;
            this.f2025a = f;
            this.f2026b = f4;
            this.f2027c = f4;
            this.f2028d = (f4 - f) / f3;
            this.f2030f = f4 / f3;
            float f14 = ((f + f4) * this.f2028d) / 2.0f;
            float f15 = (this.f2030f * f4) / 2.0f;
            this.f2029e = ((f2 - f14) - f15) / f4;
            this.f2031g = f14;
            this.f2032h = f2 - f15;
            this.f2033i = f2;
        }
    }
}
