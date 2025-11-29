package com.transitionseverywhere;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;

/* loaded from: classes5.dex */
public class PatternPathMotion extends PathMotion {

    /* renamed from: b */
    private Path f49180b;

    /* renamed from: c */
    private final Path f49181c;

    /* renamed from: d */
    private final Matrix f49182d;

    public PatternPathMotion() {
        this.f49181c = new Path();
        this.f49182d = new Matrix();
        this.f49181c.lineTo(1.0f, 0.0f);
        this.f49180b = this.f49181c;
    }

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        this.f49181c = new Path();
        this.f49182d = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C15837R.styleable.PatternPathMotion);
        try {
            String string = obtainStyledAttributes.getString(C15837R.styleable.PatternPathMotion_patternPathData);
            if (string != null) {
                m25120a(C15878f.m24974a(string));
                return;
            }
            throw new RuntimeException("pathData must be supplied for patternPathMotion");
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public PatternPathMotion(Path path) {
        this.f49181c = new Path();
        this.f49182d = new Matrix();
        m25120a(path);
    }

    /* renamed from: a */
    public Path m25122a() {
        return this.f49180b;
    }

    /* renamed from: a */
    public void m25120a(Path path) {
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
        this.f49182d.setTranslate(-f3, -f4);
        double d = f - f3;
        double d2 = f2 - f4;
        float hypot = 1.0f / ((float) Math.hypot(d, d2));
        this.f49182d.postScale(hypot, hypot);
        this.f49182d.postRotate((float) Math.toDegrees(-Math.atan2(d2, d)));
        path.transform(this.f49182d, this.f49181c);
        this.f49180b = path;
    }

    @Override // com.transitionseverywhere.PathMotion
    /* renamed from: a */
    public Path mo25121a(float f, float f2, float f3, float f4) {
        double d = f3 - f;
        double d2 = f4 - f2;
        float hypot = (float) Math.hypot(d, d2);
        double atan2 = Math.atan2(d2, d);
        this.f49182d.setScale(hypot, hypot);
        this.f49182d.postRotate((float) Math.toDegrees(atan2));
        this.f49182d.postTranslate(f, f2);
        Path path = new Path();
        this.f49181c.transform(this.f49182d, path);
        return path;
    }
}
