package com.github.ybq.android.spinkit.animation.interpolator;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public class PathInterpolatorDonut implements Interpolator {

    /* renamed from: a */
    public final float[] f13259a;

    /* renamed from: b */
    public final float[] f13260b;

    public PathInterpolatorDonut(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i = ((int) (length / 0.002f)) + 1;
        this.f13259a = new float[i];
        this.f13260b = new float[i];
        float[] fArr = new float[2];
        for (int i2 = 0; i2 < i; i2++) {
            pathMeasure.getPosTan((i2 * length) / (i - 1), fArr, null);
            this.f13259a[i2] = fArr[0];
            this.f13260b[i2] = fArr[1];
        }
    }

    /* renamed from: a */
    public static Path m31251a(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        return path;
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
        int length = this.f13259a.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.f13259a[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.f13259a;
        float f2 = fArr[length] - fArr[i];
        if (f2 == 0.0f) {
            return this.f13260b[i];
        }
        float[] fArr2 = this.f13260b;
        float f3 = fArr2[i];
        return f3 + (((f - fArr[i]) / f2) * (fArr2[length] - f3));
    }

    public PathInterpolatorDonut(float f, float f2, float f3, float f4) {
        this(m31251a(f, f2, f3, f4));
    }
}
