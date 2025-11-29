package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.core.content.res.TypedArrayUtils;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class ArcMotion extends PathMotion {

    /* renamed from: a */
    private static final float f7125a = 0.0f;

    /* renamed from: b */
    private static final float f7126b = 70.0f;

    /* renamed from: c */
    private static final float f7127c = (float) Math.tan(Math.toRadians(35.0d));

    /* renamed from: d */
    private float f7128d = 0.0f;

    /* renamed from: e */
    private float f7129e = 0.0f;

    /* renamed from: f */
    private float f7130f = f7126b;

    /* renamed from: g */
    private float f7131g = 0.0f;

    /* renamed from: h */
    private float f7132h = 0.0f;

    /* renamed from: i */
    private float f7133i = f7127c;

    public ArcMotion() {
    }

    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f7453j);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        m31722b(TypedArrayUtils.m35795a(obtainStyledAttributes, xmlPullParser, "minimumVerticalAngle", 1, 0.0f));
        m31724a(TypedArrayUtils.m35795a(obtainStyledAttributes, xmlPullParser, "minimumHorizontalAngle", 0, 0.0f));
        m31720c(TypedArrayUtils.m35795a(obtainStyledAttributes, xmlPullParser, "maximumAngle", 2, (float) f7126b));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public void m31724a(float f) {
        this.f7128d = f;
        this.f7131g = m31719d(f);
    }

    /* renamed from: a */
    public float m31725a() {
        return this.f7128d;
    }

    /* renamed from: b */
    public void m31722b(float f) {
        this.f7129e = f;
        this.f7132h = m31719d(f);
    }

    /* renamed from: b */
    public float m31723b() {
        return this.f7129e;
    }

    /* renamed from: c */
    public void m31720c(float f) {
        this.f7130f = f;
        this.f7133i = m31719d(f);
    }

    /* renamed from: c */
    public float m31721c() {
        return this.f7130f;
    }

    /* renamed from: d */
    private static float m31719d(float f) {
        if (f >= 0.0f && f <= 90.0f) {
            return (float) Math.tan(Math.toRadians(f / 2.0f));
        }
        throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
    }

    @Override // androidx.transition.PathMotion
    /* renamed from: a */
    public Path mo31609a(float f, float f2, float f3, float f4) {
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
            float f14 = this.f7132h;
            f5 = f13 * f14 * f14;
        } else {
            float f15 = f10 / (f8 * 2.0f);
            if (z) {
                f7 = f15 + f;
                f6 = f2;
            } else {
                f7 = f3 - f15;
                f6 = f4;
            }
            float f16 = this.f7131g;
            f5 = f13 * f16 * f16;
        }
        float f17 = f11 - f7;
        float f18 = f12 - f6;
        float f19 = (f17 * f17) + (f18 * f18);
        float f20 = this.f7133i;
        float f21 = f13 * f20 * f20;
        if (f19 < f5) {
            f21 = f5;
        } else if (f19 <= f21) {
            f21 = 0.0f;
        }
        if (f21 != 0.0f) {
            float sqrt = (float) Math.sqrt(f21 / f19);
            f7 = ((f7 - f11) * sqrt) + f11;
            f6 = f12 + (sqrt * (f6 - f12));
        }
        path.cubicTo((f + f7) / 2.0f, (f2 + f6) / 2.0f, (f7 + f3) / 2.0f, (f6 + f4) / 2.0f, f3, f4);
        return path;
    }
}
