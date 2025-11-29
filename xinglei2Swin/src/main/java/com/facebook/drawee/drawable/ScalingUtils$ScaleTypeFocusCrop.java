package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType;
import com.facebook.drawee.drawable.ScalingUtils.ScaleType;

class ScalingUtils$ScaleTypeFocusCrop extends AbstractScaleType {
    public static final ScaleType INSTANCE = new ScalingUtils$ScaleTypeFocusCrop();

    public String toString() {
        return "focus_crop";
    }

    private ScalingUtils$ScaleTypeFocusCrop() {
    }

    public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
        if (f4 > f3) {
            i = ((float) i) * f4;
            f = ((float) rect.left) + Math.max(Math.min((((float) rect.width()) * 1056964608) - (f * i), 0.0f), ((float) rect.width()) - i);
            rect = (float) rect.top;
            f3 = f4;
        } else {
            f = (float) rect.left;
            i2 = ((float) i2) * f3;
            i = (((float) rect.height()) * 1056964608) - (f2 * i2);
            rect = Math.max(Math.min(i, 0.0f), ((float) rect.height()) - i2) + ((float) rect.top);
        }
        matrix.setScale(f3, f3);
        matrix.postTranslate((float) ((int) (f + 0.5f)), (float) ((int) (rect + 1056964608)));
    }
}
