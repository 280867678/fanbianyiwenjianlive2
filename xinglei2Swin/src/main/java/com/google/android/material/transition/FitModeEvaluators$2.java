package com.google.android.material.transition;

import android.graphics.RectF;

class FitModeEvaluators$2 implements FitModeEvaluator {
    FitModeEvaluators$2() {
    }

    public FitModeResult evaluate(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        float lerp = TransitionUtils.lerp(f5, f7, f2, f3, f);
        f2 = lerp / f5;
        f3 = lerp / f7;
        return new FitModeResult(f2, f3, f4 * f2, lerp, f6 * f3, lerp);
    }

    public boolean shouldMaskStartBounds(FitModeResult fitModeResult) {
        return fitModeResult.currentStartWidth > fitModeResult.currentEndWidth ? true : null;
    }

    public void applyMask(RectF rectF, float f, FitModeResult fitModeResult) {
        fitModeResult = (Math.abs(fitModeResult.currentEndWidth - fitModeResult.currentStartWidth) / 2.0f) * f;
        rectF.left += fitModeResult;
        rectF.right -= fitModeResult;
    }
}
