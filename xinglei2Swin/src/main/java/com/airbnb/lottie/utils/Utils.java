package com.airbnb.lottie.utils;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.L;
import com.airbnb.lottie.animation.content.TrimPathContent;

public final class Utils {
    public static final int SECOND_IN_NANOS = 1000000000;
    private static final float SQRT_2 = ((float) Math.sqrt(2.0d));
    private static float dpScale = -1.0f;
    private static final PathMeasure pathMeasure = new PathMeasure();
    private static final float[] points = new float[4];
    private static final Path tempPath = new Path();
    private static final Path tempPath2 = new Path();

    public static int hashFor(float f, float f2, float f3, float f4) {
        int i = f != 0.0f ? (int) (((float) 527) * f) : 17;
        if (f2 != 0.0f) {
            i = (int) (((float) (i * 31)) * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (((float) (i * 31)) * f3);
        }
        return f4 != 0.0f ? (int) (((float) (i * 31)) * f4) : i;
    }

    public static boolean isAtLeastVersion(int i, int i2, int i3, int i4, int i5, int i6) {
        boolean z = false;
        if (i < i4) {
            return false;
        }
        if (i > i4) {
            return true;
        }
        if (i2 < i5) {
            return false;
        }
        if (i2 > i5) {
            return true;
        }
        if (i3 >= i6) {
            z = true;
        }
        return z;
    }

    private Utils() {
    }

    public static Path createPath(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f = pointF3.x + pointF.x;
            float f2 = pointF.y + pointF3.y;
            float f3 = pointF2.x;
            float f4 = f3 + pointF4.x;
            float f5 = pointF2.y;
            path.cubicTo(f, f2, f4, f5 + pointF4.y, f3, f5);
        }
        return path;
    }

    public static void closeQuietly(java.io.Closeable r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r0 == 0) goto L_0x0008;
    L_0x0002:
        r0.close();	 Catch:{ RuntimeException -> 0x0006, Exception -> 0x0008 }
        goto L_0x0008;
    L_0x0006:
        r0 = move-exception;
        throw r0;
    L_0x0008:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.utils.Utils.closeQuietly(java.io.Closeable):void");
    }

    public static float getScale(Matrix matrix) {
        float[] fArr = points;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = SQRT_2;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        matrix = points;
        return ((float) Math.hypot((double) (matrix[2] - matrix[0]), (double) (matrix[3] - matrix[1]))) / 2.0f;
    }

    public static void applyTrimPathIfNeeded(Path path, @Nullable TrimPathContent trimPathContent) {
        if (trimPathContent != null) {
            applyTrimPathIfNeeded(path, ((Float) trimPathContent.getStart().getValue()).floatValue() / 100.0f, ((Float) trimPathContent.getEnd().getValue()).floatValue() / 100.0f, ((Float) trimPathContent.getOffset().getValue()).floatValue() / 360.0f);
        }
    }

    public static void applyTrimPathIfNeeded(Path path, float f, float f2, float f3) {
        String str = "applyTrimPathIfNeeded";
        L.beginSection(str);
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            L.endSection(str);
            return;
        }
        if (length >= 1.0f) {
            if (((double) Math.abs((f2 - f) - 1.0f)) >= 0.01d) {
                f *= length;
                f2 *= length;
                f3 *= length;
                float min = Math.min(f, f2) + f3;
                f = Math.max(f, f2) + f3;
                if (min >= length && f >= length) {
                    min = (float) MiscUtils.floorMod(min, length);
                    f = (float) MiscUtils.floorMod(f, length);
                }
                if (min < 0.0f) {
                    min = (float) MiscUtils.floorMod(min, length);
                }
                if (f < 0.0f) {
                    f = (float) MiscUtils.floorMod(f, length);
                }
                if (min == f) {
                    path.reset();
                    L.endSection(str);
                    return;
                }
                if (min >= f) {
                    min -= length;
                }
                tempPath.reset();
                pathMeasure.getSegment(min, f, tempPath, true);
                if (f > length) {
                    tempPath2.reset();
                    pathMeasure.getSegment(0.0f, f % length, tempPath2, true);
                    tempPath.addPath(tempPath2);
                } else if (min < 0.0f) {
                    tempPath2.reset();
                    pathMeasure.getSegment(min + length, length, tempPath2, true);
                    tempPath.addPath(tempPath2);
                }
                path.set(tempPath);
                L.endSection(str);
                return;
            }
        }
        L.endSection(str);
    }

    public static float dpScale() {
        if (dpScale == -1.0f) {
            dpScale = Resources.getSystem().getDisplayMetrics().density;
        }
        return dpScale;
    }
}
