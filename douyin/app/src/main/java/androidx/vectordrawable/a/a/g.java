package androidx.vectordrawable.a.a;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import androidx.annotation.RestrictTo;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: PathInterpolatorCompat.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class g implements Interpolator {

    /* renamed from: c  reason: collision with root package name */
    private static final float f2093c = 0.002f;

    /* renamed from: d  reason: collision with root package name */
    public static final int f2094d = 3000;
    public static final double e = 1.0E-5d;

    /* renamed from: a  reason: collision with root package name */
    private float[] f2095a;

    /* renamed from: b  reason: collision with root package name */
    private float[] f2096b;

    public g(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        this(context.getResources(), context.getTheme(), attributeSet, xmlPullParser);
    }

    private void a(TypedArray typedArray, XmlPullParser xmlPullParser) {
        if (androidx.core.content.res.g.a(xmlPullParser, "pathData")) {
            String a2 = androidx.core.content.res.g.a(typedArray, xmlPullParser, "pathData", 4);
            Path b2 = androidx.core.graphics.g.b(a2);
            if (b2 != null) {
                a(b2);
                return;
            }
            throw new InflateException("The path is null, which is created from " + a2);
        } else if (!androidx.core.content.res.g.a(xmlPullParser, "controlX1")) {
            throw new InflateException("pathInterpolator requires the controlX1 attribute");
        } else if (androidx.core.content.res.g.a(xmlPullParser, "controlY1")) {
            float a3 = androidx.core.content.res.g.a(typedArray, xmlPullParser, "controlX1", 0, 0.0f);
            float a4 = androidx.core.content.res.g.a(typedArray, xmlPullParser, "controlY1", 1, 0.0f);
            boolean a5 = androidx.core.content.res.g.a(xmlPullParser, "controlX2");
            if (a5 != androidx.core.content.res.g.a(xmlPullParser, "controlY2")) {
                throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
            } else if (!a5) {
                a(a3, a4);
            } else {
                a(a3, a4, androidx.core.content.res.g.a(typedArray, xmlPullParser, "controlX2", 2, 0.0f), androidx.core.content.res.g.a(typedArray, xmlPullParser, "controlY2", 3, 0.0f));
            }
        } else {
            throw new InflateException("pathInterpolator requires the controlY1 attribute");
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
        int length = this.f2095a.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.f2095a[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.f2095a;
        float f2 = fArr[length] - fArr[i];
        if (f2 == 0.0f) {
            return this.f2096b[i];
        }
        float[] fArr2 = this.f2096b;
        float f3 = fArr2[i];
        return f3 + (((f - fArr[i]) / f2) * (fArr2[length] - f3));
    }

    public g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray a2 = androidx.core.content.res.g.a(resources, theme, attributeSet, a.r0);
        a(a2, xmlPullParser);
        a2.recycle();
    }

    private void a(float f, float f2) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f, f2, 1.0f, 1.0f);
        a(path);
    }

    private void a(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        a(path);
    }

    private void a(Path path) {
        int i = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int min = Math.min(3000, ((int) (length / f2093c)) + 1);
        if (min > 0) {
            this.f2095a = new float[min];
            this.f2096b = new float[min];
            float[] fArr = new float[2];
            for (int i2 = 0; i2 < min; i2++) {
                pathMeasure.getPosTan((i2 * length) / (min - 1), fArr, null);
                this.f2095a[i2] = fArr[0];
                this.f2096b[i2] = fArr[1];
            }
            if (Math.abs(this.f2095a[0]) <= 1.0E-5d && Math.abs(this.f2096b[0]) <= 1.0E-5d) {
                int i3 = min - 1;
                if (Math.abs(this.f2095a[i3] - 1.0f) <= 1.0E-5d && Math.abs(this.f2096b[i3] - 1.0f) <= 1.0E-5d) {
                    int i4 = 0;
                    float f = 0.0f;
                    while (i < min) {
                        float[] fArr2 = this.f2095a;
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
            sb.append(this.f2095a[0]);
            sb.append(",");
            sb.append(this.f2096b[0]);
            sb.append(" end:");
            int i5 = min - 1;
            sb.append(this.f2095a[i5]);
            sb.append(",");
            sb.append(this.f2096b[i5]);
            throw new IllegalArgumentException(sb.toString());
        }
        throw new IllegalArgumentException("The Path has a invalid length " + length);
    }
}
