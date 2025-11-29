package a.u.a.a;

import a.h.c.b.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import b.a.a.a.a;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class e implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    public float[] f1493a;

    /* renamed from: b  reason: collision with root package name */
    public float[] f1494b;

    public e(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray j = g.j(context.getResources(), context.getTheme(), attributeSet, a.l);
        if (g.h(xmlPullParser, "pathData")) {
            String d2 = g.d(j, xmlPullParser, "pathData", 4);
            Path p = a.h.b.g.p(d2);
            if (p != null) {
                a(p);
            } else {
                throw new InflateException(a.e("The path is null, which is created from ", d2));
            }
        } else if (!g.h(xmlPullParser, "controlX1")) {
            throw new InflateException("pathInterpolator requires the controlX1 attribute");
        } else if (g.h(xmlPullParser, "controlY1")) {
            float f2 = !g.h(xmlPullParser, "controlX1") ? 0.0f : j.getFloat(0, 0.0f);
            float f3 = !g.h(xmlPullParser, "controlY1") ? 0.0f : j.getFloat(1, 0.0f);
            boolean h = g.h(xmlPullParser, "controlX2");
            if (h != g.h(xmlPullParser, "controlY2")) {
                throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
            } else if (!h) {
                Path path = new Path();
                path.moveTo(0.0f, 0.0f);
                path.quadTo(f2, f3, 1.0f, 1.0f);
                a(path);
            } else {
                float f4 = !g.h(xmlPullParser, "controlX2") ? 0.0f : j.getFloat(2, 0.0f);
                float f5 = !g.h(xmlPullParser, "controlY2") ? 0.0f : j.getFloat(3, 0.0f);
                Path path2 = new Path();
                path2.moveTo(0.0f, 0.0f);
                path2.cubicTo(f2, f3, f4, f5, 1.0f, 1.0f);
                a(path2);
            }
        } else {
            throw new InflateException("pathInterpolator requires the controlY1 attribute");
        }
        j.recycle();
    }

    public final void a(Path path) {
        int i = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int min = Math.min(3000, ((int) (length / 0.002f)) + 1);
        if (min > 0) {
            this.f1493a = new float[min];
            this.f1494b = new float[min];
            float[] fArr = new float[2];
            for (int i2 = 0; i2 < min; i2++) {
                pathMeasure.getPosTan((i2 * length) / (min - 1), fArr, null);
                this.f1493a[i2] = fArr[0];
                this.f1494b[i2] = fArr[1];
            }
            if (Math.abs(this.f1493a[0]) <= 1.0E-5d && Math.abs(this.f1494b[0]) <= 1.0E-5d) {
                int i3 = min - 1;
                if (Math.abs(this.f1493a[i3] - 1.0f) <= 1.0E-5d && Math.abs(this.f1494b[i3] - 1.0f) <= 1.0E-5d) {
                    float f2 = 0.0f;
                    int i4 = 0;
                    while (i < min) {
                        float[] fArr2 = this.f1493a;
                        i4++;
                        float f3 = fArr2[i4];
                        if (f3 >= f2) {
                            fArr2[i] = f3;
                            i++;
                            f2 = f3;
                        } else {
                            throw new IllegalArgumentException("The Path cannot loop back on itself, x :" + f3);
                        }
                    }
                    if (pathMeasure.nextContour()) {
                        throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
                    }
                    return;
                }
            }
            StringBuilder i5 = a.i("The Path must start at (0,0) and end at (1,1) start: ");
            i5.append(this.f1493a[0]);
            i5.append(",");
            i5.append(this.f1494b[0]);
            i5.append(" end:");
            int i6 = min - 1;
            i5.append(this.f1493a[i6]);
            i5.append(",");
            i5.append(this.f1494b[i6]);
            throw new IllegalArgumentException(i5.toString());
        }
        throw new IllegalArgumentException("The Path has a invalid length " + length);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f2) {
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        if (f2 >= 1.0f) {
            return 1.0f;
        }
        int i = 0;
        int length = this.f1493a.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f2 < this.f1493a[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.f1493a;
        float f3 = fArr[length] - fArr[i];
        if (f3 == 0.0f) {
            return this.f1494b[i];
        }
        float[] fArr2 = this.f1494b;
        float f4 = fArr2[i];
        return ((fArr2[length] - f4) * ((f2 - fArr[i]) / f3)) + f4;
    }
}
