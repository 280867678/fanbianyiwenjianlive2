package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType;
import com.facebook.drawee.drawable.ScalingUtils.ScaleType;

class ScalingUtils$ScaleTypeFitBottomStart extends AbstractScaleType {
    public static final ScaleType INSTANCE = new ScalingUtils$ScaleTypeFitBottomStart();

    public String toString() {
        return "fit_bottom_start";
    }

    private ScalingUtils$ScaleTypeFitBottomStart() {
    }

    public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
        i = Math.min(f3, f4);
        f = (float) rect.left;
        f2 = ((float) rect.top) + (((float) rect.height()) - (((float) i2) * i));
        matrix.setScale(i, i);
        matrix.postTranslate((float) ((int) (f + 0.5f)), (float) ((int) (f2 + 0.5f)));
    }
}
