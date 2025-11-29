package com.transitionseverywhere;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class ArcMotion extends PathMotion {
    private static final float h = 0.0f;
    private static final float i = 70.0f;
    private static final float j = (float) Math.tan(Math.toRadians(35.0d));

    /* renamed from: b  reason: collision with root package name */
    private float f9635b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    private float f9636c = 0.0f;

    /* renamed from: d  reason: collision with root package name */
    private float f9637d = i;
    private float e = 0.0f;
    private float f = 0.0f;
    private float g = j;

    public ArcMotion() {
    }

    private static float d(float f) {
        if (f >= 0.0f && f <= 90.0f) {
            return (float) Math.tan(Math.toRadians(f / 2.0f));
        }
        throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
    }

    public void a(float f) {
        this.f9637d = f;
        this.g = d(f);
    }

    public void b(float f) {
        this.f9635b = f;
        this.e = d(f);
    }

    public void c(float f) {
        this.f9636c = f;
        this.f = d(f);
    }

    public float a() {
        return this.f9637d;
    }

    public float b() {
        return this.f9635b;
    }

    public float c() {
        return this.f9636c;
    }

    @Override // com.transitionseverywhere.PathMotion
    public Path a(float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        Path path = new Path();
        path.moveTo(f, f2);
        if (f2 == f4) {
            f6 = (f + f3) / 2.0f;
            f5 = ((this.e * Math.abs(f3 - f)) / 2.0f) + f2;
        } else if (f == f3) {
            f6 = ((this.f * Math.abs(f4 - f2)) / 2.0f) + f;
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
                f7 = this.f;
            } else {
                float f15 = f10 / (f8 * 2.0f);
                if (z) {
                    f6 = f3 - f15;
                    f5 = f4;
                } else {
                    f6 = f + f15;
                    f5 = f2;
                }
                f7 = this.e;
            }
            float f16 = f13 * f7 * f7;
            float f17 = f11 - f6;
            float f18 = f12 - f5;
            float f19 = (f17 * f17) + (f18 * f18);
            float f20 = this.g;
            float f21 = f13 * f20 * f20;
            if (f19 >= f16) {
                f16 = f19 > f21 ? f21 : 0.0f;
            }
            if (f16 != 0.0f) {
                float sqrt = (float) Math.sqrt(f16 / f19);
                f6 = ((f6 - f11) * sqrt) + f11;
                f5 = f12 + (sqrt * (f5 - f12));
            }
        }
        path.cubicTo((f + f6) / 2.0f, (f2 + f5) / 2.0f, (f6 + f3) / 2.0f, (f5 + f4) / 2.0f, f3, f4);
        return path;
    }

    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ArcMotion);
        c(obtainStyledAttributes.getFloat(R.styleable.ArcMotion_minimumVerticalAngle, 0.0f));
        b(obtainStyledAttributes.getFloat(R.styleable.ArcMotion_minimumHorizontalAngle, 0.0f));
        a(obtainStyledAttributes.getFloat(R.styleable.ArcMotion_maximumAngle, i));
        obtainStyledAttributes.recycle();
    }
}
