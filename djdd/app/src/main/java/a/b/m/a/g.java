package a.b.m.a;

import a.b.a.o0;
import a.b.v.d.d;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.support.v4.content.m.h;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import com.yalantis.ucrop.view.CropImageView;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: PathInterpolatorCompat.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class g implements Interpolator {
    public static final double EPSILON = 1.0E-5d;
    public static final int MAX_NUM_POINTS = 3000;

    /* renamed from: c  reason: collision with root package name */
    private static final float f247c = 0.002f;

    /* renamed from: a  reason: collision with root package name */
    private float[] f248a;

    /* renamed from: b  reason: collision with root package name */
    private float[] f249b;

    public g(Context context, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        this(context.getResources(), context.getTheme(), attributeSet, xmlPullParser);
    }

    private void a(TypedArray typedArray, XmlPullParser xmlPullParser) {
        if (h.a(xmlPullParser, "pathData")) {
            String a2 = h.a(typedArray, xmlPullParser, "pathData", 4);
            Path b2 = d.b(a2);
            if (b2 != null) {
                a(b2);
                return;
            }
            throw new InflateException("The path is null, which is created from " + a2);
        } else if (!h.a(xmlPullParser, "controlX1")) {
            throw new InflateException("pathInterpolator requires the controlX1 attribute");
        } else if (h.a(xmlPullParser, "controlY1")) {
            float a3 = h.a(typedArray, xmlPullParser, "controlX1", 0, (float) CropImageView.DEFAULT_ASPECT_RATIO);
            float a4 = h.a(typedArray, xmlPullParser, "controlY1", 1, (float) CropImageView.DEFAULT_ASPECT_RATIO);
            boolean a5 = h.a(xmlPullParser, "controlX2");
            if (a5 != h.a(xmlPullParser, "controlY2")) {
                throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
            } else if (!a5) {
                a(a3, a4);
            } else {
                a(a3, a4, h.a(typedArray, xmlPullParser, "controlX2", 2, (float) CropImageView.DEFAULT_ASPECT_RATIO), h.a(typedArray, xmlPullParser, "controlY2", 3, (float) CropImageView.DEFAULT_ASPECT_RATIO));
            }
        } else {
            throw new InflateException("pathInterpolator requires the controlY1 attribute");
        }
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f2) {
        if (f2 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (f2 >= 1.0f) {
            return 1.0f;
        }
        int i2 = 0;
        int length = this.f248a.length - 1;
        while (length - i2 > 1) {
            int i3 = (i2 + length) / 2;
            if (f2 < this.f248a[i3]) {
                length = i3;
            } else {
                i2 = i3;
            }
        }
        float[] fArr = this.f248a;
        float f3 = fArr[length] - fArr[i2];
        if (f3 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return this.f249b[i2];
        }
        float[] fArr2 = this.f249b;
        float f4 = fArr2[i2];
        return f4 + (((f2 - fArr[i2]) / f3) * (fArr2[length] - f4));
    }

    public g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray a2 = h.a(resources, theme, attributeSet, a.STYLEABLE_PATH_INTERPOLATOR);
        a(a2, xmlPullParser);
        a2.recycle();
    }

    private void a(float f2, float f3) {
        Path path = new Path();
        path.moveTo(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        path.quadTo(f2, f3, 1.0f, 1.0f);
        a(path);
    }

    private void a(float f2, float f3, float f4, float f5) {
        Path path = new Path();
        path.moveTo(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        path.cubicTo(f2, f3, f4, f5, 1.0f, 1.0f);
        a(path);
    }

    private void a(Path path) {
        int i2 = 0;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int min = Math.min(3000, ((int) (length / f247c)) + 1);
        if (min > 0) {
            this.f248a = new float[min];
            this.f249b = new float[min];
            float[] fArr = new float[2];
            for (int i3 = 0; i3 < min; i3++) {
                pathMeasure.getPosTan((i3 * length) / (min - 1), fArr, null);
                this.f248a[i3] = fArr[0];
                this.f249b[i3] = fArr[1];
            }
            if (Math.abs(this.f248a[0]) <= 1.0E-5d && Math.abs(this.f249b[0]) <= 1.0E-5d) {
                int i4 = min - 1;
                if (Math.abs(this.f248a[i4] - 1.0f) <= 1.0E-5d && Math.abs(this.f249b[i4] - 1.0f) <= 1.0E-5d) {
                    int i5 = 0;
                    float f2 = CropImageView.DEFAULT_ASPECT_RATIO;
                    while (i2 < min) {
                        float[] fArr2 = this.f248a;
                        i5++;
                        float f3 = fArr2[i5];
                        if (f3 >= f2) {
                            fArr2[i2] = f3;
                            i2++;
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
            StringBuilder sb = new StringBuilder();
            sb.append("The Path must start at (0,0) and end at (1,1) start: ");
            sb.append(this.f248a[0]);
            sb.append(",");
            sb.append(this.f249b[0]);
            sb.append(" end:");
            int i6 = min - 1;
            sb.append(this.f248a[i6]);
            sb.append(",");
            sb.append(this.f249b[i6]);
            throw new IllegalArgumentException(sb.toString());
        }
        throw new IllegalArgumentException("The Path has a invalid length " + length);
    }
}
