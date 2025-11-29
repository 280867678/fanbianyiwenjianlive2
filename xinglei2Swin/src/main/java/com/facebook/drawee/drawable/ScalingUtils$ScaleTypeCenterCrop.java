package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType;
import com.facebook.drawee.drawable.ScalingUtils.ScaleType;

class ScalingUtils$ScaleTypeCenterCrop extends AbstractScaleType {
    public static final ScaleType INSTANCE = new ScalingUtils$ScaleTypeCenterCrop();

    public String toString() {
        return "center_crop";
    }

    private ScalingUtils$ScaleTypeCenterCrop() {
    }

    public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
        if (f4 > f3) {
            i2 = ((float) rect.left) + ((((float) rect.width()) - (((float) i) * f4)) * 0.5f);
            rect = (float) rect.top;
            i = i2;
            f3 = f4;
        } else {
            i = (float) rect.left;
            rect = ((((float) rect.height()) - (((float) i2) * f3)) * 1056964608) + ((float) rect.top);
        }
        matrix.setScale(f3, f3);
        matrix.postTranslate((float) ((int) (i + 1056964608)), (float) ((int) (rect + 1056964608)));
    }
}
