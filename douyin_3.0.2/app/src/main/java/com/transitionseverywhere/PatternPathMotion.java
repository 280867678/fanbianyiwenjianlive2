package com.transitionseverywhere;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class PatternPathMotion extends PathMotion {

    /* renamed from: b */
    private Path f30876b;

    /* renamed from: c */
    private final Path f30877c;

    /* renamed from: d */
    private final Matrix f30878d;

    public PatternPathMotion() {
        this.f30877c = new Path();
        this.f30878d = new Matrix();
        this.f30877c.lineTo(1.0f, 0.0f);
        this.f30876b = this.f30877c;
    }

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        this.f30877c = new Path();
        this.f30878d = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5761R.styleable.PatternPathMotion);
        try {
            String string = obtainStyledAttributes.getString(C5761R.styleable.PatternPathMotion_patternPathData);
            if (string != null) {
                m4803a(C5798f.m4656a(string));
                return;
            }
            throw new RuntimeException("pathData must be supplied for patternPathMotion");
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public PatternPathMotion(Path path) {
        this.f30877c = new Path();
        this.f30878d = new Matrix();
        m4803a(path);
    }

    /* renamed from: a */
    public Path m4805a() {
        return this.f30876b;
    }

    /* renamed from: a */
    public void m4803a(Path path) {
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
        this.f30878d.setTranslate(-f3, -f4);
        double d = f - f3;
        double d2 = f2 - f4;
        float hypot = 1.0f / ((float) Math.hypot(d, d2));
        this.f30878d.postScale(hypot, hypot);
        this.f30878d.postRotate((float) Math.toDegrees(-Math.atan2(d2, d)));
        path.transform(this.f30878d, this.f30877c);
        this.f30876b = path;
    }

    @Override // com.transitionseverywhere.PathMotion
    /* renamed from: a */
    public Path mo4804a(float f, float f2, float f3, float f4) {
        double d = f3 - f;
        double d2 = f4 - f2;
        float hypot = (float) Math.hypot(d, d2);
        double atan2 = Math.atan2(d2, d);
        this.f30878d.setScale(hypot, hypot);
        this.f30878d.postRotate((float) Math.toDegrees(atan2));
        this.f30878d.postTranslate(f, f2);
        Path path = new Path();
        this.f30877c.transform(this.f30878d, path);
        return path;
    }
}
