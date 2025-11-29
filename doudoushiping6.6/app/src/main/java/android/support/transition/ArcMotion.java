package android.support.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes3.dex */
public class ArcMotion extends PathMotion {

    /* renamed from: a */
    private static final float f2343a = 0.0f;

    /* renamed from: b */
    private static final float f2344b = 70.0f;

    /* renamed from: c */
    private static final float f2345c = (float) Math.tan(Math.toRadians(35.0d));

    /* renamed from: d */
    private float f2346d = 0.0f;

    /* renamed from: e */
    private float f2347e = 0.0f;

    /* renamed from: f */
    private float f2348f = f2344b;

    /* renamed from: g */
    private float f2349g = 0.0f;

    /* renamed from: h */
    private float f2350h = 0.0f;

    /* renamed from: i */
    private float f2351i = f2345c;

    public ArcMotion() {
    }

    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0598ab.f2599j);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        m70874b(TypedArrayUtils.getNamedFloat(obtainStyledAttributes, xmlPullParser, "minimumVerticalAngle", 1, 0.0f));
        m70876a(TypedArrayUtils.getNamedFloat(obtainStyledAttributes, xmlPullParser, "minimumHorizontalAngle", 0, 0.0f));
        m70872c(TypedArrayUtils.getNamedFloat(obtainStyledAttributes, xmlPullParser, "maximumAngle", 2, f2344b));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public void m70876a(float f) {
        this.f2346d = f;
        this.f2349g = m70871d(f);
    }

    /* renamed from: a */
    public float m70877a() {
        return this.f2346d;
    }

    /* renamed from: b */
    public void m70874b(float f) {
        this.f2347e = f;
        this.f2350h = m70871d(f);
    }

    /* renamed from: b */
    public float m70875b() {
        return this.f2347e;
    }

    /* renamed from: c */
    public void m70872c(float f) {
        this.f2348f = f;
        this.f2351i = m70871d(f);
    }

    /* renamed from: c */
    public float m70873c() {
        return this.f2348f;
    }

    /* renamed from: d */
    private static float m70871d(float f) {
        if (f >= 0.0f && f <= 90.0f) {
            return (float) Math.tan(Math.toRadians(f / 2.0f));
        }
        throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
    }

    @Override // android.support.transition.PathMotion
    /* renamed from: a */
    public Path mo70753a(float f, float f2, float f3, float f4) {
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
            f5 = this.f2350h;
        } else {
            float f14 = f10 / (f8 * 2.0f);
            if (z) {
                f7 = f14 + f;
                f6 = f2;
            } else {
                f7 = f3 - f14;
                f6 = f4;
            }
            f5 = this.f2349g;
        }
        float f15 = f13 * f5 * f5;
        float f16 = f11 - f7;
        float f17 = f12 - f6;
        float f18 = (f16 * f16) + (f17 * f17);
        float f19 = this.f2351i;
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
}
