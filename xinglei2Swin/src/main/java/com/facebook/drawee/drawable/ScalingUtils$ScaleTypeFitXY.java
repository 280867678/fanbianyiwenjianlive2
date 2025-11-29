package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType;
import com.facebook.drawee.drawable.ScalingUtils.ScaleType;

class ScalingUtils$ScaleTypeFitXY extends AbstractScaleType {
    public static final ScaleType INSTANCE = new ScalingUtils$ScaleTypeFitXY();

    public String toString() {
        return "fit_xy";
    }

    private ScalingUtils$ScaleTypeFitXY() {
    }

    public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
        i = (float) rect.left;
        rect = (float) rect.top;
        matrix.setScale(f3, f4);
        matrix.postTranslate((float) ((int) (i + 1056964608)), (float) ((int) (rect + 1056964608)));
    }
}
