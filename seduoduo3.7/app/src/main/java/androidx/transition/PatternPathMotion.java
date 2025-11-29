package androidx.transition;

import android.annotation.SuppressLint;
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
    public Path f6041a;

    /* renamed from: b */
    public final Path f6042b;

    /* renamed from: c */
    public final Matrix f6043c;

    public PatternPathMotion() {
        this.f6042b = new Path();
        this.f6043c = new Matrix();
        this.f6042b.lineTo(1.0f, 0.0f);
        this.f6041a = this.f6042b;
    }

    /* renamed from: a */
    public void m36543a(Path path) {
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
        this.f6043c.setTranslate(-f3, -f4);
        float f5 = f - f3;
        float f6 = f2 - f4;
        float a = 1.0f / m36544a(f5, f6);
        this.f6043c.postScale(a, a);
        this.f6043c.postRotate((float) Math.toDegrees(-Math.atan2(f6, f5)));
        path.transform(this.f6043c, this.f6042b);
        this.f6041a = path;
    }

    @SuppressLint({"RestrictedApi"})
    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        this.f6042b = new Path();
        this.f6043c = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f6069k);
        try {
            String a = TypedArrayUtils.m40065a(obtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (a != null) {
                m36543a(PathParser.m40033b(a));
                return;
            }
            throw new RuntimeException("pathData must be supplied for patternPathMotion");
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public PatternPathMotion(Path path) {
        this.f6042b = new Path();
        this.f6043c = new Matrix();
        m36543a(path);
    }

    @Override // androidx.transition.PathMotion
    /* renamed from: a */
    public Path mo19347a(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float a = m36544a(f5, f6);
        double atan2 = Math.atan2(f6, f5);
        this.f6043c.setScale(a, a);
        this.f6043c.postRotate((float) Math.toDegrees(atan2));
        this.f6043c.postTranslate(f, f2);
        Path path = new Path();
        this.f6042b.transform(this.f6043c, path);
        return path;
    }

    /* renamed from: a */
    public static float m36544a(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }
}
