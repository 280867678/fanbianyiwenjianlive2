package com.airbnb.lottie.p053d;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.C2522e;
import com.airbnb.lottie.p048a.p049a.C2450s;
import java.io.Closeable;

/* renamed from: com.airbnb.lottie.d.f */
/* loaded from: classes2.dex */
public final class C2520f {

    /* renamed from: a */
    public static final int f4790a = 1000000000;

    /* renamed from: b */
    private static final PathMeasure f4791b = new PathMeasure();

    /* renamed from: c */
    private static final Path f4792c = new Path();

    /* renamed from: d */
    private static final Path f4793d = new Path();

    /* renamed from: e */
    private static final float[] f4794e = new float[4];

    /* renamed from: f */
    private static final float f4795f = (float) Math.sqrt(2.0d);

    /* renamed from: g */
    private static float f4796g = -1.0f;

    /* renamed from: a */
    public static int m67532a(float f, float f2, float f3, float f4) {
        int i = f != 0.0f ? (int) (527 * f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        return f4 != 0.0f ? (int) (i * 31 * f4) : i;
    }

    /* renamed from: a */
    public static boolean m67531a(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i < i4) {
            return false;
        }
        if (i > i4) {
            return true;
        }
        if (i2 < i5) {
            return false;
        }
        return i2 > i5 || i3 >= i6;
    }

    private C2520f() {
    }

    /* renamed from: a */
    public static Path m67527a(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            path.cubicTo(pointF3.x + pointF.x, pointF.y + pointF3.y, pointF2.x + pointF4.x, pointF2.y + pointF4.y, pointF2.x, pointF2.y);
        }
        return path;
    }

    /* renamed from: a */
    public static void m67526a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static float m67530a(Matrix matrix) {
        float[] fArr = f4794e;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = f4795f;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        float[] fArr2 = f4794e;
        return ((float) Math.hypot(fArr2[2] - fArr2[0], fArr2[3] - fArr2[1])) / 2.0f;
    }

    /* renamed from: a */
    public static void m67528a(Path path, @AbstractC0209ag C2450s sVar) {
        if (sVar != null) {
            m67529a(path, sVar.m67701d().mo67662e().floatValue() / 100.0f, sVar.m67700e().mo67662e().floatValue() / 100.0f, sVar.m67699f().mo67662e().floatValue() / 360.0f);
        }
    }

    /* renamed from: a */
    public static void m67529a(Path path, float f, float f2, float f3) {
        C2522e.m67523b("applyTrimPathIfNeeded");
        f4791b.setPath(path, false);
        float length = f4791b.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            C2522e.m67522c("applyTrimPathIfNeeded");
        } else if (length < 1.0f || Math.abs((f2 - f) - 1.0f) < 0.01d) {
            C2522e.m67522c("applyTrimPathIfNeeded");
        } else {
            float f4 = f * length;
            float f5 = f2 * length;
            float f6 = f3 * length;
            float min = Math.min(f4, f5) + f6;
            float max = Math.max(f4, f5) + f6;
            if (min >= length && max >= length) {
                min = C2519e.m67544a(min, length);
                max = C2519e.m67544a(max, length);
            }
            if (min < 0.0f) {
                min = C2519e.m67544a(min, length);
            }
            if (max < 0.0f) {
                max = C2519e.m67544a(max, length);
            }
            if (min == max) {
                path.reset();
                C2522e.m67522c("applyTrimPathIfNeeded");
                return;
            }
            if (min >= max) {
                min -= length;
            }
            f4792c.reset();
            f4791b.getSegment(min, max, f4792c, true);
            if (max > length) {
                f4793d.reset();
                f4791b.getSegment(0.0f, max % length, f4793d, true);
                f4792c.addPath(f4793d);
            } else if (min < 0.0f) {
                f4793d.reset();
                f4791b.getSegment(min + length, length, f4793d, true);
                f4792c.addPath(f4793d);
            }
            path.set(f4792c);
            C2522e.m67522c("applyTrimPathIfNeeded");
        }
    }

    /* renamed from: a */
    public static float m67533a() {
        if (f4796g == -1.0f) {
            f4796g = Resources.getSystem().getDisplayMetrics().density;
        }
        return f4796g;
    }
}
