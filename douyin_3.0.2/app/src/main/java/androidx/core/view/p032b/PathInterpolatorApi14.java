package androidx.core.view.p032b;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;

/* renamed from: androidx.core.view.b.a */
/* loaded from: classes.dex */
class PathInterpolatorApi14 implements Interpolator {

    /* renamed from: a */
    private static final float f3997a = 0.002f;

    /* renamed from: b */
    private final float[] f3998b;

    /* renamed from: c */
    private final float[] f3999c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PathInterpolatorApi14(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i = ((int) (length / f3997a)) + 1;
        this.f3998b = new float[i];
        this.f3999c = new float[i];
        float[] fArr = new float[2];
        for (int i2 = 0; i2 < i; i2++) {
            pathMeasure.getPosTan((i2 * length) / (i - 1), fArr, null);
            this.f3998b[i2] = fArr[0];
            this.f3999c[i2] = fArr[1];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PathInterpolatorApi14(float f, float f2) {
        this(m34756a(f, f2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PathInterpolatorApi14(float f, float f2, float f3, float f4) {
        this(m34755a(f, f2, f3, f4));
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
        int length = this.f3998b.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.f3998b[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.f3998b;
        float f2 = fArr[length] - fArr[i];
        if (f2 == 0.0f) {
            return this.f3999c[i];
        }
        float[] fArr2 = this.f3999c;
        float f3 = fArr2[i];
        return f3 + (((f - fArr[i]) / f2) * (fArr2[length] - f3));
    }

    /* renamed from: a */
    private static Path m34756a(float f, float f2) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f, f2, 1.0f, 1.0f);
        return path;
    }

    /* renamed from: a */
    private static Path m34755a(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        return path;
    }
}
