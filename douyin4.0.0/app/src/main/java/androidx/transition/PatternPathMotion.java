package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class PatternPathMotion extends PathMotion {

    /* renamed from: a */
    private Path f8624a;

    /* renamed from: b */
    private final Path f8625b;

    /* renamed from: c */
    private final Matrix f8626c;

    public PatternPathMotion() {
        this.f8625b = new Path();
        this.f8626c = new Matrix();
        this.f8625b.lineTo(1.0f, 0.0f);
        this.f8624a = this.f8625b;
    }

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        this.f8625b = new Path();
        this.f8626c = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f8840k);
        try {
            String a = TypedArrayUtils.m39586a(obtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (a != null) {
                m35644a(PathParser.m39433a(a));
                return;
            }
            throw new RuntimeException("pathData must be supplied for patternPathMotion");
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public PatternPathMotion(Path path) {
        this.f8625b = new Path();
        this.f8626c = new Matrix();
        m35644a(path);
    }

    /* renamed from: a */
    public Path m35646a() {
        return this.f8624a;
    }

    /* renamed from: a */
    public void m35644a(Path path) {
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
        this.f8626c.setTranslate(-f3, -f4);
        float f5 = f - f3;
        float f6 = f2 - f4;
        float a = 1.0f / m35645a(f5, f6);
        this.f8626c.postScale(a, a);
        this.f8626c.postRotate((float) Math.toDegrees(-Math.atan2(f6, f5)));
        path.transform(this.f8626c, this.f8625b);
        this.f8624a = path;
    }

    @Override // androidx.transition.PathMotion
    /* renamed from: a */
    public Path mo35595a(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float a = m35645a(f5, f6);
        double atan2 = Math.atan2(f6, f5);
        this.f8626c.setScale(a, a);
        this.f8626c.postRotate((float) Math.toDegrees(atan2));
        this.f8626c.postTranslate(f, f2);
        Path path = new Path();
        this.f8625b.transform(this.f8626c, path);
        return path;
    }

    /* renamed from: a */
    private static float m35645a(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }
}
