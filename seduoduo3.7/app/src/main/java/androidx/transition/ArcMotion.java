package androidx.transition;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.core.content.res.TypedArrayUtils;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class ArcMotion extends PathMotion {

    /* renamed from: a */
    public static final float f5919a = (float) Math.tan(Math.toRadians(35.0d));

    /* renamed from: b */
    public float f5920b = 0.0f;

    /* renamed from: c */
    public float f5921c = 0.0f;

    /* renamed from: d */
    public float f5922d = 70.0f;

    /* renamed from: e */
    public float f5923e = 0.0f;

    /* renamed from: f */
    public float f5924f = 0.0f;

    /* renamed from: g */
    public float f5925g = f5919a;

    public ArcMotion() {
    }

    /* renamed from: d */
    public static float m36646d(float f) {
        if (f >= 0.0f && f <= 90.0f) {
            return (float) Math.tan(Math.toRadians(f / 2.0f));
        }
        throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
    }

    /* renamed from: a */
    public void m36649a(float f) {
        this.f5922d = f;
        this.f5925g = m36646d(f);
    }

    /* renamed from: b */
    public void m36648b(float f) {
        this.f5920b = f;
        this.f5923e = m36646d(f);
    }

    /* renamed from: c */
    public void m36647c(float f) {
        this.f5921c = f;
        this.f5924f = m36646d(f);
    }

    @Override // androidx.transition.PathMotion
    /* renamed from: a */
    public Path mo19347a(float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        Path path = new Path();
        path.moveTo(f, f2);
        float f8 = f3 - f;
        float f9 = f4 - f2;
        float f10 = (f8 * f8) + (f9 * f9);
        float f11 = (f + f3) / 2.0f;
        float f12 = (f2 + f4) / 2.0f;
        float f13 = 0.25f * f10;
        boolean z = f2 > f4;
        if (Math.abs(f8) < Math.abs(f9)) {
            float abs = Math.abs(f10 / (f9 * 2.0f));
            if (z) {
                f6 = abs + f4;
                f7 = f3;
            } else {
                f6 = abs + f2;
                f7 = f;
            }
            f5 = this.f5924f;
        } else {
            float f14 = f10 / (f8 * 2.0f);
            if (z) {
                f7 = f14 + f;
                f6 = f2;
            } else {
                f7 = f3 - f14;
                f6 = f4;
            }
            f5 = this.f5923e;
        }
        float f15 = f13 * f5 * f5;
        float f16 = f11 - f7;
        float f17 = f12 - f6;
        float f18 = (f16 * f16) + (f17 * f17);
        float f19 = this.f5925g;
        float f20 = f13 * f19 * f19;
        if (f18 < f15) {
            f20 = f15;
        } else if (f18 <= f20) {
            f20 = 0.0f;
        }
        if (f20 != 0.0f) {
            float sqrt = (float) Math.sqrt(f20 / f18);
            f7 = ((f7 - f11) * sqrt) + f11;
            f6 = f12 + (sqrt * (f6 - f12));
        }
        path.cubicTo((f + f7) / 2.0f, (f2 + f6) / 2.0f, (f7 + f3) / 2.0f, (f6 + f4) / 2.0f, f3, f4);
        return path;
    }

    @SuppressLint({"RestrictedApi"})
    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f6068j);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        m36647c(TypedArrayUtils.m40064a(obtainStyledAttributes, xmlPullParser, "minimumVerticalAngle", 1, 0.0f));
        m36648b(TypedArrayUtils.m40064a(obtainStyledAttributes, xmlPullParser, "minimumHorizontalAngle", 0, 0.0f));
        m36649a(TypedArrayUtils.m40064a(obtainStyledAttributes, xmlPullParser, "maximumAngle", 2, 70.0f));
        obtainStyledAttributes.recycle();
    }
}
