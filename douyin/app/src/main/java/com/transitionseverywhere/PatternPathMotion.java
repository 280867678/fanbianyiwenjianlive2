package com.transitionseverywhere;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class PatternPathMotion extends PathMotion {

    /* renamed from: b  reason: collision with root package name */
    private Path f9644b;

    /* renamed from: c  reason: collision with root package name */
    private final Path f9645c;

    /* renamed from: d  reason: collision with root package name */
    private final Matrix f9646d;

    public PatternPathMotion() {
        this.f9645c = new Path();
        this.f9646d = new Matrix();
        this.f9645c.lineTo(1.0f, 0.0f);
        this.f9644b = this.f9645c;
    }

    public Path a() {
        return this.f9644b;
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
        this.f9646d.setTranslate(-f3, -f4);
        double d2 = f - f3;
        double d3 = f2 - f4;
        float hypot = 1.0f / ((float) Math.hypot(d2, d3));
        this.f9646d.postScale(hypot, hypot);
        this.f9646d.postRotate((float) Math.toDegrees(-Math.atan2(d3, d2)));
        path.transform(this.f9646d, this.f9645c);
        this.f9644b = path;
    }

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        this.f9645c = new Path();
        this.f9646d = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PatternPathMotion);
        try {
            String string = obtainStyledAttributes.getString(R.styleable.PatternPathMotion_patternPathData);
            if (string != null) {
                a(f.b(string));
                return;
            }
            throw new RuntimeException("pathData must be supplied for patternPathMotion");
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public PatternPathMotion(Path path) {
        this.f9645c = new Path();
        this.f9646d = new Matrix();
        a(path);
    }

    @Override // com.transitionseverywhere.PathMotion
    public Path a(float f, float f2, float f3, float f4) {
        double d2 = f3 - f;
        double d3 = f4 - f2;
        float hypot = (float) Math.hypot(d2, d3);
        double atan2 = Math.atan2(d3, d2);
        this.f9646d.setScale(hypot, hypot);
        this.f9646d.postRotate((float) Math.toDegrees(atan2));
        this.f9646d.postTranslate(f, f2);
        Path path = new Path();
        this.f9645c.transform(this.f9646d, path);
        return path;
    }
}
