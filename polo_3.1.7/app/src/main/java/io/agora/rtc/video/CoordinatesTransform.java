package io.agora.rtc.video;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;

/* loaded from: classes2.dex */
public class CoordinatesTransform {
    public static RectF normalizedFaceRect(Rect rect, int i2, boolean z) {
        Matrix matrix = new Matrix();
        prepareMatrix(matrix, z, i2);
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        return rectF;
    }

    public static void prepareMatrix(Matrix matrix, boolean z, int i2) {
        matrix.setScale(z ? -1.0f : 1.0f, 1.0f);
        matrix.postRotate(i2);
        matrix.postScale(5.0E-4f, 5.0E-4f);
        matrix.postTranslate(0.5f, 0.5f);
    }

    public static Rect sensorToNormalizedPreview(Rect rect, int i2, int i3, Rect rect2) {
        double d2;
        double d3;
        if (i2 > i3) {
            d3 = i2;
            d2 = i3;
        } else {
            d3 = i3;
            d2 = i2;
        }
        Double.isNaN(d3);
        Double.isNaN(d2);
        double d4 = d3 / d2;
        double width = rect2.width();
        double height = rect2.height();
        Double.isNaN(width);
        Double.isNaN(height);
        double d5 = width / height;
        int width2 = rect2.width();
        int height2 = rect2.height();
        if (d4 > d5) {
            double d6 = width2;
            Double.isNaN(d6);
            height2 = (int) (d6 / d4);
        } else {
            double d7 = height2;
            Double.isNaN(d7);
            width2 = (int) (d7 * d4);
        }
        int abs = Math.abs(width2 - rect2.width());
        int abs2 = Math.abs(height2 - rect2.height());
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.postTranslate((-rect2.left) - (abs / 2), (-rect2.top) - (abs2 / 2));
        matrix.postTranslate((-width2) / 2, (-height2) / 2);
        matrix.postScale(2000.0f / width2, 2000.0f / height2);
        matrix.mapRect(rectF);
        Rect rect3 = new Rect();
        rectF.round(rect3);
        return rect3;
    }
}
