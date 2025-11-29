package com.google.android.material.transition;

import android.graphics.RectF;

class FitModeEvaluators$1 implements FitModeEvaluator {
    FitModeEvaluators$1() {
    }

    public FitModeResult evaluate(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        float lerp = TransitionUtils.lerp(f4, f6, f2, f3, f);
        f2 = lerp / f4;
        f3 = lerp / f6;
        return new FitModeResult(f2, f3, lerp, f5 * f2, lerp, f7 * f3);
    }

    public boolean shouldMaskStartBounds(FitModeResult fitModeResult) {
        return fitModeResult.currentStartHeight > fitModeResult.currentEndHeight ? true : null;
    }

    public void applyMask(RectF rectF, float f, FitModeResult fitModeResult) {
        rectF.bottom -= Math.abs(fitModeResult.currentEndHeight - fitModeResult.currentStartHeight) * f;
    }
}
