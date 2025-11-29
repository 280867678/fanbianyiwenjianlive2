package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType;
import com.facebook.drawee.drawable.ScalingUtils.ScaleType;

class ScalingUtils$ScaleTypeFitStart extends AbstractScaleType {
    public static final ScaleType INSTANCE = new ScalingUtils$ScaleTypeFitStart();

    public String toString() {
        return "fit_start";
    }

    private ScalingUtils$ScaleTypeFitStart() {
    }

    public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
        i = Math.min(f3, f4);
        i2 = (float) rect.left;
        rect = (float) rect.top;
        matrix.setScale(i, i);
        matrix.postTranslate((float) ((int) (i2 + 1056964608)), (float) ((int) (rect + 1056964608)));
    }
}
