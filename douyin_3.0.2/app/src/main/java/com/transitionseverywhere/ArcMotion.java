package com.transitionseverywhere;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class ArcMotion extends PathMotion {

    /* renamed from: b */
    private static final float f30769b = 0.0f;

    /* renamed from: c */
    private static final float f30770c = 70.0f;

    /* renamed from: d */
    private static final float f30771d = (float) Math.tan(Math.toRadians(35.0d));

    /* renamed from: e */
    private float f30772e = 0.0f;

    /* renamed from: f */
    private float f30773f = 0.0f;

    /* renamed from: g */
    private float f30774g = f30770c;

    /* renamed from: h */
    private float f30775h = 0.0f;

    /* renamed from: i */
    private float f30776i = 0.0f;

    /* renamed from: j */
    private float f30777j = f30771d;

    public ArcMotion() {
    }

    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5761R.styleable.ArcMotion);
        m4856b(obtainStyledAttributes.getFloat(C5761R.styleable.ArcMotion_minimumVerticalAngle, 0.0f));
        m4858a(obtainStyledAttributes.getFloat(C5761R.styleable.ArcMotion_minimumHorizontalAngle, 0.0f));
        m4854c(obtainStyledAttributes.getFloat(C5761R.styleable.ArcMotion_maximumAngle, f30770c));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public void m4858a(float f) {
        this.f30772e = f;
        this.f30775h = m4853d(f);
    }

    /* renamed from: a */
    public float m4859a() {
        return this.f30772e;
    }

    /* renamed from: b */
    public void m4856b(float f) {
        this.f30773f = f;
        this.f30776i = m4853d(f);
    }

    /* renamed from: b */
    public float m4857b() {
        return this.f30773f;
    }

    /* renamed from: c */
    public void m4854c(float f) {
        this.f30774g = f;
        this.f30777j = m4853d(f);
    }

    /* renamed from: c */
    public float m4855c() {
        return this.f30774g;
    }

    /* renamed from: d */
    private static float m4853d(float f) {
        if (f >= 0.0f && f <= 90.0f) {
            return (float) Math.tan(Math.toRadians(f / 2.0f));
        }
        throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
    }

    @Override // com.transitionseverywhere.PathMotion
    /* renamed from: a */
    public Path mo4804a(float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        Path path = new Path();
        path.moveTo(f, f2);
        if (f2 == f4) {
            f6 = (f + f3) / 2.0f;
            f5 = ((this.f30775h * Math.abs(f3 - f)) / 2.0f) + f2;
        } else if (f == f3) {
            f6 = ((this.f30776i * Math.abs(f4 - f2)) / 2.0f) + f;
            f5 = (f2 + f4) / 2.0f;
        } else {
            float f8 = f3 - f;
            float f9 = f4 - f2;
            float f10 = (f8 * f8) + (f9 * f9);
            float f11 = (f + f3) / 2.0f;
            float f12 = (f2 + f4) / 2.0f;
            float f13 = 0.25f * f10;
            boolean z = f8 * f9 > 0.0f;
            if (Math.abs(f8) < Math.abs(f9)) {
                float f14 = f10 / (f9 * 2.0f);
                if (z) {
                    f5 = f2 + f14;
                    f6 = f;
                } else {
                    f5 = f4 - f14;
                    f6 = f3;
                }
                float f15 = this.f30776i;
                f7 = f13 * f15 * f15;
            } else {
                float f16 = f10 / (f8 * 2.0f);
                if (z) {
                    f6 = f3 - f16;
                    f5 = f4;
                } else {
                    f6 = f + f16;
                    f5 = f2;
                }
                float f17 = this.f30775h;
                f7 = f13 * f17 * f17;
            }
            float f18 = f11 - f6;
            float f19 = f12 - f5;
            float f20 = (f18 * f18) + (f19 * f19);
            float f21 = this.f30777j;
            float f22 = f13 * f21 * f21;
            if (f20 >= f7) {
                f7 = f20 > f22 ? f22 : 0.0f;
            }
            if (f7 != 0.0f) {
                float sqrt = (float) Math.sqrt(f7 / f20);
                f6 = ((f6 - f11) * sqrt) + f11;
                f5 = f12 + (sqrt * (f5 - f12));
            }
        }
        path.cubicTo((f + f6) / 2.0f, (f2 + f5) / 2.0f, (f6 + f3) / 2.0f, (f5 + f4) / 2.0f, f3, f4);
        return path;
    }
}
