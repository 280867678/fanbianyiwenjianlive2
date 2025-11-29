package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.core.content.res.g;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class ArcMotion extends PathMotion {
    private static final float g = 0.0f;
    private static final float h = 70.0f;
    private static final float i = (float) Math.tan(Math.toRadians(35.0d));

    /* renamed from: a  reason: collision with root package name */
    private float f1957a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    private float f1958b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    private float f1959c = h;

    /* renamed from: d  reason: collision with root package name */
    private float f1960d = 0.0f;
    private float e = 0.0f;
    private float f = i;

    public ArcMotion() {
    }

    private static float d(float f) {
        if (f >= 0.0f && f <= 90.0f) {
            return (float) Math.tan(Math.toRadians(f / 2.0f));
        }
        throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
    }

    public void a(float f) {
        this.f1959c = f;
        this.f = d(f);
    }

    public void b(float f) {
        this.f1957a = f;
        this.f1960d = d(f);
    }

    public void c(float f) {
        this.f1958b = f;
        this.e = d(f);
    }

    public float a() {
        return this.f1959c;
    }

    public float b() {
        return this.f1957a;
    }

    public float c() {
        return this.f1958b;
    }

    @Override // androidx.transition.PathMotion
    public Path a(float f, float f2, float f3, float f4) {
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
            f5 = this.e;
        } else {
            float f14 = f10 / (f8 * 2.0f);
            if (z) {
                f7 = f14 + f;
                f6 = f2;
            } else {
                f7 = f3 - f14;
                f6 = f4;
            }
            f5 = this.f1960d;
        }
        float f15 = f13 * f5 * f5;
        float f16 = f11 - f7;
        float f17 = f12 - f6;
        float f18 = (f16 * f16) + (f17 * f17);
        float f19 = this.f;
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

    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.j);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        c(g.a(obtainStyledAttributes, xmlPullParser, "minimumVerticalAngle", 1, 0.0f));
        b(g.a(obtainStyledAttributes, xmlPullParser, "minimumHorizontalAngle", 0, 0.0f));
        a(g.a(obtainStyledAttributes, xmlPullParser, "maximumAngle", 2, (float) h));
        obtainStyledAttributes.recycle();
    }
}
