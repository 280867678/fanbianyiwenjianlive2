package p006b.p059r.p060a.p061a;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import androidx.core.content.p005d.C0484g;
import org.xmlpull.v1.XmlPullParser;
import p006b.p028g.p029d.C1027c;

/* renamed from: b.r.a.a.g  reason: invalid class name */
/* loaded from: classes.dex */
public class animationInterpolatorC1360g implements Interpolator {

    /* renamed from: a */
    private float[] f6334a;

    /* renamed from: b */
    private float[] f6335b;

    public animationInterpolatorC1360g(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        this(context.getResources(), context.getTheme(), attributeSet, xmlPullParser);
    }

    public animationInterpolatorC1360g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray m25607k = C0484g.m25607k(resources, theme, attributeSet, C1350a.f6318l);
        m21952d(m25607k, xmlPullParser);
        m25607k.recycle();
    }

    /* renamed from: a */
    private void m21955a(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        m21954b(path);
    }

    /* renamed from: b */
    private void m21954b(Path path) {
        int i = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int min = Math.min(3000, ((int) (length / 0.002f)) + 1);
        if (min <= 0) {
            throw new IllegalArgumentException("The Path has a invalid length " + length);
        }
        this.f6334a = new float[min];
        this.f6335b = new float[min];
        float[] fArr = new float[2];
        for (int i2 = 0; i2 < min; i2++) {
            pathMeasure.getPosTan((i2 * length) / (min - 1), fArr, null);
            this.f6334a[i2] = fArr[0];
            this.f6335b[i2] = fArr[1];
        }
        if (Math.abs(this.f6334a[0]) <= 1.0E-5d && Math.abs(this.f6335b[0]) <= 1.0E-5d) {
            int i3 = min - 1;
            if (Math.abs(this.f6334a[i3] - 1.0f) <= 1.0E-5d && Math.abs(this.f6335b[i3] - 1.0f) <= 1.0E-5d) {
                float f = 0.0f;
                int i4 = 0;
                while (i < min) {
                    float[] fArr2 = this.f6334a;
                    int i5 = i4 + 1;
                    float f2 = fArr2[i4];
                    if (f2 < f) {
                        throw new IllegalArgumentException("The Path cannot loop back on itself, x :" + f2);
                    }
                    fArr2[i] = f2;
                    i++;
                    f = f2;
                    i4 = i5;
                }
                if (pathMeasure.nextContour()) {
                    throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                }
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("The Path must start at (0,0) and end at (1,1) start: ");
        sb.append(this.f6334a[0]);
        sb.append(",");
        sb.append(this.f6335b[0]);
        sb.append(" end:");
        int i6 = min - 1;
        sb.append(this.f6334a[i6]);
        sb.append(",");
        sb.append(this.f6335b[i6]);
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: c */
    private void m21953c(float f, float f2) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f, f2, 1.0f, 1.0f);
        m21954b(path);
    }

    /* renamed from: d */
    private void m21952d(TypedArray typedArray, XmlPullParser xmlPullParser) {
        if (C0484g.m25608j(xmlPullParser, "pathData")) {
            String m25609i = C0484g.m25609i(typedArray, xmlPullParser, "pathData", 4);
            Path m23059e = C1027c.m23059e(m25609i);
            if (m23059e != null) {
                m21954b(m23059e);
                return;
            }
            throw new InflateException("The path is null, which is created from " + m25609i);
        } else if (!C0484g.m25608j(xmlPullParser, "controlX1")) {
            throw new InflateException("pathInterpolator requires the controlX1 attribute");
        } else {
            if (!C0484g.m25608j(xmlPullParser, "controlY1")) {
                throw new InflateException("pathInterpolator requires the controlY1 attribute");
            }
            float m25612f = C0484g.m25612f(typedArray, xmlPullParser, "controlX1", 0, 0.0f);
            float m25612f2 = C0484g.m25612f(typedArray, xmlPullParser, "controlY1", 1, 0.0f);
            boolean m25608j = C0484g.m25608j(xmlPullParser, "controlX2");
            if (m25608j != C0484g.m25608j(xmlPullParser, "controlY2")) {
                throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
            }
            if (!m25608j) {
                m21953c(m25612f, m25612f2);
            } else {
                m21955a(m25612f, m25612f2, C0484g.m25612f(typedArray, xmlPullParser, "controlX2", 2, 0.0f), C0484g.m25612f(typedArray, xmlPullParser, "controlY2", 3, 0.0f));
            }
        }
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
        int length = this.f6334a.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.f6334a[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.f6334a;
        float f2 = fArr[length] - fArr[i];
        if (f2 == 0.0f) {
            return this.f6335b[i];
        }
        float[] fArr2 = this.f6335b;
        float f3 = fArr2[i];
        return f3 + (((f - fArr[i]) / f2) * (fArr2[length] - f3));
    }
}
