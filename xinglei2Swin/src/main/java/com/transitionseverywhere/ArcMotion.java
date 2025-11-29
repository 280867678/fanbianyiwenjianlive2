package com.transitionseverywhere;

import android.content.Context;
import android.graphics.Path;
import android.util.AttributeSet;

public class ArcMotion extends PathMotion {
    private static final float DEFAULT_MAX_ANGLE_DEGREES = 70.0f;
    private static final float DEFAULT_MAX_TANGENT = ((float) Math.tan(Math.toRadians(35.0d)));
    private static final float DEFAULT_MIN_ANGLE_DEGREES = 0.0f;
    private float mMaximumAngle = DEFAULT_MAX_ANGLE_DEGREES;
    private float mMaximumTangent = DEFAULT_MAX_TANGENT;
    private float mMinimumHorizontalAngle = 0.0f;
    private float mMinimumHorizontalTangent = 0.0f;
    private float mMinimumVerticalAngle = 0.0f;
    private float mMinimumVerticalTangent = 0.0f;

    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.ArcMotion);
        setMinimumVerticalAngle(context.getFloat(R.styleable.ArcMotion_minimumVerticalAngle, 0.0f));
        setMinimumHorizontalAngle(context.getFloat(R.styleable.ArcMotion_minimumHorizontalAngle, 0.0f));
        setMaximumAngle(context.getFloat(R.styleable.ArcMotion_maximumAngle, DEFAULT_MAX_ANGLE_DEGREES));
        context.recycle();
    }

    public void setMinimumHorizontalAngle(float f) {
        this.mMinimumHorizontalAngle = f;
        this.mMinimumHorizontalTangent = toTangent(f);
    }

    public float getMinimumHorizontalAngle() {
        return this.mMinimumHorizontalAngle;
    }

    public void setMinimumVerticalAngle(float f) {
        this.mMinimumVerticalAngle = f;
        this.mMinimumVerticalTangent = toTangent(f);
    }

    public float getMinimumVerticalAngle() {
        return this.mMinimumVerticalAngle;
    }

    public void setMaximumAngle(float f) {
        this.mMaximumAngle = f;
        this.mMaximumTangent = toTangent(f);
    }

    public float getMaximumAngle() {
        return this.mMaximumAngle;
    }

    private static float toTangent(float f) {
        if (f >= 0.0f && f <= 90.0f) {
            return (float) Math.tan(Math.toRadians((double) (f / 2.0f)));
        }
        throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
    }

    public Path getPath(float f, float f2, float f3, float f4) {
        float f5;
        float abs;
        ArcMotion arcMotion = this;
        float f6 = f;
        float f7 = f2;
        Path path = new Path();
        path.moveTo(f6, f7);
        if (f7 == f4) {
            f5 = (f6 + f3) / 2.0f;
            abs = ((arcMotion.mMinimumHorizontalTangent * Math.abs(f3 - f6)) / 2.0f) + f7;
        } else if (f6 == f3) {
            f5 = ((arcMotion.mMinimumVerticalTangent * Math.abs(f4 - f7)) / 2.0f) + f6;
            abs = (f7 + f4) / 2.0f;
        } else {
            f5 = f3 - f6;
            abs = f4 - f7;
            float f8 = (f5 * f5) + (abs * abs);
            float f9 = (f6 + f3) / 2.0f;
            float f10 = (f7 + f4) / 2.0f;
            float f11 = 0.25f * f8;
            Object obj = f5 * abs > 0.0f ? 1 : null;
            if (Math.abs(f5) < Math.abs(abs)) {
                f8 /= abs * 2.0f;
                if (obj != null) {
                    abs = f7 + f8;
                    f5 = f6;
                } else {
                    abs = f4 - f8;
                    f5 = f3;
                }
                f8 = arcMotion.mMinimumVerticalTangent;
            } else {
                f8 /= f5 * 2.0f;
                if (obj != null) {
                    f5 = f3 - f8;
                    abs = f4;
                } else {
                    f5 = f6 + f8;
                    abs = f7;
                }
                f8 = arcMotion.mMinimumHorizontalTangent;
            }
            float f12 = (f11 * f8) * f8;
            f8 = f9 - f5;
            float f13 = f10 - abs;
            f8 = (f8 * f8) + (f13 * f13);
            f13 = arcMotion.mMaximumTangent;
            f11 = (f11 * f13) * f13;
            if (f8 >= f12) {
                f12 = f8 > f11 ? f11 : 0.0f;
            }
            if (f12 != 0.0f) {
                f8 = (float) Math.sqrt((double) (f12 / f8));
                f5 = ((f5 - f9) * f8) + f9;
                abs = f10 + (f8 * (abs - f10));
            }
        }
        path.cubicTo((f6 + f5) / 2.0f, (f7 + abs) / 2.0f, (f5 + f3) / 2.0f, (abs + f4) / 2.0f, f3, f4);
        return path;
    }
}
