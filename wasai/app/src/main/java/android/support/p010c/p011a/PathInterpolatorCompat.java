package android.support.p010c.p011a;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.support.p025v4.content.p030a.TypedArrayUtils;
import android.support.p025v4.graphics.PathParser;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: android.support.c.a.g */
/* loaded from: classes.dex */
public class PathInterpolatorCompat implements Interpolator {

    /* renamed from: a */
    private float[] f107a;

    /* renamed from: b */
    private float[] f108b;

    public PathInterpolatorCompat(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        this(context.getResources(), context.getTheme(), attributeSet, xmlPullParser);
    }

    public PathInterpolatorCompat(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray a = TypedArrayUtils.m24416a(resources, theme, attributeSet, AndroidResources.f91l);
        m26156a(a, xmlPullParser);
        a.recycle();
    }

    /* renamed from: a */
    private void m26156a(TypedArray typedArray, XmlPullParser xmlPullParser) {
        if (TypedArrayUtils.m24410a(xmlPullParser, "pathData")) {
            String a = TypedArrayUtils.m24414a(typedArray, xmlPullParser, "pathData", 4);
            Path a2 = PathParser.m24229a(a);
            if (a2 != null) {
                m26155a(a2);
                return;
            }
            throw new InflateException("The path is null, which is created from " + a);
        } else if (!TypedArrayUtils.m24410a(xmlPullParser, "controlX1")) {
            throw new InflateException("pathInterpolator requires the controlX1 attribute");
        } else if (TypedArrayUtils.m24410a(xmlPullParser, "controlY1")) {
            float a3 = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "controlX1", 0, 0.0f);
            float a4 = TypedArrayUtils.m24413a(typedArray, xmlPullParser, "controlY1", 1, 0.0f);
            boolean a5 = TypedArrayUtils.m24410a(xmlPullParser, "controlX2");
            if (a5 != TypedArrayUtils.m24410a(xmlPullParser, "controlY2")) {
                throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
            } else if (!a5) {
                m26158a(a3, a4);
            } else {
                m26157a(a3, a4, TypedArrayUtils.m24413a(typedArray, xmlPullParser, "controlX2", 2, 0.0f), TypedArrayUtils.m24413a(typedArray, xmlPullParser, "controlY2", 3, 0.0f));
            }
        } else {
            throw new InflateException("pathInterpolator requires the controlY1 attribute");
        }
    }

    /* renamed from: a */
    private void m26158a(float f, float f2) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f, f2, 1.0f, 1.0f);
        m26155a(path);
    }

    /* renamed from: a */
    private void m26157a(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        m26155a(path);
    }

    /* renamed from: a */
    private void m26155a(Path path) {
        int i = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int min = Math.min(3000, ((int) (length / 0.002f)) + 1);
        if (min > 0) {
            this.f107a = new float[min];
            this.f108b = new float[min];
            float[] fArr = new float[2];
            for (int i2 = 0; i2 < min; i2++) {
                pathMeasure.getPosTan((i2 * length) / (min - 1), fArr, null);
                this.f107a[i2] = fArr[0];
                this.f108b[i2] = fArr[1];
            }
            if (Math.abs(this.f107a[0]) <= 1.0E-5d && Math.abs(this.f108b[0]) <= 1.0E-5d) {
                int i3 = min - 1;
                if (Math.abs(this.f107a[i3] - 1.0f) <= 1.0E-5d && Math.abs(this.f108b[i3] - 1.0f) <= 1.0E-5d) {
                    int i4 = 0;
                    float f = 0.0f;
                    while (i < min) {
                        float[] fArr2 = this.f107a;
                        i4++;
                        float f2 = fArr2[i4];
                        if (f2 >= f) {
                            fArr2[i] = f2;
                            i++;
                            f = f2;
                        } else {
                            throw new IllegalArgumentException("The Path cannot loop back on itself, x :" + f2);
                        }
                    }
                    if (pathMeasure.nextContour()) {
                        throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                    }
                    return;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("The Path must start at (0,0) and end at (1,1) start: ");
            sb.append(this.f107a[0]);
            sb.append(",");
            sb.append(this.f108b[0]);
            sb.append(" end:");
            int i5 = min - 1;
            sb.append(this.f107a[i5]);
            sb.append(",");
            sb.append(this.f108b[i5]);
            throw new IllegalArgumentException(sb.toString());
        }
        throw new IllegalArgumentException("The Path has a invalid length " + length);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int i = 0;
        int length = this.f107a.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.f107a[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.f107a;
        float f2 = fArr[length] - fArr[i];
        if (f2 == 0.0f) {
            return this.f108b[i];
        }
        float[] fArr2 = this.f108b;
        float f3 = fArr2[i];
        return f3 + (((f - fArr[i]) / f2) * (fArr2[length] - f3));
    }
}
