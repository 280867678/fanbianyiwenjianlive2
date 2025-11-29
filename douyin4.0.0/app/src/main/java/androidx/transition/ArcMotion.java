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
    private static final float f8511a = 0.0f;

    /* renamed from: b */
    private static final float f8512b = 70.0f;

    /* renamed from: c */
    private static final float f8513c = (float) Math.tan(Math.toRadians(35.0d));

    /* renamed from: d */
    private float f8514d = 0.0f;

    /* renamed from: e */
    private float f8515e = 0.0f;

    /* renamed from: f */
    private float f8516f = f8512b;

    /* renamed from: g */
    private float f8517g = 0.0f;

    /* renamed from: h */
    private float f8518h = 0.0f;

    /* renamed from: i */
    private float f8519i = f8513c;

    public ArcMotion() {
    }

    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f8839j);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        m35708b(TypedArrayUtils.m39585a(obtainStyledAttributes, xmlPullParser, "minimumVerticalAngle", 1, 0.0f));
        m35710a(TypedArrayUtils.m39585a(obtainStyledAttributes, xmlPullParser, "minimumHorizontalAngle", 0, 0.0f));
        m35706c(TypedArrayUtils.m39585a(obtainStyledAttributes, xmlPullParser, "maximumAngle", 2, (float) f8512b));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public void m35710a(float f) {
        this.f8514d = f;
        this.f8517g = m35705d(f);
    }

    /* renamed from: a */
    public float m35711a() {
        return this.f8514d;
    }

    /* renamed from: b */
    public void m35708b(float f) {
        this.f8515e = f;
        this.f8518h = m35705d(f);
    }

    /* renamed from: b */
    public float m35709b() {
        return this.f8515e;
    }

    /* renamed from: c */
    public void m35706c(float f) {
        this.f8516f = f;
        this.f8519i = m35705d(f);
    }

    /* renamed from: c */
    public float m35707c() {
        return this.f8516f;
    }

    /* renamed from: d */
    private static float m35705d(float f) {
        if (f >= 0.0f && f <= 90.0f) {
            return (float) Math.tan(Math.toRadians(f / 2.0f));
        }
        throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
    }

    @Override // androidx.transition.PathMotion
    /* renamed from: a */
    public Path mo35595a(float f, float f2, float f3, float f4) {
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
            float f14 = this.f8518h;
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
            float f16 = this.f8517g;
            f5 = f13 * f16 * f16;
        }
        float f17 = f11 - f7;
        float f18 = f12 - f6;
        float f19 = (f17 * f17) + (f18 * f18);
        float f20 = this.f8519i;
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
