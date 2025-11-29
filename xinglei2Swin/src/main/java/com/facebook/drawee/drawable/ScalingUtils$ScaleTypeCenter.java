package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.drawable.ScalingUtils.AbstractScaleType;
import com.facebook.drawee.drawable.ScalingUtils.ScaleType;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

class ScalingUtils$ScaleTypeCenter extends AbstractScaleType {
    public static final ScaleType INSTANCE = new ScalingUtils$ScaleTypeCenter();

    public String toString() {
        return TtmlNode.CENTER;
    }

    private ScalingUtils$ScaleTypeCenter() {
    }

    public void getTransformImpl(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
        matrix.setTranslate((float) ((int) ((((float) rect.left) + (((float) (rect.width() - i)) * 1056964608)) + 0.5f)), (float) ((int) ((((float) rect.top) + (((float) (rect.height() - i2)) * 1056964608)) + 1056964608)));
    }
}
