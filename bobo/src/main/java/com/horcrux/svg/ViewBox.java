package com.horcrux.svg;

import android.graphics.Matrix;
import android.graphics.RectF;

/* access modifiers changed from: package-private */
public class ViewBox {
    private static final int MOS_MEET = 0;
    private static final int MOS_NONE = 2;
    private static final int MOS_SLICE = 1;

    ViewBox() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00fe  */
    static Matrix getTransform(RectF rectF, RectF rectF2, String str, int i) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5 = (double) rectF.left;
        double d6 = (double) rectF.top;
        double width = (double) rectF.width();
        double height = (double) rectF.height();
        double d7 = (double) rectF2.left;
        double d8 = (double) rectF2.top;
        double width2 = (double) rectF2.width();
        double height2 = (double) rectF2.height();
        Double.isNaN(width2);
        Double.isNaN(width);
        double d9 = width2 / width;
        Double.isNaN(height2);
        Double.isNaN(height);
        double d10 = height2 / height;
        Double.isNaN(d5);
        Double.isNaN(d7);
        double d11 = d7 - (d5 * d9);
        Double.isNaN(d6);
        Double.isNaN(d8);
        double d12 = d8 - (d6 * d10);
        if (i == 2) {
            d2 = Math.min(d9, d10);
            if (d2 > 1.0d) {
                Double.isNaN(width2);
                Double.isNaN(width);
                d3 = 2.0d;
                d11 -= ((width2 / d2) - width) / 2.0d;
                Double.isNaN(height2);
                Double.isNaN(height);
                d4 = (height2 / d2) - height;
            } else {
                d3 = 2.0d;
                Double.isNaN(width);
                Double.isNaN(width2);
                d11 -= (width2 - (width * d2)) / 2.0d;
                Double.isNaN(height);
                Double.isNaN(height2);
                d4 = height2 - (height * d2);
            }
            d12 -= d4 / d3;
            d = d2;
        } else {
            if (!str.equals("none") && i == 0) {
                d = Math.min(d9, d10);
            } else if (str.equals("none") || i != 1) {
                d2 = d9;
                d = d10;
                if (str.contains("xMid")) {
                    Double.isNaN(width);
                    Double.isNaN(width2);
                    d11 += (width2 - (width * d2)) / 2.0d;
                }
                if (str.contains("xMax")) {
                    Double.isNaN(width);
                    Double.isNaN(width2);
                    d11 += width2 - (width * d2);
                }
                if (str.contains("YMid")) {
                    Double.isNaN(height);
                    Double.isNaN(height2);
                    d12 += (height2 - (height * d)) / 2.0d;
                }
                if (str.contains("YMax")) {
                    Double.isNaN(height);
                    Double.isNaN(height2);
                    d12 += height2 - (height * d);
                }
            } else {
                d = Math.max(d9, d10);
            }
            d2 = d;
            if (str.contains("xMid")) {
            }
            if (str.contains("xMax")) {
            }
            if (str.contains("YMid")) {
            }
            if (str.contains("YMax")) {
            }
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((float) d11, (float) d12);
        matrix.preScale((float) d2, (float) d);
        return matrix;
    }
}
