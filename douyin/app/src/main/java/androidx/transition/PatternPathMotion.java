package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import androidx.core.content.res.g;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class PatternPathMotion extends PathMotion {

    /* renamed from: a  reason: collision with root package name */
    private Path f1975a;

    /* renamed from: b  reason: collision with root package name */
    private final Path f1976b;

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f1977c;

    public PatternPathMotion() {
        this.f1976b = new Path();
        this.f1977c = new Matrix();
        this.f1976b.lineTo(1.0f, 0.0f);
        this.f1975a = this.f1976b;
    }

    public Path a() {
        return this.f1975a;
    }

    public void a(Path path) {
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
        this.f1977c.setTranslate(-f3, -f4);
        float f5 = f - f3;
        float f6 = f2 - f4;
        float a2 = 1.0f / a(f5, f6);
        this.f1977c.postScale(a2, a2);
        this.f1977c.postRotate((float) Math.toDegrees(-Math.atan2(f6, f5)));
        path.transform(this.f1977c, this.f1976b);
        this.f1975a = path;
    }

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        this.f1976b = new Path();
        this.f1977c = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.k);
        try {
            String a2 = g.a(obtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (a2 != null) {
                a(androidx.core.graphics.g.b(a2));
                return;
            }
            throw new RuntimeException("pathData must be supplied for patternPathMotion");
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public PatternPathMotion(Path path) {
        this.f1976b = new Path();
        this.f1977c = new Matrix();
        a(path);
    }

    @Override // androidx.transition.PathMotion
    public Path a(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float a2 = a(f5, f6);
        double atan2 = Math.atan2(f6, f5);
        this.f1977c.setScale(a2, a2);
        this.f1977c.postRotate((float) Math.toDegrees(atan2));
        this.f1977c.postTranslate(f, f2);
        Path path = new Path();
        this.f1976b.transform(this.f1977c, path);
        return path;
    }

    private static float a(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }
}
