package com.github.ybq.android.spinkit.p184a.p185a;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;

/* renamed from: com.github.ybq.android.spinkit.a.a.f  reason: invalid class name */
/* loaded from: classes4.dex */
class animationInterpolatorC5850f implements Interpolator {

    /* renamed from: a */
    private static final float f16896a = 0.002f;

    /* renamed from: b */
    private final float[] f16897b;

    /* renamed from: c */
    private final float[] f16898c;

    public animationInterpolatorC5850f(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i = ((int) (length / f16896a)) + 1;
        this.f16897b = new float[i];
        this.f16898c = new float[i];
        float[] fArr = new float[2];
        for (int i2 = 0; i2 < i; i2++) {
            pathMeasure.getPosTan((i2 * length) / (i - 1), fArr, null);
            this.f16897b[i2] = fArr[0];
            this.f16898c[i2] = fArr[1];
        }
    }

    public animationInterpolatorC5850f(float f, float f2) {
        this(m51404a(f, f2));
    }

    public animationInterpolatorC5850f(float f, float f2, float f3, float f4) {
        this(m51403a(f, f2, f3, f4));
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
        int length = this.f16897b.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.f16897b[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.f16897b;
        float f2 = fArr[length] - fArr[i];
        if (f2 == 0.0f) {
            return this.f16898c[i];
        }
        float[] fArr2 = this.f16898c;
        float f3 = fArr2[i];
        return f3 + (((f - fArr[i]) / f2) * (fArr2[length] - f3));
    }

    /* renamed from: a */
    private static Path m51404a(float f, float f2) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f, f2, 1.0f, 1.0f);
        return path;
    }

    /* renamed from: a */
    private static Path m51403a(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        return path;
    }
}
