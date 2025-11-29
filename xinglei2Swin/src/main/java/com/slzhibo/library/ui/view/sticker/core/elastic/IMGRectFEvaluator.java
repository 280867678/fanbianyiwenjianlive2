package com.slzhibo.library.ui.view.sticker.core.elastic;

import android.animation.TypeEvaluator;
import android.graphics.RectF;

public class IMGRectFEvaluator implements TypeEvaluator<RectF> {
    private RectF mRect;

    public IMGRectFEvaluator(RectF rectF) {
        this.mRect = rectF;
    }

    public RectF evaluate(float f, RectF rectF, RectF rectF2) {
        float f2 = rectF.left;
        f2 += (rectF2.left - f2) * f;
        float f3 = rectF.top;
        f3 += (rectF2.top - f3) * f;
        float f4 = rectF.right;
        f4 += (rectF2.right - f4) * f;
        rectF = rectF.bottom;
        rectF += (rectF2.bottom - rectF) * f;
        f = this.mRect;
        if (f == null) {
            return new RectF(f2, f3, f4, rectF);
        }
        f.set(f2, f3, f4, rectF);
        return this.mRect;
    }
}
