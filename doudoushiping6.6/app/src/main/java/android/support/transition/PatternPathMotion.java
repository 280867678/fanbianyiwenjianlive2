package android.support.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.graphics.PathParser;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes3.dex */
public class PatternPathMotion extends PathMotion {

    /* renamed from: a */
    private Path f2480a;

    /* renamed from: b */
    private final Path f2481b;

    /* renamed from: c */
    private final Matrix f2482c;

    public PatternPathMotion() {
        this.f2481b = new Path();
        this.f2482c = new Matrix();
        this.f2481b.lineTo(1.0f, 0.0f);
        this.f2480a = this.f2481b;
    }

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        this.f2481b = new Path();
        this.f2482c = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0598ab.f2600k);
        try {
            String namedString = TypedArrayUtils.getNamedString(obtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (namedString != null) {
                m70803a(PathParser.createPathFromPathData(namedString));
                return;
            }
            throw new RuntimeException("pathData must be supplied for patternPathMotion");
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public PatternPathMotion(Path path) {
        this.f2481b = new Path();
        this.f2482c = new Matrix();
        m70803a(path);
    }

    /* renamed from: a */
    public Path m70805a() {
        return this.f2480a;
    }

    /* renamed from: a */
    public void m70803a(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f = fArr[0];
        float f2 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f3 = fArr[0];
        float f4 = fArr[1];
        if (f3 == f && f4 == f2) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        this.f2482c.setTranslate(-f3, -f4);
        float f5 = f - f3;
        float f6 = f2 - f4;
        float a = 1.0f / m70804a(f5, f6);
        this.f2482c.postScale(a, a);
        this.f2482c.postRotate((float) Math.toDegrees(-Math.atan2(f6, f5)));
        path.transform(this.f2482c, this.f2481b);
        this.f2480a = path;
    }

    @Override // android.support.transition.PathMotion
    /* renamed from: a */
    public Path mo70753a(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float a = m70804a(f5, f6);
        double atan2 = Math.atan2(f6, f5);
        this.f2482c.setScale(a, a);
        this.f2482c.postRotate((float) Math.toDegrees(atan2));
        this.f2482c.postTranslate(f, f2);
        Path path = new Path();
        this.f2481b.transform(this.f2482c, path);
        return path;
    }

    /* renamed from: a */
    private static float m70804a(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }
}
