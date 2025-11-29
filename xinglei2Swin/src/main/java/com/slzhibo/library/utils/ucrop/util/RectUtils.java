package com.slzhibo.library.utils.ucrop.util;

import android.graphics.RectF;

public class RectUtils {
    public static float[] getCornersFromRect(RectF rectF) {
        r0 = new float[8];
        float f = rectF.left;
        r0[0] = f;
        float f2 = rectF.top;
        r0[1] = f2;
        float f3 = rectF.right;
        r0[2] = f3;
        r0[3] = f2;
        r0[4] = f3;
        rectF = rectF.bottom;
        r0[5] = rectF;
        r0[6] = f;
        r0[7] = rectF;
        return r0;
    }

    public static float[] getRectSidesFromCorners(float[] fArr) {
        return new float[]{(float) Math.sqrt(Math.pow((double) (fArr[0] - fArr[2]), 2.0d) + Math.pow((double) (fArr[1] - fArr[3]), 2.0d)), (float) Math.sqrt(Math.pow((double) (fArr[2] - fArr[4]), 2.0d) + Math.pow((double) (fArr[3] - fArr[5]), 2.0d))};
    }

    public static float[] getCenterFromRect(RectF rectF) {
        return new float[]{rectF.centerX(), rectF.centerY()};
    }

    public static RectF trapToRect(float[] fArr) {
        RectF rectF = new RectF(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
        for (int i = 1; i < fArr.length; i += 2) {
            float round = ((float) Math.round(fArr[i - 1] * 10.0f)) / 10.0f;
            float round2 = ((float) Math.round(fArr[i] * 10.0f)) / 10.0f;
            float f = rectF.left;
            if (round < f) {
                f = round;
            }
            rectF.left = f;
            f = rectF.top;
            if (round2 < f) {
                f = round2;
            }
            rectF.top = f;
            f = rectF.right;
            if (round <= f) {
                round = f;
            }
            rectF.right = round;
            round = rectF.bottom;
            if (round2 > round) {
                round = round2;
            }
            rectF.bottom = round;
        }
        rectF.sort();
        return rectF;
    }
}
