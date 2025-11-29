package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType;
import com.facebook.drawee.drawable.ScalingUtils.ScaleType;

class ScalingUtils$ScaleTypeFitEnd extends AbstractScaleType {
    public static final ScaleType INSTANCE = new ScalingUtils$ScaleTypeFitEnd();

    public String toString() {
        return "fit_end";
    }

    private ScalingUtils$ScaleTypeFitEnd() {
    }

    public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
        f = Math.min(f3, f4);
        f2 = ((float) rect.left) + (((float) rect.width()) - (((float) i) * f));
        i = ((float) rect.top) + (((float) rect.height()) - (((float) i2) * f));
        matrix.setScale(f, f);
        matrix.postTranslate((float) ((int) (f2 + 0.5f)), (float) ((int) (i + 1056964608)));
    }
}
