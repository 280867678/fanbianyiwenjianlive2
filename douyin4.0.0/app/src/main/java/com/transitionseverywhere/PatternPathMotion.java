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
    private Path f34509b;

    /* renamed from: c */
    private final Path f34510c;

    /* renamed from: d */
    private final Matrix f34511d;

    public PatternPathMotion() {
        this.f34510c = new Path();
        this.f34511d = new Matrix();
        this.f34510c.lineTo(1.0f, 0.0f);
        this.f34509b = this.f34510c;
    }

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        this.f34510c = new Path();
        this.f34511d = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6833R.styleable.PatternPathMotion);
        try {
            String string = obtainStyledAttributes.getString(C6833R.styleable.PatternPathMotion_patternPathData);
            if (string != null) {
                m4719a(C6870f.m4572a(string));
                return;
            }
            throw new RuntimeException("pathData must be supplied for patternPathMotion");
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public PatternPathMotion(Path path) {
        this.f34510c = new Path();
        this.f34511d = new Matrix();
        m4719a(path);
    }

    /* renamed from: a */
    public Path m4721a() {
        return this.f34509b;
    }

    /* renamed from: a */
    public void m4719a(Path path) {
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
        this.f34511d.setTranslate(-f3, -f4);
        double d = f - f3;
        double d2 = f2 - f4;
        float hypot = 1.0f / ((float) Math.hypot(d, d2));
        this.f34511d.postScale(hypot, hypot);
        this.f34511d.postRotate((float) Math.toDegrees(-Math.atan2(d2, d)));
        path.transform(this.f34511d, this.f34510c);
        this.f34509b = path;
    }

    @Override // com.transitionseverywhere.PathMotion
    /* renamed from: a */
    public Path mo4720a(float f, float f2, float f3, float f4) {
        double d = f3 - f;
        double d2 = f4 - f2;
        float hypot = (float) Math.hypot(d, d2);
        double atan2 = Math.atan2(d2, d);
        this.f34511d.setScale(hypot, hypot);
        this.f34511d.postRotate((float) Math.toDegrees(atan2));
        this.f34511d.postTranslate(f, f2);
        Path path = new Path();
        this.f34510c.transform(this.f34511d, path);
        return path;
    }
}
