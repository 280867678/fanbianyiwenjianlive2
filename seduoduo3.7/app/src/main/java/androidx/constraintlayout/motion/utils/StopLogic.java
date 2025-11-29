package androidx.constraintlayout.motion.utils;

import androidx.constraintlayout.motion.widget.MotionInterpolator;

/* loaded from: classes.dex */
public class StopLogic extends MotionInterpolator {

    /* renamed from: a */
    public float f1638a;

    /* renamed from: b */
    public float f1639b;

    /* renamed from: c */
    public float f1640c;

    /* renamed from: d */
    public float f1641d;

    /* renamed from: e */
    public float f1642e;

    /* renamed from: f */
    public float f1643f;

    /* renamed from: g */
    public float f1644g;

    /* renamed from: h */
    public float f1645h;

    /* renamed from: i */
    public float f1646i;

    /* renamed from: j */
    public int f1647j;

    /* renamed from: k */
    public String f1648k;

    /* renamed from: l */
    public boolean f1649l = false;

    /* renamed from: m */
    public float f1650m;

    /* renamed from: n */
    public float f1651n;

    /* renamed from: a */
    public final float m41374a(float f) {
        float f2 = this.f1641d;
        if (f <= f2) {
            float f3 = this.f1638a;
            return (f3 * f) + ((((this.f1639b - f3) * f) * f) / (f2 * 2.0f));
        }
        int i = this.f1647j;
        if (i == 1) {
            return this.f1644g;
        }
        float f4 = f - f2;
        float f5 = this.f1642e;
        if (f4 < f5) {
            float f6 = this.f1644g;
            float f7 = this.f1639b;
            return f6 + (f7 * f4) + ((((this.f1640c - f7) * f4) * f4) / (f5 * 2.0f));
        } else if (i == 2) {
            return this.f1645h;
        } else {
            float f8 = f4 - f5;
            float f9 = this.f1643f;
            if (f8 >= f9) {
                return this.f1646i;
            }
            float f10 = this.f1645h;
            float f11 = this.f1640c;
            return (f10 + (f11 * f8)) - (((f11 * f8) * f8) / (f9 * 2.0f));
        }
    }

    /* renamed from: b */
    public float m41371b(float f) {
        float f2 = this.f1641d;
        if (f <= f2) {
            float f3 = this.f1638a;
            return f3 + (((this.f1639b - f3) * f) / f2);
        }
        int i = this.f1647j;
        if (i == 1) {
            return 0.0f;
        }
        float f4 = f - f2;
        float f5 = this.f1642e;
        if (f4 < f5) {
            float f6 = this.f1639b;
            return f6 + (((this.f1640c - f6) * f4) / f5);
        } else if (i == 2) {
            return this.f1645h;
        } else {
            float f7 = f4 - f5;
            float f8 = this.f1643f;
            if (f7 >= f8) {
                return this.f1646i;
            }
            float f9 = this.f1640c;
            return f9 - ((f7 * f9) / f8);
        }
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float a = m41374a(f);
        this.f1651n = f;
        return this.f1649l ? this.f1650m - a : this.f1650m + a;
    }

    /* renamed from: a */
    public void m41372a(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f1650m = f;
        this.f1649l = f > f2;
        if (this.f1649l) {
            m41373a(-f3, f - f2, f5, f6, f4);
        } else {
            m41373a(f3, f2 - f, f5, f6, f4);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
    /* renamed from: a */
    public float mo41125a() {
        return this.f1649l ? -m41371b(this.f1651n) : m41371b(this.f1651n);
    }

    /* renamed from: a */
    public final void m41373a(float f, float f2, float f3, float f4, float f5) {
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        this.f1638a = f;
        float f6 = f / f3;
        float f7 = (f6 * f) / 2.0f;
        if (f < 0.0f) {
            float sqrt = (float) Math.sqrt((f2 - ((((-f) / f3) * f) / 2.0f)) * f3);
            if (sqrt < f4) {
                this.f1648k = "backward accelerate, decelerate";
                this.f1647j = 2;
                this.f1638a = f;
                this.f1639b = sqrt;
                this.f1640c = 0.0f;
                this.f1641d = (sqrt - f) / f3;
                this.f1642e = sqrt / f3;
                this.f1644g = ((f + sqrt) * this.f1641d) / 2.0f;
                this.f1645h = f2;
                this.f1646i = f2;
                return;
            }
            this.f1648k = "backward accelerate cruse decelerate";
            this.f1647j = 3;
            this.f1638a = f;
            this.f1639b = f4;
            this.f1640c = f4;
            this.f1641d = (f4 - f) / f3;
            this.f1643f = f4 / f3;
            float f8 = ((f + f4) * this.f1641d) / 2.0f;
            float f9 = (this.f1643f * f4) / 2.0f;
            this.f1642e = ((f2 - f8) - f9) / f4;
            this.f1644g = f8;
            this.f1645h = f2 - f9;
            this.f1646i = f2;
        } else if (f7 >= f2) {
            this.f1648k = "hard stop";
            this.f1647j = 1;
            this.f1638a = f;
            this.f1639b = 0.0f;
            this.f1644g = f2;
            this.f1641d = (2.0f * f2) / f;
        } else {
            float f10 = f2 - f7;
            float f11 = f10 / f;
            if (f11 + f6 < f5) {
                this.f1648k = "cruse decelerate";
                this.f1647j = 2;
                this.f1638a = f;
                this.f1639b = f;
                this.f1640c = 0.0f;
                this.f1644g = f10;
                this.f1645h = f2;
                this.f1641d = f11;
                this.f1642e = f6;
                return;
            }
            float sqrt2 = (float) Math.sqrt((f3 * f2) + ((f * f) / 2.0f));
            float f12 = (sqrt2 - f) / f3;
            this.f1641d = f12;
            float f13 = sqrt2 / f3;
            this.f1642e = f13;
            if (sqrt2 < f4) {
                this.f1648k = "accelerate decelerate";
                this.f1647j = 2;
                this.f1638a = f;
                this.f1639b = sqrt2;
                this.f1640c = 0.0f;
                this.f1641d = f12;
                this.f1642e = f13;
                this.f1644g = ((f + sqrt2) * this.f1641d) / 2.0f;
                this.f1645h = f2;
                return;
            }
            this.f1648k = "accelerate cruse decelerate";
            this.f1647j = 3;
            this.f1638a = f;
            this.f1639b = f4;
            this.f1640c = f4;
            this.f1641d = (f4 - f) / f3;
            this.f1643f = f4 / f3;
            float f14 = ((f + f4) * this.f1641d) / 2.0f;
            float f15 = (this.f1643f * f4) / 2.0f;
            this.f1642e = ((f2 - f14) - f15) / f4;
            this.f1644g = f14;
            this.f1645h = f2 - f15;
            this.f1646i = f2;
        }
    }
}
