package io.agora.rtc.video;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;

public class CoordinatesTransform {
    public static RectF normalizedFaceRect(Rect rect, int i, boolean z) {
        Matrix matrix = new Matrix();
        prepareMatrix(matrix, z, i);
        i = new RectF(rect);
        matrix.mapRect(i);
        return i;
    }

    private static void prepareMatrix(Matrix matrix, boolean z, int i) {
        matrix.setScale(z ? true : true, 1.0f);
        matrix.postRotate((float) i);
        matrix.postScale(5.0E-4f, 5.0E-4f);
        matrix.postTranslate(0.5f, 0.5f);
    }

    public static Rect sensorToNormalizedPreview(Rect rect, int i, int i2, Rect rect2) {
        double d;
        if (i > i2) {
            d = (double) i;
            i = (double) i2;
        } else {
            d = (double) i2;
            i = (double) i;
        }
        Double.isNaN(d);
        Double.isNaN(i);
        d /= i;
        i = (double) rect2.width();
        double height = (double) rect2.height();
        Double.isNaN(i);
        Double.isNaN(height);
        i /= height;
        int width = rect2.width();
        int height2 = rect2.height();
        if (d > i) {
            i = (double) width;
            Double.isNaN(i);
            height2 = (int) (i / d);
        } else {
            i = (double) height2;
            Double.isNaN(i);
            width = (int) (i * d);
        }
        i = Math.abs(width - rect2.width());
        i2 = Math.abs(height2 - rect2.height());
        RectF rectF = new RectF(rect);
        rect = new Matrix();
        rect.postTranslate((float) ((-rect2.left) - (i / 2)), (float) ((-rect2.top) - (i2 / 2)));
        rect.postTranslate((float) ((-width) / 2), (float) ((-height2) / 2));
        rect.postScale(1157234688 / ((float) width), 1157234688 / ((float) height2));
        rect.mapRect(rectF);
        rect = new Rect();
        rectF.round(rect);
        return rect;
    }
}
