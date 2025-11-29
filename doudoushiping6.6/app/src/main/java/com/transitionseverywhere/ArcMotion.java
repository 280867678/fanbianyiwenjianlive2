package com.transitionseverywhere;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;

/* loaded from: classes5.dex */
public class ArcMotion extends PathMotion {

    /* renamed from: b */
    private static final float f49073b = 0.0f;

    /* renamed from: c */
    private static final float f49074c = 70.0f;

    /* renamed from: d */
    private static final float f49075d = (float) Math.tan(Math.toRadians(35.0d));

    /* renamed from: e */
    private float f49076e = 0.0f;

    /* renamed from: f */
    private float f49077f = 0.0f;

    /* renamed from: g */
    private float f49078g = f49074c;

    /* renamed from: h */
    private float f49079h = 0.0f;

    /* renamed from: i */
    private float f49080i = 0.0f;

    /* renamed from: j */
    private float f49081j = f49075d;

    public ArcMotion() {
    }

    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C15837R.styleable.ArcMotion);
        m25173b(obtainStyledAttributes.getFloat(C15837R.styleable.ArcMotion_minimumVerticalAngle, 0.0f));
        m25175a(obtainStyledAttributes.getFloat(C15837R.styleable.ArcMotion_minimumHorizontalAngle, 0.0f));
        m25171c(obtainStyledAttributes.getFloat(C15837R.styleable.ArcMotion_maximumAngle, f49074c));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public void m25175a(float f) {
        this.f49076e = f;
        this.f49079h = m25170d(f);
    }

    /* renamed from: a */
    public float m25176a() {
        return this.f49076e;
    }

    /* renamed from: b */
    public void m25173b(float f) {
        this.f49077f = f;
        this.f49080i = m25170d(f);
    }

    /* renamed from: b */
    public float m25174b() {
        return this.f49077f;
    }

    /* renamed from: c */
    public void m25171c(float f) {
        this.f49078g = f;
        this.f49081j = m25170d(f);
    }

    /* renamed from: c */
    public float m25172c() {
        return this.f49078g;
    }

    /* renamed from: d */
    private static float m25170d(float f) {
        if (f >= 0.0f && f <= 90.0f) {
            return (float) Math.tan(Math.toRadians(f / 2.0f));
        }
        throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
    }

    @Override // com.transitionseverywhere.PathMotion
    /* renamed from: a */
    public Path mo25121a(float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        Path path = new Path();
        path.moveTo(f, f2);
        if (f2 == f4) {
            f6 = (f + f3) / 2.0f;
            f5 = ((this.f49079h * Math.abs(f3 - f)) / 2.0f) + f2;
        } else if (f == f3) {
            f6 = ((this.f49080i * Math.abs(f4 - f2)) / 2.0f) + f;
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
                f7 = this.f49080i;
            } else {
                float f15 = f10 / (f8 * 2.0f);
                if (z) {
                    f6 = f3 - f15;
                    f5 = f4;
                } else {
                    f6 = f + f15;
                    f5 = f2;
                }
                f7 = this.f49079h;
            }
            float f16 = f13 * f7 * f7;
            float f17 = f11 - f6;
            float f18 = f12 - f5;
            float f19 = (f17 * f17) + (f18 * f18);
            float f20 = this.f49081j;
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
}
