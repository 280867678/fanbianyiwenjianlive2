package com.slzhibo.library.ui.view.sticker.core.elastic;

import android.animation.TypeEvaluator;
import android.graphics.PointF;

public class IMGPointFEvaluator implements TypeEvaluator<PointF> {
    private PointF mPoint;

    public IMGPointFEvaluator(PointF pointF) {
        this.mPoint = pointF;
    }

    public PointF evaluate(float f, PointF pointF, PointF pointF2) {
        float f2 = pointF.x;
        f2 += (pointF2.x - f2) * f;
        pointF = pointF.y;
        pointF += f * (pointF2.y - pointF);
        f = this.mPoint;
        if (f == null) {
            return new PointF(f2, pointF);
        }
        f.set(f2, pointF);
        return this.mPoint;
    }
}
